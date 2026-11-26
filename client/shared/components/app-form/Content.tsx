import type { ReactNode } from "react";

interface AppFormRootProps {
  children?: ReactNode;
}

export default function AppFormContent({ children }: AppFormRootProps) {
  return <div className="flex flex-col gap-2">{children}</div>;
}
