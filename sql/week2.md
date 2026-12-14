1. EXPLAIN (ANALYZE, BUFFERS)
SELECT flight_id, route_no, status, scheduled_departure
FROM bookings.flights
WHERE scheduled_departure >= '2025-07-15 00:00:00+03'
  AND scheduled_departure <  '2025-07-16 00:00:00+03';


"QUERY PLAN"
"Seq Scan on flights  (cost=0.00..530.37 rows=1 width=27) (actual time=1.860..1.860 rows=0 loops=1)"
"  Filter: ((scheduled_departure >= '2025-07-14 21:00:00+00'::timestamp with time zone) AND (scheduled_departure < '2025-07-15 21:00:00+00'::timestamp with time zone))"
"  Rows Removed by Filter: 21758"
"  Buffers: shared hit=204"
"Planning:"
"  Buffers: shared hit=67 dirtied=1"
"Planning Time: 0.311 ms"
"Execution Time: 1.882 ms"


"QUERY PLAN"
"Index Scan using idx_flights_scheduled_departure on flights  (cost=0.29..8.31 rows=1 width=27) (actual time=0.002..0.003 rows=0 loops=1)"
"  Index Cond: ((scheduled_departure >= '2025-07-14 21:00:00+00'::timestamp with time zone) AND (scheduled_departure < '2025-07-15 21:00:00+00'::timestamp with time zone))"
"  Buffers: shared hit=2"
"Planning:"
"  Buffers: shared hit=23 read=3"
"Planning Time: 0.229 ms"
"Execution Time: 0.013 ms"

2. EXPLAIN (ANALYZE, BUFFERS)
SELECT ticket_no, book_ref, passenger_name
FROM bookings.tickets
WHERE passenger_id = 'IT 2425980678984';

"QUERY PLAN"
"Gather  (cost=1000.00..47233.46 rows=2 width=34) (actual time=0.165..223.744 rows=2 loops=1)"
"  Workers Planned: 2"
"  Workers Launched: 2"
"  Buffers: shared hit=311 read=30433"
"  ->  Parallel Seq Scan on tickets  (cost=0.00..46233.26 rows=1 width=34) (actual time=142.836..216.848 rows=1 loops=3)"
"        Filter: (passenger_id = 'IT 2425980678984'::text)"
"        Rows Removed by Filter: 991312"
"        Buffers: shared hit=311 read=30433"
"Planning:"
"  Buffers: shared hit=5"
"Planning Time: 0.086 ms"
"Execution Time: 223.758 ms"

"QUERY PLAN"
"Index Scan using idx_passengers_id on tickets  (cost=0.43..12.46 rows=2 width=34) (actual time=0.022..0.023 rows=2 loops=1)"
"  Index Cond: (passenger_id = 'IT 2425980678984'::text)"
"  Buffers: shared hit=1 read=3"
"Planning:"
"  Buffers: shared hit=15 read=1"
"Planning Time: 0.141 ms"
"Execution Time: 0.031 ms"

3. EXPLAIN (ANALYZE, BUFFERS)
SELECT*
FROM bookings.bookings
ORDER BY total_amount DESC
LIMIT 10;

"QUERY PLAN"
"Limit  (cost=26268.30..26269.47 rows=10 width=21) (actual time=53.520..55.081 rows=10 loops=1)"
"  Buffers: shared hit=530 read=7824"
"  ->  Gather Merge  (cost=26268.30..151974.91 rows=1077410 width=21) (actual time=53.519..55.077 rows=10 loops=1)"
"        Workers Planned: 2"
"        Workers Launched: 2"
"        Buffers: shared hit=530 read=7824"
"        ->  Sort  (cost=25268.28..26615.04 rows=538705 width=21) (actual time=51.301..51.302 rows=9 loops=3)"
"              Sort Key: total_amount DESC"
"              Sort Method: top-N heapsort  Memory: 26kB"
"              Buffers: shared hit=530 read=7824"
"              Worker 0:  Sort Method: top-N heapsort  Memory: 26kB"
"              Worker 1:  Sort Method: top-N heapsort  Memory: 26kB"
"              ->  Parallel Seq Scan on bookings  (cost=0.00..13627.05 rows=538705 width=21) (actual time=0.028..19.572 rows=430964 loops=3)"
"                    Buffers: shared hit=416 read=7824"
"Planning:"
"  Buffers: shared hit=5"
"Planning Time: 0.090 ms"
"Execution Time: 55.102 ms"

"QUERY PLAN"
"Limit  (cost=0.43..0.94 rows=10 width=21) (actual time=0.038..0.096 rows=10 loops=1)"
"  Buffers: shared read=13"
"  ->  Index Scan using idx_booking_total_amount_desk on bookings  (cost=0.43..66556.38 rows=1292893 width=21) (actual time=0.037..0.094 rows=10 loops=1)"
"        Buffers: shared read=13"
"Planning:"
"  Buffers: shared hit=16 read=1"
"Planning Time: 0.182 ms"
"Execution Time: 0.107 ms"


