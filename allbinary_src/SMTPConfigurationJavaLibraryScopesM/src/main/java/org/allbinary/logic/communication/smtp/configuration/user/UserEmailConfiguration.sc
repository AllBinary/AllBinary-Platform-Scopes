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
# jclass UserEmailConfiguration extends Object implements UserEmailConfigurationInterface
# jfield UserEmailConfiguration logUtil commonStrings userEmailEventsConfigurationInterface
global UserEmailConfiguration__sinit = 0:i64
# jsig UserEmailConfiguration__clinit -> i64
fn UserEmailConfiguration__clinit ()
    returning i64
    if ((deref UserEmailConfiguration__sinit) != 0:i64)
        return 0:i64
    UserEmailConfiguration__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig UserEmailConfiguration__initFields i64 -> i64
fn UserEmailConfiguration__initFields (this)
    returning i64
    let this = (jI this)
    (UserEmailConfiguration__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailConfiguration__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEmailConfiguration__init_0 i64 -> i64
fn UserEmailConfiguration__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailConfiguration__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (UserEmailConfiguration__uget_logUtil this) (jgetf_CONSTRUCTOR (UserEmailConfiguration__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (UserEmailConfiguration__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setUserEmailEventsConfigurationInterface_1__hO__xUserEmailEventsConfiguration this (UserEmailEventsConfiguration__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEmailConfiguration__new_0 -> i64
fn UserEmailConfiguration__new_0 ()
    returning i64
    (UserEmailConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_UserEmailConfiguration) (deref jsize_UserEmailConfiguration))
    (UserEmailConfiguration__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserEmailConfiguration__init_1 i64 i64 -> i64
fn UserEmailConfiguration__init_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailConfiguration__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (UserEmailConfiguration__uget_logUtil this) (jgetf_CONSTRUCTOR (UserEmailConfiguration__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (UserEmailConfiguration__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setUserEmailEventsConfigurationInterface_1__hO__xUserEmailEventsConfiguration this (UserEmailEventsConfiguration__new_1 (deref l_hashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEmailConfiguration__new_1 i64 -> i64
fn UserEmailConfiguration__new_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (UserEmailConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_UserEmailConfiguration) (deref jsize_UserEmailConfiguration))
    (UserEmailConfiguration__init_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserEmailConfiguration__m_getUserEmailEventsConfigurationInterface_0 i64 -> i64
fn UserEmailConfiguration__m_getUserEmailEventsConfigurationInterface_0 (this)
    returning i64
    let this = (jI this)
    return (UserEmailConfiguration__uget_userEmailEventsConfigurationInterface this)
# jsig UserEmailConfiguration__m_setUserEmailEventsConfigurationInterface_1__pO__xUserEmailEventsConfigurationInterface i64 i64 -> i64
fn UserEmailConfiguration__m_setUserEmailEventsConfigurationInterface_1__pO__xUserEmailEventsConfigurationInterface (this p_userEmailEventsConfigurationInterface)
    returning i64
    let this = (jI this)
    let p_userEmailEventsConfigurationInterface = (jI p_userEmailEventsConfigurationInterface)
    local l_userEmailEventsConfigurationInterface : i64 = p_userEmailEventsConfigurationInterface
    (UserEmailConfiguration__uset_userEmailEventsConfigurationInterface this (deref l_userEmailEventsConfigurationInterface))
    return 0:i64

