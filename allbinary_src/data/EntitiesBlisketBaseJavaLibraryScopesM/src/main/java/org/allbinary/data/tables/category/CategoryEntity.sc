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
# jpackage org.allbinary.data.tables.category
# jclass CategoryEntity extends AbSqlBean implements CategoryEntityInterface
# jfield CategoryEntity logUtil tableName
global CategoryEntity__sinit = 0:i64
# jsig CategoryEntity__clinit -> i64
fn CategoryEntity__clinit ()
    returning i64
    if ((deref CategoryEntity__sinit) != 0:i64)
        return 0:i64
    CategoryEntity__sinit = 1:i64
    (AbSqlBean__clinit)
    return 0:i64
# jsig CategoryEntity__initFields i64 -> i64
fn CategoryEntity__initFields (this)
    returning i64
    let this = (jI this)
    (CategoryEntity__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryEntity__uset_tableName this (jr_str "categories"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryEntity__init_1 i64 i64 -> i64
fn CategoryEntity__init_1 (this p_categoryFactoryInterface)
    returning i64
    let this = (jI this)
    let p_categoryFactoryInterface = (jI p_categoryFactoryInterface)
    local l_categoryFactoryInterface : i64 = p_categoryFactoryInterface
    (AbSqlBean__init_1 this (InventoryDbInitInfo__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryEntity__initFields this)
    (jm_setTableName_1__hS this (CategoryEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryEntity__new_1 i64 -> i64
fn CategoryEntity__new_1 (p_categoryFactoryInterface)
    returning i64
    let p_categoryFactoryInterface = (jI p_categoryFactoryInterface)
    (CategoryEntity__clinit)
    local this : i64 = (jnew (deref jcid_CategoryEntity) (deref jsize_CategoryEntity))
    (CategoryEntity__init_1 (deref this) p_categoryFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CategoryEntity__init_0 i64 -> i64
fn CategoryEntity__init_0 (this)
    returning i64
    let this = (jI this)
    (AbSqlBean__init_1 this (InventoryDbInitInfo__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryEntity__initFields this)
    (jm_setTableName_1__hS this (CategoryEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryEntity__new_0 -> i64
fn CategoryEntity__new_0 ()
    returning i64
    (CategoryEntity__clinit)
    local this : i64 = (jnew (deref jcid_CategoryEntity) (deref jsize_CategoryEntity))
    (CategoryEntity__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CategoryEntity__m_insert_1__pO__xCategory i64 i64 -> i64
fn CategoryEntity__m_insert_1__pO__xCategory (this p_category)
    returning i64
    let this = (jI this)
    let p_category = (jI p_category)
    local l_category : i64 = p_category
    loop ()
        local l_categoryVector : i64 = (jm_toVector_0 (deref l_category))
        if ((deref jexc) != 0:i64)
            break;
        local l_values : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hU (deref l_values) (jm_get_1__hI (deref l_categoryVector) 0:i64))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hU (deref l_values) (jm_get_1__hI (deref l_categoryVector) 1:i64))
        if ((deref jexc) != 0:i64)
            break;
        (AbSqlBean__m_insert_1__hO__xBasicArrayList this (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOU (CategoryEntity__uget_logUtil this) (jgetf_SUCCESS (CategoryEntity__uget_commonStrings this)) this (CategoryEntity__uget_INSERT this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOUU (CategoryEntity__uget_logUtil this) (jgetf_FAILURE (CategoryEntity__uget_commonStrings this)) this (CategoryEntity__uget_INSERT this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryEntity__m_delete_1__pS i64 i64 -> i64
fn CategoryEntity__m_delete_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    loop ()
        (AbSqlBean__m_deleteWhere_2__hSS this (jgetf_NAME (CategoryData__s_getInstance_0)) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (CategoryEntity__uget_logUtil this) (jgetf_SUCCESS (CategoryEntity__uget_commonStrings this)) this (jgetf_delete (CategoryEntity__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CategoryEntity__uget_logUtil this) (jgetf_FAILURE (CategoryEntity__uget_commonStrings this)) this (jgetf_delete (CategoryEntity__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryEntity__m_createTableStatement_0 i64 -> i64
fn CategoryEntity__m_createTableStatement_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_CREATE_TABLE (CategoryEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (CategoryEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_START (CategoryEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NAME (CategoryData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (CategoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_LEVEL (CategoryData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (CategoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_PRIMARY_KEY (CategoryEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NAME (CategoryData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_END (CategoryEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig CategoryEntity__m_createTable_0 i64 -> i64
fn CategoryEntity__m_createTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_createTable_1__hO this (jm_createTableStatement_0 this))
# jsig CategoryEntity__m_update_1__pO__xHashMap i64 i64 -> i64
fn CategoryEntity__m_update_1__pO__xHashMap (this p_updatedValues)
    returning i64
    let this = (jI this)
    let p_updatedValues = (jI p_updatedValues)
    local l_updatedValues : i64 = p_updatedValues
    (AbSqlBean__m_updateWhere_3__hSOO__xString_String_HashMap this (jgetf_NAME (CategoryData__s_getInstance_0)) (jm_get_1__hS (deref l_updatedValues) (jgetf_NAME (CategoryData__s_getInstance_0))) (deref l_updatedValues))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryEntity__m_dropTable_0 i64 -> i64
fn CategoryEntity__m_dropTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_dropTable_0 this)
# jsig CategoryEntity__m_insert_1__pO__xBasicArrayList i64 i64 -> i64
fn CategoryEntity__m_insert_1__pO__xBasicArrayList (this p_values)
    returning i64
    let this = (jI this)
    let p_values = (jI p_values)
    local l_values : i64 = p_values
    (AbSqlBean__m_insert_1__hO__xBasicArrayList this (deref l_values))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

