package com.vv.personal.twm.market.crdb.v1.data.dao;

import com.vv.personal.twm.artifactory.generated.equitiesMarket.MarketDataProto;
import java.util.Optional;

/**
 * @author Vivek
 * @since 2026-12-28
 */
public interface MarketCorporateActionAcbDao {

  Optional<MarketDataProto.Portfolio> getMarketCorporateActions(String eventType);

  Optional<MarketDataProto.Portfolio> getMarketCorporateActions();

  int insertMarketCorporateAction(MarketDataProto.Portfolio portfolio);

  int deleteCorporateAction(String orderId);
}
