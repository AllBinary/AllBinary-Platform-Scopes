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
# jclass ContextConfigurationView extends Object implements DomNodeInterface
# jfield ContextConfigurationView contextConfigurationInterface
global ContextConfigurationView__sinit = 0:i64
# jsig ContextConfigurationView__clinit -> i64
fn ContextConfigurationView__clinit ()
    returning i64
    if ((deref ContextConfigurationView__sinit) != 0:i64)
        return 0:i64
    ContextConfigurationView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ContextConfigurationView__initFields i64 -> i64
fn ContextConfigurationView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ContextConfigurationView__init_1 i64 i64 -> i64
fn ContextConfigurationView__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ContextConfigurationView__initFields this)
    local l_childNodeList : i64 = (jm_getChildNodes_0 (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ContextConfigurationView__uset_contextConfigurationInterface this (ContextConfiguration__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_emailConfigurationNode : i64 = (DomSearchHelper__s_getNode_2__hSO__xString_NodeList (EmailServerConfigurationData__sget_NAME) (deref l_childNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_emailServerConfigurationView : i64 = (EmailServerConfigurationView__new_1 (deref l_emailConfigurationNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEmailServerConfigurationInterface_1__hO__xEmailServerConfigurationInterface (ContextConfigurationView__uget_contextConfigurationInterface this) (jm_getEmailConfigurationInterface_0 (deref l_emailServerConfigurationView)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ContextConfigurationView__new_1 i64 -> i64
fn ContextConfigurationView__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (ContextConfigurationView__clinit)
    local this : i64 = (jnew (deref jcid_ContextConfigurationView) (deref jsize_ContextConfigurationView))
    (ContextConfigurationView__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ContextConfigurationView__init_b_1 i64 i64 -> i64
fn ContextConfigurationView__init_b_1 (this p_contextConfigurationInterface)
    returning i64
    let this = (jI this)
    let p_contextConfigurationInterface = (jI p_contextConfigurationInterface)
    local l_contextConfigurationInterface : i64 = p_contextConfigurationInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ContextConfigurationView__initFields this)
    (ContextConfigurationView__uset_contextConfigurationInterface this (deref l_contextConfigurationInterface))
    return 0:i64
# jsig ContextConfigurationView__new_b_1 i64 -> i64
fn ContextConfigurationView__new_b_1 (p_contextConfigurationInterface)
    returning i64
    let p_contextConfigurationInterface = (jI p_contextConfigurationInterface)
    (ContextConfigurationView__clinit)
    local this : i64 = (jnew (deref jcid_ContextConfigurationView) (deref jsize_ContextConfigurationView))
    (ContextConfigurationView__init_b_1 (deref this) p_contextConfigurationInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ContextConfigurationView__m_getContextConfigurationInterface_0 i64 -> i64
fn ContextConfigurationView__m_getContextConfigurationInterface_0 (this)
    returning i64
    let this = (jI this)
    return (ContextConfigurationView__uget_contextConfigurationInterface this)
# jsig ContextConfigurationView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn ContextConfigurationView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (jgetf_NAME (ContextConfigurationData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_emailServerConfigurationView : i64 = (EmailServerConfigurationView__new_1 (jm_getEmailServerConfigurationInterface_0 (jm_getContextConfigurationInterface_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_emailServerConfigurationView) (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

