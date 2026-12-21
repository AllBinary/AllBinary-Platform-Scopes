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
# jclass AbSqlBean extends AbSqlRow
# jfield AbSqlBean logUtil METHOD_GET_FIELD METHOD_IS_SUBSET_OF_ENTRY
global AbSqlBean__sinit = 0:i64
# jsig AbSqlBean__clinit -> i64
fn AbSqlBean__clinit ()
    returning i64
    if ((deref AbSqlBean__sinit) != 0:i64)
        return 0:i64
    AbSqlBean__sinit = 1:i64
    (AbSqlRow__clinit)
    return 0:i64
# jsig AbSqlBean__initFields i64 -> i64
fn AbSqlBean__initFields (this)
    returning i64
    let this = (jI this)
    (AbSqlBean__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlBean__uset_METHOD_GET_FIELD this (jr_str "getField"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlBean__uset_METHOD_IS_SUBSET_OF_ENTRY this (jr_str "isSubsetOfEntry"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlBean__init_1 i64 i64 -> i64
fn AbSqlBean__init_1 (this p_databaseConnectionInfoInterface)
    returning i64
    let this = (jI this)
    let p_databaseConnectionInfoInterface = (jI p_databaseConnectionInfoInterface)
    local l_databaseConnectionInfoInterface : i64 = p_databaseConnectionInfoInterface
    (AbSqlRow__init_1 this (deref l_databaseConnectionInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlBean__initFields this)
    return 0:i64
# jsig AbSqlBean__new_1 i64 -> i64
fn AbSqlBean__new_1 (p_databaseConnectionInfoInterface)
    returning i64
    let p_databaseConnectionInfoInterface = (jI p_databaseConnectionInfoInterface)
    (AbSqlBean__clinit)
    local this : i64 = (jnew (deref jcid_AbSqlBean) (deref jsize_AbSqlBean))
    (AbSqlBean__init_1 (deref this) p_databaseConnectionInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbSqlBean__m_getField_3__pSSS i64 i64 i64 i64 -> i64
fn AbSqlBean__m_getField_3__pSSS (this p_key p_value p_requestedField)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    let p_value = (jI p_value)
    let p_requestedField = (jI p_requestedField)
    local l_key : i64 = p_key
    local l_value : i64 = p_value
    local l_requestedField : i64 = p_requestedField
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SELECT (AbSqlBean__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_requestedField))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_FROM (AbSqlBean__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (jm_getTableName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_WHERE (AbSqlBean__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_key))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUAL_QUOTE (AbSqlBean__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_CLOSE_QUOTE (AbSqlBean__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_sqlStatement : i64 = (jm_toString_0 (deref l_stringBuffer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_field : i64 = (jgetf_EMPTY_STRING (AbSqlBean__uget_stringUtil this))
        local l_rset : i64 = (AbSqlBean__u_executeSQLStatement_1__hS this (deref l_sqlStatement))
        if ((deref jexc) != 0:i64)
            break;
        loop ()
            if (jt (jm_next_0 (deref l_rset)))
                l_field = (jm_getString_1__hS (deref l_rset) (deref l_requestedField))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SQL_STATEMENT_LABEL (AbSqlBean__uget_sqlStrings this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (deref l_sqlStatement))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jgetf_FIELD_VALUE (AbSqlBean__uget_sqlStrings this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (deref l_field))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_putF_3__hSOS (AbSqlBean__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (AbSqlBean__uget_METHOD_GET_FIELD this))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                return (deref l_field)
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        return 0:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AbSqlBean__uget_logUtil this) (jr_concat (jr_strOf (AbSqlBean__uget_FAILED_SQL_STATEMENT this)) (deref l_sqlStatement)) this (AbSqlBean__uget_METHOD_GET_FIELD this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_concat (jr_strOf (AbSqlBean__uget_FAILED_SQL_STATEMENT this)) (deref l_sqlStatement))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlBean__m_getField_2__pOS__xHashMap_String i64 i64 i64 -> i64
fn AbSqlBean__m_getField_2__pOS__xHashMap_String (this p_keysAndValues p_requestedField)
    returning i64
    let this = (jI this)
    let p_keysAndValues = (jI p_keysAndValues)
    let p_requestedField = (jI p_requestedField)
    local l_keysAndValues : i64 = p_keysAndValues
    local l_requestedField : i64 = p_requestedField
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SELECT (AbSqlBean__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_requestedField))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_FROM (AbSqlBean__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (jm_getTableName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_WHERE (AbSqlBean__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_field : i64 = (jgetf_EMPTY_STRING (AbSqlBean__uget_stringUtil this))
        local l_set : i64 = (jm_keySet_0 (deref l_keysAndValues))
        if ((deref jexc) != 0:i64)
            break;
        local l_keyArray : i64 = (jm_toArray_0 (deref l_set))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (deref l_keyArray))
        local l_key : i64 = 0:i64
        local l_value : i64 = 0:i64
        local l_i : i64 = 0:i64
        local jfirst_N73321 : bool = true
        loop ()
            if (not (deref jfirst_N73321))
                l_i = (ji ((deref l_i) + 1:i64))
                _;
            jfirst_N73321 = false
            if (not (jt (jb ((deref l_i) < (deref l_size)))))
                break;
            l_key = (jr_aget (deref l_keyArray) (deref l_i))
            if ((deref jexc) != 0:i64)
                break;
            l_value = (jr_newString1 (jm_get_1__hS (deref l_keysAndValues) (deref l_key)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_key))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUAL_QUOTE (AbSqlBean__uget_sqlStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_value))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_CLOSE_QUOTE (AbSqlBean__uget_sqlStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_i) < (ji ((deref l_size) - 1:i64)))))
                (jm_append_1__hS (deref l_stringBuffer) (jgetf_AND (AbSqlBean__uget_sqlStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        local l_sqlStatement : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            break;
        local l_rset : i64 = (AbSqlBean__u_executeSQLStatement_1__hS this (deref l_sqlStatement))
        if ((deref jexc) != 0:i64)
            break;
        loop ()
            if (jt (jm_next_0 (deref l_rset)))
                l_field = (jm_getString_1__hS (deref l_rset) (deref l_requestedField))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SQL_STATEMENT_LABEL (AbSqlBean__uget_sqlStrings this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (deref l_sqlStatement))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jgetf_FIELD_VALUE (AbSqlBean__uget_sqlStrings this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (deref l_field))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_putF_3__hSOS (AbSqlBean__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (AbSqlBean__uget_METHOD_GET_FIELD this))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                return (deref l_field)
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        return 0:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_sqlStatement : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AbSqlBean__uget_logUtil this) (jr_concat (jr_strOf (AbSqlBean__uget_FAILED_SQL_STATEMENT this)) (deref l_sqlStatement)) this (AbSqlBean__uget_METHOD_GET_FIELD this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_concat (jr_strOf (AbSqlBean__uget_FAILED_SQL_STATEMENT this)) (deref l_sqlStatement))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlBean__m_isSubsetOfEntry_3__pSSO__xString_String_HashMap i64 i64 i64 i64 -> i64
fn AbSqlBean__m_isSubsetOfEntry_3__pSSO__xString_String_HashMap (this p_key p_value p_columnsAndValues)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    let p_value = (jI p_value)
    let p_columnsAndValues = (jI p_columnsAndValues)
    local l_key : i64 = p_key
    local l_value : i64 = p_value
    local l_columnsAndValues : i64 = p_columnsAndValues
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SELECT (AbSqlBean__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_keyArray : i64 = (jm_toArray_0 (jm_keySet_0 (deref l_columnsAndValues)))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (deref l_keyArray))
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (AbSqlBean__uget_commonSeps this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_key))
        if ((deref jexc) != 0:i64)
            break;
        local l_i : i64 = 0:i64
        local jfirst_N74846 : bool = true
        loop ()
            if (not (deref jfirst_N74846))
                l_i = (ji ((deref l_i) + 1:i64))
                _;
            jfirst_N74846 = false
            if (not (jt (jb ((deref l_i) < (deref l_size)))))
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (AbSqlBean__uget_commonSeps this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jr_aget (deref l_keyArray) (deref l_i))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_FROM (AbSqlBean__uget_sqlStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hU (deref l_stringBuffer) (jm_getTableName_0 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_WHERE (AbSqlBean__uget_sqlStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_key))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUAL_QUOTE (AbSqlBean__uget_sqlStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_CLOSE_QUOTE (AbSqlBean__uget_sqlStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_sqlStatement : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            break;
        local l_rset : i64 = (AbSqlBean__u_executeSQLStatement_1__hS this (deref l_sqlStatement))
        if ((deref jexc) != 0:i64)
            break;
        local l_columnName : i64 = 0:i64
        local l_field : i64 = 0:i64
        loop ()
            if (jt (jm_next_0 (deref l_rset)))
                local l_keyArray2 : i64 = (jm_toArray_0 (jm_keySet_0 (deref l_columnsAndValues)))
                if ((deref jexc) != 0:i64)
                    break;
                local l_size2 : i64 = (jr_alen (deref l_keyArray2))
                local l_i : i64 = 0:i64
                local jfirst_N75537 : bool = true
                loop ()
                    if (not (deref jfirst_N75537))
                        l_i = (ji ((deref l_i) + 1:i64))
                        _;
                    jfirst_N75537 = false
                    if (not (jt (jb ((deref l_i) < (deref l_size2)))))
                        break;
                    l_columnName = (jm_toString_0 (jr_aget (deref l_keyArray2) (deref l_i)))
                    if ((deref jexc) != 0:i64)
                        break;
                    l_field = (jm_toString_0 (jm_getObject_1__hS (deref l_rset) (deref l_columnName)))
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jb ((jm_compareTo_1__hO__xString (deref l_field) (jm_get_1__hS (deref l_columnsAndValues) (deref l_columnName))) != 0:i64)))
                        return (GLOBALS2__sget_NOTASUBSET)
                    repeat;
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getRow_0 (deref l_rset)) != 1:i64)))
            return (GLOBALS2__sget_NOTASUBSET)
        else
            return (GLOBALS2__sget_ISASUBSET)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_sqlStatement : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AbSqlBean__uget_logUtil this) (jr_concat (jr_strOf (AbSqlBean__uget_FAILED_SQL_STATEMENT this)) (deref l_sqlStatement)) this (AbSqlBean__uget_METHOD_IS_SUBSET_OF_ENTRY this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_concat (jr_strOf (AbSqlBean__uget_FAILED_SQL_STATEMENT this)) (deref l_sqlStatement))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

