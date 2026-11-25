import { type ReactNode, Suspense } from "react";
import AppNavigationBar from "@/shared/components/app-navigation-bar";

export default function MainLayout({ children }: { children: ReactNode }) {
  return (
    <>
      <Suspense fallback={null}>
        <AppNavigationBar />
      </Suspense>
      {children}
    </>
  );
}
