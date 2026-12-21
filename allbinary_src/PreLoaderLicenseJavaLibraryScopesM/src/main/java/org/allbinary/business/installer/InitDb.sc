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
# jpackage org.allbinary.business.installer
# jclass InitDb extends Object
# jfield InitDb anyType METHOD_CALL_GET_HOST_NAME METHOD_CALL_ADD_USERS METHOD_CALL_ADD_DATABASES METHOD_CALL_ADD_TABLES METHOD_CALL_TEMP_MAIN_PATH METHOD_CALL_MAIN_PATH
global InitDb__sinit = 0:i64
# jsig InitDb__clinit -> i64
fn InitDb__clinit ()
    returning i64
    if ((deref InitDb__sinit) != 0:i64)
        return 0:i64
    InitDb__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InitDb__initFields i64 -> i64
fn InitDb__initFields (this)
    returning i64
    let this = (jI this)
    (InitDb__uset_METHOD_CALL_GET_HOST_NAME this (jr_str "getHostName"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitDb__uset_METHOD_CALL_ADD_USERS this (jr_str "addUsers"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitDb__uset_METHOD_CALL_ADD_DATABASES this (jr_str "addDatabases"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitDb__uset_METHOD_CALL_ADD_TABLES this (jr_str "addTables"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitDb__uset_METHOD_CALL_TEMP_MAIN_PATH this (jr_str "useTemporaryMainPath"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitDb__uset_METHOD_CALL_MAIN_PATH this (jr_str "useNormalMainPath"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitDb__init_0 i64 -> i64
fn InitDb__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitDb__initFields this)
    return 0:i64
# jsig InitDb__new_0 -> i64
fn InitDb__new_0 ()
    returning i64
    (InitDb__clinit)
    local this : i64 = (jnew (deref jcid_InitDb) (deref jsize_InitDb))
    (InitDb__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InitDb__init_1 i64 i64 -> i64
fn InitDb__init_1 (this p_dbConnectionInfo)
    returning i64
    let this = (jI this)
    let p_dbConnectionInfo = (jI p_dbConnectionInfo)
    local l_dbConnectionInfo : i64 = p_dbConnectionInfo
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitDb__initFields this)
    return 0:i64
# jsig InitDb__new_1 i64 -> i64
fn InitDb__new_1 (p_dbConnectionInfo)
    returning i64
    let p_dbConnectionInfo = (jI p_dbConnectionInfo)
    (InitDb__clinit)
    local this : i64 = (jnew (deref jcid_InitDb) (deref jsize_InitDb))
    (InitDb__init_1 (deref this) p_dbConnectionInfo)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InitDb__m_setHelper_1__pO__xAny i64 i64 -> i64
fn InitDb__m_setHelper_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (InitDb__uset_anyType this (deref l_anyType))
    return 0:i64
# jsig InitDb__m_getHelper_0 i64 -> i64
fn InitDb__m_getHelper_0 (this)
    returning i64
    let this = (jI this)
    return (InitDb__uget_anyType this)
# jsig InitDb__m_getHostName_0 i64 -> i64
fn InitDb__m_getHostName_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_dynamicClass : i64 = (jr_classNameOf (InitDb__uget_anyType this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_dynamicClass) (InitDb__uget_METHOD_CALL_GET_HOST_NAME this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hON (deref l_method) (InitDb__uget_anyType this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitDb__m_addUsers_0 i64 -> i64
fn InitDb__m_addUsers_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_dynamicClass : i64 = (jr_classNameOf (InitDb__uget_anyType this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_dynamicClass) (InitDb__uget_METHOD_CALL_ADD_USERS this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hON (deref l_method) (InitDb__uget_anyType this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (jm_booleanValue_0 (deref l_result))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitDb__m_addDatabases_0 i64 -> i64
fn InitDb__m_addDatabases_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_dynamicClass : i64 = (jr_classNameOf (InitDb__uget_anyType this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_dynamicClass) (InitDb__uget_METHOD_CALL_ADD_DATABASES this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hON (deref l_method) (InitDb__uget_anyType this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (jm_booleanValue_0 (deref l_result))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitDb__m_addTables_0 i64 -> i64
fn InitDb__m_addTables_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_dynamicClass : i64 = (jr_classNameOf (InitDb__uget_anyType this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_dynamicClass) (InitDb__uget_METHOD_CALL_ADD_TABLES this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hON (deref l_method) (InitDb__uget_anyType this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (jm_booleanValue_0 (deref l_result))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitDb__m_useTemporaryMainPath_0 i64 -> i64
fn InitDb__m_useTemporaryMainPath_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_dynamicClass : i64 = (jr_classNameOf (InitDb__uget_anyType this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_dynamicClass) (InitDb__uget_METHOD_CALL_TEMP_MAIN_PATH this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hON (deref l_method) (InitDb__uget_anyType this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (jm_booleanValue_0 (deref l_result))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InitDb__m_useNormalMainPath_0 i64 -> i64
fn InitDb__m_useNormalMainPath_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_dynamicClass : i64 = (jr_classNameOf (InitDb__uget_anyType this))
        if ((deref jexc) != 0:i64)
            break;
        local l_method : i64 = (jm_getMethod_2__hSN (deref l_dynamicClass) (InitDb__uget_METHOD_CALL_MAIN_PATH this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_invoke_2__hON (deref l_method) (InitDb__uget_anyType this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        return (jm_booleanValue_0 (deref l_result))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

