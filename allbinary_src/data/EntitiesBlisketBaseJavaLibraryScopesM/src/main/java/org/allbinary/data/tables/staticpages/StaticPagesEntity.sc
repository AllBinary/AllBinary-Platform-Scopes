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
# jpackage org.allbinary.data.tables.staticpages
# jclass StaticPagesEntity extends AbSqlBean implements StaticPagesEntityInterface
# jfield StaticPagesEntity logUtil basicItemData TABLENAME
global StaticPagesEntity__sinit = 0:i64
# jsig StaticPagesEntity__clinit -> i64
fn StaticPagesEntity__clinit ()
    returning i64
    if ((deref StaticPagesEntity__sinit) != 0:i64)
        return 0:i64
    StaticPagesEntity__sinit = 1:i64
    (AbSqlBean__clinit)
    return 0:i64
# jsig StaticPagesEntity__initFields i64 -> i64
fn StaticPagesEntity__initFields (this)
    returning i64
    let this = (jI this)
    (StaticPagesEntity__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StaticPagesEntity__uset_basicItemData this (BasicItemData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StaticPagesEntity__uset_TABLENAME this (jr_str "staticpages"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StaticPagesEntity__init_0 i64 -> i64
fn StaticPagesEntity__init_0 (this)
    returning i64
    let this = (jI this)
    (AbSqlBean__init_1 this (StaticPagesDbInitInfo__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StaticPagesEntity__initFields this)
    (jm_setTableName_1__hS this (StaticPagesEntity__uget_TABLENAME this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StaticPagesEntity__new_0 -> i64
fn StaticPagesEntity__new_0 ()
    returning i64
    (StaticPagesEntity__clinit)
    local this : i64 = (jnew (deref jcid_StaticPagesEntity) (deref jsize_StaticPagesEntity))
    (StaticPagesEntity__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StaticPagesEntity__m_insert_1__pO__xBasicArrayList i64 i64 -> i64
fn StaticPagesEntity__m_insert_1__pO__xBasicArrayList (this p_values)
    returning i64
    let this = (jI this)
    let p_values = (jI p_values)
    local l_values : i64 = p_values
    loop ()
        (AbSqlBean__m_insert_1__hO__xBasicArrayList this (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOU (StaticPagesEntity__uget_logUtil this) (jgetf_SUCCESS (StaticPagesEntity__uget_commonStrings this)) this (StaticPagesEntity__uget_INSERT this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOUU (StaticPagesEntity__uget_logUtil this) (jgetf_FAILURE (StaticPagesEntity__uget_commonStrings this)) this (StaticPagesEntity__uget_INSERT this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StaticPagesEntity__m_getFile_2__pSS i64 i64 i64 -> i64
fn StaticPagesEntity__m_getFile_2__pSS (this p_store p_keywords)
    returning i64
    let this = (jI this)
    let p_store = (jI p_store)
    let p_keywords = (jI p_keywords)
    local l_store : i64 = p_store
    local l_keywords : i64 = p_keywords
    local l_whereHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_whereHashMap) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (deref l_store))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_whereHashMap) (jgetf_KEYWORDS (StaticPagesEntity__uget_basicItemData this)) (deref l_keywords))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_file : i64 = (AbSqlBean__m_getField_2__hOS__xHashMap_String this (deref l_whereHashMap) (SearchData__sget_PAGE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_file)
# jsig StaticPagesEntity__m_delete_1__pS i64 i64 -> i64
fn StaticPagesEntity__m_delete_1__pS (this p_keywords)
    returning i64
    let this = (jI this)
    let p_keywords = (jI p_keywords)
    local l_keywords : i64 = p_keywords
    (AbSqlBean__m_deleteWhere_2__hSS this (jgetf_KEYWORDS (StaticPagesEntity__uget_basicItemData this)) (deref l_keywords))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StaticPagesEntity__m_dropTable_0 i64 -> i64
fn StaticPagesEntity__m_dropTable_0 (this)
    returning i64
    let this = (jI this)
    local l_returnStr : i64 = (AbSqlBean__m_dropTable_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_returnStr)
# jsig StaticPagesEntity__m_update_1__pO__xHashMap i64 i64 -> i64
fn StaticPagesEntity__m_update_1__pO__xHashMap (this p_updatedValues)
    returning i64
    let this = (jI this)
    let p_updatedValues = (jI p_updatedValues)
    local l_updatedValues : i64 = p_updatedValues
    (AbSqlBean__m_updateWhere_3__hSOO__xString_String_HashMap this (jgetf_KEYWORDS (StaticPagesEntity__uget_basicItemData this)) (jm_get_1__hS (deref l_updatedValues) (jgetf_KEYWORDS (StaticPagesEntity__uget_basicItemData this))) (deref l_updatedValues))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StaticPagesEntity__m_createTableStatement_0 i64 -> i64
fn StaticPagesEntity__m_createTableStatement_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jgetf_CREATE_TABLE (StaticPagesEntity__uget_sqlStrings this))) (StaticPagesEntity__uget_TABLENAME this)) (jgetf_START (StaticPagesEntity__uget_sqlStrings this))) (jgetf_NAME (StoreFrontData__s_getInstance_0))) (jgetf_SIXTY_CHAR_COLUMN_NOT_NULL (StaticPagesEntity__uget_sqlTypeStrings this))) (jgetf_KEYWORDS (StaticPagesEntity__uget_basicItemData this))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StaticPagesEntity__uget_sqlTypeStrings this))) (SearchData__sget_PAGE)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StaticPagesEntity__uget_sqlTypeStrings this))) (jgetf_PRIMARY_KEY (StaticPagesEntity__uget_sqlStrings this))) (jgetf_NAME (StoreFrontData__s_getInstance_0))) (jgetf_COMMA_SEP (CommonSeps__s_getInstance_0))) (jgetf_KEYWORDS (StaticPagesEntity__uget_basicItemData this))) (jgetf_END (StaticPagesEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig StaticPagesEntity__m_createTable_0 i64 -> i64
fn StaticPagesEntity__m_createTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_createTable_1__hO this (jm_createTableStatement_0 this))

