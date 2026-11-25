import { Theme } from "@radix-ui/themes";
import type { Metadata } from "next";
import QueryProvider from "@/shared/providers/query-provider";
import "./globals.css";
import "@radix-ui/themes/styles.css";

export const metadata: Metadata = {
  title: "Miru",
  description:
    "Keep track of everything you watch and read. Build your lists, rate your favorites, and discover your next obsession.",
};

export default function RootLayout({ children }: LayoutProps<"/">) {
  return (
    <html className="h-full" lang="en">
      <body className="flex flex-col min-h-dvh">
        <Theme appearance="dark">
          <QueryProvider>{children}</QueryProvider>
        </Theme>
      </body>
    </html>
  );
}
