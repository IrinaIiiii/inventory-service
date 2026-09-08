
create table if not exists warehouses (
    id UUID primary key default gen_random_uuid(),
    name varchar(100) not null,
    location varchar(100) not null,
    created_at timestamp not null


 );


