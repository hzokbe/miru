"use client";

import { useQuery } from "@tanstack/react-query";
import { Calendar, Info, ListVideo, Star, Tv } from "lucide-react";
import type { AnimeResponse } from "@/core/models/anime";
import { AnimesService } from "@/features/animes";
import AppCard from "@/shared/components/app-card";
import { AppPage } from "@/shared/components/app-page";
import { formatDate } from "@/shared/utils";

const service = new AnimesService();

interface AnimeDetailsProps {
  id: string;

  initialData?: AnimeResponse | null;
}

export default function AnimeDetails({ id, initialData }: AnimeDetailsProps) {
  const {
    data: anime,
    isError,
    isLoading,
  } = useQuery({
    queryKey: ["anime", id],
    queryFn: () => service.findById(id),
    initialData: initialData,
    staleTime: 60 * 1000,
  });

  if (isLoading) {
    return <AppPage.Loading />;
  }

  if (isError) {
    return <AppPage.Error />;
  }

  if (!anime) {
    return <AppPage.NotFound resource="anime" />;
  }

  return (
    <AppPage.Root>
      <AppPage.Content>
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
            {
              key: "anime-status",
              text: anime.status,
              icon: <Info size="14" />,
            },
            {
              key: "anime-aired",
              text: formatDate(anime.airedFrom, anime.airedTo),
              icon: <Calendar size="14" />,
            },
          ]}
          href={`/animes/${anime.id}`}
          imageSource={anime.imageSource}
          synopsis={anime.synopsis}
          title={anime.title}
        />
      </AppPage.Content>
    </AppPage.Root>
  );
}
