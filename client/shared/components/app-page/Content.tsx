import type { ReactNode } from "react";

interface AppPageContentProps {
  children: ReactNode;
}

export default function AppPageContent({ children }: AppPageContentProps) {
  return <div className="flex flex-1 flex-col gap-4">{children}</div>;
}
