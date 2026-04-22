package com.ruoyi.crm.mapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.SelectProvider;
import org.apache.ibatis.annotations.UpdateProvider;
import com.ruoyi.crm.support.CrmColumn;
import com.ruoyi.crm.support.CrmCriterion;

/**
 * Generic mapper for CRM MVP tables.
 *
 * @author ruoyi
 */
public interface CrmMvpMapper
{
    @SelectProvider(type = CrmMvpSqlProvider.class, method = "selectById")
    Map<String, Object> selectById(@Param("table") String table, @Param("selectColumns") List<CrmColumn> selectColumns, @Param("id") Long id);

    @SelectProvider(type = CrmMvpSqlProvider.class, method = "selectList")
    List<Map<String, Object>> selectList(@Param("table") String table, @Param("selectColumns") List<CrmColumn> selectColumns,
            @Param("criteria") List<CrmCriterion> criteria);

    @SelectProvider(type = CrmMvpSqlProvider.class, method = "insert")
    Long insert(@Param("table") String table, @Param("columns") List<CrmColumn> columns, @Param("record") Map<String, Object> record);

    @UpdateProvider(type = CrmMvpSqlProvider.class, method = "update")
    int update(@Param("table") String table, @Param("columns") List<CrmColumn> columns, @Param("record") Map<String, Object> record,
            @Param("id") Long id);

    @SelectProvider(type = CrmMvpSqlProvider.class, method = "sum")
    BigDecimal sum(@Param("table") String table, @Param("sumColumn") String sumColumn, @Param("criteria") List<CrmCriterion> criteria);
}
