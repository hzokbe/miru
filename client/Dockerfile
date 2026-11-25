FROM node:26-alpine AS build

RUN npm install -g pnpm@10

WORKDIR /app

COPY package.json pnpm-lock.yaml ./

RUN pnpm install --frozen-lockfile

COPY . .

ARG API_INTERNAL_URL

ENV API_INTERNAL_URL=$API_INTERNAL_URL

RUN pnpm run build

FROM node:26-alpine

WORKDIR /app

ENV NODE_ENV=production

ENV PORT=3000

ENV HOSTNAME=0.0.0.0

COPY --from=build --chown=node:node /app/.next/standalone ./

COPY --from=build --chown=node:node /app/.next/static ./.next/static

USER node

EXPOSE 3000

CMD ["node", "server.js"]
