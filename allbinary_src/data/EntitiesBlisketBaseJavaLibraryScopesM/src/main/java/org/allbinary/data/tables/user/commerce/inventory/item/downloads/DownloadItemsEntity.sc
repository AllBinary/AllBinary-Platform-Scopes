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
# jpackage org.allbinary.data.tables.user.commerce.inventory.item.downloads
# jclass DownloadItemsEntity extends AbSqlBean implements DownloadItemsEntityInterface
# jfield DownloadItemsEntity logUtil basicItemData tableName
global DownloadItemsEntity__sinit = 0:i64
# jsig DownloadItemsEntity__clinit -> i64
fn DownloadItemsEntity__clinit ()
    returning i64
    if ((deref DownloadItemsEntity__sinit) != 0:i64)
        return 0:i64
    DownloadItemsEntity__sinit = 1:i64
    (AbSqlBean__clinit)
    return 0:i64
# jsig DownloadItemsEntity__initFields i64 -> i64
fn DownloadItemsEntity__initFields (this)
    returning i64
    let this = (jI this)
    (DownloadItemsEntity__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadItemsEntity__uset_basicItemData this (BasicItemData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadItemsEntity__uset_tableName this (jr_str "downloaditems"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownloadItemsEntity__init_0 i64 -> i64
fn DownloadItemsEntity__init_0 (this)
    returning i64
    let this = (jI this)
    (AbSqlBean__init_1 this (InventoryDbInitInfo__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadItemsEntity__initFields this)
    (jm_setTableName_1__hS this (DownloadItemsEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownloadItemsEntity__new_0 -> i64
fn DownloadItemsEntity__new_0 ()
    returning i64
    (DownloadItemsEntity__clinit)
    local this : i64 = (jnew (deref jcid_DownloadItemsEntity) (deref jsize_DownloadItemsEntity))
    (DownloadItemsEntity__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DownloadItemsEntity__m_insert_1__pO__xBasicArrayList i64 i64 -> i64
fn DownloadItemsEntity__m_insert_1__pO__xBasicArrayList (this p_values)
    returning i64
    let this = (jI this)
    let p_values = (jI p_values)
    local l_values : i64 = p_values
    loop ()
        (AbSqlBean__m_insert_1__hO__xBasicArrayList this (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOU (DownloadItemsEntity__uget_logUtil this) (jgetf_SUCCESS (DownloadItemsEntity__uget_commonStrings this)) this (DownloadItemsEntity__uget_INSERT this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOUU (DownloadItemsEntity__uget_logUtil this) (jgetf_FAILURE (DownloadItemsEntity__uget_commonStrings this)) this (DownloadItemsEntity__uget_INSERT this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownloadItemsEntity__m_delete_1__pS i64 i64 -> i64
fn DownloadItemsEntity__m_delete_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    loop ()
        (AbSqlBean__m_deleteWhere_2__hSS this (DownloadItemData__sget_ID) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (DownloadItemsEntity__uget_logUtil this) (jgetf_SUCCESS (DownloadItemsEntity__uget_commonStrings this)) this (jgetf_delete (DownloadItemsEntity__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (DownloadItemsEntity__uget_logUtil this) (jgetf_FAILURE (DownloadItemsEntity__uget_commonStrings this)) this (jgetf_delete (DownloadItemsEntity__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownloadItemsEntity__m_update_1__pO__xHashMap i64 i64 -> i64
fn DownloadItemsEntity__m_update_1__pO__xHashMap (this p_updatedValues)
    returning i64
    let this = (jI this)
    let p_updatedValues = (jI p_updatedValues)
    local l_updatedValues : i64 = p_updatedValues
    (AbSqlBean__m_updateWhere_3__hSOO__xString_String_HashMap this (DownloadItemData__sget_ID) (jm_get_1__hS (deref l_updatedValues) (DownloadItemData__sget_ID)) (deref l_updatedValues))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownloadItemsEntity__m_getForItem_1__pS i64 i64 -> i64
fn DownloadItemsEntity__m_getForItem_1__pS (this p_id)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    local l_id : i64 = p_id
    local l_returnVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keysAndValues : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_keysAndValues) (jgetf_ID (DownloadItemsEntity__uget_basicItemData this)) (deref l_id))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_vector : i64 = (AbSqlBean__m_getRows_1__hO__xHashMap this (deref l_keysAndValues))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N74605 : bool = true
    loop ()
        if (not (deref jfirst_N74605))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N74605 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_hashMap : i64 = (jm_get_1__hI (deref l_vector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xDownloadableItem (deref l_returnVector) (DownloadableItem__new_1 (deref l_hashMap)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (DownloadItemsEntity__uget_logUtil this) (jr_concat (jr_str "Found: ") (jr_strOfLong (deref l_size))) this (jr_str "getForItem"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_returnVector)
# jsig DownloadItemsEntity__m_getForItem_2__pSS i64 i64 i64 -> i64
fn DownloadItemsEntity__m_getForItem_2__pSS (this p_id p_downloadItemId)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    let p_downloadItemId = (jI p_downloadItemId)
    local l_id : i64 = p_id
    local l_downloadItemId : i64 = p_downloadItemId
    local l_returnVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keysAndValues : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_keysAndValues) (jgetf_ID (DownloadItemsEntity__uget_basicItemData this)) (deref l_id))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_keysAndValues) (DownloadItemData__sget_ID) (deref l_downloadItemId))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_vector : i64 = (AbSqlBean__m_getRows_1__hO__xHashMap this (deref l_keysAndValues))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N75244 : bool = true
    loop ()
        if (not (deref jfirst_N75244))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N75244 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_hashMap : i64 = (jm_get_1__hI (deref l_vector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xDownloadableItem (deref l_returnVector) (DownloadableItem__new_1 (deref l_hashMap)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (DownloadItemsEntity__uget_logUtil this) (jr_concat (jr_str "Found: ") (jr_strOfLong (deref l_size))) this (jr_str "getForItem"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_returnVector)
# jsig DownloadItemsEntity__m_createTableStatement_0 i64 -> i64
fn DownloadItemsEntity__m_createTableStatement_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jgetf_CREATE_TABLE (DownloadItemsEntity__uget_sqlStrings this))) (DownloadItemsEntity__uget_tableName this)) (jgetf_START (DownloadItemsEntity__uget_sqlStrings this))) (DownloadItemData__sget_ID)) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (DownloadItemsEntity__uget_sqlTypeStrings this))) (jgetf_ID (DownloadItemsEntity__uget_basicItemData this))) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (DownloadItemsEntity__uget_sqlTypeStrings this))) (jgetf_ENABLE (EntryData__s_getInstance_0))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (DownloadItemsEntity__uget_sqlTypeStrings this))) (DownloadItemData__sget_SPECIAL_NAME)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (DownloadItemsEntity__uget_sqlTypeStrings this))) (DownloadItemData__sget_VERSION)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (DownloadItemsEntity__uget_sqlTypeStrings this))) (DownloadItemData__sget_CHANGES)) (jgetf_BLOB_NOT_NULL (DownloadItemsEntity__uget_sqlTypeStrings this))) (DownloadItemData__sget_SYSTEM)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (DownloadItemsEntity__uget_sqlTypeStrings this))) (DownloadItemData__sget_PLATFORM)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (DownloadItemsEntity__uget_sqlTypeStrings this))) (DownloadItemData__sget_LICENSE_FILE)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (DownloadItemsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hU (deref l_stringBuffer) (DownloadItemData__sget_FILE)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (DownloadItemsEntity__uget_sqlTypeStrings this))) (DownloadItemData__sget_SIZE)) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (DownloadItemsEntity__uget_sqlTypeStrings this))) (DownloadItemData__sget_VALID_TIME)) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (DownloadItemsEntity__uget_sqlTypeStrings this))) (DownloadItemData__sget_RETRIES)) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (DownloadItemsEntity__uget_sqlTypeStrings this))) (jgetf_TIMECREATED (EntryData__s_getInstance_0))) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (DownloadItemsEntity__uget_sqlTypeStrings this))) (jgetf_LASTMODIFIED (EntryData__s_getInstance_0))) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (DownloadItemsEntity__uget_sqlTypeStrings this))) (jgetf_PRIMARY_KEY (DownloadItemsEntity__uget_sqlStrings this))) (DownloadItemData__sget_ID)) (jgetf_END (DownloadItemsEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig DownloadItemsEntity__m_createTable_0 i64 -> i64
fn DownloadItemsEntity__m_createTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_createTable_1__hO this (jm_createTableStatement_0 this))
# jsig DownloadItemsEntity__m_dropTable_0 i64 -> i64
fn DownloadItemsEntity__m_dropTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_dropTable_0 this)

