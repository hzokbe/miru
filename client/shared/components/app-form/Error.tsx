import { Callout } from "@radix-ui/themes";
import { XCircle } from "lucide-react";

interface AppFormErrorProps {
  message: string;
}

export default function AppFormError({ message }: AppFormErrorProps) {
  return (
    <Callout.Root color="red" size="1">
      <Callout.Icon>
        <XCircle size="16" />
      </Callout.Icon>
      <Callout.Text className="select-none">{message}</Callout.Text>
    </Callout.Root>
  );
}
