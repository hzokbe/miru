import { isAxiosError } from "axios";
import type { MangaStatus } from "@/core/models/mangas";
import type { MangaResponse } from "@/core/models/mangas/manga-response";
import {
  DEFAULT_PAGE,
  DEFAULT_SIZE,
  DEFAULT_SORT_DIRECTION,
  type PageRequest,
  type PageResponse,
} from "@/core/models/page";
import { apiClient } from "@/shared/lib/api-client";

interface RawMangaResponse {
  id: string;

  title: string;

  synopsis: string | null;

  japaneseTitle: string | null;

  chapters: number | null;

  volumes: number | null;

  status: MangaStatus;

  publishedFrom: string | null;

  publishedTo: string | null;

  score: number | null;

  imageSource: string | null;
}

export const toSearchParams = ({
  page = DEFAULT_PAGE,
  size = DEFAULT_SIZE,
  sortBy,
  sortDirection = DEFAULT_SORT_DIRECTION,
}: PageRequest): URLSearchParams =>
  new URLSearchParams({
    page: String(page),
    size: String(size),
    sort: `${sortBy},${sortDirection}`,
  });

const toMangaResponse = (raw: RawMangaResponse): MangaResponse => ({
  ...raw,
  synopsis: raw.synopsis ?? undefined,
  japaneseTitle: raw.japaneseTitle ?? undefined,
  chapters: raw.chapters ?? undefined,
  volumes: raw.volumes ?? undefined,
  publishedFrom: raw.publishedFrom ?? undefined,
  publishedTo: raw.publishedTo ?? undefined,
  score: raw.score ?? undefined,
  imageSource: raw.imageSource ?? undefined,
});

export class MangasService {
  async findAll(request: PageRequest): Promise<PageResponse<MangaResponse>> {
    const { data } = await apiClient.get<PageResponse<RawMangaResponse>>(
      "/mangas",
      {
        params: toSearchParams(request),
      },
    );

    return { ...data, content: data.content.map(toMangaResponse) };
  }

  async findById(id: string): Promise<MangaResponse | null> {
    try {
      const { data } = await apiClient.get<RawMangaResponse>(`/mangas/${id}`);

      return toMangaResponse(data);
    } catch (error: unknown) {
      if (isAxiosError(error) && error.response?.status === 404) {
        return null;
      }

      throw error;
    }
  }
}
