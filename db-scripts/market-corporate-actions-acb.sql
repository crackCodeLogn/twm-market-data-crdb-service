create table market_corp_act_acb
(
    order_id                varchar(51),
    event_type              varchar(32)   NOT NULL,
    date_effective          int           NOT NULL,
    account_type            varchar(10),                     -- NULL = applies to all accounts (e.g., 'NR', 'TFSA', 'FHSA')

    ticker_parent           varchar(15)   NOT NULL,
    ticker_child            varchar(15),                     -- NULL for ET_ROC / splits

    ratio                   numeric,                         -- NULL when unused; > 0 when set
    roc_per_share           numeric,                         -- issued by distribution notice, XOR with roc_total_amount on ET_ROC
    roc_total_amount        numeric,                         -- issued by the broker tax slip only

    pct_acb_parent          numeric,                         -- used on ET_SPINOFF_PCT (0..1)
    pct_acb_child           numeric,                         -- used on ET_SPINOFF_PCT (0..1)

    fmv_per_child           numeric,                         -- used on ET_SPINOFF_FMV (>= 0)
    reduces_parent_acb      bool,

    cash_in_lieu_amount     numeric,                         -- optional, for fractional payouts in future spin-offs
    priority_override       int,                             -- NULL = use engine's SORT_ORDER map
    notes                   varchar(1001) NOT NULL DEFAULT '',
    country_code            varchar(10)   NOT NULL DEFAULT 'CA',

    CHECK (ratio IS NULL OR ratio > 0),
    CHECK (roc_per_share IS NULL OR roc_per_share >= 0),
    CHECK (roc_total_amount IS NULL OR roc_total_amount >= 0),
    CHECK (fmv_per_child IS NULL OR fmv_per_child >= 0),
    CHECK (
        event_type <> 'ET_ROC'
        OR (
            (roc_per_share IS NOT NULL AND roc_total_amount IS NULL)
            OR (roc_per_share IS NULL AND roc_total_amount IS NOT NULL)
        )
    ),
    CHECK (
        event_type <> 'ET_SPINOFF_PCT'
        OR (
            ticker_child IS NOT NULL
            AND ratio IS NOT NULL
            AND pct_acb_parent IS NOT NULL
            AND pct_acb_child IS NOT NULL
            AND (pct_acb_parent + pct_acb_child) = 1.0
        )
    ),
    CHECK (
        event_type <> 'ET_SPINOFF_FMV'
        OR (
            ticker_child IS NOT NULL
            AND ratio IS NOT NULL
            AND fmv_per_child IS NOT NULL
        )
    ),
    CHECK (event_type <> 'ET_SPLIT' OR (ratio > 0 AND ratio <> 1)),

    PRIMARY KEY (order_id)
);
