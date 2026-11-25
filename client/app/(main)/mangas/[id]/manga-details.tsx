"use client";

import { useQuery } from "@tanstack/react-query";
import { BookOpen, Calendar, Info, Library, Star } from "lucide-react";
import type { MangaResponse } from "@/core/models/mangas";
import { MangasService } from "@/features/mangas";
import AppCard from "@/shared/components/app-card";
import { AppPage } from "@/shared/components/app-page";
import { formatDate } from "@/shared/utils";

const service = new MangasService();

interface MangaDetailsProps {
  id: string;

  initialData?: MangaResponse | null;
}

export default function MangaDetails({ id, initialData }: MangaDetailsProps) {
  const {
    data: manga,
    isError,
    isLoading,
  } = useQuery({
    queryKey: ["manga", id],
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

  if (!manga) {
    return <AppPage.NotFound resource="manga" />;
  }

  return (
    <AppPage.Root>
      <AppPage.Content>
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
            {
              key: "manga-status",
              text: manga.status,
              icon: <Info size="14" />,
            },
            {
              key: "manga-published",
              text: formatDate(manga.publishedFrom, manga.publishedTo),
              icon: <Calendar size="14" />,
            },
          ]}
          href={`/mangas/${manga.id}`}
          imageSource={manga.imageSource}
          synopsis={manga.synopsis}
          title={manga.title}
        />
      </AppPage.Content>
    </AppPage.Root>
  );
}
