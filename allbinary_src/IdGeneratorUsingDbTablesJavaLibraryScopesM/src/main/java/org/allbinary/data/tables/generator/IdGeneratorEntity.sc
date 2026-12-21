#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2002 AllBinary 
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
# jpackage org.allbinary.data.tables.generator
# jclass IdGeneratorEntity extends AbSqlBean implements IdGeneratorEntityInterface
# jfield IdGeneratorEntity logUtil tableName tableData NAME VALUE
global IdGeneratorEntity__sinit = 0:i64
# jsig IdGeneratorEntity__clinit -> i64
fn IdGeneratorEntity__clinit ()
    returning i64
    if ((deref IdGeneratorEntity__sinit) != 0:i64)
        return 0:i64
    IdGeneratorEntity__sinit = 1:i64
    (AbSqlBean__clinit)
    return 0:i64
# jsig IdGeneratorEntity__initFields i64 -> i64
fn IdGeneratorEntity__initFields (this)
    returning i64
    let this = (jI this)
    (IdGeneratorEntity__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (IdGeneratorEntity__uset_tableName this (jr_str "idgenerator"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (IdGeneratorEntity__uset_NAME this (jr_str "NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (IdGeneratorEntity__uset_VALUE this (jr_str "VALUE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig IdGeneratorEntity__init_0 i64 -> i64
fn IdGeneratorEntity__init_0 (this)
    returning i64
    let this = (jI this)
    (AbSqlBean__init_1 this (UserDbInitInfo__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (IdGeneratorEntity__initFields this)
    (IdGeneratorEntity__uset_tableData this (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_CREATE_TABLE (IdGeneratorEntity__uget_sqlStrings this))) (IdGeneratorEntity__uget_tableName this)) (jgetf_START (IdGeneratorEntity__uget_sqlStrings this))) (IdGeneratorEntity__uget_NAME this)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (IdGeneratorEntity__uget_sqlTypeStrings this))) (IdGeneratorEntity__uget_VALUE this)) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (IdGeneratorEntity__uget_sqlTypeStrings this))) (jgetf_PRIMARY_KEY (IdGeneratorEntity__uget_sqlStrings this))) (IdGeneratorEntity__uget_NAME this)) (jgetf_END (IdGeneratorEntity__uget_sqlStrings this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlBean__m_setTableName_1__hS this (IdGeneratorEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig IdGeneratorEntity__new_0 -> i64
fn IdGeneratorEntity__new_0 ()
    returning i64
    (IdGeneratorEntity__clinit)
    local this : i64 = (jnew (deref jcid_IdGeneratorEntity) (deref jsize_IdGeneratorEntity))
    (IdGeneratorEntity__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig IdGeneratorEntity__m_get_1__pS i64 i64 -> i64
fn IdGeneratorEntity__m_get_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    local l_keysAndValues : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_keysAndValues) (IdGeneratorEntity__uget_NAME this) (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (AbSqlBean__m_getRow_1__hO__xHashMap this (deref l_keysAndValues))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_compareTo_1__hS (jm_get_1__hS (deref l_hashMap) (IdGeneratorEntity__uget_NAME this)) (deref l_name)) != 0:i64)))
        (jthrow (Exception__new_1 (jr_str "results do not match")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_value : i64 = (jm_get_1__hS (deref l_hashMap) (IdGeneratorEntity__uget_VALUE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (Long__s_parseLong_1__hS (deref l_value))
# jsig IdGeneratorEntity__m_insert_1__pO__xBasicArrayList i64 i64 -> i64
fn IdGeneratorEntity__m_insert_1__pO__xBasicArrayList (this p_values)
    returning i64
    let this = (jI this)
    let p_values = (jI p_values)
    local l_values : i64 = p_values
    loop ()
        (AbSqlBean__m_insert_1__hO__xBasicArrayList this (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOU (IdGeneratorEntity__uget_logUtil this) (jgetf_SUCCESS (IdGeneratorEntity__uget_commonStrings this)) this (IdGeneratorEntity__uget_INSERT this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOUU (IdGeneratorEntity__uget_logUtil this) (jgetf_FAILURE (IdGeneratorEntity__uget_commonStrings this)) this (IdGeneratorEntity__uget_INSERT this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig IdGeneratorEntity__m_delete_1__pS i64 i64 -> i64
fn IdGeneratorEntity__m_delete_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    loop ()
        (AbSqlBean__m_deleteWhere_2__hSS this (IdGeneratorEntity__uget_NAME this) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (IdGeneratorEntity__uget_logUtil this) (jgetf_SUCCESS (IdGeneratorEntity__uget_commonStrings this)) this (jgetf_delete (IdGeneratorEntity__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (IdGeneratorEntity__uget_logUtil this) (jgetf_FAILURE (IdGeneratorEntity__uget_commonStrings this)) this (jgetf_delete (IdGeneratorEntity__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig IdGeneratorEntity__m_update_2__pSO__xString_Long i64 i64 i64 -> i64
fn IdGeneratorEntity__m_update_2__pSO__xString_Long (this p_name p_value)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_value = (jI p_value)
    local l_name : i64 = p_name
    local l_value : i64 = p_value
    local l_map : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_map) (IdGeneratorEntity__uget_NAME this) (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_map) (IdGeneratorEntity__uget_VALUE this) (jm_toString_0 (deref l_value)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_1__hO__xHashMap this (deref l_map))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig IdGeneratorEntity__m_update_1__pO__xHashMap i64 i64 -> i64
fn IdGeneratorEntity__m_update_1__pO__xHashMap (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (AbSqlBean__m_updateWhere_3__hSOO__xString_String_HashMap this (IdGeneratorEntity__uget_NAME this) (jm_get_1__hS (deref l_hashMap) (IdGeneratorEntity__uget_NAME this)) (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig IdGeneratorEntity__m_createTable_0 i64 -> i64
fn IdGeneratorEntity__m_createTable_0 (this)
    returning i64
    let this = (jI this)
    local l_returnStr : i64 = (AbSqlBean__m_createTable_1__hS this (IdGeneratorEntity__uget_tableData this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_returnStr)
# jsig IdGeneratorEntity__m_dropTable_0 i64 -> i64
fn IdGeneratorEntity__m_dropTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_dropTable_0 this)
# jsig IdGeneratorEntity__m_deleteWhere_2__pSS i64 i64 i64 -> i64
fn IdGeneratorEntity__m_deleteWhere_2__pSS (this p_key p_value)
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

