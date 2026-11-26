"use client";

import { IconButton } from "@radix-ui/themes";
import { ArrowLeft } from "lucide-react";
import { useRouter } from "next/navigation";

export default function AppBackButton() {
  const router = useRouter();

  return (
    <div className="absolute left-0 m-8 top-0">
      <IconButton
        onClick={() => router.back()}
        radius="full"
        size="3"
        variant="outline"
      >
        <ArrowLeft />
      </IconButton>
    </div>
  );
}
