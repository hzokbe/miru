import { connection } from "next/server";
import { Suspense } from "react";
import { ANIMES_INITIAL_REQUEST } from "@/core/models/page";
import { AnimesService } from "@/features/animes";
import { AppPage } from "@/shared/components/app-page";
import AnimesList from "./animes-list";

const service = new AnimesService();

async function findInitialAnimes() {
  try {
    const animesPage = await service.findAll(ANIMES_INITIAL_REQUEST);

    return {
      ...animesPage,
      content: animesPage.content.map((anime) => ({ ...anime })),
      page: { ...animesPage.page },
    };
  } catch {
    return undefined;
  }
}

async function InitialAnimesList() {
  await connection();

  const initialData = await findInitialAnimes();

  return <AnimesList initialData={initialData} />;
}

export default function AnimesPage() {
  return (
    <Suspense fallback={<AppPage.Loading />}>
      <InitialAnimesList />
    </Suspense>
  );
}
