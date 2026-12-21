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
# jpackage org.allbinary.business.context.configuration
# jclass ContextConfigurationInterfaceFactory extends Object
global ContextConfigurationInterfaceFactory__sinit = 0:i64
global ContextConfigurationInterfaceFactory__sv_instance = 0:i64
# jsig ContextConfigurationInterfaceFactory__sget_instance -> i64
fn ContextConfigurationInterfaceFactory__sget_instance ()
    returning i64
    (ContextConfigurationInterfaceFactory__clinit)
    return (deref ContextConfigurationInterfaceFactory__sv_instance)
# jsig ContextConfigurationInterfaceFactory__sset_instance i64 -> i64
fn ContextConfigurationInterfaceFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (ContextConfigurationInterfaceFactory__clinit)
    ContextConfigurationInterfaceFactory__sv_instance = v
    return v
# jsig ContextConfigurationInterfaceFactory__clinit -> i64
fn ContextConfigurationInterfaceFactory__clinit ()
    returning i64
    if ((deref ContextConfigurationInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    ContextConfigurationInterfaceFactory__sinit = 1:i64
    (Object__clinit)
    ContextConfigurationInterfaceFactory__sv_instance = (ContextConfigurationInterfaceFactory__new_0)
    return 0:i64
# jsig ContextConfigurationInterfaceFactory__initFields i64 -> i64
fn ContextConfigurationInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ContextConfigurationInterfaceFactory__s_getInstance_0 -> i64
fn ContextConfigurationInterfaceFactory__s_getInstance_0 ()
    returning i64
    (ContextConfigurationInterfaceFactory__clinit)
    return (ContextConfigurationInterfaceFactory__sget_instance)
# jsig ContextConfigurationInterfaceFactory__init_0 i64 -> i64
fn ContextConfigurationInterfaceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ContextConfigurationInterfaceFactory__initFields this)
    return 0:i64
# jsig ContextConfigurationInterfaceFactory__new_0 -> i64
fn ContextConfigurationInterfaceFactory__new_0 ()
    returning i64
    (ContextConfigurationInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_ContextConfigurationInterfaceFactory) (deref jsize_ContextConfigurationInterfaceFactory))
    (ContextConfigurationInterfaceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ContextConfigurationInterfaceFactory__m_getInstance_1__pO__xDocument i64 i64 -> i64
fn ContextConfigurationInterfaceFactory__m_getInstance_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_contextConfigurationData : i64 = (ContextConfigurationData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_contextConfigurationNode : i64 = (DomSearchHelper__s_getNode_2__hSU (jgetf_NAME (deref l_contextConfigurationData)) (jm_getChildNodes_0 (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getContextConfigurationInterface_0 (ContextConfigurationView__new_1 (deref l_contextConfigurationNode)))
# jsig ContextConfigurationInterfaceFactory__m_getInstance_1__pS i64 i64 -> i64
fn ContextConfigurationInterfaceFactory__m_getInstance_1__pS (this p_contextName)
    returning i64
    let this = (jI this)
    let p_contextName = (jI p_contextName)
    local l_contextName : i64 = p_contextName
    local l_abPath : i64 = (ContextConfigurationPathUtil__s_getAbPath_1__hS (deref l_contextName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_contextConfigurationData : i64 = (ContextConfigurationData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_documentString : i64 = (jm_get_1__hO__xAbPath (CryptFileReader__new_2 (jgetf_UNCRYPTED_EXTENSION (deref l_contextConfigurationData)) (jgetf_ENCRYPTED_EXTENSION (deref l_contextConfigurationData))) (deref l_abPath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_document : i64 = (DomDocumentHelper__s_create_1__hS (deref l_documentString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getInstance_1__hO__xDocument this (deref l_document))

