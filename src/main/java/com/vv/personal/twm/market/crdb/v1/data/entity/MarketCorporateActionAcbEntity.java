package com.vv.personal.twm.market.crdb.v1.data.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * @author Vivek
 * @since 2026-12-28
 */
@Data
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Table(name = "market_corp_act_acb")
public class MarketCorporateActionAcbEntity {

  @Id
  @Column(name = "order_id", nullable = false)
  private String orderId;

  @Column(name = "event_type", nullable = false)
  private String eventType;

  @Column(name = "date_effective", nullable = false)
  private int effectiveDate;

  @Column(name = "account_type")
  private String accountType;

  @Column(name = "ticker_parent", nullable = false)
  private String parentTicker;

  @Column(name = "ticker_child")
  private String childTicker;

  @Column(name = "ratio")
  private Double ratio;

  @Column(name = "roc_per_share")
  private Double rocPerShare;

  @Column(name = "roc_total_amount")
  private Double rocTotalAmount;

  @Column(name = "pct_acb_parent")
  private Double parentAcbPct;

  @Column(name = "pct_acb_child")
  private Double childAcbPct;

  @Column(name = "fmv_per_child")
  private Double fmvPerChild;

  @Column(name = "reduces_parent_acb")
  private Boolean reducesParentAcb;

  @Column(name = "cash_in_lieu_amount")
  private Double cashInLieuAmount;

  @Column(name = "priority_override")
  private Integer priorityOverride;

  @Column(name = "notes", nullable = false)
  private String notes;

  @Column(name = "country_code", nullable = false)
  private String countryCode;
}
