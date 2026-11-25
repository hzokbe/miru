export type SortDirection = "asc" | "desc";

export interface PageRequest {
  page?: number;

  size?: number;

  sortBy: string;

  sortDirection?: SortDirection;
}

export const ANIMES_INITIAL_REQUEST: PageRequest = { sortBy: "score" };

export const MANGAS_INITIAL_REQUEST: PageRequest = { sortBy: "score" };
