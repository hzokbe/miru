import type { MangaResponse } from "@/core/models/mangas";
import type { UserResponse } from "@/core/models/user/user-response";
import { apiClient } from "@/shared/lib/api-client";

export class UsersService {
  async addToList(userId: string, animeId: string) {
    try {
      await apiClient.post<UserResponse>(`/users/${userId}/animes/list`, {
        animeId,
      });
    } catch (error: unknown) {
      console.error(error);

      throw error;
    }
  }

  async addMangaToList(userId: string, mangaId: string) {
    try {
      await apiClient.post<MangaResponse>(`/users/${userId}/mangas/list`, {
        mangaId,
      });
    } catch (error: unknown) {
      console.error(error);

      throw error;
    }
  }

  async favorite(userId: string, animeId: string) {
    try {
      await apiClient.post<UserResponse>(`/users/${userId}/animes/favorites`, {
        animeId,
      });
    } catch (error: unknown) {
      console.error(error);

      throw error;
    }
  }
}
