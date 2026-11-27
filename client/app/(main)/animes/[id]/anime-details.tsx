"use client";

import { useQuery } from "@tanstack/react-query";
import { Calendar, Info, ListVideo, Plus, Star, Tv } from "lucide-react";
import type { AnimeResponse } from "@/core/models/anime";
import { AnimesService } from "@/features/animes";
import AppCard, { type AppAction } from "@/shared/components/app-card";
import { AppPage } from "@/shared/components/app-page";
import { useAuth } from "@/shared/hooks/useAuth";
import { UsersService } from "@/shared/services/users-service";
import { formatDate } from "@/shared/utils";

const service = new AnimesService();

const usersService = new UsersService();

interface AnimeDetailsProps {
  id: string;

  initialData?: AnimeResponse | null;
}

export default function AnimeDetails({ id, initialData }: AnimeDetailsProps) {
  const { user, isAuthenticated } = useAuth();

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

  const canAddToList =
    !!user && isAuthenticated && !user.animes.some((a) => a.id === id);

  const canAddToFavorites =
    !!user && isAuthenticated && !user.favoriteAnimes.some((a) => a.id === id);

  const actions: AppAction[] = [];

  if (canAddToList) {
    actions.push({
      key: "add-to-list",
      text: "Add anime to list",
      icon: <Plus size="14" />,
      onClick: () => {
        usersService
          .addToList(user.id, id)
          .then(() => window.location.reload());
      },
    });
  }

  if (canAddToFavorites) {
    actions.push({
      key: "add-to-favorites",
      text: "Add anime to favorites",
      icon: <Star size="14" />,
      onClick: () => {
        usersService.favorite(user.id, id).then(() => window.location.reload());
      },
    });
  }

  return (
    <AppPage.Root>
      <AppPage.Content>
        <AppCard
          actions={actions}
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
          imageSource={anime.imageSource}
          synopsis={anime.synopsis}
          title={anime.title}
        />
      </AppPage.Content>
    </AppPage.Root>
  );
}
