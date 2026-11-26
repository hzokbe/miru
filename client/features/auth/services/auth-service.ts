import { isAxiosError } from "axios";
import type { UserResponse } from "@/core/models/user/user-response";
import type { SignInData, SignUpData } from "@/features/auth/schemas";
import { apiClient } from "@/shared/lib/api-client";

export default class AuthService {
  async signUp(data: SignUpData) {
    await apiClient.post("/auth/sign-up", {
      ...data,
    });
  }

  async signIn(data: SignInData) {
    await apiClient.post("/auth/sign-in", {
      ...data,
    });
  }

  async me(): Promise<UserResponse | null> {
    try {
      const { data } = await apiClient.get("/auth/me");

      return data;
    } catch (error: unknown) {
      if (isAxiosError(error) && error.status === 403) {
        console.log(error.response);

        return null;
      }

      throw error;
    }
  }

  async signOut() {
    await apiClient.post("/auth/sign-out");
  }
}
