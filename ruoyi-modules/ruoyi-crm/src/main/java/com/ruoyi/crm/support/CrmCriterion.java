package com.ruoyi.crm.support;

/**
 * Safe SQL criterion. Column names come only from whitelist metadata.
 *
 * @author ruoyi
 */
public class CrmCriterion
{
    private final String column;
    private final Object value;
    private final String operator;

    public CrmCriterion(String column, Object value, String operator)
    {
        this.column = column;
        this.value = value;
        this.operator = operator;
    }

    public String getColumn()
    {
        return column;
    }

    public Object getValue()
    {
        return value;
    }

    public String getOperator()
    {
        return operator;
    }
}
