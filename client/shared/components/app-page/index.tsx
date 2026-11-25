import AppPageContent from "@/shared/components/app-page/Content";
import AppPageEmpty from "@/shared/components/app-page/Empty";
import AppPageError from "@/shared/components/app-page/Error";
import AppPageHeader from "@/shared/components/app-page/Header";
import AppPageLoading from "@/shared/components/app-page/Loading";
import AppPageNotFound from "@/shared/components/app-page/NotFound";
import AppPageRoot from "@/shared/components/app-page/Root";
import AppPageState from "@/shared/components/app-page/State";

export const AppPage = {
  Root: AppPageRoot,
  Header: AppPageHeader,
  Content: AppPageContent,
  State: AppPageState,
  Loading: AppPageLoading,
  Error: AppPageError,
  Empty: AppPageEmpty,
  NotFound: AppPageNotFound,
};
