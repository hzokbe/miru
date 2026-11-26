import { Heading, Text } from "@radix-ui/themes";
import type { LucideIcon } from "lucide-react";

interface AppFormHeaderProps {
  title: string;

  description?: string;

  icon?: LucideIcon;
}

export default function AppFormHeader({
  title,
  description,
  icon,
}: AppFormHeaderProps) {
  const Icon = icon;

  return (
    <div>
      {Icon && <Icon size={32} />}
      <div className="flex flex-col gap-2">
        <Heading as="h1" size="6">
          {title}
        </Heading>
        {description && (
          <Text as="p" color="gray" size="4">
            {description}
          </Text>
        )}
      </div>
    </div>
  );
}
