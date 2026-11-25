import { SearchX } from "lucide-react";
import { AppPage } from "@/shared/components/app-page/index";

interface AppPageNotFoundProps {
  resource: string;
}

function capitalize(value: string) {
  return value.charAt(0).toUpperCase() + value.slice(1);
}

export default function AppPageNotFound({ resource }: AppPageNotFoundProps) {
  return (
    <AppPage.State
      description={`The ${resource} you are looking for doesn't exist or may have been removed.`}
      icon={<SearchX />}
      title={`${capitalize(resource)} not found`}
    />
  );
}
