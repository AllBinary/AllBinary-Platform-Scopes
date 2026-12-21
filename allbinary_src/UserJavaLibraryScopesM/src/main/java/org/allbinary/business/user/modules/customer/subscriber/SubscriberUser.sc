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
# jpackage org.allbinary.business.user.modules.customer.subscriber
# jclass SubscriberUser extends User
# jfield SubscriberUser subscription
global SubscriberUser__sinit = 0:i64
# jsig SubscriberUser__clinit -> i64
fn SubscriberUser__clinit ()
    returning i64
    if ((deref SubscriberUser__sinit) != 0:i64)
        return 0:i64
    SubscriberUser__sinit = 1:i64
    (User__clinit)
    return 0:i64
# jsig SubscriberUser__initFields i64 -> i64
fn SubscriberUser__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SubscriberUser__init_0 i64 -> i64
fn SubscriberUser__init_0 (this)
    returning i64
    let this = (jI this)
    (User__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SubscriberUser__initFields this)
    (SubscriberUser__uset_subscription this (Subscription__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SubscriberUser__new_0 -> i64
fn SubscriberUser__new_0 ()
    returning i64
    (SubscriberUser__clinit)
    local this : i64 = (jnew (deref jcid_SubscriberUser) (deref jsize_SubscriberUser))
    (SubscriberUser__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SubscriberUser__init_1 i64 i64 -> i64
fn SubscriberUser__init_1 (this p_userHashMap)
    returning i64
    let this = (jI this)
    let p_userHashMap = (jI p_userHashMap)
    local l_userHashMap : i64 = p_userHashMap
    (User__init_1 this (deref l_userHashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SubscriberUser__initFields this)
    (SubscriberUser__uset_subscription this (Subscription__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SubscriberUser__new_1 i64 -> i64
fn SubscriberUser__new_1 (p_userHashMap)
    returning i64
    let p_userHashMap = (jI p_userHashMap)
    (SubscriberUser__clinit)
    local this : i64 = (jnew (deref jcid_SubscriberUser) (deref jsize_SubscriberUser))
    (SubscriberUser__init_1 (deref this) p_userHashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SubscriberUser__m_validateSession_1__pO__xWeblisketSessionInterface i64 i64 -> i64
fn SubscriberUser__m_validateSession_1__pO__xWeblisketSessionInterface (this p_weblisketSession)
    returning i64
    let this = (jI this)
    let p_weblisketSession = (jI p_weblisketSession)
    local l_weblisketSession : i64 = p_weblisketSession
    (User__m_validateSession_1__hO__xWeblisketSessionInterface this (deref l_weblisketSession))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateSession_1__hO__xWeblisketSessionInterface this (deref l_weblisketSession))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SubscriberUser__m_updateSession_1__pO__xWeblisketSessionInterface i64 i64 -> i64
fn SubscriberUser__m_updateSession_1__pO__xWeblisketSessionInterface (this p_weblisketSession)
    returning i64
    let this = (jI this)
    let p_weblisketSession = (jI p_weblisketSession)
    local l_weblisketSession : i64 = p_weblisketSession
    (jm_setStoreName_1__hU (deref l_weblisketSession) (jm_getPermissions_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SubscriberUser__m_isSessionValid_0 i64 -> i64
fn SubscriberUser__m_isSessionValid_0 (this)
    returning i64
    let this = (jI this)
    return (jm_isSubscribed_0 (SubscriberUser__uget_subscription this))

