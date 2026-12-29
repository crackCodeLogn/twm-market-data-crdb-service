package com.vv.personal.twm.market.crdb.v1.remote;

import com.vv.personal.twm.artifactory.generated.equitiesMarket.MarketDataProto;
import com.vv.personal.twm.market.crdb.v1.service.MarketCorporateActionAcbService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * @author Vivek
 * @since 2026-12-28
 */
@Slf4j
@RequiredArgsConstructor
@RestController("market-corp-actions-controller")
@RequestMapping("/crdb/mkt/corp-actions/acb/")
public class MarketCorporateActionAcbController {
  private final MarketCorporateActionAcbService marketCorporateActionAcbService;

  @PostMapping("")
  public String addMarketCorporateActions(@RequestBody MarketDataProto.Portfolio portfolio) {
    log.info("Received request to add '{}' corp actions into db", portfolio.getInstrumentsCount());
    try {
      boolean result = marketCorporateActionAcbService.addMarketCorporateActions(portfolio) > 0;
      if (result) return "Done";
      return "Failed";
    } catch (Exception e) {
      log.error("Failed to write all data correctly. ", e);
    }
    return "Failed";
  }

  @GetMapping("")
  public MarketDataProto.Portfolio getCorporateActions() {
    log.info("Received request to get all market corp actions");
    MarketDataProto.Portfolio portfolio =
        marketCorporateActionAcbService
            .getEntireMarketCorporateActions()
            .orElse(MarketDataProto.Portfolio.newBuilder().build());
    System.out.println(portfolio); // todo - remove later
    return portfolio;
  }

  @GetMapping("/{eventType}")
  public MarketDataProto.Portfolio getCorporateActions(@PathVariable String eventType) {
    log.info("Received request to get market corp actions for '{}'", eventType);
    MarketDataProto.Portfolio portfolio =
        marketCorporateActionAcbService
            .getEntireMarketCorporateActions(eventType)
            .orElse(MarketDataProto.Portfolio.newBuilder().build());
    System.out.println(portfolio); // todo - remove later
    return portfolio;
  }
}
