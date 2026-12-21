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
# jclass UserEmailEventsConfiguration extends Object implements UserEmailEventsConfigurationInterface
# jfield UserEmailEventsConfiguration logUtil commonStrings emailEventHashMap
global UserEmailEventsConfiguration__sinit = 0:i64
# jsig UserEmailEventsConfiguration__clinit -> i64
fn UserEmailEventsConfiguration__clinit ()
    returning i64
    if ((deref UserEmailEventsConfiguration__sinit) != 0:i64)
        return 0:i64
    UserEmailEventsConfiguration__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig UserEmailEventsConfiguration__initFields i64 -> i64
fn UserEmailEventsConfiguration__initFields (this)
    returning i64
    let this = (jI this)
    (UserEmailEventsConfiguration__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailEventsConfiguration__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEmailEventsConfiguration__init_0 i64 -> i64
fn UserEmailEventsConfiguration__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailEventsConfiguration__initFields this)
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEmailEventsConfiguration__new_0 -> i64
fn UserEmailEventsConfiguration__new_0 ()
    returning i64
    (UserEmailEventsConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_UserEmailEventsConfiguration) (deref jsize_UserEmailEventsConfiguration))
    (UserEmailEventsConfiguration__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserEmailEventsConfiguration__init_1 i64 i64 -> i64
fn UserEmailEventsConfiguration__init_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailEventsConfiguration__initFields this)
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEmailEventsConfiguration__new_1 i64 -> i64
fn UserEmailEventsConfiguration__new_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (UserEmailEventsConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_UserEmailEventsConfiguration) (deref jsize_UserEmailEventsConfiguration))
    (UserEmailEventsConfiguration__init_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserEmailEventsConfiguration__m_init_0 i64 -> i64
fn UserEmailEventsConfiguration__m_init_0 (this)
    returning i64
    let this = (jI this)
    (UserEmailEventsConfiguration__uset_emailEventHashMap this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (UserEmailEventsConfiguration__uget_logUtil this) (jgetf_CONSTRUCTOR (UserEmailEventsConfiguration__uget_commonStrings this)) this (jr_str " Constructor"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig UserEmailEventsConfiguration__m_getEventConfigurationHashMap_0 i64 -> i64
fn UserEmailEventsConfiguration__m_getEventConfigurationHashMap_0 (this)
    returning i64
    let this = (jI this)
    return (UserEmailEventsConfiguration__uget_emailEventHashMap this)
# jsig UserEmailEventsConfiguration__m_addUserEmailEventConfiguration_1__pO__xUserEmailEventConfigurationInterface i64 i64 -> i64
fn UserEmailEventsConfiguration__m_addUserEmailEventConfiguration_1__pO__xUserEmailEventConfigurationInterface (this p_userEmailEventConfigurationInterface)
    returning i64
    let this = (jI this)
    let p_userEmailEventConfigurationInterface = (jI p_userEmailEventConfigurationInterface)
    local l_userEmailEventConfigurationInterface : i64 = p_userEmailEventConfigurationInterface
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (UserEmailEventsConfiguration__uget_logUtil this) (jr_concat (jr_str "Adding: ") (jm_log_0 (deref l_userEmailEventConfigurationInterface))) this (jr_str "addUserEmailEventConfiguration"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_put_2__hSO__xString_UserEmailEventConfigurationInterface (UserEmailEventsConfiguration__uget_emailEventHashMap this) (jm_getName_0 (deref l_userEmailEventConfigurationInterface)) (deref l_userEmailEventConfigurationInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEmailEventsConfiguration__m_getEventListener_3__pOOO__xAbeClientInformationInterface_UserEmailEventNameData_UserInterface i64 i64 i64 i64 -> i64
fn UserEmailEventsConfiguration__m_getEventListener_3__pOOO__xAbeClientInformationInterface_UserEmailEventNameData_UserInterface (this p_abeClientInformation p_userEmailEventNameData p_userInterface)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_userEmailEventNameData = (jI p_userEmailEventNameData)
    let p_userInterface = (jI p_userInterface)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_userEmailEventNameData : i64 = p_userEmailEventNameData
    local l_userInterface : i64 = p_userInterface
    local l_userEmailEventConfigurationInterface : i64 = (jm_get_1__hS (UserEmailEventsConfiguration__uget_emailEventHashMap this) (jm_toString_0 (deref l_userEmailEventNameData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (UserEmailEventListenerFactory__s_getInstance_3__hOOO__xAbeClientInformationInterface_UserEmailEventConfigurationInterface_UserInterface (deref l_abeClientInformation) (deref l_userEmailEventConfigurationInterface) (deref l_userInterface))

