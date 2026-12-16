'use client';

import { useEffect } from 'react';
import { useRouter } from 'next/navigation';

export default function HomePage() {
  const router = useRouter();

  useEffect(() => {
    router.replace('/docs');
  }, [router]);

  return <meta httpEquiv="refresh" content="0; url=/docs" />;
}