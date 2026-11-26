import type { UserResponse } from "@/core/models/user/user-response";
import { apiClient } from "@/shared/lib/api-client";

export class UsersService {
  async addToList(userId: string, animeId: string) {
    try {
      await apiClient.post<UserResponse>(`/users/${userId}/animes`, {
        animeId,
      });
    } catch (error: unknown) {
      console.error(error);

      throw error;
    }
  }
}
