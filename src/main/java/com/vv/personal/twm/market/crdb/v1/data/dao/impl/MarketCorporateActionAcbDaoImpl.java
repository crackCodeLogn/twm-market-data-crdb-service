package com.vv.personal.twm.market.crdb.v1.data.dao.impl;

import com.vv.personal.twm.artifactory.generated.equitiesMarket.MarketDataProto;
import com.vv.personal.twm.market.crdb.v1.data.dao.MarketCorporateActionAcbDao;
import com.vv.personal.twm.market.crdb.v1.data.entity.MarketCorporateActionAcbEntity;
import com.vv.personal.twm.market.crdb.v1.data.repository.MarketCorporateActionAcbRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * @author Vivek
 * @since 2026-12-28
 */
@Component
@RequiredArgsConstructor
public class MarketCorporateActionAcbDaoImpl implements MarketCorporateActionAcbDao {
  private final MarketCorporateActionAcbRepository marketCorporateActionAcbRepository;

  @Override
  public int insertMarketCorporateAction(MarketDataProto.Portfolio portfolio) {
    List<MarketCorporateActionAcbEntity> marketCorporateActionAcbEntities =
        portfolio.getInstrumentsList().stream().map(this::generateMarketCorpAction).toList();

    return marketCorporateActionAcbRepository.saveAll(marketCorporateActionAcbEntities).size();
  }

  @Override
  public int deleteCorporateAction(String orderId) {
    if (marketCorporateActionAcbRepository.existsById(orderId)) {
      marketCorporateActionAcbRepository.deleteById(orderId);
      return 1;
    }
    return 0;
  }

  @Override
  public Optional<MarketDataProto.Portfolio> getMarketCorporateActions() {
    List<MarketDataProto.Instrument> instruments =
        marketCorporateActionAcbRepository.findAll().stream()
            .map(this::generateMarketCorpAction)
            .toList();

    return Optional.of(
        MarketDataProto.Portfolio.newBuilder().addAllInstruments(instruments).build());
  }

  @Override
  public Optional<MarketDataProto.Portfolio> getMarketCorporateActions(String eventType) {
    List<MarketDataProto.Instrument> instruments =
        marketCorporateActionAcbRepository.getAllByEventType(eventType).stream()
            .map(this::generateMarketCorpAction)
            .toList();

    return Optional.of(
        MarketDataProto.Portfolio.newBuilder().addAllInstruments(instruments).build());
  }

  private MarketDataProto.Instrument generateMarketCorpAction(
      MarketCorporateActionAcbEntity entity) {
    MarketDataProto.Instrument.Builder builder =
        MarketDataProto.Instrument.newBuilder()
            .putMetaData("orderId", entity.getOrderId())
            .setEventType(MarketDataProto.EventType.valueOf(entity.getEventType()))
            .setAccountType(MarketDataProto.AccountType.valueOf(entity.getAccountType()))
            .setTicker(
                MarketDataProto.Ticker.newBuilder()
                    .setSymbol(entity.getParentTicker())
                    .addData(
                        MarketDataProto.Value.newBuilder()
                            .setDate(entity.getEffectiveDate())
                            .build())
                    .build())
            .setNotes(entity.getNotes())
            .putMetaData("countryCode", entity.getCountryCode());
    putIfNotNull(builder, "childTicker", entity.getChildTicker());
    putIfNotNull(builder, "ratio", getNullableStringValue(entity.getRatio()));
    putIfNotNull(builder, "rocPerShare", getNullableStringValue(entity.getRocPerShare()));
    putIfNotNull(builder, "rocTotalAmount", getNullableStringValue(entity.getRocTotalAmount()));
    putIfNotNull(builder, "parentAcbPct", getNullableStringValue(entity.getParentAcbPct()));
    putIfNotNull(builder, "childAcbPct", getNullableStringValue(entity.getChildAcbPct()));
    putIfNotNull(builder, "fmvPerChild", getNullableStringValue(entity.getFmvPerChild()));
    putIfNotNull(builder, "reducesParentAcb", getNullableStringValue(entity.getReducesParentAcb()));
    putIfNotNull(builder, "priorityOverride", getNullableStringValue(entity.getPriorityOverride()));
    return builder.build();
  }

  private MarketCorporateActionAcbEntity generateMarketCorpAction(
      MarketDataProto.Instrument instrument) {
    String eventType = instrument.getEventType().name();
    String notes = instrument.getNotes();
    String accountType = instrument.getAccountType().name();

    String orderId = instrument.getMetaDataMap().get("orderId");
    int effectiveDate = instrument.getTicker().getData(0).getDate();
    String parentTicker = instrument.getTicker().getSymbol();
    String childTicker = getNullableStringValue(instrument, "childTicker");
    Double ratio = getNullableDoubleValue(instrument, "ratio");
    Double parentAcbPct = getNullableDoubleValue(instrument, "parentAcbPct");
    Double childAcbPct = getNullableDoubleValue(instrument, "childAcbPct");
    Double rocPerShare = getNullableDoubleValue(instrument, "rocPerShare");
    Double rocTotalAmount = getNullableDoubleValue(instrument, "rocTotalAmount");
    Double fmvPerChild = getNullableDoubleValue(instrument, "fmvPerChild");
    Boolean reducesParentAcb = getNullableBooleanValue(instrument, "reducesParentAcb");
    Integer priorityOverride = getNullableIntegerValue(instrument, "priorityOverride");
    String countryCode = instrument.getMetaDataOrDefault("countryCode", "CA");

    return MarketCorporateActionAcbEntity.builder()
        .orderId(orderId)
        .eventType(eventType)
        .effectiveDate(effectiveDate)
        .accountType(accountType)
        .parentTicker(parentTicker)
        .childTicker(childTicker)
        .ratio(ratio)
        .rocPerShare(rocPerShare)
        .rocTotalAmount(rocTotalAmount)
        .parentAcbPct(parentAcbPct)
        .childAcbPct(childAcbPct)
        .fmvPerChild(fmvPerChild)
        .reducesParentAcb(reducesParentAcb)
        .priorityOverride(priorityOverride)
        .notes(notes)
        .countryCode(countryCode)
        .build();
  }

  private void putIfNotNull(MarketDataProto.Instrument.Builder builder, String key, String val) {
    if (val != null) builder.putMetaData(key, val);
  }

  private String getNullableStringValue(Double val) {
    return val == null ? null : String.valueOf(val);
  }

  private String getNullableStringValue(Boolean val) {
    return val == null ? null : String.valueOf(val);
  }

  private String getNullableStringValue(Integer val) {
    return val == null ? null : String.valueOf(val);
  }

  private String getNullableStringValue(MarketDataProto.Instrument instrument, String key) {
    return instrument.getMetaDataMap().get(key);
  }

  private Integer getNullableIntegerValue(MarketDataProto.Instrument instrument, String key) {
    String val = instrument.getMetaDataMap().get(key);
    return val == null ? null : Integer.parseInt(val);
  }

  private Double getNullableDoubleValue(MarketDataProto.Instrument instrument, String key) {
    String val = instrument.getMetaDataMap().get(key);
    return val == null ? null : Double.parseDouble(val);
  }

  private Boolean getNullableBooleanValue(MarketDataProto.Instrument instrument, String key) {
    String val = instrument.getMetaDataMap().get(key);
    return val == null ? null : Boolean.parseBoolean(val);
  }
}
