interface PageMetadata {
  totalElements: number;

  totalPages: number;
}

export interface PageResponse<T> {
  content: T[];

  page: PageMetadata;
}
