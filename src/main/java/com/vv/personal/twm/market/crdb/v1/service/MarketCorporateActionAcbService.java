package com.vv.personal.twm.market.crdb.v1.service;

import com.vv.personal.twm.artifactory.generated.equitiesMarket.MarketDataProto;
import java.util.Optional;

/**
 * @author Vivek
 * @since 2026-12-28
 */
public interface MarketCorporateActionAcbService extends BackUpAndRestore {
  int addMarketCorporateActions(MarketDataProto.Portfolio portfolio);

  Optional<MarketDataProto.Portfolio> getEntireMarketCorporateActions(String eventType);

  /** The entire table data */
  Optional<MarketDataProto.Portfolio> getEntireMarketCorporateActions();
}
