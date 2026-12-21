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
# jpackage org.allbinary.data.tables.advertisement
# jclass AdvertisementsEntity extends AbSqlBean implements AdvertisementsEntityInterface
# jfield AdvertisementsEntity logUtil tableName _INDEX
global AdvertisementsEntity__sinit = 0:i64
# jsig AdvertisementsEntity__clinit -> i64
fn AdvertisementsEntity__clinit ()
    returning i64
    if ((deref AdvertisementsEntity__sinit) != 0:i64)
        return 0:i64
    AdvertisementsEntity__sinit = 1:i64
    (AbSqlBean__clinit)
    return 0:i64
# jsig AdvertisementsEntity__initFields i64 -> i64
fn AdvertisementsEntity__initFields (this)
    returning i64
    let this = (jI this)
    (AdvertisementsEntity__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementsEntity__uset_tableName this (jr_str "advertisements"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementsEntity__uset__INDEX this (jr_str "_index"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvertisementsEntity__init_0 i64 -> i64
fn AdvertisementsEntity__init_0 (this)
    returning i64
    let this = (jI this)
    (AbSqlBean__init_1 this (UserDbInitInfo__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementsEntity__initFields this)
    (jm_setTableName_1__hS this (AdvertisementsEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvertisementsEntity__new_0 -> i64
fn AdvertisementsEntity__new_0 ()
    returning i64
    (AdvertisementsEntity__clinit)
    local this : i64 = (jnew (deref jcid_AdvertisementsEntity) (deref jsize_AdvertisementsEntity))
    (AdvertisementsEntity__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdvertisementsEntity__m_delete_1__pS i64 i64 -> i64
fn AdvertisementsEntity__m_delete_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    loop ()
        (AbSqlBean__m_deleteWhere_2__hSS this (jgetf_ID (EntryData__s_getInstance_0)) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AdvertisementsEntity__uget_logUtil this) (jgetf_SUCCESS (AdvertisementsEntity__uget_commonStrings this)) this (jgetf_delete (AdvertisementsEntity__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AdvertisementsEntity__uget_logUtil this) (jgetf_FAILURE (AdvertisementsEntity__uget_commonStrings this)) this (jgetf_delete (AdvertisementsEntity__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvertisementsEntity__m_get_1__pS i64 i64 -> i64
fn AdvertisementsEntity__m_get_1__pS (this p_storeName)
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
    local jfirst_N74112 : bool = true
    loop ()
        if (not (deref jfirst_N74112))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N74112 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_hashMap : i64 = (jm_get_1__hI (deref l_hashMapVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_vector)
# jsig AdvertisementsEntity__m_get_2__pSS i64 i64 i64 -> i64
fn AdvertisementsEntity__m_get_2__pSS (this p_storeName p_advertismentName)
    returning i64
    let this = (jI this)
    let p_storeName = (jI p_storeName)
    let p_advertismentName = (jI p_advertismentName)
    local l_storeName : i64 = p_storeName
    local l_advertismentName : i64 = p_advertismentName
    local l_keysAndValues : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_keysAndValues) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (deref l_storeName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_keysAndValues) (jgetf_NAME (AdvertisementData__s_getInstance_0)) (deref l_advertismentName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (AbSqlBean__m_getRow_1__hO__xHashMap this (deref l_keysAndValues))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvertisementsEntity__m_createTableStatement_0 i64 -> i64
fn AdvertisementsEntity__m_createTableStatement_0 (this)
    returning i64
    let this = (jI this)
    local l_advertisementData : i64 = (AdvertisementData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_CREATE_TABLE (AdvertisementsEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hU (deref l_stringBuffer) (jm_getTableName_0 this)) (jgetf_START (AdvertisementsEntity__uget_sqlStrings this))) (jgetf_NAME (deref l_advertisementData))) (AdvertisementsEntity__uget__INDEX this)) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (AdvertisementsEntity__uget_sqlTypeStrings this))) (jgetf_NAME (deref l_advertisementData))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (AdvertisementsEntity__uget_sqlTypeStrings this))) (jgetf_NAME (StoreFrontData__s_getInstance_0))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (AdvertisementsEntity__uget_sqlTypeStrings this))) (jgetf_DESCRIPTION (deref l_advertisementData))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (AdvertisementsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (DynamicObjectData__sget_NAME)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (AdvertisementsEntity__uget_sqlTypeStrings this))) (jgetf_TIMECREATED (EntryData__s_getInstance_0))) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (AdvertisementsEntity__uget_sqlTypeStrings this))) (jgetf_LASTMODIFIED (EntryData__s_getInstance_0))) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (AdvertisementsEntity__uget_sqlTypeStrings this))) (jgetf_PRIMARY_KEY (AdvertisementsEntity__uget_sqlStrings this))) (jgetf_NAME (deref l_advertisementData))) (jgetf_END (AdvertisementsEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig AdvertisementsEntity__m_createTable_0 i64 -> i64
fn AdvertisementsEntity__m_createTable_0 (this)
    returning i64
    let this = (jI this)
    local l_returnStr : i64 = (AbSqlBean__m_createTable_1__hO this (jm_createTableStatement_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_returnStr)
# jsig AdvertisementsEntity__m_update_1__pO__xHashMap i64 i64 -> i64
fn AdvertisementsEntity__m_update_1__pO__xHashMap (this p_updatedValues)
    returning i64
    let this = (jI this)
    let p_updatedValues = (jI p_updatedValues)
    local l_updatedValues : i64 = p_updatedValues
    (AbSqlBean__m_updateWhere_3__hSOO__xString_String_HashMap this (jgetf_ID (EntryData__s_getInstance_0)) (jm_get_1__hS (deref l_updatedValues) (jgetf_ID (EntryData__s_getInstance_0))) (deref l_updatedValues))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvertisementsEntity__m_dropTable_0 i64 -> i64
fn AdvertisementsEntity__m_dropTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_dropTable_0 this)
# jsig AdvertisementsEntity__m_insert_1__pO__xBasicArrayList i64 i64 -> i64
fn AdvertisementsEntity__m_insert_1__pO__xBasicArrayList (this p_values)
    returning i64
    let this = (jI this)
    let p_values = (jI p_values)
    local l_values : i64 = p_values
    (AbSqlBean__m_insert_1__hO__xBasicArrayList this (deref l_values))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

