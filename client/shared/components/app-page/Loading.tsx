import { Spinner } from "@radix-ui/themes";

export default function AppPageLoading() {
  return (
    <div className="flex items-center justify-center min-h-dvh p-8">
      <Spinner size="3" />
    </div>
  );
}
