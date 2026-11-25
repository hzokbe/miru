import { Heading, Text } from "@radix-ui/themes";
import { AlertCircle, ChevronLeft } from "lucide-react";
import type { Metadata } from "next";
import AppButton from "@/shared/components/app-button";

export const metadata: Metadata = {
  title: "Page not found | Miru",
  description:
    "The page you're looking for doesn't exist or may have been moved.",
};

export default function NotFoundPage() {
  return (
    <div className="flex flex-col gap-4 items-center justify-center min-h-dvh p-8 select-none">
      <div className="flex gap-4 items-center justify-center">
        <AlertCircle size="32" />
        <Heading as="h1" size="8">
          Page not found
        </Heading>
      </div>
      <Text align="center" as="p" className="max-w-xl" size="4">
        The page you're looking for doesn't exist or may have been moved.
      </Text>
      <AppButton
        icon={<ChevronLeft size="14" />}
        text="Go back to home"
        to="/"
      />
    </div>
  );
}
