import { Theme } from "@radix-ui/themes";
import type { Metadata } from "next";
import "@radix-ui/themes/styles.css";
import "./globals.css";

export const metadata: Metadata = {
  title: "Miru",
  description:
    "Keep track of everything you watch and read. Build your lists, rate your favorites, and discover your next obsession.",
};

export default function RootLayout({ children }: LayoutProps<"/">) {
  return (
    <html className="h-full" lang="en">
      <body className="flex flex-col min-h-dvh">
        <Theme appearance="dark">{children}</Theme>
      </body>
    </html>
  );
}
