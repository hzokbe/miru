import { Button, type ButtonProps } from "@radix-ui/themes";
import Link from "next/link";
import type { ReactNode } from "react";

interface AppButtonProps extends ButtonProps {
  text: string;

  to?: string;

  active?: boolean;

  icon?: ReactNode;
}

export default function AppButton({
  text,
  to,
  active = false,
  icon,
  ...props
}: AppButtonProps) {
  const content = (
    <>
      {icon}
      {text}
    </>
  );

  return (
    <div className="active:scale-100 group hover:scale-105 transition-transform">
      <Button
        asChild={!!to}
        {...props}
        color={active ? "indigo" : "gray"}
        variant="outline"
      >
        {to ? <Link href={to}>{content}</Link> : content}
      </Button>
    </div>
  );
}
