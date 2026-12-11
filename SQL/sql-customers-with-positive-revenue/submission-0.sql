-- Write your query below
select customer_id as customer_id
    from customers t
where 
    t.year = 2020 and
    t.revenue > 0;