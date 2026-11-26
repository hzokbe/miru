import {
  Badge,
  type BadgeProps,
  Button,
  Card,
  Heading,
  Inset,
  Text,
} from "@radix-ui/themes";
import Image from "next/image";
import Link from "next/link";
import type { ReactNode } from "react";

interface AppCardBadge extends Omit<BadgeProps, "children"> {
  key: string;

  text: string;

  icon?: ReactNode;
}

export interface AppAction {
  key: string;

  text: string;

  icon?: ReactNode;

  onClick?: () => void;
}

interface AppCardProps {
  title: string;

  synopsis?: string;

  imageSource?: string;

  badges?: AppCardBadge[];

  actions?: AppAction[];

  href?: string;
}

export default function AppCard({
  title,
  synopsis,
  imageSource,
  badges = [],
  actions = [],
  href,
}: AppCardProps) {
  const content = (
    <Card>
      <div className="flex gap-4">
        {imageSource && (
          <Inset className="aspect-2/3 relative shrink-0 w-32" side="left">
            <Image
              alt=""
              className="group-hover:scale-110 object-cover transition-transform"
              fill
              src={imageSource}
              unoptimized
            />
          </Inset>
        )}
        <div className="flex flex-col gap-2">
          <div className="flex flex-col gap-2">
            <Heading as="h2" className="line-clamp-1" size="6">
              {title}
            </Heading>
            <Text as="p" className="line-clamp-4" color="gray" size="3">
              {synopsis}
            </Text>
          </div>
          <div className="flex flex-wrap gap-2">
            {badges.map(({ key, text, icon, color, ...badgeProps }) => (
              <Badge
                color={color ? color : "gray"}
                key={key}
                variant="outline"
                {...badgeProps}
              >
                {icon}
                {text}
              </Badge>
            ))}
          </div>
          <div>
            {actions.map((a) => (
              <Button
                key={a.key}
                onClick={a.onClick}
                size="1"
                variant="outline"
              >
                {a.icon}
                {a.text}
              </Button>
            ))}
          </div>
        </div>
      </div>
    </Card>
  );

  return href ? (
    <Link className="group" href={href}>
      {content}
    </Link>
  ) : (
    content
  );
}
