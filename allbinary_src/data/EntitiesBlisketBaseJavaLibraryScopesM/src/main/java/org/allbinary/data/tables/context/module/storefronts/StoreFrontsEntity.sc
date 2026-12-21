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
# jpackage org.allbinary.data.tables.context.module.storefronts
# jclass StoreFrontsEntity extends AbSqlBean implements StoreFrontsEntityInterface
# jfield StoreFrontsEntity logUtil tableName
global StoreFrontsEntity__sinit = 0:i64
# jsig StoreFrontsEntity__clinit -> i64
fn StoreFrontsEntity__clinit ()
    returning i64
    if ((deref StoreFrontsEntity__sinit) != 0:i64)
        return 0:i64
    StoreFrontsEntity__sinit = 1:i64
    (AbSqlBean__clinit)
    return 0:i64
# jsig StoreFrontsEntity__initFields i64 -> i64
fn StoreFrontsEntity__initFields (this)
    returning i64
    let this = (jI this)
    (StoreFrontsEntity__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontsEntity__uset_tableName this (jr_str "storefronts"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontsEntity__init_0 i64 -> i64
fn StoreFrontsEntity__init_0 (this)
    returning i64
    let this = (jI this)
    (AbSqlBean__init_1 this (UserDbInitInfo__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontsEntity__initFields this)
    (jm_setTableName_1__hS this (StoreFrontsEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontsEntity__new_0 -> i64
fn StoreFrontsEntity__new_0 ()
    returning i64
    (StoreFrontsEntity__clinit)
    local this : i64 = (jnew (deref jcid_StoreFrontsEntity) (deref jsize_StoreFrontsEntity))
    (StoreFrontsEntity__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreFrontsEntity__m_insert_1__pO__xBasicArrayList i64 i64 -> i64
fn StoreFrontsEntity__m_insert_1__pO__xBasicArrayList (this p_values)
    returning i64
    let this = (jI this)
    let p_values = (jI p_values)
    local l_values : i64 = p_values
    loop ()
        (AbSqlBean__m_insert_1__hO__xBasicArrayList this (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOU (StoreFrontsEntity__uget_logUtil this) (jgetf_SUCCESS (StoreFrontsEntity__uget_commonStrings this)) this (StoreFrontsEntity__uget_INSERT this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOUU (StoreFrontsEntity__uget_logUtil this) (jgetf_FAILURE (StoreFrontsEntity__uget_commonStrings this)) this (StoreFrontsEntity__uget_INSERT this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontsEntity__m_delete_1__pS i64 i64 -> i64
fn StoreFrontsEntity__m_delete_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    loop ()
        (AbSqlBean__m_deleteWhere_2__hSS this (jgetf_NAME (StoreFrontData__s_getInstance_0)) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (StoreFrontsEntity__uget_logUtil this) (jgetf_SUCCESS (StoreFrontsEntity__uget_commonStrings this)) this (jgetf_delete (StoreFrontsEntity__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StoreFrontsEntity__uget_logUtil this) (jgetf_FAILURE (StoreFrontsEntity__uget_commonStrings this)) this (jgetf_delete (StoreFrontsEntity__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontsEntity__m_getStoreFrontInterface_1__pS i64 i64 -> i64
fn StoreFrontsEntity__m_getStoreFrontInterface_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    local l_keysAndValues : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_keysAndValues) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_storeHashMap : i64 = (AbSqlBean__m_getRow_1__hO__xHashMap this (deref l_keysAndValues))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_storeHashMap) != 0:i64)))
        return (StoreFront__new_1 (deref l_storeHashMap))
    else
        return (StoreFront__new_0)
# jsig StoreFrontsEntity__m_getStoreFrontNames_0 i64 -> i64
fn StoreFrontsEntity__m_getStoreFrontNames_0 (this)
    returning i64
    let this = (jI this)
    local l_storeFrontNames : i64 = (AbSqlBean__m_getColumn_1__hS this (jgetf_NAME (StoreFrontData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_storeFrontNames)
# jsig StoreFrontsEntity__m_update_1__pO__xHashMap i64 i64 -> i64
fn StoreFrontsEntity__m_update_1__pO__xHashMap (this p_updatedValues)
    returning i64
    let this = (jI this)
    let p_updatedValues = (jI p_updatedValues)
    local l_updatedValues : i64 = p_updatedValues
    (AbSqlBean__m_updateWhere_3__hSOO__xString_String_HashMap this (jgetf_NAME (StoreFrontData__s_getInstance_0)) (jm_get_1__hS (deref l_updatedValues) (jgetf_NAME (StoreFrontData__s_getInstance_0))) (deref l_updatedValues))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontsEntity__m_createTableStatement_0 i64 -> i64
fn StoreFrontsEntity__m_createTableStatement_0 (this)
    returning i64
    let this = (jI this)
    local l_storeFrontData : i64 = (StoreFrontData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_CREATE_TABLE (StoreFrontsEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (StoreFrontsEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_START (StoreFrontsEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NAME (deref l_storeFrontData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SIXTY_CHAR_COLUMN_NOT_NULL (StoreFrontsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_HOMEHOSTNAME (deref l_storeFrontData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StoreFrontsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_HOMEHOSTNAMEPATH (deref l_storeFrontData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StoreFrontsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_HOSTNAME (deref l_storeFrontData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StoreFrontsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_HOSTNAMEPATH (deref l_storeFrontData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StoreFrontsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_TESTHOMEHOSTNAME (deref l_storeFrontData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StoreFrontsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_TESTHOMEHOSTNAMEPATH (deref l_storeFrontData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StoreFrontsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_TESTHOSTNAME (deref l_storeFrontData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StoreFrontsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_TESTHOSTNAMEPATH (deref l_storeFrontData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StoreFrontsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_IMAGEPATH (deref l_storeFrontData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StoreFrontsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_STATICPATH (deref l_storeFrontData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StoreFrontsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_CATEGORYPATH (deref l_storeFrontData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StoreFrontsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_INVENTORYCONTROL (deref l_storeFrontData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StoreFrontsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_CONFIGURATION (deref l_storeFrontData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_BLOB_NOT_NULL (StoreFrontsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SUBSTORES (deref l_storeFrontData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StoreFrontsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_TAGLOCATION (deref l_storeFrontData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StoreFrontsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_PACKAGELOCATION (deref l_storeFrontData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StoreFrontsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_FTP (deref l_storeFrontData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StoreFrontsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_FTPPATH (deref l_storeFrontData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StoreFrontsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_FTPUSERNAME (deref l_storeFrontData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StoreFrontsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_FTPPASSWORD (deref l_storeFrontData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StoreFrontsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_TESTFTP (deref l_storeFrontData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StoreFrontsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_TESTFTPPATH (deref l_storeFrontData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StoreFrontsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_TESTFTPUSERNAME (deref l_storeFrontData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StoreFrontsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_TESTFTPPASSWORD (deref l_storeFrontData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (StoreFrontsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_TIMECREATED (EntryData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (StoreFrontsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_LASTMODIFIED (jm_getInstance_0 (EntryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (StoreFrontsEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_PRIMARY_KEY (StoreFrontsEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NAME (deref l_storeFrontData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_END (StoreFrontsEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig StoreFrontsEntity__m_createTable_0 i64 -> i64
fn StoreFrontsEntity__m_createTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_createTable_1__hO this (jm_createTableStatement_0 this))
# jsig StoreFrontsEntity__m_dropTable_0 i64 -> i64
fn StoreFrontsEntity__m_dropTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_dropTable_0 this)

