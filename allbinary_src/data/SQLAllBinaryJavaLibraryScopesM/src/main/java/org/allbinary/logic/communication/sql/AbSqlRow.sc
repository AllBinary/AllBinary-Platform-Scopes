#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2011 AllBinary
# * 
# * By agreeing to this license you and any business entity you represent are
# * legally bound to the AllBinary Open License Version 1 legal agreement.
# * 
# * You may obtain the AllBinary Open License Version 1 legal agreement from
# * AllBinary or the root directory of AllBinary's AllBinary Platform repository.
# * 
# * Created By: Travis Berthelot
# *  
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.logic.communication.sql
# jclass AbSqlRow extends AbSqlColumn
# jfield AbSqlRow logUtil EQUAL_QUOTE ESCAPE_QUOTES GET_ROW METHOD_GET_ROW METHOD_GET_ROWS METHOD_GET_ALL_ROWS METHOD_UPDATE_WHERE METHOD_GET_ROWS_WHERE_BETWEEN METHOD_DELETE_WHERE ROW_VALUE_LABEL ROW_VALUES_LABEL NO_RESULTS_IN_RESULT_SET COLUMN_NAME_LABEL INSERT_END
global AbSqlRow__sinit = 0:i64
# jsig AbSqlRow__clinit -> i64
fn AbSqlRow__clinit ()
    returning i64
    if ((deref AbSqlRow__sinit) != 0:i64)
        return 0:i64
    AbSqlRow__sinit = 1:i64
    (AbSqlColumn__clinit)
    return 0:i64
