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
# jclass AbSqlColumn extends AbSqlTable
# jfield AbSqlColumn logUtil LARGEST_INT_VALUE_IN_COLUMN METHOD_GET_LARGETS_INTEGER_IN_COLUMN METHOD_GET_COLUMN METHOD_GET_COLUMN_WHERE INVALID_RESULT
global AbSqlColumn__sinit = 0:i64
# jsig AbSqlColumn__clinit -> i64
fn AbSqlColumn__clinit ()
    returning i64
    if ((deref AbSqlColumn__sinit) != 0:i64)
        return 0:i64
    AbSqlColumn__sinit = 1:i64
    (AbSqlTable__clinit)
    return 0:i64
# jsig AbSqlColumn__initFields i64 -> i64
fn AbSqlColumn__initFields (this)
    returning i64
    let this = (jI this)
    (AbSqlColumn__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlColumn__uset_LARGEST_INT_VALUE_IN_COLUMN this (jr_str "\x0ALargest Int Value in column: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlColumn__uset_METHOD_GET_LARGETS_INTEGER_IN_COLUMN this (jr_str "getLargestIntegerInColumn"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlColumn__uset_METHOD_GET_COLUMN this (jr_str "getColumn"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlColumn__uset_METHOD_GET_COLUMN_WHERE this (jr_str "getColumnWhere"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlColumn__uset_INVALID_RESULT this (jr_str "-1"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlColumn__init_1 i64 i64 -> i64
fn AbSqlColumn__init_1 (this p_databaseConnectionInfoInterface)
    returning i64
    let this = (jI this)
    let p_databaseConnectionInfoInterface = (jI p_databaseConnectionInfoInterface)
    local l_databaseConnectionInfoInterface : i64 = p_databaseConnectionInfoInterface
    (AbSqlTable__init_1 this (deref l_databaseConnectionInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlColumn__initFields this)
    return 0:i64
# jsig AbSqlColumn__new_1 i64 -> i64
fn AbSqlColumn__new_1 (p_databaseConnectionInfoInterface)
    returning i64
    let p_databaseConnectionInfoInterface = (jI p_databaseConnectionInfoInterface)
    (AbSqlColumn__clinit)
    local this : i64 = (jnew (deref jcid_AbSqlColumn) (deref jsize_AbSqlColumn))
    (AbSqlColumn__init_1 (deref this) p_databaseConnectionInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbSqlColumn__m_getLargestIntegerInColumnWhere_3__pSSS i64 i64 i64 i64 -> i64
fn AbSqlColumn__m_getLargestIntegerInColumnWhere_3__pSSS (this p_columnName p_key p_value)
    returning i64
    let this = (jI this)
    let p_columnName = (jI p_columnName)
    let p_key = (jI p_key)
    let p_value = (jI p_value)
    local l_columnName : i64 = p_columnName
    local l_key : i64 = p_key
    local l_value : i64 = p_value
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SELECT (AbSqlColumn__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_columnName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_FROM (AbSqlColumn__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (jm_getTableName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_WHERE (AbSqlColumn__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_key))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUAL_QUOTE (AbSqlColumn__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_CLOSE_QUOTE (AbSqlColumn__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_sqlStatement : i64 = (jm_toString_0 (deref l_stringBuffer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_largest : i64 = 0:i64
        local l_rset : i64 = (AbSqlColumn__u_executeSQLStatement_1__hS this (deref l_sqlStatement))
        if ((deref jexc) != 0:i64)
            break;
        loop ()
            if (jt (jm_next_0 (deref l_rset)))
                local l_intValue : i64 = (jm_getInt_1__hS (deref l_rset) (deref l_columnName))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_intValue) > (deref l_largest))))
                    l_largest = (deref l_intValue)
                    _;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        local l_largestAsString : i64 = (jm_toString_0 (Integer__new_1 (deref l_largest)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_SQL_STATEMENT_LABEL (AbSqlColumn__uget_sqlStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_sqlStatement))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (AbSqlColumn__uget_LARGEST_INT_VALUE_IN_COLUMN this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_largestAsString))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (AbSqlColumn__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (AbSqlColumn__uget_METHOD_GET_LARGETS_INTEGER_IN_COLUMN this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_largestAsString)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AbSqlColumn__uget_logUtil this) (jr_concat (jr_strOf (AbSqlColumn__uget_FAILED_SQL_STATEMENT this)) (deref l_sqlStatement)) this (AbSqlColumn__uget_METHOD_GET_LARGETS_INTEGER_IN_COLUMN this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (AbSqlColumn__uget_INVALID_RESULT this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlColumn__m_getColumn_1__pS i64 i64 -> i64
fn AbSqlColumn__m_getColumn_1__pS (this p_columnName)
    returning i64
    let this = (jI this)
    let p_columnName = (jI p_columnName)
    local l_columnName : i64 = p_columnName
    local l_column : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SELECT (AbSqlColumn__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_columnName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_FROM (AbSqlColumn__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (jm_getTableName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_sqlStatement : i64 = (jm_toString_0 (deref l_stringBuffer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_rset : i64 = (AbSqlColumn__u_executeSQLStatement_1__hS this (deref l_sqlStatement))
        if ((deref jexc) != 0:i64)
            break;
        loop ()
            if (jt (jm_next_0 (deref l_rset)))
                local l_field : i64 = (jm_toString_0 (jm_getObject_1__hS (deref l_rset) (deref l_columnName)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_add_1__hS (deref l_column) (deref l_field))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_SQL_STATEMENT_LABEL (AbSqlColumn__uget_sqlStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_sqlStatement))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_COLUMN_VALUE (AbSqlColumn__uget_sqlStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_column)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (AbSqlColumn__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (AbSqlColumn__uget_METHOD_GET_COLUMN this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_column)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AbSqlColumn__uget_logUtil this) (jr_concat (jr_strOf (AbSqlColumn__uget_FAILED_SQL_STATEMENT this)) (deref l_sqlStatement)) this (AbSqlColumn__uget_METHOD_GET_COLUMN this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_column)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlColumn__m_getColumnWhere_3__pSSS i64 i64 i64 i64 -> i64
fn AbSqlColumn__m_getColumnWhere_3__pSSS (this p_columnName p_key p_value)
    returning i64
    let this = (jI this)
    let p_columnName = (jI p_columnName)
    let p_key = (jI p_key)
    let p_value = (jI p_value)
    local l_columnName : i64 = p_columnName
    local l_key : i64 = p_key
    local l_value : i64 = p_value
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SELECT (AbSqlColumn__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_columnName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_FROM (AbSqlColumn__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (jm_getTableName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_WHERE (AbSqlColumn__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_key))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUAL_QUOTE (AbSqlColumn__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_CLOSE_QUOTE (AbSqlColumn__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_sqlStatement : i64 = (jm_toString_0 (deref l_stringBuffer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_column : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rset : i64 = 0:i64
    local l_field : i64 = 0:i64
    loop ()
        l_rset = (AbSqlColumn__u_executeSQLStatement_1__hS this (deref l_sqlStatement))
        if ((deref jexc) != 0:i64)
            break;
        loop ()
            if (jt (jm_next_0 (deref l_rset)))
                l_field = (jm_toString_0 (jm_getObject_1__hS (deref l_rset) (deref l_columnName)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_add_1__hS (deref l_column) (deref l_field))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_SQL_STATEMENT_LABEL (AbSqlColumn__uget_sqlStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_sqlStatement))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_COLUMN_VALUE (AbSqlColumn__uget_sqlStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_column)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (AbSqlColumn__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (AbSqlColumn__uget_METHOD_GET_COLUMN_WHERE this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_column)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AbSqlColumn__uget_logUtil this) (jr_concat (jr_strOf (AbSqlColumn__uget_FAILED_SQL_STATEMENT this)) (deref l_sqlStatement)) this (AbSqlColumn__uget_METHOD_GET_COLUMN_WHERE this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_column)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

