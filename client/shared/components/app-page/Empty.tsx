import { ListX } from "lucide-react";
import { AppPage } from "@/shared/components/app-page";

interface AppPageEmptyProps {
  resource: string;
}

export default function AppPageEmpty({ resource }: AppPageEmptyProps) {
  return (
    <AppPage.State
      description={`There are no ${resource} available at the moment.`}
      icon={<ListX />}
      title={`No ${resource} found`}
    />
  );
}