# jsig AbSqlRow__initFields i64 -> i64
fn AbSqlRow__initFields (this)
    returning i64
    let this = (jI this)
    (AbSqlRow__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlRow__uset_EQUAL_QUOTE this (jr_str "=\""))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlRow__uset_ESCAPE_QUOTES this (jr_str "\\\""))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlRow__uset_GET_ROW this (jr_str "Row Value: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlRow__uset_METHOD_GET_ROW this (jr_str "getRow()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlRow__uset_METHOD_GET_ROWS this (jr_str "getRows()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlRow__uset_METHOD_GET_ALL_ROWS this (jr_str "getAllRows()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlRow__uset_METHOD_UPDATE_WHERE this (jr_str "updateWhere()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlRow__uset_METHOD_GET_ROWS_WHERE_BETWEEN this (jr_str "getRowsWhereBetween()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlRow__uset_METHOD_DELETE_WHERE this (jr_str "deleteWhere()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlRow__uset_ROW_VALUE_LABEL this (jr_str "Row Value: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlRow__uset_ROW_VALUES_LABEL this (jr_str "Row Values: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlRow__uset_NO_RESULTS_IN_RESULT_SET this (jr_str "No Results in ResultSet"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlRow__uset_COLUMN_NAME_LABEL this (jr_str "columnName: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlRow__uset_INSERT_END this (jr_str "')"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlRow__init_1 i64 i64 -> i64
fn AbSqlRow__init_1 (this p_databaseConnectionInfoInterface)
    returning i64
    let this = (jI this)
    let p_databaseConnectionInfoInterface = (jI p_databaseConnectionInfoInterface)
    local l_databaseConnectionInfoInterface : i64 = p_databaseConnectionInfoInterface
    (AbSqlColumn__init_1 this (deref l_databaseConnectionInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlRow__initFields this)
    return 0:i64
# jsig AbSqlRow__new_1 i64 -> i64
fn AbSqlRow__new_1 (p_databaseConnectionInfoInterface)
    returning i64
    let p_databaseConnectionInfoInterface = (jI p_databaseConnectionInfoInterface)
    (AbSqlRow__clinit)
    local this : i64 = (jnew (deref jcid_AbSqlRow) (deref jsize_AbSqlRow))
    (AbSqlRow__init_1 (deref this) p_databaseConnectionInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbSqlRow__m_getValue_1__pS i64 i64 -> i64
fn AbSqlRow__m_getValue_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    if (jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_value)))
        return (jgetf_EMPTY_STRING (AbSqlRow__uget_stringUtil this))
    else
        return (deref l_value)
# jsig AbSqlRow__m_updateWhere_3__pSSO__xString_String_HashMap i64 i64 i64 i64 -> i64
fn AbSqlRow__m_updateWhere_3__pSSO__xString_String_HashMap (this p_key p_value p_updatedKeyValuePairs)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    let p_value = (jI p_value)
    let p_updatedKeyValuePairs = (jI p_updatedKeyValuePairs)
    local l_key : i64 = p_key
    local l_value : i64 = p_value
    local l_updatedKeyValuePairs : i64 = p_updatedKeyValuePairs
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_UPDATE (AbSqlRow__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (jm_getTableName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SET (AbSqlRow__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_keyArray : i64 = (jm_toArray_0 (jm_keySet_0 (deref l_updatedKeyValuePairs)))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (deref l_keyArray))
        local l_i : i64 = 0:i64
        local jfirst_N72687 : bool = true
        loop ()
            if (not (deref jfirst_N72687))
                l_i = (ji ((deref l_i) + 1:i64))
                _;
            jfirst_N72687 = false
            if (not (jt (jb ((deref l_i) < (deref l_size)))))
                break;
            local l_columnName : i64 = (jm_toString_0 (jr_aget (deref l_keyArray) (deref l_i)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (AbSqlRow__uget_commonSeps this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_columnName))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (AbSqlRow__uget_EQUAL_QUOTE this))
            if ((deref jexc) != 0:i64)
                break;
            local l_columnValue : i64 = (jm_get_1__hS (deref l_updatedKeyValuePairs) (deref l_columnName))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_columnValue) == 0:i64)))
                l_columnValue = (jgetf_EMPTY_STRING (AbSqlRow__uget_stringUtil this))
                _;
            else
                l_columnValue = (jm_all_1__hS (Replace__new_2 (jgetf_CLOSE_QUOTE (AbSqlRow__uget_sqlStrings this)) (AbSqlRow__uget_ESCAPE_QUOTES this)) (deref l_columnValue))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getValue_1__hS this (deref l_columnValue))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_CLOSE_QUOTE (AbSqlRow__uget_sqlStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_i) < (ji ((deref l_size) - 1:i64)))))
                (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA (AbSqlRow__uget_commonSeps this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_WHERE (AbSqlRow__uget_sqlStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_key))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUAL_QUOTE (AbSqlRow__uget_sqlStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getValue_1__hS this (deref l_value))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_CLOSE_QUOTE (AbSqlRow__uget_sqlStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_sqlStatement : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            break;
        (jm_executeSQLStatement_1__hS this (deref l_sqlStatement))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AbSqlRow__uget_logUtil this) (jr_concat (jr_strOf (AbSqlRow__uget_SUCCESS_SQL_STATEMENT this)) (deref l_sqlStatement)) this (AbSqlRow__uget_METHOD_UPDATE_WHERE this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hUOSU (AbSqlRow__uget_logUtil this) (jladd (AbSqlRow__uget_FAILED_SQL_STATEMENT this) (deref l_stringBuffer)) this (AbSqlRow__uget_METHOD_UPDATE_WHERE this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlRow__m_updateWhere_2__pOO__xHashMap_HashMap i64 i64 i64 -> i64
fn AbSqlRow__m_updateWhere_2__pOO__xHashMap_HashMap (this p_whereKeyValuePairs p_updatedKeyValuePairs)
    returning i64
    let this = (jI this)
    let p_whereKeyValuePairs = (jI p_whereKeyValuePairs)
    let p_updatedKeyValuePairs = (jI p_updatedKeyValuePairs)
    local l_whereKeyValuePairs : i64 = p_whereKeyValuePairs
    local l_updatedKeyValuePairs : i64 = p_updatedKeyValuePairs
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_UPDATE (AbSqlRow__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (jm_getTableName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SET (AbSqlRow__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_keyArray : i64 = (jm_toArray_0 (jm_keySet_0 (deref l_updatedKeyValuePairs)))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (deref l_keyArray))
        local l_i : i64 = 0:i64
        local jfirst_N74271 : bool = true
        loop ()
            if (not (deref jfirst_N74271))
                l_i = (ji ((deref l_i) + 1:i64))
                _;
            jfirst_N74271 = false
            if (not (jt (jb ((deref l_i) < (deref l_size)))))
                break;
            local l_columnName : i64 = (jm_toString_0 (jr_aget (deref l_keyArray) (deref l_i)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (AbSqlRow__uget_commonSeps this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_columnName))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (AbSqlRow__uget_EQUAL_QUOTE this))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (AbSqlRow__uget_logUtil this) (jr_concat (AbSqlRow__uget_COLUMN_NAME_LABEL this) (deref l_columnName)) this (AbSqlRow__uget_METHOD_UPDATE_WHERE this))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            local l_columnValue : i64 = (jm_get_1__hS (deref l_updatedKeyValuePairs) (deref l_columnName))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_columnValue) == 0:i64)))
                l_columnValue = (jgetf_EMPTY_STRING (AbSqlRow__uget_stringUtil this))
                _;
            else
                l_columnValue = (jm_all_1__hS (Replace__new_2 (jgetf_CLOSE_QUOTE (AbSqlRow__uget_sqlStrings this)) (AbSqlRow__uget_ESCAPE_QUOTES this)) (deref l_columnValue))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getValue_1__hS this (deref l_columnValue))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_CLOSE_QUOTE (AbSqlRow__uget_sqlStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_i) < (ji ((deref l_size) - 1:i64)))))
                (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA (AbSqlRow__uget_commonSeps this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_WHERE (AbSqlRow__uget_sqlStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_set : i64 = (jm_keySet_0 (deref l_whereKeyValuePairs))
        if ((deref jexc) != 0:i64)
            break;
        local l_keyArray2 : i64 = (jm_toArray_0 (deref l_set))
        if ((deref jexc) != 0:i64)
            break;
        local l_size2 : i64 = (jr_alen (deref l_keyArray2))
        local l_i : i64 = 0:i64
        local jfirst_N75220 : bool = true
        loop ()
            if (not (deref jfirst_N75220))
                l_i = (ji ((deref l_i) + 1:i64))
                _;
            jfirst_N75220 = false
            if (not (jt (jb ((deref l_i) < (deref l_size2)))))
                break;
            local l_key : i64 = (jr_aget (deref l_keyArray2) (deref l_i))
            if ((deref jexc) != 0:i64)
                break;
            local l_value : i64 = (jm_get_1__hS (deref l_whereKeyValuePairs) (deref l_key))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_key))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUAL_QUOTE (AbSqlRow__uget_sqlStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getValue_1__hS this (deref l_value))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_CLOSE_QUOTE (AbSqlRow__uget_sqlStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_i) < (ji ((deref l_size2) - 1:i64)))))
                (jm_append_1__hS (deref l_stringBuffer) (jgetf_AND (AbSqlRow__uget_sqlStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        local l_sqlStatement : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            break;
        (jm_executeSQLStatement_1__hS this (deref l_sqlStatement))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AbSqlRow__uget_logUtil this) (jr_concat (jr_strOf (AbSqlRow__uget_SUCCESS_SQL_STATEMENT this)) (deref l_sqlStatement)) this (AbSqlRow__uget_METHOD_UPDATE_WHERE this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hUOSU (AbSqlRow__uget_logUtil this) (jladd (AbSqlRow__uget_FAILED_SQL_STATEMENT this) (deref l_stringBuffer)) this (AbSqlRow__uget_METHOD_UPDATE_WHERE this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlRow__m_deleteWhere_2__pSS i64 i64 i64 -> i64
fn AbSqlRow__m_deleteWhere_2__pSS (this p_key p_value)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    let p_value = (jI p_value)
    local l_key : i64 = p_key
    local l_value : i64 = p_value
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_DELETE (AbSqlRow__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_FROM (AbSqlRow__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (jm_getTableName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_WHERE (AbSqlRow__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_key))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUAL_QUOTE (AbSqlRow__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_CLOSE_QUOTE (AbSqlRow__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_sqlStatement : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            break;
        (jm_executeSQLStatement_1__hS this (deref l_sqlStatement))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AbSqlRow__uget_logUtil this) (jr_concat (jr_strOf (AbSqlRow__uget_SUCCESS_SQL_STATEMENT this)) (deref l_sqlStatement)) this (AbSqlRow__uget_METHOD_DELETE_WHERE this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AbSqlRow__uget_logUtil this) (jr_concat (jr_strOf (AbSqlRow__uget_FAILED_SQL_STATEMENT this)) (jm_toString_0 (deref l_stringBuffer))) this (AbSqlRow__uget_METHOD_DELETE_WHERE this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlRow__m_deleteWhere_1__pO__xHashMap i64 i64 -> i64
fn AbSqlRow__m_deleteWhere_1__pO__xHashMap (this p_keysAndValues)
    returning i64
    let this = (jI this)
    let p_keysAndValues = (jI p_keysAndValues)
    local l_keysAndValues : i64 = p_keysAndValues
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_DELETE (AbSqlRow__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_FROM (AbSqlRow__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (jm_getTableName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_WHERE (AbSqlRow__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_set : i64 = (jm_keySet_0 (deref l_keysAndValues))
        if ((deref jexc) != 0:i64)
            break;
        local l_keyArray : i64 = (jm_toArray_0 (deref l_set))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (deref l_keyArray))
        local l_i : i64 = 0:i64
        local jfirst_N77340 : bool = true
        loop ()
            if (not (deref jfirst_N77340))
                l_i = (ji ((deref l_i) + 1:i64))
                _;
            jfirst_N77340 = false
            if (not (jt (jb ((deref l_i) < (deref l_size)))))
                break;
            local l_key : i64 = (jr_aget (deref l_keyArray) (deref l_i))
            if ((deref jexc) != 0:i64)
                break;
            local l_value : i64 = (jr_newString1 (jm_get_1__hS (deref l_keysAndValues) (deref l_key)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_key))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUAL_QUOTE (AbSqlRow__uget_sqlStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getValue_1__hS this (deref l_value))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_CLOSE_QUOTE (AbSqlRow__uget_sqlStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_i) < (ji ((deref l_size) - 1:i64)))))
                (jm_append_1__hS (deref l_stringBuffer) (jgetf_AND (AbSqlRow__uget_sqlStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        local l_sqlStatement : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            break;
        (jm_executeSQLStatement_1__hS this (deref l_sqlStatement))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AbSqlRow__uget_logUtil this) (jr_concat (jr_strOf (AbSqlRow__uget_SUCCESS_SQL_STATEMENT this)) (deref l_sqlStatement)) this (AbSqlRow__uget_METHOD_DELETE_WHERE this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AbSqlRow__uget_logUtil this) (jr_concat (jr_strOf (AbSqlRow__uget_FAILED_SQL_STATEMENT this)) (jm_toString_0 (deref l_stringBuffer))) this (AbSqlRow__uget_METHOD_DELETE_WHERE this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlRow__m_insert_1__pO__xBasicArrayList i64 i64 -> i64
fn AbSqlRow__m_insert_1__pO__xBasicArrayList (this p_values)
    returning i64
    let this = (jI this)
    let p_values = (jI p_values)
    local l_values : i64 = p_values
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_INSERT_INTO (AbSqlRow__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (jm_getTableName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_VALUES (AbSqlRow__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_i : i64 = 0:i64
        local jfirst_N78403 : bool = true
        loop ()
            if (not (deref jfirst_N78403))
                l_i = (ji ((deref l_i) + 1:i64))
                _;
            jfirst_N78403 = false
            if (not (jt (jb ((deref l_i) < (ji ((jm_size_0 (deref l_values)) - 1:i64))))))
                break;
            local l_value : i64 = (jm_getValue_1__hO__xString this (jm_get_1__hI (deref l_values) (deref l_i)))
            if ((deref jexc) != 0:i64)
                break;
            l_value = (jm_all_1__hS (Replace__new_2 (jgetf_ESCAPE (AbSqlRow__uget_sqlStrings this)) (jgetf_DOUBLE_ESCAPE (AbSqlRow__uget_sqlStrings this))) (deref l_value))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_value))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_SINGLE_QUOTE_COMMA_SEP (AbSqlRow__uget_sqlStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        local l_value : i64 = (jm_getValue_1__hO__xString this (jm_get_1__hI (deref l_values) (ji ((jm_size_0 (deref l_values)) - 1:i64))))
        if ((deref jexc) != 0:i64)
            break;
        l_value = (jm_all_1__hS (Replace__new_2 (jgetf_ESCAPE (AbSqlRow__uget_sqlStrings this)) (jgetf_DOUBLE_ESCAPE (AbSqlRow__uget_sqlStrings this))) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (AbSqlRow__uget_INSERT_END this))
        if ((deref jexc) != 0:i64)
            break;
        local l_sqlStatement : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            break;
        (jm_executeSQLStatement_1__hS this (deref l_sqlStatement))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOU (AbSqlRow__uget_logUtil this) (jr_concat (jr_strOf (AbSqlRow__uget_SUCCESS_SQL_STATEMENT this)) (deref l_sqlStatement)) this (AbSqlRow__uget_INSERT this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOUU (AbSqlRow__uget_logUtil this) (jr_concat (jr_strOf (AbSqlRow__uget_FAILED_SQL_STATEMENT this)) (jm_toString_0 (deref l_stringBuffer))) this (AbSqlRow__uget_INSERT this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlRow__m_getRow_1__pO__xHashMap i64 i64 -> i64
fn AbSqlRow__m_getRow_1__pO__xHashMap (this p_keysAndValues)
    returning i64
    let this = (jI this)
    let p_keysAndValues = (jI p_keysAndValues)
    local l_keysAndValues : i64 = p_keysAndValues
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SELECT_ALL_FROM (AbSqlRow__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (jm_getTableName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_WHERE (AbSqlRow__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_result : i64 = 0:i64
        local l_set : i64 = (jm_keySet_0 (deref l_keysAndValues))
        if ((deref jexc) != 0:i64)
            break;
        local l_keyArray : i64 = (jm_toArray_0 (deref l_set))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (deref l_keyArray))
        local l_index : i64 = 0:i64
        local jfirst_N79760 : bool = true
        loop ()
            if (not (deref jfirst_N79760))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N79760 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_key : i64 = (jr_aget (deref l_keyArray) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_value : i64 = (jr_newString1 (jm_get_1__hS (deref l_keysAndValues) (deref l_key)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_key))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUAL_QUOTE (AbSqlRow__uget_sqlStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getValue_1__hS this (deref l_value))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_CLOSE_QUOTE (AbSqlRow__uget_sqlStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_index) < (ji ((deref l_size) - 1:i64)))))
                (jm_append_1__hS (deref l_stringBuffer) (jgetf_AND (AbSqlRow__uget_sqlStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        local l_sqlStatement : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AbSqlRow__uget_logUtil this) (jr_concat (jgetf_SQL_STATEMENT_LABEL (AbSqlRow__uget_sqlStrings this)) (deref l_sqlStatement)) this (AbSqlRow__uget_METHOD_GET_ROW this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_rset : i64 = (jm_executeSQLStatement_1__hS this (deref l_sqlStatement))
        if ((deref jexc) != 0:i64)
            break;
        local l_resultSetMetaData : i64 = (jm_getMetaData_0 (deref l_rset))
        if ((deref jexc) != 0:i64)
            break;
        loop ()
            if (jt (jm_next_0 (deref l_rset)))
                l_result = (jm_createHashMap_0 (AbSqlRow__uget_stdUtil this))
                if ((deref jexc) != 0:i64)
                    break;
                local l_columnCount : i64 = (jm_getColumnCount_0 (deref l_resultSetMetaData))
                if ((deref jexc) != 0:i64)
                    break;
                local l_index : i64 = 1:i64
                local jfirst_N80608 : bool = true
                loop ()
                    if (not (deref jfirst_N80608))
                        l_index = (ji ((deref l_index) + 1:i64))
                        _;
                    jfirst_N80608 = false
                    if (not (jt (jb ((deref l_index) <= (deref l_columnCount)))))
                        break;
                    local l_columnName : i64 = (jm_getColumnName_1__hI (deref l_resultSetMetaData) (deref l_index))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_field : i64 = (jm_getString_1__hS (deref l_rset) (deref l_columnName))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_put_2__hSS (deref l_result) (deref l_columnName) (deref l_field))
                    if ((deref jexc) != 0:i64)
                        break;
                    repeat;
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (AbSqlRow__uget_logUtil this) (jr_concat (AbSqlRow__uget_ROW_VALUE_LABEL this) (jm_toString_0 (deref l_result))) this (AbSqlRow__uget_METHOD_GET_ROW this))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                return (deref l_result)
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AbSqlRow__uget_logUtil this) (AbSqlRow__uget_NO_RESULTS_IN_RESULT_SET this) this (AbSqlRow__uget_METHOD_GET_ROW this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return 0:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hUOSU (AbSqlRow__uget_logUtil this) (jladd (AbSqlRow__uget_FAILED_SQL_STATEMENT this) (deref l_stringBuffer)) this (AbSqlRow__uget_METHOD_GET_ROW this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlRow__m_getRows_1__pO__xHashMap i64 i64 -> i64
fn AbSqlRow__m_getRows_1__pO__xHashMap (this p_keysAndValues)
    returning i64
    let this = (jI this)
    let p_keysAndValues = (jI p_keysAndValues)
    local l_keysAndValues : i64 = p_keysAndValues
    return (jm_getRows_2__hOS__xHashMap_String this (deref l_keysAndValues) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
# jsig AbSqlRow__m_getRows_2__pOS__xHashMap_String i64 i64 i64 -> i64
fn AbSqlRow__m_getRows_2__pOS__xHashMap_String (this p_keysAndValues p_more)
    returning i64
    let this = (jI this)
    let p_keysAndValues = (jI p_keysAndValues)
    let p_more = (jI p_more)
    local l_keysAndValues : i64 = p_keysAndValues
    local l_more : i64 = p_more
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SELECT_ALL_FROM (AbSqlRow__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (jm_getTableName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_WHERE (AbSqlRow__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_rows : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_set : i64 = (jm_keySet_0 (deref l_keysAndValues))
        if ((deref jexc) != 0:i64)
            break;
        local l_keyArray : i64 = (jm_toArray_0 (deref l_set))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (deref l_keyArray))
        local l_index : i64 = 0:i64
        local jfirst_N81822 : bool = true
        loop ()
            if (not (deref jfirst_N81822))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N81822 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_key : i64 = (jr_aget (deref l_keyArray) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_value : i64 = (jr_newString1 (jm_get_1__hS (deref l_keysAndValues) (deref l_key)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_key))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUAL_QUOTE (AbSqlRow__uget_sqlStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getValue_1__hS this (deref l_value))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_CLOSE_QUOTE (AbSqlRow__uget_sqlStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_index) < (ji ((deref l_size) - 1:i64)))))
                (jm_append_1__hS (deref l_stringBuffer) (jgetf_AND (AbSqlRow__uget_sqlStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AbSqlRow__uget_logUtil this) (jr_concat (jgetf_SQL_STATEMENT_LABEL (AbSqlRow__uget_sqlStrings this)) (jr_strOf (deref l_stringBuffer))) this (AbSqlRow__uget_METHOD_GET_ROWS this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_more))
        if ((deref jexc) != 0:i64)
            break;
        local l_sqlStatement : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            break;
        local l_rset : i64 = (jm_executeSQLStatement_1__hS this (deref l_sqlStatement))
        if ((deref jexc) != 0:i64)
            break;
        local l_resultSetMetaData : i64 = (jm_getMetaData_0 (deref l_rset))
        if ((deref jexc) != 0:i64)
            break;
        loop ()
            if (jt (jm_next_0 (deref l_rset)))
                local l_result : i64 = (jm_createHashMap_0 (AbSqlRow__uget_stdUtil this))
                if ((deref jexc) != 0:i64)
                    break;
                local l_columnCount : i64 = (jm_getColumnCount_0 (deref l_resultSetMetaData))
                if ((deref jexc) != 0:i64)
                    break;
                local l_index : i64 = 1:i64
                local jfirst_N82725 : bool = true
                loop ()
                    if (not (deref jfirst_N82725))
                        l_index = (ji ((deref l_index) + 1:i64))
                        _;
                    jfirst_N82725 = false
                    if (not (jt (jb ((deref l_index) <= (deref l_columnCount)))))
                        break;
                    local l_columnName : i64 = (jm_getColumnName_1__hI (deref l_resultSetMetaData) (deref l_index))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_field : i64 = (jm_getString_1__hS (deref l_rset) (deref l_columnName))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_put_2__hSS (deref l_result) (deref l_columnName) (deref l_field))
                    if ((deref jexc) != 0:i64)
                        break;
                    repeat;
                if ((deref jexc) != 0:i64)
                    break;
                local l_resultAsString : i64 = (jm_toString_0 (deref l_result))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (AbSqlRow__uget_logUtil this) (jr_concat (AbSqlRow__uget_GET_ROW this) (deref l_resultAsString)) this (AbSqlRow__uget_METHOD_GET_ROWS this))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                (jm_add_1__hO__xHashMap (deref l_rows) (deref l_result))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_rows)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hUOSU (AbSqlRow__uget_logUtil this) (jladd (AbSqlRow__uget_FAILED_SQL_STATEMENT this) (deref l_stringBuffer)) this (AbSqlRow__uget_METHOD_GET_ROWS this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlRow__m_getAllRows_0 i64 -> i64
fn AbSqlRow__m_getAllRows_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SELECT_ALL_FROM (AbSqlRow__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (jm_getTableName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AbSqlRow__uget_logUtil this) (jr_concat (jgetf_SQL_STATEMENT_LABEL (AbSqlRow__uget_sqlStrings this)) (jr_strOf (deref l_stringBuffer))) this (AbSqlRow__uget_METHOD_GET_ALL_ROWS this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_rows : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_sqlStatement : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            break;
        local l_rset : i64 = (jm_executeSQLStatement_1__hS this (deref l_sqlStatement))
        if ((deref jexc) != 0:i64)
            break;
        local l_resultSetMetaData : i64 = (jm_getMetaData_0 (deref l_rset))
        if ((deref jexc) != 0:i64)
            break;
        loop ()
            if (jt (jm_next_0 (deref l_rset)))
                local l_result : i64 = (jm_createHashMap_0 (AbSqlRow__uget_stdUtil this))
                if ((deref jexc) != 0:i64)
                    break;
                local l_columnCount : i64 = (jm_getColumnCount_0 (deref l_resultSetMetaData))
                if ((deref jexc) != 0:i64)
                    break;
                local l_index : i64 = 1:i64
                local jfirst_N84028 : bool = true
                loop ()
                    if (not (deref jfirst_N84028))
                        l_index = (ji ((deref l_index) + 1:i64))
                        _;
                    jfirst_N84028 = false
                    if (not (jt (jb ((deref l_index) <= (deref l_columnCount)))))
                        break;
                    local l_columnName : i64 = (jm_getColumnName_1__hI (deref l_resultSetMetaData) (deref l_index))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_field : i64 = (jm_getString_1__hS (deref l_rset) (deref l_columnName))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_put_2__hSS (deref l_result) (deref l_columnName) (deref l_field))
                    if ((deref jexc) != 0:i64)
                        break;
                    repeat;
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (AbSqlRow__uget_logUtil this) (jr_concat (AbSqlRow__uget_ROW_VALUES_LABEL this) (jm_toString_0 (deref l_result))) this (AbSqlRow__uget_METHOD_GET_ALL_ROWS this))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                (jm_add_1__hO__xHashMap (deref l_rows) (deref l_result))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_rows)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hUOSU (AbSqlRow__uget_logUtil this) (jladd (AbSqlRow__uget_FAILED_SQL_STATEMENT this) (deref l_stringBuffer)) this (AbSqlRow__uget_METHOD_GET_ALL_ROWS this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlRow__m_getRowsWhereBetween_4__pOSSS__xHashMap_String_String_String i64 i64 i64 i64 i64 -> i64
fn AbSqlRow__m_getRowsWhereBetween_4__pOSSS__xHashMap_String_String_String (this p_whereKeyValuePairs p_betweenColumn p_smallest p_largest)
    returning i64
    let this = (jI this)
    let p_whereKeyValuePairs = (jI p_whereKeyValuePairs)
    let p_betweenColumn = (jI p_betweenColumn)
    let p_smallest = (jI p_smallest)
    let p_largest = (jI p_largest)
    local l_whereKeyValuePairs : i64 = p_whereKeyValuePairs
    local l_betweenColumn : i64 = p_betweenColumn
    local l_smallest : i64 = p_smallest
    local l_largest : i64 = p_largest
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SELECT_ALL_FROM (AbSqlRow__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (jm_getTableName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_rows : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_WHERE (AbSqlRow__uget_sqlStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_set : i64 = (jm_keySet_0 (deref l_whereKeyValuePairs))
        if ((deref jexc) != 0:i64)
            break;
        local l_key : i64 = 0:i64
        local l_value : i64 = 0:i64
        local l_keyArray : i64 = (jm_toArray_0 (deref l_set))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (deref l_keyArray))
        local l_index : i64 = 0:i64
        local jfirst_N85087 : bool = true
        loop ()
            if (not (deref jfirst_N85087))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N85087 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            l_key = (jr_aget (deref l_keyArray) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            l_value = (jm_get_1__hS (deref l_whereKeyValuePairs) (deref l_key))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_key))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUAL_QUOTE (AbSqlRow__uget_sqlStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getValue_1__hS this (deref l_value))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_CLOSE_QUOTE (AbSqlRow__uget_sqlStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_AND (AbSqlRow__uget_sqlStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_betweenColumn))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_MORE_THAN_QUOTE (AbSqlRow__uget_sqlStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_smallest))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_CLOSE_QUOTE (AbSqlRow__uget_sqlStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_AND (AbSqlRow__uget_sqlStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_betweenColumn))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_LESS_THAN_QUOTE (AbSqlRow__uget_sqlStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_largest))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_CLOSE_QUOTE (AbSqlRow__uget_sqlStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_sqlStatement : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AbSqlRow__uget_logUtil this) (jr_concat (jgetf_SQL_STATEMENT_LABEL (AbSqlRow__uget_sqlStrings this)) (deref l_sqlStatement)) this (AbSqlRow__uget_METHOD_GET_ROWS_WHERE_BETWEEN this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_rset : i64 = (jm_executeSQLStatement_1__hS this (deref l_sqlStatement))
        if ((deref jexc) != 0:i64)
            break;
        local l_resultSetMetaData : i64 = (jm_getMetaData_0 (deref l_rset))
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = 0:i64
        local l_columnNames : i64 = 0:i64
        local l_columnCount : i64 = 0:i64
        local l_columnName : i64 = 0:i64
        local l_field : i64 = 0:i64
        loop ()
            if (jt (jm_next_0 (deref l_rset)))
                l_result = (jm_createHashMap_0 (AbSqlRow__uget_stdUtil this))
                if ((deref jexc) != 0:i64)
                    break;
                l_columnNames = (BasicArrayListD__new_0)
                if ((deref jexc) != 0:i64)
                    break;
                l_columnCount = (jm_getColumnCount_0 (deref l_resultSetMetaData))
                if ((deref jexc) != 0:i64)
                    break;
                local l_index : i64 = 1:i64
                local jfirst_N86329 : bool = true
                loop ()
                    if (not (deref jfirst_N86329))
                        l_index = (ji ((deref l_index) + 1:i64))
                        _;
                    jfirst_N86329 = false
                    if (not (jt (jb ((deref l_index) <= (deref l_columnCount)))))
                        break;
                    l_columnName = (jm_getColumnName_1__hI (deref l_resultSetMetaData) (deref l_index))
                    if ((deref jexc) != 0:i64)
                        break;
                    l_field = (jm_getString_1__hS (deref l_rset) (deref l_columnName))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_put_2__hSS (deref l_result) (deref l_columnName) (deref l_field))
                    if ((deref jexc) != 0:i64)
                        break;
                    repeat;
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (AbSqlRow__uget_logUtil this) (jr_concat (AbSqlRow__uget_ROW_VALUE_LABEL this) (jm_toString_0 (deref l_result))) this (AbSqlRow__uget_METHOD_GET_ROWS_WHERE_BETWEEN this))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                (jm_add_1__hO__xHashMap (deref l_rows) (deref l_result))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_rows)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hUOSU (AbSqlRow__uget_logUtil this) (jladd (AbSqlRow__uget_FAILED_SQL_STATEMENT this) (deref l_stringBuffer)) this (AbSqlRow__uget_METHOD_GET_ROWS_WHERE_BETWEEN this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlRow__m_getRowsWhereBetween_3__pSSS i64 i64 i64 i64 -> i64
fn AbSqlRow__m_getRowsWhereBetween_3__pSSS (this p_betweenColumn p_smallest p_largest)
    returning i64
    let this = (jI this)
    let p_betweenColumn = (jI p_betweenColumn)
    let p_smallest = (jI p_smallest)
    let p_largest = (jI p_largest)
    local l_betweenColumn : i64 = p_betweenColumn
    local l_smallest : i64 = p_smallest
    local l_largest : i64 = p_largest
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SELECT_ALL_FROM (AbSqlRow__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (jm_getTableName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_rows : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_WHERE (AbSqlRow__uget_sqlStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_betweenColumn))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_MORE_THAN_QUOTE (AbSqlRow__uget_sqlStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_smallest))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_CLOSE_QUOTE (AbSqlRow__uget_sqlStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_AND (AbSqlRow__uget_sqlStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_betweenColumn))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_LESS_THAN_QUOTE (AbSqlRow__uget_sqlStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_largest))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_CLOSE_QUOTE (AbSqlRow__uget_sqlStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_sqlStatement : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AbSqlRow__uget_logUtil this) (jr_concat (jgetf_SQL_STATEMENT_LABEL (AbSqlRow__uget_sqlStrings this)) (deref l_sqlStatement)) this (AbSqlRow__uget_METHOD_GET_ROWS_WHERE_BETWEEN this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_rset : i64 = (jm_executeSQLStatement_1__hS this (deref l_sqlStatement))
        if ((deref jexc) != 0:i64)
            break;
        local l_resultSetMetaData : i64 = (jm_getMetaData_0 (deref l_rset))
        if ((deref jexc) != 0:i64)
            break;
        local l_columnName : i64 = 0:i64
        local l_field : i64 = 0:i64
        local l_result : i64 = 0:i64
        local l_columnNames : i64 = 0:i64
        local l_columnCount : i64 = 0:i64
        loop ()
            if (jt (jm_next_0 (deref l_rset)))
                l_result = (jm_createHashMap_0 (AbSqlRow__uget_stdUtil this))
                if ((deref jexc) != 0:i64)
                    break;
                l_columnNames = (BasicArrayListD__new_0)
                if ((deref jexc) != 0:i64)
                    break;
                l_columnCount = (jm_getColumnCount_0 (deref l_resultSetMetaData))
                if ((deref jexc) != 0:i64)
                    break;
                local l_index : i64 = 1:i64
                local jfirst_N88110 : bool = true
                loop ()
                    if (not (deref jfirst_N88110))
                        l_index = (ji ((deref l_index) + 1:i64))
                        _;
                    jfirst_N88110 = false
                    if (not (jt (jb ((deref l_index) <= (deref l_columnCount)))))
                        break;
                    l_columnName = (jm_getColumnName_1__hI (deref l_resultSetMetaData) (deref l_index))
                    if ((deref jexc) != 0:i64)
                        break;
                    l_field = (jm_getString_1__hS (deref l_rset) (deref l_columnName))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_put_2__hSS (deref l_result) (deref l_columnName) (deref l_field))
                    if ((deref jexc) != 0:i64)
                        break;
                    repeat;
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (AbSqlRow__uget_logUtil this) (jr_concat (AbSqlRow__uget_ROW_VALUE_LABEL this) (jm_toString_0 (deref l_result))) this (AbSqlRow__uget_METHOD_GET_ROWS_WHERE_BETWEEN this))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                (jm_add_1__hO__xHashMap (deref l_rows) (deref l_result))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_rows)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hUOSU (AbSqlRow__uget_logUtil this) (jladd (AbSqlRow__uget_FAILED_SQL_STATEMENT this) (deref l_stringBuffer)) this (AbSqlRow__uget_METHOD_GET_ROWS_WHERE_BETWEEN this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

