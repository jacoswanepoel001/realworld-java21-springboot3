# Question 1

## Challenges as Data & Traffic Grow
- Slow database queries due to large article tables and expensive joins (tags, authors, favorites).
- Heavy load on a single endpoint causes high latency and database contention.
- Frontend may struggle with large payloads and frequent refetching.

## Strategies for Backend Performance
- Add proper indexes for filtering by tag, author, and favorited.
- Cache common feed pages using Redis and enable HTTP caching.
- Limit maximum `limit` value to reduce payload size.
- Scale backend horizontally and monitor query performance.

## Strategies for Frontend Performance
- Use smaller page sizes with pagination or infinite scroll.
- Cache feed responses on the client to avoid unnecessary refetches.
- Virtualize long lists to keep rendering fast.