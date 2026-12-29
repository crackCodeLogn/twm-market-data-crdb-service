package com.vv.personal.twm.market.crdb.v1.data.dao.impl;

import static org.assertj.core.api.Assertions.assertThat;

import com.vv.personal.twm.artifactory.generated.equitiesMarket.MarketDataProto;
import com.vv.personal.twm.market.crdb.v1.data.dao.MarketCorporateActionAcbDao;
import com.vv.personal.twm.market.crdb.v1.data.repository.MarketCorporateActionAcbRepository;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author Vivek
 * @since 2026-12-28
 */
@SpringBootTest
class MarketCorporateActionAcbDaoImplIntegrationTest {

  @Autowired private MarketCorporateActionAcbRepository marketCorporateActionAcbRepository;

  private MarketCorporateActionAcbDao marketCorporateActionAcbDao;

  @BeforeEach
  public void setUp() {
    marketCorporateActionAcbDao =
        new MarketCorporateActionAcbDaoImpl(marketCorporateActionAcbRepository);
  }

  @Test
  void marketCorporateActionAcb_CompleteSuite() {
    MarketDataProto.Instrument testRecord1 =
        MarketDataProto.Instrument.newBuilder()
            .setEventType(MarketDataProto.EventType.ET_SPINOFF_PCT)
            .setTicker(
                MarketDataProto.Ticker.newBuilder()
                    .setSymbol("A.TO")
                    .addData(MarketDataProto.Value.newBuilder().setDate(20261228).build())
                    .build())
            .putMetaData("orderId", "test-spinoff-pct-orderId")
            .putMetaData("childTicker", "B.TO")
            .putMetaData("ratio", "0.2")
            .putMetaData("parentAcbPct", "0.9")
            .putMetaData("childAcbPct", "0.1")
            .putMetaData("countryCode", "CA")
            .build();

    MarketDataProto.Instrument testRecord2 =
        MarketDataProto.Instrument.newBuilder()
            .setEventType(MarketDataProto.EventType.ET_SPINOFF_FMV)
            .setTicker(
                MarketDataProto.Ticker.newBuilder()
                    .setSymbol("C.TO")
                    .addData(MarketDataProto.Value.newBuilder().setDate(20261228).build())
                    .build())
            .putMetaData("orderId", "test-spinoff-fmv-orderId")
            .putMetaData("childTicker", "D.TO")
            .putMetaData("ratio", "0.2")
            .putMetaData("fmvPerChild", "12.0")
            .putMetaData("reducesParentAcb", "true")
            .putMetaData("countryCode", "CA")
            .build();

    MarketDataProto.Instrument testRecord3 =
        MarketDataProto.Instrument.newBuilder()
            .setEventType(MarketDataProto.EventType.ET_ROC)
            .setTicker(
                MarketDataProto.Ticker.newBuilder()
                    .setSymbol("V.TO")
                    .addData(MarketDataProto.Value.newBuilder().setDate(20261228).build())
                    .build())
            .putMetaData("orderId", "test-roc-orderId")
            .putMetaData("childTicker", "Z.TO")
            .putMetaData("ratio", "0.25")
            .putMetaData("rocPerShare", "12.0")
            .putMetaData("countryCode", "CA")
            .build();

    MarketDataProto.Portfolio portfolio =
        MarketDataProto.Portfolio.newBuilder()
            .addInstruments(testRecord1)
            .addInstruments(testRecord2)
            .addInstruments(testRecord3)
            .build();

    int recs = marketCorporateActionAcbDao.insertMarketCorporateAction(portfolio);
    assertThat(recs).isEqualTo(3);

    Optional<MarketDataProto.Portfolio> resultPortfolio;
    Optional<MarketDataProto.Instrument> ret;

    resultPortfolio = marketCorporateActionAcbDao.getMarketCorporateActions();
    assertThat(resultPortfolio).isPresent();
    ret =
        resultPortfolio.get().getInstrumentsList().stream()
            .filter(imnt -> imnt.getMetaDataMap().get("orderId").equals("test-spinoff-pct-orderId"))
            .findFirst();
    assertThat(ret).isPresent();
    assertThat(ret.get()).isEqualTo(testRecord1);

    ret =
        resultPortfolio.get().getInstrumentsList().stream()
            .filter(imnt -> imnt.getMetaDataMap().get("orderId").equals("test-spinoff-fmv-orderId"))
            .findFirst();
    assertThat(ret).isPresent();
    assertThat(ret.get()).isEqualTo(testRecord2);

    ret =
        resultPortfolio.get().getInstrumentsList().stream()
            .filter(imnt -> imnt.getMetaDataMap().get("orderId").equals("test-roc-orderId"))
            .findFirst();
    assertThat(ret).isPresent();
    assertThat(ret.get()).isEqualTo(testRecord3);

    resultPortfolio =
        marketCorporateActionAcbDao.getMarketCorporateActions(
            MarketDataProto.EventType.ET_ROC.name());
    assertThat(resultPortfolio).isPresent();
    ret =
        resultPortfolio.get().getInstrumentsList().stream()
            .filter(imnt -> imnt.getMetaDataMap().get("orderId").equals("test-roc-orderId"))
            .findFirst();
    assertThat(ret).isPresent();
    assertThat(ret.get()).isEqualTo(testRecord3);

    // clean up
    assertThat(marketCorporateActionAcbDao.deleteCorporateAction("test-spinoff-pct-orderId"))
        .isEqualTo(1);
    assertThat(marketCorporateActionAcbDao.deleteCorporateAction("test-spinoff-fmv-orderId"))
        .isEqualTo(1);
    assertThat(marketCorporateActionAcbDao.deleteCorporateAction("test-roc-orderId")).isEqualTo(1);
    assertThat(marketCorporateActionAcbDao.deleteCorporateAction("test-roc-orderId2")).isEqualTo(0);
  }
}
