import type { ReactNode } from "react";

interface AppPageRootProps {
  children: ReactNode;
}

export default function AppPageRoot({ children }: AppPageRootProps) {
  return <div className="flex flex-col gap-8 p-8 min-h-dvh">{children}</div>;
}
