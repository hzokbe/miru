import { isAxiosError } from "axios";
import type { AnimeStatus, AnimeType } from "@/core/models/anime";
import type { AnimeResponse } from "@/core/models/anime/anime-response";
import {
  DEFAULT_PAGE,
  DEFAULT_SIZE,
  DEFAULT_SORT_DIRECTION,
} from "@/core/models/page";
import type { PageRequest } from "@/core/models/page/page-request";
import type { PageResponse } from "@/core/models/page/page-response";
import { apiClient } from "@/shared/lib/api-client";

interface RawAnimeResponse {
  id: string;

  title: string;

  synopsis: string | null;

  japaneseTitle: string | null;

  type: AnimeType;

  episodes: number | null;

  status: AnimeStatus;

  airedFrom: string | null;

  airedTo: string | null;

  score: number | null;

  imageSource: string | null;
}

const toSearchParams = ({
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

const toAnimeResponse = (raw: RawAnimeResponse): AnimeResponse => ({
  ...raw,
  synopsis: raw.synopsis ?? undefined,
  japaneseTitle: raw.japaneseTitle ?? undefined,
  episodes: raw.episodes ?? undefined,
  airedFrom: raw.airedFrom ?? undefined,
  airedTo: raw.airedTo ?? undefined,
  score: raw.score ?? undefined,
  imageSource: raw.imageSource ?? undefined,
});

export class AnimesService {
  async findAll(request: PageRequest): Promise<PageResponse<AnimeResponse>> {
    try {
      const { data } = await apiClient.get<PageResponse<RawAnimeResponse>>(
        "/animes",
        {
          params: toSearchParams(request),
        },
      );

      return { ...data, content: data.content.map(toAnimeResponse) };
    } catch (error: unknown) {
      console.error(error);

      throw error;
    }
  }

  async findById(id: string): Promise<AnimeResponse | null> {
    try {
      const { data } = await apiClient.get<RawAnimeResponse>(`/animes/${id}`);

      return toAnimeResponse(data);
    } catch (error: unknown) {
      if (isAxiosError(error) && error.response?.status === 404) {
        return null;
      }

      throw error;
    }
  }
}
