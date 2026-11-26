"use client";

import { Button, Card, DropdownMenu, Skeleton, Text } from "@radix-ui/themes";
import {
  BookOpen,
  Clapperboard,
  LogIn,
  LogOut,
  Menu,
  Sparkles,
  UserPlus,
} from "lucide-react";
import Link from "next/link";
import { usePathname, useRouter } from "next/navigation";
import AuthService from "@/features/auth/services/auth-service";
import AppButton from "@/shared/components/app-button";
import { useAuth } from "@/shared/hooks/useAuth";

const service = new AuthService();

export default function AppNavigationBar() {
  const pathname = usePathname();

  const router = useRouter();

  const { isLoading, isAuthenticated } = useAuth();

  if (isLoading) {
    return (
      <Skeleton>
        <Card className="m-4 sticky">
          <div className="flex items-center justify-between px-4 w-full md:grid md:grid-cols-3">
            <Link className="flex gap-2 items-center" href="/">
              <Sparkles size="14" />
              <Text size="4" weight="bold">
                Miru
              </Text>
            </Link>
          </div>
        </Card>
      </Skeleton>
    );
  }

  return (
    <Card className="m-4 sticky">
      <div className="flex items-center justify-between px-4 w-full md:grid md:grid-cols-3">
        <Link className="flex gap-2 items-center" href="/">
          <Sparkles size="14" />
          <Text size="4" weight="bold">
            Miru
          </Text>
        </Link>
        <nav className="hidden md:block md:justify-self-center">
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
        <ul className="hidden md:flex gap-2 justify-self-end">
          {isAuthenticated ? (
            <li>
              <Button
                onClick={() => service.signOut().then(() => router.push("/"))}
                variant="outline"
              >
                <LogOut size="14" />
                Sign out
              </Button>
            </li>
          ) : (
            <>
              <li>
                <AppButton
                  active={pathname.includes("/sign-in")}
                  icon={<LogIn size="14" />}
                  text="Sign in"
                  to="/sign-in"
                />
              </li>
              <li>
                <AppButton
                  active={pathname.includes("/sign-up")}
                  icon={<UserPlus size="14" />}
                  text="Sign up"
                  to="/sign-up"
                />
              </li>
            </>
          )}
        </ul>
        <div className="md:hidden">
          <DropdownMenu.Root>
            <DropdownMenu.Trigger>
              <Button color="gray" variant="outline">
                <Menu size="16" />
              </Button>
            </DropdownMenu.Trigger>
            <DropdownMenu.Content align="end" className="min-w-48">
              <DropdownMenu.Item onSelect={() => router.push("/animes")}>
                <Clapperboard size="14" />
                Animes
              </DropdownMenu.Item>
              <DropdownMenu.Item onSelect={() => router.push("/mangas")}>
                <BookOpen size="14" />
                Mangas
              </DropdownMenu.Item>
              {isAuthenticated ? (
                <>
                  <DropdownMenu.Separator />
                  <DropdownMenu.Item
                    onSelect={() =>
                      service.signOut().then(() => router.push("/"))
                    }
                  >
                    <LogOut size="14" />
                    Sign out
                  </DropdownMenu.Item>
                </>
              ) : (
                <>
                  <DropdownMenu.Separator />
                  <DropdownMenu.Item onSelect={() => router.push("/sign-in")}>
                    <LogIn size="14" />
                    Sign in
                  </DropdownMenu.Item>
                  <DropdownMenu.Item onSelect={() => router.push("/sign-up")}>
                    <UserPlus size="14" />
                    Sign up
                  </DropdownMenu.Item>
                </>
              )}
            </DropdownMenu.Content>
          </DropdownMenu.Root>
        </div>
      </div>
    </Card>
  );
}
