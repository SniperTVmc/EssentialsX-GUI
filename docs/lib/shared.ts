import { createGetUrl } from 'fumadocs-core/source';

export const appName = 'EssentialsX-GUI';
export const docsRoute = '/docs';
export const docsImageRoute = '/og/docs';

// Repository information used by documentation links.
export const gitConfig = {
  user: 'SniperTVmc',
  repo: 'EssentialsX-GUI',
  branch: 'Main',
};

const getImageUrl = createGetUrl(docsImageRoute);

export function getPageImageUrl(page: { slugs: string[]; locale?: string }) {
  const segments = [...page.slugs, 'image.png'];

  return { segments, url: getImageUrl(segments, page.locale) };
}
