import type { ReactNode } from "react";
import AppBackButton from "@/shared/components/app-back-button";

export default function AuthLayout({ children }: { children: ReactNode }) {
  return (
    <>
      <AppBackButton />
      {children}
    </>
  );
}
