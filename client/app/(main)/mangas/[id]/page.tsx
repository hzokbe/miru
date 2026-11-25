import { connection } from "next/server";
import { Suspense } from "react";
import MangaDetails from "@/app/(main)/mangas/[id]/manga-details";
import { MangasService } from "@/features/mangas";
import { AppPage } from "@/shared/components/app-page";

const service = new MangasService();

async function findInitialMangaDetails(id: string) {
  try {
    return await service.findById(id);
  } catch {
    return undefined;
  }
}

async function InitialMangaDetails({ params }: { params: { id: string } }) {
  const { id } = await params;

  await connection();

  const initialData = await findInitialMangaDetails(id);

  return <MangaDetails id={id} initialData={initialData} />;
}

export default async function MangaPage({
  params,
}: {
  params: { id: string };
}) {
  return (
    <Suspense fallback={<AppPage.Loading />}>
      <InitialMangaDetails params={params} />
    </Suspense>
  );
}
