"use client";

import { Button, Separator } from "@radix-ui/themes";
import { isAxiosError } from "axios";
import { Lock, User } from "lucide-react";
import { useRouter } from "next/navigation";
import { type SubmitEvent, useState } from "react";
import { z } from "zod";
import { type SignUpData, signInSchema } from "@/features/auth/schemas";
import AuthService from "@/features/auth/services/auth-service";
import { AppForm } from "@/shared/components/app-form";
import { AppFormField } from "@/shared/components/app-form-field";
import { AppPage } from "@/shared/components/app-page";

const service = new AuthService();

export default function SignUpPage() {
  const [username, setUsername] = useState("");

  const [password, setPassword] = useState("");

  const [error, setError] = useState(false);

  const [errorMessage, setErrorMessage] = useState("");

  const [fieldErrors, setFieldErrors] = useState<
    Partial<Record<keyof SignUpData, string[]>>
  >({});

  const router = useRouter();

  const onSubmit = async (event: SubmitEvent<HTMLFormElement>) => {
    event.preventDefault();

    setError(false);

    setFieldErrors({});

    const result = signInSchema.safeParse({ username, password });

    if (!result.success) {
      setFieldErrors(z.flattenError(result.error).fieldErrors);

      return;
    }

    try {
      await service.signIn(result.data);

      router.push("/");
    } catch (error: unknown) {
      setError(true);

      console.error(error);

      setErrorMessage(
        isAxiosError(error) && error.status === 401
          ? "Invalid username or password."
          : "Unexpected error.",
      );
    } finally {
      setUsername("");

      setPassword("");
    }
  };

  return (
    <AppPage.Root>
      <AppPage.Content>
        <div className="flex flex-1 flex-col gap-4 items-center justify-center">
          {error && <AppForm.Error message={errorMessage} />}
          <AppForm.Root onSubmit={onSubmit}>
            <AppForm.Header
              description="Sign in to your account to continue."
              title="Welcome back"
            />
            <AppForm.Content>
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
                  error={fieldErrors.password?.[0]}
                  icon={<Lock size="14" />}
                  label="Password"
                  onChange={(e) => setPassword(e.target.value)}
                  placeholder="Password"
                  type="password"
                  value={password}
                />
              </AppForm.Content>
            </AppForm.Content>
            <Separator size="4" />
            <Button type="submit">Sign in</Button>
            <Button
              onClick={() => router.push("/sign-up")}
              type="button"
              variant="outline"
            >
              Sign up
            </Button>
          </AppForm.Root>
        </div>
      </AppPage.Content>
    </AppPage.Root>
  );
}
