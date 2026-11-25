import { Heading, Text } from "@radix-ui/themes";
import type { ReactNode } from "react";

interface AppPageStateProps {
  title: string;

  description: string;

  icon?: ReactNode;
}

export default function AppPageState({
  title,
  description,
  icon,
}: AppPageStateProps) {
  return (
    <div className="flex flex-col gap-4 items-center justify-center min-h-dvh p-8 select-none">
      <div className="flex gap-4 items-center justify-center">
        {icon}
        <Heading as="h1" size="8">
          {title}
        </Heading>
      </div>
      <Text as="p" className="max-w-xl" color="gray" size="4">
        {description}
      </Text>
    </div>
  );
}
