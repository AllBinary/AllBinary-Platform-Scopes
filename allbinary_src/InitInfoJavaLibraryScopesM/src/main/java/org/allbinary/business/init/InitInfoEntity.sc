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
# jclass InitInfoEntity extends InitSql
# jfield InitInfoEntity NAME NOTHING tableName tableData NOT_IN_DB METHOD_GET METHOD_IS METHOD_ADD CREATED_SUCCESS FAILED_TO_CREATE
global InitInfoEntity__sinit = 0:i64
# jsig InitInfoEntity__clinit -> i64
fn InitInfoEntity__clinit ()
    returning i64
    if ((deref InitInfoEntity__sinit) != 0:i64)
        return 0:i64
    InitInfoEntity__sinit = 1:i64
    (InitSql__clinit)
    return 0:i64
# jsig InitInfoEntity__initFields i64 -> i64
fn InitInfoEntity__initFields (this)
    returning i64
    let this = (jI this)
    (InitInfoEntity__uset_NAME this (jr_str "InitInfoEntity"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitInfoEntity__uset_NOTHING this (jr_str "NOTHING"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitInfoEntity__uset_tableName this (jr_str "initdata"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitInfoEntity__uset_NOT_IN_DB this (jr_str "Not In DB"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitInfoEntity__uset_METHOD_GET this (jr_str "get()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitInfoEntity__uset_METHOD_IS this (jr_str "is()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitInfoEntity__uset_METHOD_ADD this (jr_str "add()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitInfoEntity__uset_CREATED_SUCCESS this (jr_str " Created Successfully"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitInfoEntity__uset_FAILED_TO_CREATE this (jr_str "Failed to create "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitInfoEntity__init_0 i64 -> i64
fn InitInfoEntity__init_0 (this)
    returning i64
    let this = (jI this)
    (InitSql__init_1 this (UserDbInitInfo__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitInfoEntity__initFields this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_CREATE_TABLE (InitInfoEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (InitInfoEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_START (InitInfoEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (InitInfoEntity__uget_NOTHING this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (InitInfoEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_TESTING (InitInfo__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (InitInfoEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_TESTHTMLPATH (InitInfo__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (InitInfoEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAINPATH (InitInfo__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (InitInfoEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_PRIMARY_KEY (InitInfoEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (InitInfoEntity__uget_NOTHING this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_END (InitInfoEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitInfoEntity__uset_tableData this (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTable_1__hS this (InitInfoEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitInfoEntity__new_0 -> i64
fn InitInfoEntity__new_0 ()
    returning i64
    (InitInfoEntity__clinit)
    local this : i64 = (jnew (deref jcid_InitInfoEntity) (deref jsize_InitInfoEntity))
    (InitInfoEntity__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InitInfoEntity__m_get_0 i64 -> i64
fn InitInfoEntity__m_get_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_keyAndValue : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_keyAndValue) (InitInfoEntity__uget_NOTHING this) (InitInfoEntity__uget_NOTHING this))
        if ((deref jexc) != 0:i64)
            break;
        local l_hashMap : i64 = (InitInfoEntity__u_getRow_1__hO__xHashMap this (deref l_keyAndValue))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_hashMap) != 0:i64)))
            (jm_set_1__hO__xHashMap (InitInfo__s_getInstance_0) (deref l_hashMap))
            if ((deref jexc) != 0:i64)
                break;
            return 1:i64
        else
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRELOADER (LogConfigTypeFactory__s_getInstance_0))))
                (PreLogUtil__s_put_3__hSSS (InitInfoEntity__uget_NOT_IN_DB this) (InitInfoEntity__uget_NAME this) (InitInfoEntity__uget_METHOD_GET this))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return 0:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRELOADERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (PreLogUtil__s_putOE_4__hSSSU (jgetf_EXCEPTION (InitInfoEntity__uget_commonStrings this)) (InitInfoEntity__uget_NAME this) (InitInfoEntity__uget_METHOD_GET this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitInfoEntity__m_is_0 i64 -> i64
fn InitInfoEntity__m_is_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_keyAndValue : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_keyAndValue) (InitInfoEntity__uget_NOTHING this) (InitInfoEntity__uget_NOTHING this))
        if ((deref jexc) != 0:i64)
            break;
        local l_hashMap : i64 = (InitInfoEntity__u_getRow_1__hO__xHashMap this (deref l_keyAndValue))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_hashMap) != 0:i64)))
            return 1:i64
        else
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRELOADER (LogConfigTypeFactory__s_getInstance_0))))
                (PreLogUtil__s_put_3__hSSS (InitInfoEntity__uget_NOT_IN_DB this) (InitInfoEntity__uget_NAME this) (InitInfoEntity__uget_METHOD_IS this))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return 0:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRELOADERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (PreLogUtil__s_putOE_4__hSSSU (jgetf_EXCEPTION (InitInfoEntity__uget_commonStrings this)) (InitInfoEntity__uget_NAME this) (InitInfoEntity__uget_METHOD_IS this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitInfoEntity__m_update_0 i64 -> i64
fn InitInfoEntity__m_update_0 (this)
    returning i64
    let this = (jI this)
    (InitInfoEntity__u_updateWhere_3__hSSU this (InitInfoEntity__uget_NOTHING this) (InitInfoEntity__uget_NOTHING this) (jm_toHashMap_0 (InitInfo__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitInfoEntity__m_add_0 i64 -> i64
fn InitInfoEntity__m_add_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_values : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (InitInfoEntity__uget_NOTHING this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (jm_getTesting_0 (InitInfo__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (jm_getTestHtmlPath_0 (InitInfo__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (jm_getMainPath_0 (InitInfo__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (InitInfoEntity__u_insert_1__hO__xBasicArrayList this (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRELOADERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (PreLogUtil__s_putOE_4__hSSSU (jgetf_EXCEPTION (InitInfoEntity__uget_commonStrings this)) (InitInfoEntity__uget_NAME this) (InitInfoEntity__uget_METHOD_ADD this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitInfoEntity__m_createTable_0 i64 -> i64
fn InitInfoEntity__m_createTable_0 (this)
    returning i64
    let this = (jI this)
    if (jt (InitSql__m_createTable_1__hS this (InitInfoEntity__uget_tableData this)))
        return (jr_concat (InitInfoEntity__uget_tableName this) (InitInfoEntity__uget_CREATED_SUCCESS this))
    else
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (InitInfoEntity__uget_FAILED_TO_CREATE this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (InitInfoEntity__uget_tableData this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_EXTENSION_SEP (AbPathData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jm_toString_0 (deref l_stringBuffer))

