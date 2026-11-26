import { Text, TextField } from "@radix-ui/themes";
import { type ComponentProps, type ReactNode, useId } from "react";

type AppFormFieldProps = {
  label: string;

  icon: ReactNode;

  error?: string;
} & Omit<ComponentProps<typeof TextField.Root>, "children">;

export function AppFormField({
  label,
  icon,
  error,
  id,
  ...props
}: AppFormFieldProps) {
  const generatedId = useId();

  const fieldId = id ?? generatedId;

  return (
    <div className="flex flex-col gap-2">
      <Text as="label" htmlFor={fieldId} size="3" weight="medium">
        {label}
      </Text>
      <TextField.Root id={fieldId} {...props}>
        <TextField.Slot>{icon}</TextField.Slot>
      </TextField.Root>
      {error && (
        <Text color="red" size="2">
          {error}
        </Text>
      )}
    </div>
  );
}
