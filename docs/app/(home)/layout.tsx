import type { Metadata } from 'next';
import { HomeLayout } from 'fumadocs-ui/layouts/home';
import { baseOptions } from '@/lib/layout.shared';
import { appName } from '@/lib/shared';

export const metadata: Metadata = {
  title: {
    default: `${appName} — Documentation`,
    template: `%s | ${appName}`,
  },
  description: `Official documentation, configuration guides, and references for ${appName}.`,
  openGraph: {
    title: `${appName} — Documentation`,
    description: `Official documentation, configuration guides, and references for ${appName}.`,
    url: 'https://essentialsxgui.mistivia.fr',
    siteName: appName,
    images: [
      {
        url: '/essentialsx-gui_logo.png',
        alt: `${appName} logo`,
      },
    ],
    type: 'website',
  },
  twitter: {
    card: 'summary',
    title: `${appName} — Documentation`,
    description: `Official documentation, configuration guides, and references for ${appName}.`,
    images: ['/essentialsx-gui_logo.png'],
  },
};

export default function Layout({ children }: LayoutProps<'/'>) {
  return <HomeLayout {...baseOptions()}>{children}</HomeLayout>;
}