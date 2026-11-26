"use client";

import { Button, Separator } from "@radix-ui/themes";
import { isAxiosError } from "axios";
import { Lock, Mail, User } from "lucide-react";
import { useRouter } from "next/navigation";
import { type SubmitEvent, useState } from "react";
import { z } from "zod";
import { type SignUpData, signUpSchema } from "@/features/auth/schemas";
import AuthService from "@/features/auth/services/auth-service";
import { AppForm } from "@/shared/components/app-form";
import { AppFormField } from "@/shared/components/app-form-field";
import { AppPage } from "@/shared/components/app-page";

const service = new AuthService();

export default function SignUpPage() {
  const [username, setUsername] = useState("");

  const [email, setEmail] = useState("");

  const [password, setPassword] = useState("");

  const [error, setError] = useState(false);

  const [success, setSuccess] = useState(false);

  const [errorMessage, setErrorMessage] = useState("");

  const [fieldErrors, setFieldErrors] = useState<
    Partial<Record<keyof SignUpData, string[]>>
  >({});

  const router = useRouter();

  const fieldsByConflictMessage: Record<string, () => void> = {
    "Username already in use.": () => setUsername(""),
    "E-mail already in use.": () => setEmail(""),
  };

  const onSubmit = async (event: SubmitEvent<HTMLFormElement>) => {
    event.preventDefault();

    setError(false);

    setSuccess(false);

    setFieldErrors({});

    const result = signUpSchema.safeParse({ username, email, password });

    if (!result.success) {
      setFieldErrors(z.flattenError(result.error).fieldErrors);

      return;
    }

    try {
      await service.signUp(result.data);

      setSuccess(true);
    } catch (error: unknown) {
      console.error(error);

      setError(true);

      if (isAxiosError(error) && error.status === 409) {
        const message = error.response?.data?.error ?? "Unexpected error.";

        setErrorMessage(message);

        fieldsByConflictMessage[message]?.();

        return;
      }

      setErrorMessage("Unexpected error.");
    }
  };

  return (
    <AppPage.Root>
      <AppPage.Content>
        <div className="flex flex-1 flex-col gap-4 items-center justify-center">
          {error && <AppForm.Error message={errorMessage} />}
          {success && (
            <AppForm.Success message="Account created successfully. You can now sign in." />
          )}
          <AppForm.Root onSubmit={onSubmit}>
            <AppForm.Header
              description="Track, rate and discover anime and manga, all in one place."
              title="Create your account"
            />
            <AppForm.Content>
              <AppFormField
                error={fieldErrors.username?.[0]}
                icon={<User size="14" />}
                label="Username"
                onChange={(e) => setUsername(e.target.value)}
                placeholder="Username"
                value={username}
              />
              <AppFormField
                error={fieldErrors.email?.[0]}
                icon={<Mail size="14" />}
                label="E-mail"
                onChange={(e) => setEmail(e.target.value)}
                placeholder="E-mail"
                type="email"
                value={email}
              />
              <AppFormField
                error={fieldErrors.password?.[0]}
                icon={<Lock size="14" />}
                label="Password"
                onChange={(e) => setPassword(e.target.value)}
                placeholder="Password"
                type="password"
                value={password}
              />
            </AppForm.Content>
            <Separator size="4" />
            <Button type="submit">Sign up</Button>
            <Button
              onClick={() => router.push("/sign-in")}
              type="button"
              variant="outline"
            >
              Sign in
            </Button>
          </AppForm.Root>
        </div>
      </AppPage.Content>
    </AppPage.Root>
  );
}
