import type { AnimeResponse } from "@/core/models/anime";
import type { MangaResponse } from "@/core/models/mangas";

export interface UserResponse {
  id: string;

  username: string;

  animes: AnimeResponse[];

  mangas: MangaResponse[];

  favoriteAnimes: AnimeResponse[];
}
