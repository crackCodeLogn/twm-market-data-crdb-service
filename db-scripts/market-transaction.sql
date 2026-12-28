create table market_transaction
(
    order_id         varchar(51) NOT NULL,
    event_type       varchar(50)  NOT NULL,
    ticker           varchar(15)  NOT NULL,
    qty              numeric      not null,
    price            numeric      not null,
    price_per_share  numeric      not null,
    date_trade       int          NOT NULL,
    date_settlement  int          NOT NULL,
    name             varchar(101) NOT NULL,
    sector           varchar(20)  NOT NULL,
    account_type     varchar(10)  NOT NULL,
    account_number   varchar(20)  NOT NULL,
    cusip            varchar(20)  NOT NULL,
    transaction_type varchar(20)  NOT NULL,
    instrument_type  varchar(10)  NOT NULL,
    country_code varchar(10) NOT NULL,

    PRIMARY KEY (order_id)
);

ALTER TABLE market_transaction
ALTER
COLUMN order_id TYPE VARCHAR(51);

-- run together as a transaction: widen direction, then rename to event_type
ALTER TABLE market_transaction
    ALTER COLUMN direction TYPE VARCHAR(50);

ALTER TABLE market_transaction
    RENAME COLUMN direction TO event_type;

-- then run update on the column data from BUY -> ET_BUY, SELL -> ET_SELL
update market_transaction set event_type = 'ET_BUY' where event_type = 'BUY';
update market_transaction set event_type = 'ET_SELL' where event_type = 'SELL';
