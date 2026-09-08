create table if not exists warehouses (
    id UUID primary key default gen_random_uuid(),
    productId UUID  not null,
    warehouseId UUID not null,
    quantity bigint not null,
    typeStockMovement varchar(100) not null,
    createdAt timestamp not null


    );

