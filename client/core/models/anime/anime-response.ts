import type { AnimeStatus, AnimeType } from "@/core/models/anime";

export interface AnimeResponse {
  id: string;

  title: string;

  synopsis?: string;

  japaneseTitle?: string;

  type: AnimeType;

  episodes?: number;

  status: AnimeStatus;

  airedFrom?: string;

  airedTo?: string;

  score?: number;

  imageSource?: string;
}
