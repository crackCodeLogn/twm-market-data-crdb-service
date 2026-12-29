package com.vv.personal.twm.market.crdb.v1.data.repository;

import com.vv.personal.twm.market.crdb.v1.data.entity.MarketCorporateActionAcbEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * @author Vivek
 * @since 2026-12-28
 */
@Repository
public interface MarketCorporateActionAcbRepository
    extends JpaRepository<MarketCorporateActionAcbEntity, String> {

  @Query(
      value = "SELECT * FROM market_corp_act_acb WHERE event_type = :eventType",
      nativeQuery = true)
  List<MarketCorporateActionAcbEntity> getAllByEventType(@Param("eventType") String eventType);
}
