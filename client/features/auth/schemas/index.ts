import { z } from "zod";

export const signUpSchema = z.object({
  username: z
    .string()
    .trim()
    .min(1, "Username cannot be blank.")
    .max(32, "Username must be at most 32 characters."),
  email: z
    .email("Email must be valid.")
    .trim()
    .min(1, "E-mail cannot be blank.")
    .max(254, "E-mail must be at most 254 characters."),
  password: z
    .string()
    .refine((value) => value.trim().length > 0, "Password cannot be blank.")
    .min(8, "Password must be at least 8 characters.")
    .max(60, "Password must be at most 60 characters."),
});

export type SignUpData = z.infer<typeof signUpSchema>;

export const signInSchema = z.object({
  username: z.string().trim(),
  password: z
    .string()
    .refine((value) => value.trim().length > 0, "Password cannot be blank."),
});

export type SignInData = z.infer<typeof signInSchema>;
