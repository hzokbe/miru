import { Callout } from "@radix-ui/themes";
import { CheckCircle } from "lucide-react";

interface AppFormSuccessProps {
  message: string;
}

export default function AppFormSuccess({ message }: AppFormSuccessProps) {
  return (
    <Callout.Root color="green" size="1">
      <Callout.Icon>
        <CheckCircle size="16" />
      </Callout.Icon>
      <Callout.Text className="select-none">{message}</Callout.Text>
    </Callout.Root>
  );
}
