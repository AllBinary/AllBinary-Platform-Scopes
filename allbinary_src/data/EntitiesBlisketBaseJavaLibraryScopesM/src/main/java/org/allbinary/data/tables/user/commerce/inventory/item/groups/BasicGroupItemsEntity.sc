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
# jpackage org.allbinary.data.tables.user.commerce.inventory.item.groups
# jclass BasicGroupItemsEntity extends AbSqlBean implements BasicGroupItemsEntityInterface
# jfield BasicGroupItemsEntity logUtil basicItemData tableName
global BasicGroupItemsEntity__sinit = 0:i64
# jsig BasicGroupItemsEntity__clinit -> i64
fn BasicGroupItemsEntity__clinit ()
    returning i64
    if ((deref BasicGroupItemsEntity__sinit) != 0:i64)
        return 0:i64
    BasicGroupItemsEntity__sinit = 1:i64
    (AbSqlBean__clinit)
    return 0:i64
# jsig BasicGroupItemsEntity__initFields i64 -> i64
fn BasicGroupItemsEntity__initFields (this)
    returning i64
    let this = (jI this)
    (BasicGroupItemsEntity__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupItemsEntity__uset_basicItemData this (BasicItemData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupItemsEntity__uset_tableName this (jr_str "basicgroupeditems"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGroupItemsEntity__init_0 i64 -> i64
fn BasicGroupItemsEntity__init_0 (this)
    returning i64
    let this = (jI this)
    (AbSqlBean__init_1 this (InventoryDbInitInfo__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupItemsEntity__initFields this)
    (jm_setTableName_1__hS this (BasicGroupItemsEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGroupItemsEntity__new_0 -> i64
fn BasicGroupItemsEntity__new_0 ()
    returning i64
    (BasicGroupItemsEntity__clinit)
    local this : i64 = (jnew (deref jcid_BasicGroupItemsEntity) (deref jsize_BasicGroupItemsEntity))
    (BasicGroupItemsEntity__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicGroupItemsEntity__m_insert_1__pO__xBasicArrayList i64 i64 -> i64
fn BasicGroupItemsEntity__m_insert_1__pO__xBasicArrayList (this p_values)
    returning i64
    let this = (jI this)
    let p_values = (jI p_values)
    local l_values : i64 = p_values
    loop ()
        (AbSqlBean__m_insert_1__hO__xBasicArrayList this (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOU (BasicGroupItemsEntity__uget_logUtil this) (jgetf_SUCCESS (BasicGroupItemsEntity__uget_commonStrings this)) this (BasicGroupItemsEntity__uget_INSERT this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOUU (BasicGroupItemsEntity__uget_logUtil this) (jgetf_FAILURE (BasicGroupItemsEntity__uget_commonStrings this)) this (BasicGroupItemsEntity__uget_INSERT this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGroupItemsEntity__m_delete_1__pS i64 i64 -> i64
fn BasicGroupItemsEntity__m_delete_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    loop ()
        (AbSqlBean__m_deleteWhere_2__hSS this (jgetf_ID (BasicGroupItemsEntity__uget_basicItemData this)) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (BasicGroupItemsEntity__uget_logUtil this) (jgetf_SUCCESS (BasicGroupItemsEntity__uget_commonStrings this)) this (jgetf_delete (BasicGroupItemsEntity__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BasicGroupItemsEntity__uget_logUtil this) (jgetf_FAILURE (BasicGroupItemsEntity__uget_commonStrings this)) this (jgetf_delete (BasicGroupItemsEntity__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGroupItemsEntity__m_createTableStatement_0 i64 -> i64
fn BasicGroupItemsEntity__m_createTableStatement_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jgetf_CREATE_TABLE (BasicGroupItemsEntity__uget_sqlStrings this))) (BasicGroupItemsEntity__uget_tableName this)) (jgetf_START (BasicGroupItemsEntity__uget_sqlStrings this))) (jgetf_ID (BasicGroupItemsEntity__uget_basicItemData this))) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (BasicGroupItemsEntity__uget_sqlTypeStrings this))) (BasicGroupItemData__sget_ITEM_ONE)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (BasicGroupItemsEntity__uget_sqlTypeStrings this))) (BasicGroupItemData__sget_ITEM_TWO)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (BasicGroupItemsEntity__uget_sqlTypeStrings this))) (BasicGroupItemData__sget_ITEM_THREE)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (BasicGroupItemsEntity__uget_sqlTypeStrings this))) (BasicGroupItemData__sget_ITEM_FOUR)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (BasicGroupItemsEntity__uget_sqlTypeStrings this))) (BasicGroupItemData__sget_ITEM_FIVE)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (BasicGroupItemsEntity__uget_sqlTypeStrings this))) (BasicGroupItemData__sget_ITEM_SIX)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (BasicGroupItemsEntity__uget_sqlTypeStrings this))) (BasicGroupItemData__sget_ITEM_SEVEN)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (BasicGroupItemsEntity__uget_sqlTypeStrings this))) (BasicGroupItemData__sget_ITEM_EIGHT)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (BasicGroupItemsEntity__uget_sqlTypeStrings this))) (BasicGroupItemData__sget_ITEM_NINE)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (BasicGroupItemsEntity__uget_sqlTypeStrings this))) (BasicGroupItemData__sget_ITEM_TEN)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (BasicGroupItemsEntity__uget_sqlTypeStrings this))) (jgetf_TIMECREATED (EntryData__s_getInstance_0))) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (BasicGroupItemsEntity__uget_sqlTypeStrings this))) (jgetf_LASTMODIFIED (EntryData__s_getInstance_0))) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (BasicGroupItemsEntity__uget_sqlTypeStrings this))) (jgetf_PRIMARY_KEY (BasicGroupItemsEntity__uget_sqlStrings this))) (jgetf_ID (BasicGroupItemsEntity__uget_basicItemData this))) (jgetf_END (BasicGroupItemsEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig BasicGroupItemsEntity__m_createTable_0 i64 -> i64
fn BasicGroupItemsEntity__m_createTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_createTable_1__hO this (jm_createTableStatement_0 this))
# jsig BasicGroupItemsEntity__m_update_1__pO__xHashMap i64 i64 -> i64
fn BasicGroupItemsEntity__m_update_1__pO__xHashMap (this p_updatedValues)
    returning i64
    let this = (jI this)
    let p_updatedValues = (jI p_updatedValues)
    local l_updatedValues : i64 = p_updatedValues
    (AbSqlBean__m_updateWhere_3__hSOO__xString_String_HashMap this (jgetf_ID (BasicGroupItemsEntity__uget_basicItemData this)) (jm_get_1__hS (deref l_updatedValues) (jgetf_ID (BasicGroupItemsEntity__uget_basicItemData this))) (deref l_updatedValues))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGroupItemsEntity__m_dropTable_0 i64 -> i64
fn BasicGroupItemsEntity__m_dropTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_dropTable_0 this)

