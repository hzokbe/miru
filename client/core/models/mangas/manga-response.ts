import type { MangaStatus } from "@/core/models/mangas/manga-status";

export interface MangaResponse {
  id: string;

  title: string;

  synopsis?: string;

  japaneseTitle?: string;

  chapters?: number | null;

  volumes?: number | null;

  status: MangaStatus;

  publishedFrom?: string;

  publishedTo?: string;

  score?: number | null;

  imageSource?: string;
}
