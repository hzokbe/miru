import type { AnimeResponse } from "@/core/models/anime";

export interface UserResponse {
  id: string;

  username: string;

  animes: AnimeResponse[];
}
