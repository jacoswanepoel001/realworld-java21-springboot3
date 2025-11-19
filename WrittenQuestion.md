# Scaling the Global Feed

As the product grows, the global feed quickly becomes a high-traffic hotspot. With thousands of users and hundreds of thousands of articles, the current implementation will eventually hit performance bottlenecks.

## Challenges

- **Database pressure**
  - Tag/author/favorite filters slow down without well-aligned indexes.
  - N+1 fetches for tags/favorites per article.
  - Connection pool saturation at high concurrency.
- **Backend workload**
  - Read-heavy endpoint repeatedly executes the same expensive queries/serialization.
  - Offset pagination scans more rows as offsets grow.
- **Frontend impact**
  - Large payloads and repeated fetches hurt perceived performance.
  - Rendering many article cards (with images/metadata) is sluggish on slower devices.

## Mitigations

### Database
- Add indexes on `created_at`, `author_id`, `tag_name` (and composite variants) based on real query patterns.
- Switch from offset pagination to cursor-based pagination for large datasets.

### Caching & Delivery
- Introduce distributed cache (e.g., Redis) for:
  - Frequently requested feed pages.
  - Recently published articles and per-article summaries.
- Serve images/static assets via CDN to offload bandwidth-heavy traffic.

### Frontend
- Request only the fields needed for previews; skip full article body.
- Keep previously fetched pages in memory and lazy-load images.
- Use infinite scroll to reduce how much data the browser processes at once.

### Further Scaling
- Split feed logic into its own service when traffic warrants it.
- Use background workers/event queues to pre-compute/update feed data instead of generating everything on demand.

## Observability

Track latency, cache hit ratio, DB metrics, and slow query logs to identify bottlenecks early. Scaling is a progression:

1. Improve indexing/pagination.
2. Add caching and frontend optimizations.
3. Introduce service separation and background processing.

Following this path keeps the global feed responsive even as traffic and volume grow.