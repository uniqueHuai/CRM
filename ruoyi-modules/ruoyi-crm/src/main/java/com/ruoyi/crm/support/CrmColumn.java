package com.ruoyi.crm.support;

/**
 * CRM table column metadata used by the generic MVP mapper.
 *
 * @author ruoyi
 */
public class CrmColumn
{
    private final String property;
    private final String column;

    public CrmColumn(String property, String column)
    {
        this.property = property;
        this.column = column;
    }

    public String getProperty()
    {
        return property;
    }

    public String getColumn()
    {
        return column;
    }
}
