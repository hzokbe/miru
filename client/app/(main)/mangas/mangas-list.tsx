"use client";

import { useQuery } from "@tanstack/react-query";
import { BookOpen, Library, Star } from "lucide-react";
import { useEffect, useState } from "react";
import type { MangaResponse } from "@/core/models/mangas";
import {
  MANGAS_INITIAL_REQUEST,
  type PageRequest,
  type PageResponse,
} from "@/core/models/page";
import { MangasService } from "@/features/mangas";
import AppCard from "@/shared/components/app-card";
import { AppPage } from "@/shared/components/app-page";

const service = new MangasService();

interface MangasListProps {
  initialData?: PageResponse<MangaResponse>;
}

export default function MangasList({ initialData }: MangasListProps) {
  const [request, setRequest] = useState<PageRequest>(MANGAS_INITIAL_REQUEST);

  const {
    data: mangasPage = {
      content: [],
      page: { totalElements: 0, totalPages: 0 },
    },
    isError,
    isLoading,
  } = useQuery({
    queryKey: ["mangasPage", request],
    queryFn: () => service.findAll(request),
    initialData: request === MANGAS_INITIAL_REQUEST ? initialData : undefined,
    staleTime: 60 * 1000,
    placeholderData: (previous) => previous,
  });

  const { totalPages } = mangasPage.page;

  const currentPage = request.page ?? 0;

  useEffect(() => {
    if (currentPage > 0 && currentPage >= totalPages) {
      setRequest((current) => ({
        ...current,
        page: Math.max(totalPages - 1, 0),
      }));
    }
  }, [currentPage, totalPages]);

  if (isLoading) {
    return <AppPage.Loading />;
  }

  if (isError) {
    return <AppPage.Error />;
  }

  if (mangasPage.content.length === 0) {
    return <AppPage.Empty resource="mangas" />;
  }

  return (
    <AppPage.Root>
      <AppPage.Header
        description="Browse the catalog of mangas, sorted by score."
        title="Mangas"
      />
      <AppPage.Content>
        {mangasPage.content.map((manga) => (
          <AppCard
            badges={[
              {
                key: "manga-score",
                text: (manga.score ?? 0).toFixed(2),
                icon: <Star size="14" />,
                color: "yellow",
              },
              {
                key: "manga-chapters",
                text: `${manga.chapters ?? 0} chapters`,
                icon: <BookOpen size="14" />,
              },
              {
                key: "manga-volumes",
                text: `${manga.volumes ?? 0} volumes`,
                icon: <Library size="14" />,
              },
            ]}
            href={`/mangas/${manga.id}`}
            imageSource={manga.imageSource}
            key={manga.id}
            synopsis={manga.synopsis}
            title={manga.title}
          />
        ))}
      </AppPage.Content>
    </AppPage.Root>
  );
}
