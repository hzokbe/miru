"use client";

import { useQuery } from "@tanstack/react-query";
import { ListVideo, Star, Tv } from "lucide-react";
import { useEffect, useState } from "react";
import type { AnimeResponse } from "@/core/models/anime";
import {
  ANIMES_INITIAL_REQUEST,
  type PageRequest,
} from "@/core/models/page/page-request";
import type { PageResponse } from "@/core/models/page/page-response";
import { AnimesService } from "@/features/animes";
import AppCard from "@/shared/components/app-card";
import { AppPage } from "@/shared/components/app-page";

const service = new AnimesService();

interface AnimesListProps {
  initialData?: PageResponse<AnimeResponse>;
}

export default function AnimesList({ initialData }: AnimesListProps) {
  const [request, setRequest] = useState<PageRequest>(ANIMES_INITIAL_REQUEST);

  const {
    data: animesPage = {
      content: [],
      page: { totalElements: 0, totalPages: 0 },
    },
    isError,
    isLoading,
  } = useQuery({
    queryKey: ["animesPage", request],
    queryFn: () => service.findAll(request),
    initialData: request === ANIMES_INITIAL_REQUEST ? initialData : undefined,
    staleTime: 60 * 1000,
    placeholderData: (previous) => previous,
  });

  const { totalPages } = animesPage.page;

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

  if (animesPage.content.length === 0) {
    return <AppPage.Empty resource="animes" />;
  }

  return (
    <AppPage.Root>
      <AppPage.Header
        description="Browse the catalog of animes, sorted by score."
        title="Animes"
      />
      <AppPage.Content>
        {animesPage.content.map((anime) => (
          <AppCard
            badges={[
              {
                key: "anime-score",
                text: (anime.score ?? 0).toFixed(2),
                icon: <Star size="14" />,
                color: "yellow",
              },
              {
                key: "anime-type",
                text: anime.type,
                icon: <Tv size="14" />,
              },
              {
                key: "anime-episodes",
                text: `${anime.episodes ?? 0} episodes`,
                icon: <ListVideo size="14" />,
              },
            ]}
            href={`/animes/${anime.id}`}
            imageSource={anime.imageSource}
            key={anime.id}
            synopsis={anime.synopsis}
            title={anime.title}
          />
        ))}
      </AppPage.Content>
    </AppPage.Root>
  );
}
