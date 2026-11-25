import { connection } from "next/server";
import { Suspense } from "react";
import { MANGAS_INITIAL_REQUEST } from "@/core/models/page";
import { MangasService } from "@/features/mangas";
import { AppPage } from "@/shared/components/app-page";
import MangasList from "./mangas-list";

const service = new MangasService();

async function findInitialMangas() {
  try {
    const mangasPage = await service.findAll(MANGAS_INITIAL_REQUEST);

    return {
      ...mangasPage,
      content: mangasPage.content.map((manga) => ({ ...manga })),
      page: { ...mangasPage.page },
    };
  } catch {
    return undefined;
  }
}

async function InitialMangasList() {
  await connection();

  const initialData = await findInitialMangas();

  return <MangasList initialData={initialData} />;
}

export default function MangasPage() {
  return (
    <Suspense fallback={<AppPage.Loading />}>
      <InitialMangasList />
    </Suspense>
  );
}
