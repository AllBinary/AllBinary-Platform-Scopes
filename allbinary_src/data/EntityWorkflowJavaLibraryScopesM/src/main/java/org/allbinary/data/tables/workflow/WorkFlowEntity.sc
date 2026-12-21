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
# jpackage org.allbinary.data.tables.workflow
# jclass WorkFlowEntity extends AbSqlBean implements WorkFlowEntityInterface
# jfield WorkFlowEntity logUtil abeClientInformation tableName METHOD_GET METHOD_UPDATE
global WorkFlowEntity__sinit = 0:i64
# jsig WorkFlowEntity__clinit -> i64
fn WorkFlowEntity__clinit ()
    returning i64
    if ((deref WorkFlowEntity__sinit) != 0:i64)
        return 0:i64
    WorkFlowEntity__sinit = 1:i64
    (AbSqlBean__clinit)
    return 0:i64
# jsig WorkFlowEntity__initFields i64 -> i64
fn WorkFlowEntity__initFields (this)
    returning i64
    let this = (jI this)
    (WorkFlowEntity__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkFlowEntity__uset_abeClientInformation this (ServiceClientInformationInterfaceFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkFlowEntity__uset_tableName this (jr_str "workflows"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkFlowEntity__uset_METHOD_GET this (jr_str "get()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkFlowEntity__uset_METHOD_UPDATE this (jr_str "update"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkFlowEntity__init_0 i64 -> i64
fn WorkFlowEntity__init_0 (this)
    returning i64
    let this = (jI this)
    (AbSqlBean__init_1 this (UserDbInitInfo__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WorkFlowEntity__initFields this)
    (jm_setTableName_1__hS this (WorkFlowEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkFlowEntity__new_0 -> i64
fn WorkFlowEntity__new_0 ()
    returning i64
    (WorkFlowEntity__clinit)
    local this : i64 = (jnew (deref jcid_WorkFlowEntity) (deref jsize_WorkFlowEntity))
    (WorkFlowEntity__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WorkFlowEntity__m_insert_1__pO__xBasicArrayList i64 i64 -> i64
fn WorkFlowEntity__m_insert_1__pO__xBasicArrayList (this p_values)
    returning i64
    let this = (jI this)
    let p_values = (jI p_values)
    local l_values : i64 = p_values
    loop ()
        (AbSqlBean__m_insert_1__hO__xBasicArrayList this (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOU (WorkFlowEntity__uget_logUtil this) (jgetf_SUCCESS (WorkFlowEntity__uget_commonStrings this)) this (WorkFlowEntity__uget_INSERT this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOUU (WorkFlowEntity__uget_logUtil this) (jgetf_FAILURE (WorkFlowEntity__uget_commonStrings this)) this (WorkFlowEntity__uget_INSERT this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkFlowEntity__m_delete_2__pSS i64 i64 i64 -> i64
fn WorkFlowEntity__m_delete_2__pSS (this p_name p_storeName)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_storeName = (jI p_storeName)
    local l_name : i64 = p_name
    local l_storeName : i64 = p_storeName
    loop ()
        local l_keysAndValues : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_keysAndValues) (jgetf_NAME (WorkFlowData__s_getInstance_0)) (deref l_name))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_keysAndValues) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (deref l_storeName))
        if ((deref jexc) != 0:i64)
            break;
        (AbSqlBean__m_deleteWhere_1__hO__xHashMap this (deref l_keysAndValues))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (WorkFlowEntity__uget_logUtil this) (jgetf_SUCCESS (WorkFlowEntity__uget_commonStrings this)) this (jgetf_delete (WorkFlowEntity__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (WorkFlowEntity__uget_logUtil this) (jgetf_FAILURE (WorkFlowEntity__uget_commonStrings this)) this (jgetf_delete (WorkFlowEntity__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkFlowEntity__m_get_2__pSS i64 i64 i64 -> i64
fn WorkFlowEntity__m_get_2__pSS (this p_name p_storeName)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_storeName = (jI p_storeName)
    local l_name : i64 = p_name
    local l_storeName : i64 = p_storeName
    loop ()
        local l_keysAndValues : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_keysAndValues) (jgetf_NAME (WorkFlowData__s_getInstance_0)) (deref l_name))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_keysAndValues) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (deref l_storeName))
        if ((deref jexc) != 0:i64)
            break;
        local l_hashMap : i64 = (AbSqlBean__m_getRow_1__hO__xHashMap this (deref l_keysAndValues))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_getInstance_2__hOO (DbWorkFlowFactory__s_getInstance_0) (WorkFlowEntity__uget_abeClientInformation this) (deref l_hashMap))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (WorkFlowEntity__uget_logUtil this) (jgetf_FAILURE (WorkFlowEntity__uget_commonStrings this)) this (WorkFlowEntity__uget_METHOD_GET this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (WorkFlowEntity__uget_logUtil this) (jgetf_FAILURE (WorkFlowEntity__uget_commonStrings this)) this (WorkFlowEntity__uget_METHOD_GET this) (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            (jthrow (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkFlowEntity__m_get_1__pS i64 i64 -> i64
fn WorkFlowEntity__m_get_1__pS (this p_storeName)
    returning i64
    let this = (jI this)
    let p_storeName = (jI p_storeName)
    local l_storeName : i64 = p_storeName
    loop ()
        local l_workFlowsVector : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_keysAndValues : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_keysAndValues) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (deref l_storeName))
        if ((deref jexc) != 0:i64)
            break;
        local l_hashMapVector : i64 = (AbSqlBean__m_getRows_1__hO__xHashMap this (deref l_keysAndValues))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 (deref l_hashMapVector))
        if ((deref jexc) != 0:i64)
            break;
        local l_i : i64 = 0:i64
        local jfirst_N75882 : bool = true
        loop ()
            if (not (deref jfirst_N75882))
                l_i = (ji ((deref l_i) + 1:i64))
                _;
            jfirst_N75882 = false
            if (not (jt (jb ((deref l_i) < (deref l_size)))))
                break;
            local l_workFlowHashMap : i64 = (jm_get_1__hI (deref l_hashMapVector) (deref l_i))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_workFlowHashMap) != 0:i64)))
                (jm_add_1__hU (deref l_workFlowsVector) (jm_getInstance_2__hOO__xAbeClientInformationInterface_HashMap (DbWorkFlowFactory__s_getInstance_0) (WorkFlowEntity__uget_abeClientInformation this) (deref l_workFlowHashMap)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_workFlowsVector)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (WorkFlowEntity__uget_logUtil this) (jgetf_FAILURE (WorkFlowEntity__uget_commonStrings this)) this (WorkFlowEntity__uget_METHOD_GET this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkFlowEntity__m_update_1__pO__xHashMap i64 i64 -> i64
fn WorkFlowEntity__m_update_1__pO__xHashMap (this p_updatedValues)
    returning i64
    let this = (jI this)
    let p_updatedValues = (jI p_updatedValues)
    local l_updatedValues : i64 = p_updatedValues
    loop ()
        local l_wherekeysAndValues : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSO__xString_String (deref l_wherekeysAndValues) (jgetf_NAME (WorkFlowData__s_getInstance_0)) (jm_get_1__hS (deref l_updatedValues) (jgetf_NAME (WorkFlowData__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSO__xString_String (deref l_wherekeysAndValues) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (jm_get_1__hS (deref l_updatedValues) (jgetf_NAME (StoreFrontData__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            break;
        (AbSqlBean__m_updateWhere_2__hOO__xHashMap_HashMap this (deref l_wherekeysAndValues) (deref l_updatedValues))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (WorkFlowEntity__uget_logUtil this) (jgetf_FAILURE (WorkFlowEntity__uget_commonStrings this)) this (WorkFlowEntity__uget_METHOD_UPDATE this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WorkFlowEntity__m_createTableStatement_0 i64 -> i64
fn WorkFlowEntity__m_createTableStatement_0 (this)
    returning i64
    let this = (jI this)
    local l_workFlowData : i64 = (WorkFlowData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jgetf_CREATE_TABLE (WorkFlowEntity__uget_sqlStrings this))) (WorkFlowEntity__uget_tableName this)) (jgetf_START (WorkFlowEntity__uget_sqlStrings this))) (jgetf_NAME (deref l_workFlowData))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (WorkFlowEntity__uget_sqlTypeStrings this))) (jgetf_NAME (StoreFrontData__s_getInstance_0))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (WorkFlowEntity__uget_sqlTypeStrings this))) (DynamicObjectData__sget_NAME)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (WorkFlowEntity__uget_sqlTypeStrings this))) (jgetf_DATA (deref l_workFlowData))) (jgetf_BLOB_NOT_NULL (WorkFlowEntity__uget_sqlTypeStrings this))) (jgetf_TIMECREATED (EntryData__s_getInstance_0))) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (WorkFlowEntity__uget_sqlTypeStrings this))) (jgetf_LASTMODIFIED (EntryData__s_getInstance_0))) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (WorkFlowEntity__uget_sqlTypeStrings this))) (jgetf_PRIMARY_KEY (WorkFlowEntity__uget_sqlStrings this))) (jgetf_NAME (deref l_workFlowData))) (jgetf_END (WorkFlowEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig WorkFlowEntity__m_createTable_0 i64 -> i64
fn WorkFlowEntity__m_createTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_createTable_1__hO this (jm_createTableStatement_0 this))
# jsig WorkFlowEntity__m_dropTable_0 i64 -> i64
fn WorkFlowEntity__m_dropTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_dropTable_0 this)

