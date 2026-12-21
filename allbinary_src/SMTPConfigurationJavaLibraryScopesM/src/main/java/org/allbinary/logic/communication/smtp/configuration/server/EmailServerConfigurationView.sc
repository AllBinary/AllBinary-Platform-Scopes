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
# jpackage org.allbinary.logic.communication.smtp.configuration.server
# jclass EmailServerConfigurationView extends Object implements DomNodeInterface
# jfield EmailServerConfigurationView emailServerConfigurationInterface
global EmailServerConfigurationView__sinit = 0:i64
# jsig EmailServerConfigurationView__clinit -> i64
fn EmailServerConfigurationView__clinit ()
    returning i64
    if ((deref EmailServerConfigurationView__sinit) != 0:i64)
        return 0:i64
    EmailServerConfigurationView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig EmailServerConfigurationView__initFields i64 -> i64
fn EmailServerConfigurationView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig EmailServerConfigurationView__init_1 i64 i64 -> i64
fn EmailServerConfigurationView__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EmailServerConfigurationView__initFields this)
    local l_childNodeList : i64 = (jm_getChildNodes_0 (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_server : i64 = (DomNodeHelper__s_getTextNodeValue_2__hSO__xString_NodeList (EmailServerConfigurationData__sget_SERVER) (deref l_childNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_accountName : i64 = (DomNodeHelper__s_getTextNodeValue_2__hSO__xString_NodeList (EmailServerConfigurationData__sget_ACCOUNT) (deref l_childNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_password : i64 = (DomNodeHelper__s_getTextNodeValue_2__hSO__xString_NodeList (EmailServerConfigurationData__sget_PASSWORD) (deref l_childNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EmailServerConfigurationView__uset_emailServerConfigurationInterface this (EmailServerConfiguration__new_3 (deref l_accountName) (deref l_password) (deref l_server)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig EmailServerConfigurationView__new_1 i64 -> i64
fn EmailServerConfigurationView__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (EmailServerConfigurationView__clinit)
    local this : i64 = (jnew (deref jcid_EmailServerConfigurationView) (deref jsize_EmailServerConfigurationView))
    (EmailServerConfigurationView__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig EmailServerConfigurationView__init_b_1 i64 i64 -> i64
fn EmailServerConfigurationView__init_b_1 (this p_emailServerConfigurationInterface)
    returning i64
    let this = (jI this)
    let p_emailServerConfigurationInterface = (jI p_emailServerConfigurationInterface)
    local l_emailServerConfigurationInterface : i64 = p_emailServerConfigurationInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EmailServerConfigurationView__initFields this)
    (EmailServerConfigurationView__uset_emailServerConfigurationInterface this (deref l_emailServerConfigurationInterface))
    return 0:i64
# jsig EmailServerConfigurationView__new_b_1 i64 -> i64
fn EmailServerConfigurationView__new_b_1 (p_emailServerConfigurationInterface)
    returning i64
    let p_emailServerConfigurationInterface = (jI p_emailServerConfigurationInterface)
    (EmailServerConfigurationView__clinit)
    local this : i64 = (jnew (deref jcid_EmailServerConfigurationView) (deref jsize_EmailServerConfigurationView))
    (EmailServerConfigurationView__init_b_1 (deref this) p_emailServerConfigurationInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig EmailServerConfigurationView__m_getEmailConfigurationInterface_0 i64 -> i64
fn EmailServerConfigurationView__m_getEmailConfigurationInterface_0 (this)
    returning i64
    let this = (jI this)
    return (EmailServerConfigurationView__uget_emailServerConfigurationInterface this)
# jsig EmailServerConfigurationView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn EmailServerConfigurationView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_emailConfigurationMapping : i64 = (EmailServerConfigurationMapping__new_1 (EmailServerConfigurationView__uget_emailServerConfigurationInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (jm_toHashMap_0 (deref l_emailConfigurationMapping))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_node : i64 = (ModDomHelper__s_createNodeWithValueNodes_3__hOSO__xDocument_String_HashMap (deref l_document) (EmailServerConfigurationData__sget_NAME) (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

