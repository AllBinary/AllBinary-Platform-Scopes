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
# jpackage org.allbinary.logic.communication.smtp.configuration.user.event
# jclass UserEmailEventConfigurationView extends Object implements DomNodeInterface
# jfield UserEmailEventConfigurationView userEmailEventConfigurationInterface
global UserEmailEventConfigurationView__sinit = 0:i64
# jsig UserEmailEventConfigurationView__clinit -> i64
fn UserEmailEventConfigurationView__clinit ()
    returning i64
    if ((deref UserEmailEventConfigurationView__sinit) != 0:i64)
        return 0:i64
    UserEmailEventConfigurationView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig UserEmailEventConfigurationView__initFields i64 -> i64
fn UserEmailEventConfigurationView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UserEmailEventConfigurationView__init_1 i64 i64 -> i64
fn UserEmailEventConfigurationView__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailEventConfigurationView__initFields this)
    local l_childNodeList : i64 = (jm_getChildNodes_0 (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_name : i64 = (DomNodeHelper__s_getTextNodeValue_2__hSO__xString_NodeList (UserEmailEventConfigurationData__sget_NAME) (deref l_childNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (UserEmailEventConfigurationData__sget_NAME) (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_eventListenerClassPath : i64 = (DomNodeHelper__s_getTextNodeValue_2__hSO__xString_NodeList (UserEmailEventConfigurationData__sget_LISTENER_CLASSPATH) (deref l_childNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (UserEmailEventConfigurationData__sget_LISTENER_CLASSPATH) (deref l_eventListenerClassPath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setUserEmailEventConfigurationInterface_1__hO__xUserEmailEventConfigurationInterface this (UserEmailEventConfiguration__new_1 (deref l_hashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEmailEventConfigurationView__new_1 i64 -> i64
fn UserEmailEventConfigurationView__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (UserEmailEventConfigurationView__clinit)
    local this : i64 = (jnew (deref jcid_UserEmailEventConfigurationView) (deref jsize_UserEmailEventConfigurationView))
    (UserEmailEventConfigurationView__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserEmailEventConfigurationView__init_b_1 i64 i64 -> i64
fn UserEmailEventConfigurationView__init_b_1 (this p_userEmailEventConfigurationInterface)
    returning i64
    let this = (jI this)
    let p_userEmailEventConfigurationInterface = (jI p_userEmailEventConfigurationInterface)
    local l_userEmailEventConfigurationInterface : i64 = p_userEmailEventConfigurationInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailEventConfigurationView__initFields this)
    (jm_setUserEmailEventConfigurationInterface_1__hO__xUserEmailEventConfigurationInterface this (deref l_userEmailEventConfigurationInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEmailEventConfigurationView__new_b_1 i64 -> i64
fn UserEmailEventConfigurationView__new_b_1 (p_userEmailEventConfigurationInterface)
    returning i64
    let p_userEmailEventConfigurationInterface = (jI p_userEmailEventConfigurationInterface)
    (UserEmailEventConfigurationView__clinit)
    local this : i64 = (jnew (deref jcid_UserEmailEventConfigurationView) (deref jsize_UserEmailEventConfigurationView))
    (UserEmailEventConfigurationView__init_b_1 (deref this) p_userEmailEventConfigurationInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserEmailEventConfigurationView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn UserEmailEventConfigurationView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_userEmailEventConfigurationMapping : i64 = (UserEmailEventConfigurationMapping__new_1 (jm_getUserEmailEventConfigurationInterface_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (jm_toHashMap_0 (deref l_userEmailEventConfigurationMapping))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_node : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSO__xDocument_String_HashMap (deref l_document) (UserEmailEventConfigurationData__sget_NAME) (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)
# jsig UserEmailEventConfigurationView__m_getUserEmailEventConfigurationInterface_0 i64 -> i64
fn UserEmailEventConfigurationView__m_getUserEmailEventConfigurationInterface_0 (this)
    returning i64
    let this = (jI this)
    return (UserEmailEventConfigurationView__uget_userEmailEventConfigurationInterface this)
# jsig UserEmailEventConfigurationView__m_setUserEmailEventConfigurationInterface_1__pO__xUserEmailEventConfigurationInterface i64 i64 -> i64
fn UserEmailEventConfigurationView__m_setUserEmailEventConfigurationInterface_1__pO__xUserEmailEventConfigurationInterface (this p_userEmailEventConfigurationInterface)
    returning i64
    let this = (jI this)
    let p_userEmailEventConfigurationInterface = (jI p_userEmailEventConfigurationInterface)
    local l_userEmailEventConfigurationInterface : i64 = p_userEmailEventConfigurationInterface
    (UserEmailEventConfigurationView__uset_userEmailEventConfigurationInterface this (deref l_userEmailEventConfigurationInterface))
    return 0:i64

