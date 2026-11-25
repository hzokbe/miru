"use client";

import { Card, Text } from "@radix-ui/themes";
import { BookOpen, Clapperboard, Sparkles } from "lucide-react";
import Link from "next/link";
import { usePathname } from "next/navigation";
import AppButton from "@/shared/components/app-button";

export default function AppNavigationBar() {
  const pathname = usePathname();

  return (
    <Card className="m-4 sticky">
      <div className="flex items-center justify-between px-4 w-full">
        <Link className="flex gap-2 items-center" href="/">
          <Sparkles size="14" />
          <Text size="4" weight="bold">
            Miru
          </Text>
        </Link>
        <nav>
          <ul className="flex flex-row gap-2">
            <li>
              <AppButton
                active={pathname.includes("/animes")}
                icon={<Clapperboard size="14" />}
                text="Animes"
                to="/animes"
              />
            </li>
            <li>
              <AppButton
                active={pathname.includes("/mangas")}
                icon={<BookOpen size="14" />}
                text="Mangas"
                to="/mangas"
              />
            </li>
          </ul>
        </nav>
      </div>
    </Card>
  );
}
