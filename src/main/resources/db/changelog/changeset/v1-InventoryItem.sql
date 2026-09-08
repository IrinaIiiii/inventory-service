create table if not exists inventory_item (
    id UUID primary key default gen_random_uuid(),
    product_id UUID  not null,
    warehouse_id UUID not null,
    available_quantity bigint not null check (available_quantity>=0),
    reserved_quantity bigint not null check (reserved_quantity>=0),
    created_at timestamp not null,
    updated_at timestamp not null

    );

