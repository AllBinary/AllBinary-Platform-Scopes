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
# jpackage org.allbinary.business.user.modules.configuration
# jclass UserConfigurationView extends Object implements DomNodeInterface
# jfield UserConfigurationView userConfigurationInterface
global UserConfigurationView__sinit = 0:i64
# jsig UserConfigurationView__clinit -> i64
fn UserConfigurationView__clinit ()
    returning i64
    if ((deref UserConfigurationView__sinit) != 0:i64)
        return 0:i64
    UserConfigurationView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig UserConfigurationView__initFields i64 -> i64
fn UserConfigurationView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UserConfigurationView__init_1 i64 i64 -> i64
fn UserConfigurationView__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserConfigurationView__initFields this)
    (UserConfigurationView__uset_userConfigurationInterface this (UserConfiguration__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_childNodeList : i64 = (jm_getChildNodes_0 (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_emailConfigurationNode : i64 = (DomSearchHelper__s_getNode_2__hSO__xString_NodeList (UserEmailConfigurationData__sget_NAME) (deref l_childNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_userEmailConfigurationView : i64 = (UserEmailConfigurationView__new_1 (deref l_emailConfigurationNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_userEmailConfigurationInterface : i64 = (jm_getEmailConfigurationInterface_0 (deref l_userEmailConfigurationView))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setUserEmailConfigurationInterface_1__hO__xUserEmailConfigurationInterface (UserConfigurationView__uget_userConfigurationInterface this) (deref l_userEmailConfigurationInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_timeCreatedNode : i64 = (DomSearchHelper__s_getNode_2__hSO__xString_NodeList (jgetf_TIMECREATED (EntryData__s_getInstance_0)) (deref l_childNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_timeCreatedView : i64 = (TimeCreatedView__new_1 (deref l_timeCreatedNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTimeCreated_1__hU (UserConfigurationView__uget_userConfigurationInterface this) (jm_getTimeCreated_0 (deref l_timeCreatedView)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_timeLastModifiedNode : i64 = (DomSearchHelper__s_getNode_2__hSO__xString_NodeList (jgetf_LASTMODIFIED (EntryData__s_getInstance_0)) (deref l_childNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_timeLastModifiedView : i64 = (TimeLastModifiedView__new_1 (deref l_timeLastModifiedNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTimeLastModified_1__hU (UserConfigurationView__uget_userConfigurationInterface this) (jm_getTimeLastModified_0 (deref l_timeLastModifiedView)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserConfigurationView__new_1 i64 -> i64
fn UserConfigurationView__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (UserConfigurationView__clinit)
    local this : i64 = (jnew (deref jcid_UserConfigurationView) (deref jsize_UserConfigurationView))
    (UserConfigurationView__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserConfigurationView__init_b_1 i64 i64 -> i64
fn UserConfigurationView__init_b_1 (this p_userConfigurationInterface)
    returning i64
    let this = (jI this)
    let p_userConfigurationInterface = (jI p_userConfigurationInterface)
    local l_userConfigurationInterface : i64 = p_userConfigurationInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserConfigurationView__initFields this)
    (UserConfigurationView__uset_userConfigurationInterface this (deref l_userConfigurationInterface))
    return 0:i64
# jsig UserConfigurationView__new_b_1 i64 -> i64
fn UserConfigurationView__new_b_1 (p_userConfigurationInterface)
    returning i64
    let p_userConfigurationInterface = (jI p_userConfigurationInterface)
    (UserConfigurationView__clinit)
    local this : i64 = (jnew (deref jcid_UserConfigurationView) (deref jsize_UserConfigurationView))
    (UserConfigurationView__init_b_1 (deref this) p_userConfigurationInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserConfigurationView__m_getUserConfigurationInterface_0 i64 -> i64
fn UserConfigurationView__m_getUserConfigurationInterface_0 (this)
    returning i64
    let this = (jI this)
    return (UserConfigurationView__uget_userConfigurationInterface this)
# jsig UserConfigurationView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn UserConfigurationView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (UserConfigurationData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_userEmailConfigurationView : i64 = (UserEmailConfigurationView__new_1 (jm_getUserEmailConfigurationInterface_0 (UserConfigurationView__uget_userConfigurationInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_userEmailConfigurationView) (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_timeCreatedView : i64 = (TimeCreatedView__new_1 (jm_getTimeCreated_0 (UserConfigurationView__uget_userConfigurationInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_timeCreatedView) (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_timeLastModifiedView : i64 = (TimeLastModifiedView__new_1 (jm_getTimeLastModified_0 (UserConfigurationView__uget_userConfigurationInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_timeLastModifiedView) (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

