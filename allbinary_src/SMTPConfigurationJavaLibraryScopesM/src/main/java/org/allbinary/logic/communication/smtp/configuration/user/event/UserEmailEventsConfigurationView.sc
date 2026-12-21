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
# jclass UserEmailEventsConfigurationView extends Object implements DomNodeInterface
# jfield UserEmailEventsConfigurationView logUtil commonStrings userEmailEventsConfigurationInterface
global UserEmailEventsConfigurationView__sinit = 0:i64
# jsig UserEmailEventsConfigurationView__clinit -> i64
fn UserEmailEventsConfigurationView__clinit ()
    returning i64
    if ((deref UserEmailEventsConfigurationView__sinit) != 0:i64)
        return 0:i64
    UserEmailEventsConfigurationView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig UserEmailEventsConfigurationView__initFields i64 -> i64
fn UserEmailEventsConfigurationView__initFields (this)
    returning i64
    let this = (jI this)
    (UserEmailEventsConfigurationView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailEventsConfigurationView__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEmailEventsConfigurationView__init_1 i64 i64 -> i64
fn UserEmailEventsConfigurationView__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailEventsConfigurationView__initFields this)
    (UserEmailEventsConfigurationView__uset_userEmailEventsConfigurationInterface this (UserEmailEventsConfiguration__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_childNodeList : i64 = (jm_getChildNodes_0 (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_emailEventConfigurationNodeVector : i64 = (DomSearchHelper__s_getAllNodesNoThrow_2__hSO__xString_NodeList (UserEmailEventConfigurationData__sget_NAME) (deref l_childNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_emailEventConfigurationNodeVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N71015 : bool = true
    loop ()
        if (not (deref jfirst_N71015))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71015 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_userEmailConfigurationNode : i64 = (jm_get_1__hI (deref l_emailEventConfigurationNodeVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_userEmailEventConfigurationView : i64 = (UserEmailEventConfigurationView__new_1 (deref l_userEmailConfigurationNode))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addUserEmailEventConfiguration_1__hU (UserEmailEventsConfigurationView__uget_userEmailEventsConfigurationInterface this) (jm_getUserEmailEventConfigurationInterface_0 (deref l_userEmailEventConfigurationView)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEmailEventsConfigurationView__new_1 i64 -> i64
fn UserEmailEventsConfigurationView__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (UserEmailEventsConfigurationView__clinit)
    local this : i64 = (jnew (deref jcid_UserEmailEventsConfigurationView) (deref jsize_UserEmailEventsConfigurationView))
    (UserEmailEventsConfigurationView__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserEmailEventsConfigurationView__init_b_1 i64 i64 -> i64
fn UserEmailEventsConfigurationView__init_b_1 (this p_userEmailEventsConfigurationInterface)
    returning i64
    let this = (jI this)
    let p_userEmailEventsConfigurationInterface = (jI p_userEmailEventsConfigurationInterface)
    local l_userEmailEventsConfigurationInterface : i64 = p_userEmailEventsConfigurationInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailEventsConfigurationView__initFields this)
    (UserEmailEventsConfigurationView__uset_userEmailEventsConfigurationInterface this (deref l_userEmailEventsConfigurationInterface))
    return 0:i64
# jsig UserEmailEventsConfigurationView__new_b_1 i64 -> i64
fn UserEmailEventsConfigurationView__new_b_1 (p_userEmailEventsConfigurationInterface)
    returning i64
    let p_userEmailEventsConfigurationInterface = (jI p_userEmailEventsConfigurationInterface)
    (UserEmailEventsConfigurationView__clinit)
    local this : i64 = (jnew (deref jcid_UserEmailEventsConfigurationView) (deref jsize_UserEmailEventsConfigurationView))
    (UserEmailEventsConfigurationView__init_b_1 (deref this) p_userEmailEventsConfigurationInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserEmailEventsConfigurationView__m_getUserEmailEventsConfigurationInterface_0 i64 -> i64
fn UserEmailEventsConfigurationView__m_getUserEmailEventsConfigurationInterface_0 (this)
    returning i64
    let this = (jI this)
    return (UserEmailEventsConfigurationView__uget_userEmailEventsConfigurationInterface this)
# jsig UserEmailEventsConfigurationView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn UserEmailEventsConfigurationView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_userEmailConfigurationMapping : i64 = (UserEmailEventsConfigurationMapping__new_1 (UserEmailEventsConfigurationView__uget_userEmailEventsConfigurationInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (UserEmailEventsConfigurationData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_emailEventHashMap : i64 = (jm_getEventConfigurationHashMap_0 (jm_getUserEmailEventsConfigurationInterface_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_set : i64 = (jm_keySet_0 (deref l_emailEventHashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (UserEmailEventsConfigurationView__uget_logUtil this) (jr_concat (jr_str "Number Of Email Events Specified in file: ") (jr_strOfLong (jm_size_0 (deref l_set)))) this (jgetf_CONSTRUCTOR (UserEmailEventsConfigurationView__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_eventNameArray : i64 = (jm_toArray_0 (deref l_set))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_eventNameArray))
    local l_index : i64 = 0:i64
    local jfirst_N71859 : bool = true
    loop ()
        if (not (deref jfirst_N71859))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71859 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_eventName : i64 = (jr_aget (deref l_eventNameArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_userEmailEventsConfigurationInterface : i64 = (jm_get_1__hS (deref l_emailEventHashMap) (deref l_eventName))
        if ((deref jexc) != 0:i64)
            break;
        local l_userEmailEventConfigurationView : i64 = (UserEmailEventConfigurationView__new_1 (deref l_userEmailEventsConfigurationInterface))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_userEmailEventConfigurationView) (deref l_document)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

