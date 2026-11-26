"use client";

import { Heading, Text } from "@radix-ui/themes";
import { BookOpen, Clapperboard, Sparkles } from "lucide-react";
import AppButton from "@/shared/components/app-button";
import { useAuth } from "@/shared/hooks/useAuth";

export default function HomePage() {
  const { isAuthenticated, isLoading, user } = useAuth();

  if (isLoading) {
    return null;
  }

  return (
    <div className="flex flex-col gap-4 items-center justify-center min-h-dvh p-8 select-none">
      <div className="flex gap-4 items-center justify-center">
        <Sparkles size="48" />
        <Heading as="h1" size="9">
          {isAuthenticated && user ? `Hello, ${user.username}` : "Miru"}
        </Heading>
      </div>
      <Text align="center" as="p" className="max-w-xl" size="4">
        Keep track of everything you watch and read. Build your lists, rate your
        favorites, and discover your next obsession.
      </Text>
      <div className="flex gap-4">
        <AppButton
          icon={<Clapperboard size="14" />}
          text="Explore animes"
          to="/animes"
        />
        <AppButton
          icon={<BookOpen size="14" />}
          text="Explore mangass"
          to="/mangas"
        />
      </div>
    </div>
  );
}
