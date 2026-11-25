import { XCircle } from "lucide-react";
import { AppPage } from "@/shared/components/app-page";

export default function AppPageError() {
  return (
    <AppPage.State
      description="We couldn't load the data. Please try again later."
      icon={<XCircle size="32" />}
      title="Oops! Something went wrong."
    />
  );
}
