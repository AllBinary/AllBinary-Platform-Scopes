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
# jpackage org.allbinary.logic.communication.smtp.event.handler
# jclass EmailEventHandlerUtil extends Object
# jfield EmailEventHandlerUtil logUtil
global EmailEventHandlerUtil__sinit = 0:i64
global EmailEventHandlerUtil__sv_instance = 0:i64
# jsig EmailEventHandlerUtil__sget_instance -> i64
fn EmailEventHandlerUtil__sget_instance ()
    returning i64
    (EmailEventHandlerUtil__clinit)
    return (deref EmailEventHandlerUtil__sv_instance)
# jsig EmailEventHandlerUtil__sset_instance i64 -> i64
fn EmailEventHandlerUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (EmailEventHandlerUtil__clinit)
    EmailEventHandlerUtil__sv_instance = v
    return v
# jsig EmailEventHandlerUtil__clinit -> i64
fn EmailEventHandlerUtil__clinit ()
    returning i64
    if ((deref EmailEventHandlerUtil__sinit) != 0:i64)
        return 0:i64
    EmailEventHandlerUtil__sinit = 1:i64
    (Object__clinit)
    EmailEventHandlerUtil__sv_instance = (EmailEventHandlerUtil__new_0)
    return 0:i64
# jsig EmailEventHandlerUtil__initFields i64 -> i64
fn EmailEventHandlerUtil__initFields (this)
    returning i64
    let this = (jI this)
    (EmailEventHandlerUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig EmailEventHandlerUtil__s_getInstance_0 -> i64
fn EmailEventHandlerUtil__s_getInstance_0 ()
    returning i64
    (EmailEventHandlerUtil__clinit)
    return (EmailEventHandlerUtil__sget_instance)
# jsig EmailEventHandlerUtil__init_0 i64 -> i64
fn EmailEventHandlerUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EmailEventHandlerUtil__initFields this)
    return 0:i64
# jsig EmailEventHandlerUtil__new_0 -> i64
fn EmailEventHandlerUtil__new_0 ()
    returning i64
    (EmailEventHandlerUtil__clinit)
    local this : i64 = (jnew (deref jcid_EmailEventHandlerUtil) (deref jsize_EmailEventHandlerUtil))
    (EmailEventHandlerUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig EmailEventHandlerUtil__m_getEventHandler_3__pOOO__xAbeClientInformationInterface_UserEmailEventNameData_BasicArrayList i64 i64 i64 i64 -> i64
fn EmailEventHandlerUtil__m_getEventHandler_3__pOOO__xAbeClientInformationInterface_UserEmailEventNameData_BasicArrayList (this p_abeClientInformation p_userEmailEventNameData p_userVector)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_userEmailEventNameData = (jI p_userEmailEventNameData)
    let p_userVector = (jI p_userVector)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_userEmailEventNameData : i64 = p_userEmailEventNameData
    local l_userVector : i64 = p_userVector
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Returning UserEmailEventHandler for "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (deref l_userVector)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " users."))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (EmailEventHandlerUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "getEventHandler"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_userEmailEventHandler : i64 = (UserEmailEventHandler__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListener_1__hO__xLogUserEmailEventListenerModule (deref l_userEmailEventHandler) (LogUserEmailEventListenerModule__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_userVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N71346 : bool = true
    loop ()
        if (not (deref jfirst_N71346))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71346 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_userInterface : i64 = (jm_get_1__hI (deref l_userVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_vector : i64 = (EmailEventHandlerUtil__s_getUserEmailEventListenerVector_3__hOOO__xAbeClientInformationInterface_UserEmailEventNameData_UserInterface (deref l_abeClientInformation) (deref l_userEmailEventNameData) (deref l_userInterface))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addListener_1__hO__xBasicArrayList (deref l_userEmailEventHandler) (deref l_vector))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_userEmailEventHandler)
# jsig EmailEventHandlerUtil__s_getUserEmailEventListenerVector_3__pOOO i64 i64 i64 -> i64
fn EmailEventHandlerUtil__s_getUserEmailEventListenerVector_3__pOOO (p_abeClientInformation p_userEmailEventNameData p_userInterface)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_userEmailEventNameData = (jI p_userEmailEventNameData)
    let p_userInterface = (jI p_userInterface)
    (EmailEventHandlerUtil__clinit)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_userEmailEventNameData : i64 = p_userEmailEventNameData
    local l_userInterface : i64 = p_userInterface
    local l_userConfigurationInterface : i64 = (jm_getUserConfigurationInterface_0 (deref l_userInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_userEmailConfigurationInterface : i64 = (jm_getUserEmailConfigurationInterface_0 (deref l_userConfigurationInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_userEmailEventsConfigurationInterface : i64 = (jm_getUserEmailEventsConfigurationInterface_0 (deref l_userEmailConfigurationInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_userEmailEventListenerInterface : i64 = (jm_getEventListener_3__hOOO__xAbeClientInformationInterface_UserEmailEventNameData_UserInterface (deref l_userEmailEventsConfigurationInterface) (deref l_abeClientInformation) (deref l_userEmailEventNameData) (deref l_userInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_vector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xUserEmailEventListenerInterface (deref l_vector) (deref l_userEmailEventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_vector)

