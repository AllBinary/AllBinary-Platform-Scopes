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
# jpackage org.allbinary.logic.communication.smtp.configuration.user
# jclass UserEmailConfigurationView extends Object implements DomNodeInterface
# jfield UserEmailConfigurationView logUtil commonStrings userEmailConfigurationInterface
global UserEmailConfigurationView__sinit = 0:i64
# jsig UserEmailConfigurationView__clinit -> i64
fn UserEmailConfigurationView__clinit ()
    returning i64
    if ((deref UserEmailConfigurationView__sinit) != 0:i64)
        return 0:i64
    UserEmailConfigurationView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig UserEmailConfigurationView__initFields i64 -> i64
fn UserEmailConfigurationView__initFields (this)
    returning i64
    let this = (jI this)
    (UserEmailConfigurationView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailConfigurationView__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEmailConfigurationView__init_1 i64 i64 -> i64
fn UserEmailConfigurationView__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailConfigurationView__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (UserEmailConfigurationView__uget_logUtil this) (jgetf_CONSTRUCTOR (UserEmailConfigurationView__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (UserEmailConfigurationView__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (UserEmailConfigurationView__uset_userEmailConfigurationInterface this (UserEmailConfiguration__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_childNodeList : i64 = (jm_getChildNodes_0 (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_userEmailEventsConfigurationNode : i64 = (DomSearchHelper__s_getNodeNoThrow_2__hSO__xString_NodeList (UserEmailEventsConfigurationData__sget_NAME) (deref l_childNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_userEmailEventsConfigurationView : i64 = (UserEmailEventsConfigurationView__new_1 (deref l_userEmailEventsConfigurationNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setUserEmailEventsConfigurationInterface_1__hU (UserEmailConfigurationView__uget_userEmailConfigurationInterface this) (jm_getUserEmailEventsConfigurationInterface_0 (deref l_userEmailEventsConfigurationView)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEmailConfigurationView__new_1 i64 -> i64
fn UserEmailConfigurationView__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (UserEmailConfigurationView__clinit)
    local this : i64 = (jnew (deref jcid_UserEmailConfigurationView) (deref jsize_UserEmailConfigurationView))
    (UserEmailConfigurationView__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserEmailConfigurationView__init_b_1 i64 i64 -> i64
fn UserEmailConfigurationView__init_b_1 (this p_userEmailConfigurationInterface)
    returning i64
    let this = (jI this)
    let p_userEmailConfigurationInterface = (jI p_userEmailConfigurationInterface)
    local l_userEmailConfigurationInterface : i64 = p_userEmailConfigurationInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailConfigurationView__initFields this)
    (UserEmailConfigurationView__uset_userEmailConfigurationInterface this (deref l_userEmailConfigurationInterface))
    return 0:i64
# jsig UserEmailConfigurationView__new_b_1 i64 -> i64
fn UserEmailConfigurationView__new_b_1 (p_userEmailConfigurationInterface)
    returning i64
    let p_userEmailConfigurationInterface = (jI p_userEmailConfigurationInterface)
    (UserEmailConfigurationView__clinit)
    local this : i64 = (jnew (deref jcid_UserEmailConfigurationView) (deref jsize_UserEmailConfigurationView))
    (UserEmailConfigurationView__init_b_1 (deref this) p_userEmailConfigurationInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserEmailConfigurationView__m_getEmailConfigurationInterface_0 i64 -> i64
fn UserEmailConfigurationView__m_getEmailConfigurationInterface_0 (this)
    returning i64
    let this = (jI this)
    return (UserEmailConfigurationView__uget_userEmailConfigurationInterface this)
# jsig UserEmailConfigurationView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn UserEmailConfigurationView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_emailConfigurationMapping : i64 = (UserEmailConfigurationMapping__new_1 (UserEmailConfigurationView__uget_userEmailConfigurationInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (jm_toHashMap_0 (deref l_emailConfigurationMapping))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_node : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSO__xDocument_String_HashMap (deref l_document) (UserEmailConfigurationData__sget_NAME) (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_userEmailConfigurationInterface : i64 = (jm_getEmailConfigurationInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_userEmailEventsConfigurationInterface : i64 = (jm_getUserEmailEventsConfigurationInterface_0 (deref l_userEmailConfigurationInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_userEmailEventsConfigurationView : i64 = (UserEmailEventsConfigurationView__new_1 (deref l_userEmailEventsConfigurationInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_userEmailEventsConfigurationView) (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

