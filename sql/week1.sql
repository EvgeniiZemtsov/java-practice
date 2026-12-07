1.SELECT r.route_no, ad.airport_name as departure, aa.airport_name as arrival
FROM bookings.routes r
join bookings.airports_data ad on r.departure_airport = ad.airport_code
join bookings.airports_data aa on r.arrival_airport = aa.airport_code;

2. SELECT a.airplane_code
FROM bookings.airplanes_data a
LEFT JOIN bookings.routes r on a.airplane_code = r.airplane_code
where r.route_no is null;

SELECT a.airplane_code
FROM bookings.airplanes_data a
WHERE NOT EXISTS (
   SELECT 1
   FROM bookings.routes r 
   WHERE a.airplane_code = r.airplane_code
);

3. SELECT a.model, count(flight_id)
FROM bookings.airplanes_data a
JOIN bookings.routes r on a.airplane_code = r.airplane_code
JOIN bookings.flights f on r.route_no = f.route_no
GROUP BY a.airplane_code
HAVING count(flight_id) > 1000

4.SELECT passenger_id, passenger_name, count(*)
FROM bookings.tickets
GROUP BY passenger_id, passenger_name
HAVING count(*) > 1

5.WITH events as (SELECT r.departure_airport as airport, 1 departure, 0 arrival
FROM bookings.flights f
JOIN bookings.routes r on f.route_no = r.route_no
AND r.validity @> f.scheduled_departure
union all
SELECT r.arrival_airport, 0 departure, 1 arrival
FROM bookings.flights f
JOIN bookings.routes r on f.route_no = r.route_no
AND r.validity @> f.scheduled_departure
)
SELECT d.airport_code, 
d.airport_name, 
sum(e.departure), 
sum(e.arrival)
FROM events e 
JOIN bookings.airports_data d on e.airport = d.airport_code
GROUP BY d.airport_code, d.airport_name