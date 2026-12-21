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
# jpackage org.allbinary.data.tables.advertisement.campaign.internal
# jclass AdvertisementCampaignInternalEntity extends AbSqlBean implements AdvertisementCampaignInternalEntityInterface
# jfield AdvertisementCampaignInternalEntity logUtil tableName
global AdvertisementCampaignInternalEntity__sinit = 0:i64
# jsig AdvertisementCampaignInternalEntity__clinit -> i64
fn AdvertisementCampaignInternalEntity__clinit ()
    returning i64
    if ((deref AdvertisementCampaignInternalEntity__sinit) != 0:i64)
        return 0:i64
    AdvertisementCampaignInternalEntity__sinit = 1:i64
    (AbSqlBean__clinit)
    return 0:i64
# jsig AdvertisementCampaignInternalEntity__initFields i64 -> i64
fn AdvertisementCampaignInternalEntity__initFields (this)
    returning i64
    let this = (jI this)
    (AdvertisementCampaignInternalEntity__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementCampaignInternalEntity__uset_tableName this (jr_str "adCampaignInternal"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvertisementCampaignInternalEntity__init_0 i64 -> i64
fn AdvertisementCampaignInternalEntity__init_0 (this)
    returning i64
    let this = (jI this)
    (AbSqlBean__init_1 this (UserDbInitInfo__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementCampaignInternalEntity__initFields this)
    (jm_setTableName_1__hS this (AdvertisementCampaignInternalEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvertisementCampaignInternalEntity__new_0 -> i64
fn AdvertisementCampaignInternalEntity__new_0 ()
    returning i64
    (AdvertisementCampaignInternalEntity__clinit)
    local this : i64 = (jnew (deref jcid_AdvertisementCampaignInternalEntity) (deref jsize_AdvertisementCampaignInternalEntity))
    (AdvertisementCampaignInternalEntity__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdvertisementCampaignInternalEntity__m_delete_1__pS i64 i64 -> i64
fn AdvertisementCampaignInternalEntity__m_delete_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    loop ()
        (AbSqlBean__m_deleteWhere_2__hSS this (jgetf_NAME (StoreFrontData__s_getInstance_0)) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AdvertisementCampaignInternalEntity__uget_logUtil this) (jgetf_SUCCESS (AdvertisementCampaignInternalEntity__uget_commonStrings this)) this (jgetf_delete (AdvertisementCampaignInternalEntity__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AdvertisementCampaignInternalEntity__uget_logUtil this) (jgetf_FAILURE (AdvertisementCampaignInternalEntity__uget_commonStrings this)) this (jgetf_delete (AdvertisementCampaignInternalEntity__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvertisementCampaignInternalEntity__m_getCampaignsInStore_1__pS i64 i64 -> i64
fn AdvertisementCampaignInternalEntity__m_getCampaignsInStore_1__pS (this p_storeName)
    returning i64
    let this = (jI this)
    let p_storeName = (jI p_storeName)
    local l_storeName : i64 = p_storeName
    local l_keysAndValues : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_keysAndValues) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (deref l_storeName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMapVector : i64 = (AbSqlBean__m_getRows_1__hO__xHashMap this (deref l_keysAndValues))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_vector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_hashMapVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N74279 : bool = true
    loop ()
        if (not (deref jfirst_N74279))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N74279 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_hashMap : i64 = (jm_get_1__hI (deref l_hashMapVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_hashMap) != 0:i64)))
            (jm_add_1__hO__xAdvertisementCampaignInterface (deref l_vector) (AdvertisementCampaign__new_1 (deref l_hashMap)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AdvertisementCampaigns__new_1 (deref l_vector))
# jsig AdvertisementCampaignInternalEntity__m_get_2__pSS i64 i64 i64 -> i64
fn AdvertisementCampaignInternalEntity__m_get_2__pSS (this p_storeName p_name)
    returning i64
    let this = (jI this)
    let p_storeName = (jI p_storeName)
    let p_name = (jI p_name)
    local l_storeName : i64 = p_storeName
    local l_name : i64 = p_name
    local l_keysAndValues : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_keysAndValues) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (deref l_storeName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_keysAndValues) (jgetf_NAME (AdvertisementCampaignData__s_getInstance_0)) (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (AbSqlBean__m_getRow_1__hO__xHashMap this (deref l_keysAndValues))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_hashMap) != 0:i64)))
        return (AdvertisementCampaign__new_1 (deref l_hashMap))
    else
        return 0:i64
# jsig AdvertisementCampaignInternalEntity__m_update_1__pO__xHashMap i64 i64 -> i64
fn AdvertisementCampaignInternalEntity__m_update_1__pO__xHashMap (this p_updatedValues)
    returning i64
    let this = (jI this)
    let p_updatedValues = (jI p_updatedValues)
    local l_updatedValues : i64 = p_updatedValues
    (AbSqlBean__m_updateWhere_3__hSOO__xString_String_HashMap this (jgetf_ID (jm_getInstance_0 (EntryData__s_getInstance_0))) (jm_get_1__hS (deref l_updatedValues) (jgetf_ID (jm_getInstance_0 (EntryData__s_getInstance_0)))) (deref l_updatedValues))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvertisementCampaignInternalEntity__m_createTableStatement_0 i64 -> i64
fn AdvertisementCampaignInternalEntity__m_createTableStatement_0 (this)
    returning i64
    let this = (jI this)
    local l_entryData : i64 = (jm_getInstance_0 (EntryData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_advertisementCampaignData : i64 = (AdvertisementCampaignData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_CREATE_TABLE (AdvertisementCampaignInternalEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (jm_getTableName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_START (AdvertisementCampaignInternalEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jgetf_ID (deref l_entryData))) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (AdvertisementCampaignInternalEntity__uget_sqlTypeStrings this))) (jgetf_NAME (StoreFrontData__s_getInstance_0))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (AdvertisementCampaignInternalEntity__uget_sqlTypeStrings this))) (jgetf_NAME (deref l_advertisementCampaignData))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (AdvertisementCampaignInternalEntity__uget_sqlTypeStrings this))) (jgetf_DESCRIPTION (deref l_advertisementCampaignData))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (AdvertisementCampaignInternalEntity__uget_sqlTypeStrings this))) (jgetf_CONFIG (deref l_advertisementCampaignData))) (jgetf_BLOB_NOT_NULL (AdvertisementCampaignInternalEntity__uget_sqlTypeStrings this))) (jgetf_START (TimeData__s_getInstance_0))) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (AdvertisementCampaignInternalEntity__uget_sqlTypeStrings this))) (jgetf_END (TimeData__s_getInstance_0))) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (AdvertisementCampaignInternalEntity__uget_sqlTypeStrings this))) (jgetf_TIMECREATED (deref l_entryData))) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (AdvertisementCampaignInternalEntity__uget_sqlTypeStrings this))) (jgetf_LASTMODIFIED (deref l_entryData))) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (AdvertisementCampaignInternalEntity__uget_sqlTypeStrings this))) (jgetf_PRIMARY_KEY (AdvertisementCampaignInternalEntity__uget_sqlStrings this))) (jgetf_ID (deref l_entryData))) (jgetf_END (AdvertisementCampaignInternalEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig AdvertisementCampaignInternalEntity__m_createTable_0 i64 -> i64
fn AdvertisementCampaignInternalEntity__m_createTable_0 (this)
    returning i64
    let this = (jI this)
    local l_returnStr : i64 = (AbSqlBean__m_createTable_1__hO this (jm_createTableStatement_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_returnStr)
# jsig AdvertisementCampaignInternalEntity__m_dropTable_0 i64 -> i64
fn AdvertisementCampaignInternalEntity__m_dropTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_dropTable_0 this)
# jsig AdvertisementCampaignInternalEntity__m_insert_1__pO__xBasicArrayList i64 i64 -> i64
fn AdvertisementCampaignInternalEntity__m_insert_1__pO__xBasicArrayList (this p_values)
    returning i64
    let this = (jI this)
    let p_values = (jI p_values)
    local l_values : i64 = p_values
    (AbSqlBean__m_insert_1__hO__xBasicArrayList this (deref l_values))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

