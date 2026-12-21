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
# jpackage org.allbinary.business.user.modules.admin.configuration
# jclass AdminConfiguration extends Object implements AdminConfigurationInterface
# jfield AdminConfiguration logUtil commonStrings contextConfigurationInterface
global AdminConfiguration__sinit = 0:i64
# jsig AdminConfiguration__clinit -> i64
fn AdminConfiguration__clinit ()
    returning i64
    if ((deref AdminConfiguration__sinit) != 0:i64)
        return 0:i64
    AdminConfiguration__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AdminConfiguration__initFields i64 -> i64
fn AdminConfiguration__initFields (this)
    returning i64
    let this = (jI this)
    (AdminConfiguration__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdminConfiguration__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdminConfiguration__init_0 i64 -> i64
fn AdminConfiguration__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdminConfiguration__initFields this)
    (jm_putF_3__hSOS (AdminConfiguration__uget_logUtil this) (jgetf_START (AdminConfiguration__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (AdminConfiguration__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdminConfiguration__uset_contextConfigurationInterface this (jm_getInstance_1__hS (ContextConfigurationInterfaceFactory__s_getInstance_0) (AdminConfigurationData__sget_CONTEXTNAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdminConfiguration__new_0 -> i64
fn AdminConfiguration__new_0 ()
    returning i64
    (AdminConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_AdminConfiguration) (deref jsize_AdminConfiguration))
    (AdminConfiguration__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdminConfiguration__init_1 i64 i64 -> i64
fn AdminConfiguration__init_1 (this p_request)
    returning i64
    let this = (jI this)
    let p_request = (jI p_request)
    local l_request : i64 = p_request
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdminConfiguration__initFields this)
    (jm_putF_3__hSOS (AdminConfiguration__uget_logUtil this) (jgetf_START (AdminConfiguration__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (AdminConfiguration__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getFormData_1__hU this (jm_toHashMap_0 (RequestParams__new_1 (deref l_request))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdminConfiguration__new_1 i64 -> i64
fn AdminConfiguration__new_1 (p_request)
    returning i64
    let p_request = (jI p_request)
    (AdminConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_AdminConfiguration) (deref jsize_AdminConfiguration))
    (AdminConfiguration__init_1 (deref this) p_request)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdminConfiguration__init_b_1 i64 i64 -> i64
fn AdminConfiguration__init_b_1 (this p_storeHashMap)
    returning i64
    let this = (jI this)
    let p_storeHashMap = (jI p_storeHashMap)
    local l_storeHashMap : i64 = p_storeHashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdminConfiguration__initFields this)
    (jm_putF_3__hSOS (AdminConfiguration__uget_logUtil this) (jgetf_START (AdminConfiguration__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (AdminConfiguration__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getFormData_1__hO__xHashMap this (deref l_storeHashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdminConfiguration__new_b_1 i64 -> i64
fn AdminConfiguration__new_b_1 (p_storeHashMap)
    returning i64
    let p_storeHashMap = (jI p_storeHashMap)
    (AdminConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_AdminConfiguration) (deref jsize_AdminConfiguration))
    (AdminConfiguration__init_b_1 (deref this) p_storeHashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdminConfiguration__m_getFormData_1__pO__xHashMap i64 i64 -> i64
fn AdminConfiguration__m_getFormData_1__pO__xHashMap (this p_storeHashMap)
    returning i64
    let this = (jI this)
    let p_storeHashMap = (jI p_storeHashMap)
    local l_storeHashMap : i64 = p_storeHashMap
    (jm_putF_3__hSOS (AdminConfiguration__uget_logUtil this) (jgetf_START (AdminConfiguration__uget_commonStrings this)) this (jr_str "getFormData"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setContextConfigurationInterface_1__hO__xContextConfigurationInterface this (ContextConfiguration__new_1 (deref l_storeHashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdminConfiguration__m_write_0 i64 -> i64
fn AdminConfiguration__m_write_0 (this)
    returning i64
    let this = (jI this)
    local l_contextConfigurationDomDocumentMapping : i64 = (ContextConfigurationDomDocumentMapping__new_1 (jm_getContextConfigurationInterface_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_cryptFileWriter : i64 = (CryptFileWriter__new_2 (jgetf_UNCRYPTED_EXTENSION (ContextConfigurationData__s_getInstance_0)) (jgetf_ENCRYPTED_EXTENSION (ContextConfigurationData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_write_2__hUU (deref l_cryptFileWriter) (ContextConfigurationPathUtil__s_getAbPath_1__hS (AdminConfigurationData__sget_CONTEXTNAME)) (jm_toXmlDoc_0 (deref l_contextConfigurationDomDocumentMapping)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdminConfiguration__m_getContextConfigurationInterface_0 i64 -> i64
fn AdminConfiguration__m_getContextConfigurationInterface_0 (this)
    returning i64
    let this = (jI this)
    return (AdminConfiguration__uget_contextConfigurationInterface this)
# jsig AdminConfiguration__m_setContextConfigurationInterface_1__pO__xContextConfigurationInterface i64 i64 -> i64
fn AdminConfiguration__m_setContextConfigurationInterface_1__pO__xContextConfigurationInterface (this p_contextConfigurationInterface)
    returning i64
    let this = (jI this)
    let p_contextConfigurationInterface = (jI p_contextConfigurationInterface)
    local l_contextConfigurationInterface : i64 = p_contextConfigurationInterface
    (AdminConfiguration__uset_contextConfigurationInterface this (deref l_contextConfigurationInterface))
    return 0:i64

