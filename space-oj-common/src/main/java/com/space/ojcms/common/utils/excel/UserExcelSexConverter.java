package com.space.ojcms.common.utils.excel;

import com.alibaba.excel.converters.Converter;
import com.alibaba.excel.converters.ReadConverterContext;
import com.alibaba.excel.metadata.GlobalConfiguration;
import com.alibaba.excel.metadata.data.WriteCellData;
import com.alibaba.excel.metadata.property.ExcelContentProperty;

/**
 * @Author: leoyin
 * @Description:
 * @Date 2024/11/6 9:52
 */
public class UserExcelSexConverter implements Converter<String> {
    /**
     * 读取 excel 会自动调用
     * @param context
     * @return
     * @throws Exception
     */
    @Override
    public String convertToJavaData(ReadConverterContext<?> context) throws Exception {
        if (context.getReadCellData().getStringValue().equals("男")) {
            return "0";
        } else if (context.getReadCellData().getStringValue().equals("女")) {
            return "1";
        } else {
            return context.getReadCellData().getStringValue();
        }
    }

    /**
     * 写 excel 会自动调用
     * @param value
     * @param contentProperty
     * @param globalConfiguration
     * @return
     * @throws Exception
     */
    @Override
    public WriteCellData<?> convertToExcelData(String value, ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) throws Exception {
        if ("1".equals(value)) {
            return new WriteCellData<>("女");
        } else {
            return new WriteCellData<>("男");
        }
    }
}
