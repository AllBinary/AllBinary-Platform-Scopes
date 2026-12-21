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
# jpackage org.allbinary.business.init
# jclass InitSql extends Object
# jfield InitSql stringUtil commonSeps sqlTypeStrings sqlStrings stdUtil INSERT UPDATE databaseConnectionInfoInterface userid password tableName conn useridAndPassword SUCCESS_SQL_STATEMENT FAILED_SQL_STATEMENT INIT_SQL commonStrings EQUAL_QUOTE METHOD_GET_ROW METHOD_UPDATE_WHERE ROW_VALUE_LABEL NO_RESULTS_IN_RESULT_SET INSERT_END
global InitSql__sinit = 0:i64
# jsig InitSql__clinit -> i64
fn InitSql__clinit ()
    returning i64
    if ((deref InitSql__sinit) != 0:i64)
        return 0:i64
    InitSql__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InitSql__initFields i64 -> i64
fn InitSql__initFields (this)
    returning i64
    let this = (jI this)
    (InitSql__uset_stringUtil this (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitSql__uset_commonSeps this (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitSql__uset_sqlTypeStrings this (SqlTypeStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitSql__uset_sqlStrings this (SqlStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitSql__uset_stdUtil this (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitSql__uset_INSERT this (jr_str "insert"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitSql__uset_UPDATE this (jr_str "update"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitSql__uset_SUCCESS_SQL_STATEMENT this (jr_str "Success\x0ASQL Statement: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitSql__uset_FAILED_SQL_STATEMENT this (jr_str "Failed\x0ASQL Statement: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitSql__uset_INIT_SQL this (jr_str "InitSql"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitSql__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitSql__uset_EQUAL_QUOTE this (jr_str "=\""))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitSql__uset_METHOD_GET_ROW this (jr_str "getRow()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitSql__uset_METHOD_UPDATE_WHERE this (jr_str "updateWhere()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitSql__uset_ROW_VALUE_LABEL this (jr_str "Row Value: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitSql__uset_NO_RESULTS_IN_RESULT_SET this (jr_str "No Results in ResultSet"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitSql__uset_INSERT_END this (jr_str "')"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitSql__init_1 i64 i64 -> i64
fn InitSql__init_1 (this p_databaseConnectionInfoInterface)
    returning i64
    let this = (jI this)
    let p_databaseConnectionInfoInterface = (jI p_databaseConnectionInfoInterface)
    local l_databaseConnectionInfoInterface : i64 = p_databaseConnectionInfoInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitSql__initFields this)
    (jm_setDatabaseConnectionInfoInterface_1__hO__xDbConnectionInfo this (deref l_databaseConnectionInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitSql__new_1 i64 -> i64
fn InitSql__new_1 (p_databaseConnectionInfoInterface)
    returning i64
    let p_databaseConnectionInfoInterface = (jI p_databaseConnectionInfoInterface)
    (InitSql__clinit)
    local this : i64 = (jnew (deref jcid_InitSql) (deref jsize_InitSql))
    (InitSql__init_1 (deref this) p_databaseConnectionInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InitSql__m_setTable_1__pS i64 i64 -> i64
fn InitSql__m_setTable_1__pS (this p_tableName)
    returning i64
    let this = (jI this)
    let p_tableName = (jI p_tableName)
    local l_tableName : i64 = p_tableName
    (InitSql__uset_tableName this (deref l_tableName))
    return 0:i64
# jsig InitSql__m_setDatabaseConnectionInfoInterface_1__pO__xDbConnectionInfo i64 i64 -> i64
fn InitSql__m_setDatabaseConnectionInfoInterface_1__pO__xDbConnectionInfo (this p_databaseConnectionInfoInterface)
    returning i64
    let this = (jI this)
    let p_databaseConnectionInfoInterface = (jI p_databaseConnectionInfoInterface)
    local l_databaseConnectionInfoInterface : i64 = p_databaseConnectionInfoInterface
    (InitSql__uset_databaseConnectionInfoInterface this (deref l_databaseConnectionInfoInterface))
    return 0:i64
# jsig InitSql__m_createTable_1__pS i64 i64 -> i64
fn InitSql__m_createTable_1__pS (this p_tableData)
    returning i64
    let this = (jI this)
    let p_tableData = (jI p_tableData)
    local l_tableData : i64 = p_tableData
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Creating Table: "))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_tableData))
        if ((deref jexc) != 0:i64)
            break;
        (PreLogUtil__s_put_3__hSSS (jm_toString_0 (deref l_stringBuffer)) (InitSql__uget_INIT_SQL this) (jr_str "createTable()"))
        if ((deref jexc) != 0:i64)
            break;
        (jm_executeSQLStatement_1__hS this (deref l_tableData))
        if ((deref jexc) != 0:i64)
            break;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (PreLogUtil__s_putOE_4__hSSSU (jgetf_EXCEPTION (InitSql__uget_commonStrings this)) (InitSql__uget_INIT_SQL this) (jr_str "createTable()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitSql__m_dropTable_0 i64 -> i64
fn InitSql__m_dropTable_0 (this)
    returning i64
    let this = (jI this)
    local l_sqlStatement : i64 = (jr_concat (jgetf_DROP_TABLE (InitSql__uget_sqlStrings this)) (InitSql__uget_tableName this))
    loop ()
        (jm_executeSQLStatement_1__hS this (deref l_sqlStatement))
        if ((deref jexc) != 0:i64)
            break;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (PreLogUtil__s_putOE_4__hSSSU (jgetf_EXCEPTION (InitSql__uget_commonStrings this)) (InitSql__uget_INIT_SQL this) (jr_str "dropTables()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitSql__m_getRow_1__pO__xHashMap i64 i64 -> i64
fn InitSql__m_getRow_1__pO__xHashMap (this p_keysAndValues)
    returning i64
    let this = (jI this)
    let p_keysAndValues = (jI p_keysAndValues)
    local l_keysAndValues : i64 = p_keysAndValues
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SELECT_ALL_FROM (InitSql__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (InitSql__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_WHERE (InitSql__uget_sqlStrings this)))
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
        local l_i : i64 = 0:i64
        local jfirst_N76585 : bool = true
        loop ()
            if (not (deref jfirst_N76585))
                l_i = (ji ((deref l_i) + 1:i64))
                _;
            jfirst_N76585 = false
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
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUAL_QUOTE (InitSql__uget_sqlStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getValue_1__hS this (deref l_value))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_CLOSE_QUOTE (InitSql__uget_sqlStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_i) < (ji ((deref l_size) - 1:i64)))))
                (jm_append_1__hS (deref l_stringBuffer) (jgetf_AND (InitSql__uget_sqlStrings this)))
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
            (PreLogUtil__s_put_3__hSSS (jr_concat (jgetf_SQL_STATEMENT_LABEL (InitSql__uget_sqlStrings this)) (deref l_sqlStatement)) (InitSql__uget_INIT_SQL this) (InitSql__uget_METHOD_GET_ROW this))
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
                l_result = (jm_createHashMap_0 (InitSql__uget_stdUtil this))
                if ((deref jexc) != 0:i64)
                    break;
                local l_columnCount : i64 = (jm_getColumnCount_0 (deref l_resultSetMetaData))
                if ((deref jexc) != 0:i64)
                    break;
                local l_index : i64 = 1:i64
                local jfirst_N77400 : bool = true
                loop ()
                    if (not (deref jfirst_N77400))
                        l_index = (ji ((deref l_index) + 1:i64))
                        _;
                    jfirst_N77400 = false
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
                    (PreLogUtil__s_put_3__hSSS (jr_concat (InitSql__uget_ROW_VALUE_LABEL this) (jm_toString_0 (deref l_result))) (InitSql__uget_INIT_SQL this) (InitSql__uget_METHOD_GET_ROW this))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                return (deref l_result)
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (PreLogUtil__s_put_3__hSSS (InitSql__uget_NO_RESULTS_IN_RESULT_SET this) (InitSql__uget_INIT_SQL this) (InitSql__uget_METHOD_GET_ROW this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return 0:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (PreLogUtil__s_putOE_4__hSSSU (jr_concat (InitSql__uget_FAILED_SQL_STATEMENT this) (jr_strOf (deref l_stringBuffer))) (InitSql__uget_INIT_SQL this) (InitSql__uget_METHOD_GET_ROW this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitSql__m_updateWhere_3__pSSO__xString_String_HashMap i64 i64 i64 i64 -> i64
fn InitSql__m_updateWhere_3__pSSO__xString_String_HashMap (this p_key p_value p_updatedKeyValuePairs)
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
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_UPDATE (InitSql__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (InitSql__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SET (InitSql__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_columnArray : i64 = (jm_toArray_0 (jm_keySet_0 (deref l_updatedKeyValuePairs)))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (deref l_columnArray))
        local l_i : i64 = 0:i64
        local jfirst_N78406 : bool = true
        loop ()
            if (not (deref jfirst_N78406))
                l_i = (ji ((deref l_i) + 1:i64))
                _;
            jfirst_N78406 = false
            if (not (jt (jb ((deref l_i) < (deref l_size)))))
                break;
            local l_columnName : i64 = (jm_toString_0 (jr_aget (deref l_columnArray) (deref l_i)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (InitSql__uget_commonSeps this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_columnName))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (InitSql__uget_EQUAL_QUOTE this))
            if ((deref jexc) != 0:i64)
                break;
            local l_columnValue : i64 = (jm_get_1__hS (deref l_updatedKeyValuePairs) (deref l_columnName))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_columnValue) == 0:i64)))
                l_columnValue = (jgetf_EMPTY_STRING (InitSql__uget_stringUtil this))
                _;
            else
                _;
            (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getValue_1__hS this (deref l_columnValue))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_CLOSE_QUOTE (InitSql__uget_sqlStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_i) < (ji ((deref l_size) - 1:i64)))))
                (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA (InitSql__uget_commonSeps this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_WHERE (InitSql__uget_sqlStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_key))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUAL_QUOTE (InitSql__uget_sqlStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getValue_1__hS this (deref l_value))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_CLOSE_QUOTE (InitSql__uget_sqlStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_sqlStatement : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            break;
        (jm_executeSQLStatement_1__hS this (deref l_sqlStatement))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (PreLogUtil__s_put_3__hSSS (jr_concat (InitSql__uget_SUCCESS_SQL_STATEMENT this) (deref l_sqlStatement)) (InitSql__uget_INIT_SQL this) (InitSql__uget_METHOD_UPDATE_WHERE this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (PreLogUtil__s_putOE_4__hSSSU (jr_concat (InitSql__uget_FAILED_SQL_STATEMENT this) (jr_strOf (deref l_stringBuffer))) (InitSql__uget_INIT_SQL this) (InitSql__uget_METHOD_UPDATE_WHERE this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitSql__m_insert_1__pO__xBasicArrayList i64 i64 -> i64
fn InitSql__m_insert_1__pO__xBasicArrayList (this p_values)
    returning i64
    let this = (jI this)
    let p_values = (jI p_values)
    local l_values : i64 = p_values
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_INSERT_INTO (InitSql__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (InitSql__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (jgetf_VALUES (InitSql__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_size : i64 = (jm_size_0 (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        local l_i : i64 = 0:i64
        local jfirst_N79814 : bool = true
        loop ()
            if (not (deref jfirst_N79814))
                l_i = (ji ((deref l_i) + 1:i64))
                _;
            jfirst_N79814 = false
            if (not (jt (jb ((deref l_i) < (ji ((deref l_size) - 1:i64))))))
                break;
            local l_value : i64 = (jm_getValue_1__hO__xString this (jm_get_1__hI (deref l_values) (deref l_i)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_value))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_SINGLE_QUOTE_COMMA_SEP (InitSql__uget_sqlStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        local l_value : i64 = (jm_getValue_1__hO__xString this (jm_get_1__hI (deref l_values) (ji ((jm_size_0 (deref l_values)) - 1:i64))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (InitSql__uget_INSERT_END this))
        if ((deref jexc) != 0:i64)
            break;
        local l_sqlStatement : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            break;
        (jm_executeSQLStatement_1__hS this (deref l_sqlStatement))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (PreLogUtil__s_put_3__hSSS (jr_concat (InitSql__uget_SUCCESS_SQL_STATEMENT this) (deref l_sqlStatement)) (InitSql__uget_INIT_SQL this) (InitSql__uget_INSERT this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (PreLogUtil__s_putOE_4__hSSSU (jr_concat (InitSql__uget_FAILED_SQL_STATEMENT this) (jm_toString_0 (deref l_stringBuffer))) (InitSql__uget_INIT_SQL this) (InitSql__uget_INSERT this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitSql__m_getValue_1__pS i64 i64 -> i64
fn InitSql__m_getValue_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    if (jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_value)))
        return (jgetf_EMPTY_STRING (InitSql__uget_stringUtil this))
    else
        return (deref l_value)
# jsig InitSql__m_executeSQLStatement_1__pS i64 i64 -> i64
fn InitSql__m_executeSQLStatement_1__pS (this p_statement)
    returning i64
    let this = (jI this)
    let p_statement = (jI p_statement)
    local l_statement : i64 = p_statement
    loop ()
        if (jt (jb ((InitSql__uget_conn this) == 0:i64)))
            (jm_initialize_0 this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_stmt : i64 = (jm_createStatement_0 (InitSql__uget_conn this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_execute_1__hS (deref l_stmt) (deref l_statement))
        if ((deref jexc) != 0:i64)
            break;
        local l_rset : i64 = (jm_getResultSet_0 (deref l_stmt))
        if ((deref jexc) != 0:i64)
            break;
        (jm_close_0 (deref l_stmt))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_rset)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_SQLException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (PreLogUtil__s_putOE_4__hSSSU (jgetf_EXCEPTION (InitSql__uget_commonStrings this)) (InitSql__uget_INIT_SQL this) (jr_str "executeSQLStatement()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
                (PreLogUtil__s_putOE_4__hSSSU (jgetf_EXCEPTION (InitSql__uget_commonStrings this)) (InitSql__uget_INIT_SQL this) (jr_str "executeSQLStatement()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            (jthrow (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitSql__m_createConnection_0 i64 -> i64
fn InitSql__m_createConnection_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((InitSql__uget_useridAndPassword this) == 1:i64)))
            (InitSql__uset_conn this (DriverManager__s_getConnection_3__hSSS (jm_getUrl_0 (InitSql__uget_databaseConnectionInfoInterface this)) (InitSql__uget_userid this) (InitSql__uget_password this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (InitSql__uset_conn this (DriverManager__s_getConnection_1__hS (jm_getUrl_0 (InitSql__uget_databaseConnectionInfoInterface this))))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_SQLException)))
        local l_se : i64 = (deref jexc)
        jexc = 0:i64
        (PreLogUtil__s_putOE_4__hSSSU (jgetf_EXCEPTION (InitSql__uget_commonStrings this)) (InitSql__uget_INIT_SQL this) (jr_str "createConnection()") (deref l_se))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (deref l_se))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitSql__m_initialize_0 i64 -> i64
fn InitSql__m_initialize_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        loop ()
            local l_jdbcDriver : i64 = (jm_getJdbcDriver_0 (InitSql__uget_databaseConnectionInfoInterface this))
            if ((deref jexc) != 0:i64)
                break;
            (PreLogUtil__s_put_3__hSSS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Loading DbConnnectionInfo: ")) (jr_classNameOf (InitSql__uget_databaseConnectionInfoInterface this))) (jr_str " Driver: ")) (deref l_jdbcDriver))) (InitSql__uget_INIT_SQL this) (jr_str "initialize()"))
            if ((deref jexc) != 0:i64)
                break;
            (jm_newInstance_0 (Class__s_forName_1__hS (deref l_jdbcDriver)))
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
                (PreLogUtil__s_putOE_4__hSSSU (jr_concat (jr_str "LoadDriver Failed: ") (jm_getJdbcDriver_0 (InitSql__uget_databaseConnectionInfoInterface this))) (InitSql__uget_INIT_SQL this) (jr_str "initialize()") (deref l_e))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            (jthrow (deref l_e))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((InitSql__uget_userid this) == 0:i64))) and (jt (jb ((InitSql__uget_password this) == 0:i64))))))
            (InitSql__uset_useridAndPassword this 1:i64)
            _;
        (jm_createConnection_0 this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_se : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (PreLogUtil__s_putOE_4__hSSSU (jgetf_EXCEPTION (InitSql__uget_commonStrings this)) (InitSql__uget_INIT_SQL this) (jr_str "initialize()") (deref l_se))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_se))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitSql__m_getDatabaseConnectionInfoInterface_0 i64 -> i64
fn InitSql__m_getDatabaseConnectionInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (InitSql__uget_databaseConnectionInfoInterface this)

