package com.vv.personal.twm.market.crdb.v1.service.impl;

import com.vv.personal.twm.artifactory.generated.equitiesMarket.MarketDataProto;
import com.vv.personal.twm.market.crdb.v1.data.dao.MarketCorporateActionAcbDao;
import com.vv.personal.twm.market.crdb.v1.service.MarketCorporateActionAcbService;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * @author Vivek
 * @since 2026-12-28
 */
@Service
@RequiredArgsConstructor
public class MarketCorporateActionAcbServiceImpl implements MarketCorporateActionAcbService {
  private final MarketCorporateActionAcbDao marketCorporateActionAcbDao;

  @Override
  public int addMarketCorporateActions(MarketDataProto.Portfolio portfolio) {
    return marketCorporateActionAcbDao.insertMarketCorporateAction(portfolio);
  }

  @Override
  public Optional<MarketDataProto.Portfolio> getEntireMarketCorporateActions(String eventType) {
    return marketCorporateActionAcbDao.getMarketCorporateActions(eventType);
  }

  @Override
  public Optional<MarketDataProto.Portfolio> getEntireMarketCorporateActions() {
    return marketCorporateActionAcbDao.getMarketCorporateActions();
  }

  @Override
  public String extractDataInDelimitedFormat(String delimiter) {
    throw new UnsupportedOperationException("Not supported yet.");
  }
}
