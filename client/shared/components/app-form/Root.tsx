import { Card } from "@radix-ui/themes";
import type { ReactNode, SubmitEventHandler } from "react";

interface FormRootProps {
  children?: ReactNode;

  onSubmit?: SubmitEventHandler<HTMLFormElement>;
}

export default function AppFormRoot({ children, onSubmit }: FormRootProps) {
  return (
    <form className="min-w-sm" onSubmit={onSubmit}>
      <Card size="4">
        <div className="flex flex-1 flex-col gap-4">{children}</div>
      </Card>
    </form>
  );
}
