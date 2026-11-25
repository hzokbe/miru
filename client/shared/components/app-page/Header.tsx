import { Heading, Separator, Text } from "@radix-ui/themes";

interface AppPageHeaderProps {
  title: string;

  description?: string;
}

export default function AppPageHeader({
  title,
  description,
}: AppPageHeaderProps) {
  return (
    <div className="flex flex-col gap-4 w-full">
      <div className="flex flex-col gap-2 select-none">
        <Heading as="h1" size="8">
          {title}
        </Heading>
        {description && (
          <Text as="p" className="max-w-xl" color="gray" size="4">
            {description}
          </Text>
        )}
      </div>
      <Separator size="4" />
    </div>
  );
}
