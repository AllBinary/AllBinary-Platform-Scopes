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
# jpackage org.allbinary.data.tables.user.commerce.inventory.item
# jclass InventoryEntity extends AbSqlBean implements InventoryEntityInterface
# jfield InventoryEntity logUtil basicItemData tableName
global InventoryEntity__sinit = 0:i64
# jsig InventoryEntity__clinit -> i64
fn InventoryEntity__clinit ()
    returning i64
    if ((deref InventoryEntity__sinit) != 0:i64)
        return 0:i64
    InventoryEntity__sinit = 1:i64
    (AbSqlBean__clinit)
    return 0:i64
# jsig InventoryEntity__initFields i64 -> i64
fn InventoryEntity__initFields (this)
    returning i64
    let this = (jI this)
    (InventoryEntity__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryEntity__uset_basicItemData this (BasicItemData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryEntity__uset_tableName this (jr_str "basicinventory"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryEntity__init_0 i64 -> i64
fn InventoryEntity__init_0 (this)
    returning i64
    let this = (jI this)
    (AbSqlBean__init_1 this (InventoryDbInitInfo__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryEntity__initFields this)
    (jm_setTableName_1__hS this (InventoryEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryEntity__new_0 -> i64
fn InventoryEntity__new_0 ()
    returning i64
    (InventoryEntity__clinit)
    local this : i64 = (jnew (deref jcid_InventoryEntity) (deref jsize_InventoryEntity))
    (InventoryEntity__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InventoryEntity__m_insert_1__pO__xBasicArrayList i64 i64 -> i64
fn InventoryEntity__m_insert_1__pO__xBasicArrayList (this p_values)
    returning i64
    let this = (jI this)
    let p_values = (jI p_values)
    local l_values : i64 = p_values
    loop ()
        (AbSqlBean__m_insert_1__hO__xBasicArrayList this (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOU (InventoryEntity__uget_logUtil this) (jgetf_SUCCESS (InventoryEntity__uget_commonStrings this)) this (InventoryEntity__uget_INSERT this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOUU (InventoryEntity__uget_logUtil this) (jgetf_FAILURE (InventoryEntity__uget_commonStrings this)) this (InventoryEntity__uget_INSERT this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryEntity__m_delete_1__pS i64 i64 -> i64
fn InventoryEntity__m_delete_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    loop ()
        (AbSqlBean__m_deleteWhere_2__hSS this (jgetf_ID (InventoryEntity__uget_basicItemData this)) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (InventoryEntity__uget_logUtil this) (jgetf_SUCCESS (InventoryEntity__uget_commonStrings this)) this (jgetf_delete (InventoryEntity__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (InventoryEntity__uget_logUtil this) (jgetf_FAILURE (InventoryEntity__uget_commonStrings this)) this (jgetf_delete (InventoryEntity__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryEntity__m_getItems_1__pO__xStoreFrontInterface i64 i64 -> i64
fn InventoryEntity__m_getItems_1__pO__xStoreFrontInterface (this p_storeFrontInterface)
    returning i64
    let this = (jI this)
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    local l_storeFrontInterface : i64 = p_storeFrontInterface
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (InventoryEntity__uget_logUtil this) (jr_concat (jr_str "Getting Items For: ") (jm_getName_0 (deref l_storeFrontInterface))) this (jr_str "getItems"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_itemVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keysAndValues : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_itemHashMapVector : i64 = (AbSqlBean__m_getRows_1__hO__xHashMap this (deref l_keysAndValues))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_itemHashMapVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N76006 : bool = true
    loop ()
        if (not (deref jfirst_N76006))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N76006 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        local l_itemHashMap : i64 = (jm_get_1__hI (deref l_itemHashMapVector) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_itemHashMap) != 0:i64)))
            local l_category : i64 = (jm_get_1__hU (deref l_itemHashMap) (jgetf_CATEGORY (InventoryEntity__uget_basicItemData this)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jt (jnot (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_category)))) and (jt (jm_startsWith_1__hS (deref l_category) (jm_getCategoryPath_0 (deref l_storeFrontInterface)))))))
                (jm_add_1__hO__xBasicItem (deref l_itemVector) (BasicItem__new_1 (deref l_itemHashMap)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_itemVector)
# jsig InventoryEntity__m_getItem_1__pS i64 i64 -> i64
fn InventoryEntity__m_getItem_1__pS (this p_id)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    local l_id : i64 = p_id
    local l_keysAndValues : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_keysAndValues) (jgetf_ID (InventoryEntity__uget_basicItemData this)) (deref l_id))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_itemHashMap : i64 = (AbSqlBean__m_getRow_1__hO__xHashMap this (deref l_keysAndValues))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_itemHashMap) != 0:i64)))
        return (BasicItem__new_1 (deref l_itemHashMap))
    else
        return 0:i64
# jsig InventoryEntity__m_getWeight_1__pS i64 i64 -> i64
fn InventoryEntity__m_getWeight_1__pS (this p_id)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    local l_id : i64 = p_id
    return (AbSqlBean__m_getField_3__hSSS this (jgetf_ID (InventoryEntity__uget_basicItemData this)) (deref l_id) (jgetf_WEIGHT (InventoryEntity__uget_basicItemData this)))
# jsig InventoryEntity__m_createTableStatement_0 i64 -> i64
fn InventoryEntity__m_createTableStatement_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_CREATE_TABLE (InventoryEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (InventoryEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_START (InventoryEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_ID (InventoryEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (InventoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NUMBER (InventoryEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (InventoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_INBASKETS (InventoryEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (InventoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_WEIGHT (InventoryEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " VARCHAR(20) NOT NULL,"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_ENABLE (EntryData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (InventoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEWORUSED (InventoryEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (InventoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SUMMARY (InventoryEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (InventoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_DISTRIBUTOR (InventoryEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (InventoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_IDUSEDBYDISTRIBUTOR (InventoryEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (InventoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_PRODUCEDBY (InventoryEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (InventoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_PRODUCTIONDATE (InventoryEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (InventoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_STARTPRODUCTIONDATE (InventoryEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (InventoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_DESCRIPTION (InventoryEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_BLOB_NOT_NULL (InventoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_KEYWORDS (InventoryEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (InventoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (jgetf_CATEGORY (InventoryEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (InventoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_TYPE (InventoryEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (InventoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SMALLIMAGE (InventoryEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (InventoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MEDIUMIMAGE (InventoryEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (InventoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_LARGEIMAGE (InventoryEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (InventoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_LASTMODIFIED (EntryData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (InventoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_TIMECREATED (EntryData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (InventoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_PRICE (InventoryEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " VARCHAR(20) NOT NULL,"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMENT (InventoryEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_BLOB_NOT_NULL (InventoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_CUSTOMS (InventoryEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (InventoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_DOWNLOADS (InventoryEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (InventoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_GROUPS (InventoryEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (InventoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_OPTIONS (InventoryEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (InventoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_PERMISSIONS (InventoryEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (InventoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPECIALS (InventoryEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (InventoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_PRIMARY_KEY (InventoryEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_ID (InventoryEntity__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_END (InventoryEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig InventoryEntity__m_createTable_0 i64 -> i64
fn InventoryEntity__m_createTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_createTable_1__hO this (jm_createTableStatement_0 this))
# jsig InventoryEntity__m_update_1__pO__xHashMap i64 i64 -> i64
fn InventoryEntity__m_update_1__pO__xHashMap (this p_updatedValues)
    returning i64
    let this = (jI this)
    let p_updatedValues = (jI p_updatedValues)
    local l_updatedValues : i64 = p_updatedValues
    (AbSqlBean__m_updateWhere_3__hSOO__xString_String_HashMap this (jgetf_ID (InventoryEntity__uget_basicItemData this)) (jm_get_1__hS (deref l_updatedValues) (jgetf_ID (InventoryEntity__uget_basicItemData this))) (deref l_updatedValues))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryEntity__m_dropTable_0 i64 -> i64
fn InventoryEntity__m_dropTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_dropTable_0 this)
# jsig InventoryEntity__m_deleteWhere_2__pSS i64 i64 i64 -> i64
fn InventoryEntity__m_deleteWhere_2__pSS (this p_key p_value)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    let p_value = (jI p_value)
    local l_key : i64 = p_key
    local l_value : i64 = p_value
    (AbSqlBean__m_deleteWhere_2__hSS this (deref l_key) (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

