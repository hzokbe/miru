const formatter = new Intl.DateTimeFormat("en-US", {
  month: "short",
  year: "numeric",
  timeZone: "UTC",
});

const format = (value?: string) =>
  value ? formatter.format(new Date(value)) : "?";

export const formatDate = (fromAsString?: string, toAsString?: string) =>
  `${format(fromAsString)} - ${format(toAsString)}`;
