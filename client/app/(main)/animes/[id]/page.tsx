import { connection } from "next/server";
import { Suspense } from "react";
import AnimeDetails from "@/app/(main)/animes/[id]/anime-details";
import { AnimesService } from "@/features/animes";
import { AppPage } from "@/shared/components/app-page";

const service = new AnimesService();

async function findInitialAnimeDetails(id: string) {
  try {
    return await service.findById(id);
  } catch {
    return undefined;
  }
}

async function InitialAnimeDetails({ params }: { params: { id: string } }) {
  const { id } = await params;

  await connection();

  const initialData = await findInitialAnimeDetails(id);

  return <AnimeDetails id={id} initialData={initialData} />;
}

export default async function AnimePage({
  params,
}: {
  params: { id: string };
}) {
  return (
    <Suspense fallback={<AppPage.Loading />}>
      <InitialAnimeDetails params={params} />
    </Suspense>
  );
}
