package com.ruoyi.crm.mapper;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import com.ruoyi.crm.support.CrmColumn;
import com.ruoyi.crm.support.CrmCriterion;

/**
 * SQL provider for CRM MVP generic mapper.
 *
 * @author ruoyi
 */
public class CrmMvpSqlProvider
{
    public String selectById(Map<String, Object> params)
    {
        return selectColumns(params) + " where id = #{id}";
    }

    public String selectList(Map<String, Object> params)
    {
        StringBuilder sql = new StringBuilder(selectColumns(params)).append(" where 1 = 1");
        appendCriteria(sql, params);
        sql.append(" order by id desc");
        return sql.toString();
    }

    public String insert(Map<String, Object> params)
    {
        @SuppressWarnings("unchecked")
        List<CrmColumn> columns = (List<CrmColumn>) params.get("columns");
        String columnNames = columns.stream().map(CrmColumn::getColumn).collect(Collectors.joining(", "));
        String values = columns.stream().map(c -> "#{record." + c.getProperty() + "}").collect(Collectors.joining(", "));
        return "insert into " + params.get("table") + " (" + columnNames + ") values (" + values + ") returning id";
    }

    public String update(Map<String, Object> params)
    {
        @SuppressWarnings("unchecked")
        List<CrmColumn> columns = (List<CrmColumn>) params.get("columns");
        String sets = columns.stream().map(c -> c.getColumn() + " = #{record." + c.getProperty() + "}").collect(Collectors.joining(", "));
        return "update " + params.get("table") + " set " + sets + " where id = #{id}";
    }

    public String sum(Map<String, Object> params)
    {
        StringBuilder sql = new StringBuilder("select coalesce(sum(").append(params.get("sumColumn")).append("), 0) from ")
                .append(params.get("table")).append(" where 1 = 1");
        appendCriteria(sql, params);
        return sql.toString();
    }

    private String selectColumns(Map<String, Object> params)
    {
        @SuppressWarnings("unchecked")
        List<CrmColumn> columns = (List<CrmColumn>) params.get("selectColumns");
        String selected = columns.stream()
                .map(c -> c.getColumn() + " as \"" + c.getProperty() + "\"")
                .collect(Collectors.joining(", "));
        return "select " + selected + " from " + params.get("table");
    }

    private void appendCriteria(StringBuilder sql, Map<String, Object> params)
    {
        @SuppressWarnings("unchecked")
        List<CrmCriterion> criteria = (List<CrmCriterion>) params.get("criteria");
        if (criteria == null)
        {
            return;
        }
        for (int i = 0; i < criteria.size(); i++)
        {
            CrmCriterion criterion = criteria.get(i);
            sql.append(" and ").append(criterion.getColumn()).append(" ").append(criterion.getOperator()).append(" #{criteria[")
                    .append(i).append("].value}");
        }
    }
}
