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
# jpackage org.allbinary.game.input
# jclass TextNotificationUtil extends Object
# jfield TextNotificationUtil TWO FALSE gameNotificationEventHandler
global TextNotificationUtil__sinit = 0:i64
global TextNotificationUtil__sv_instance = 0:i64
# jsig TextNotificationUtil__sget_instance -> i64
fn TextNotificationUtil__sget_instance ()
    returning i64
    (TextNotificationUtil__clinit)
    return (deref TextNotificationUtil__sv_instance)
# jsig TextNotificationUtil__sset_instance i64 -> i64
fn TextNotificationUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (TextNotificationUtil__clinit)
    TextNotificationUtil__sv_instance = v
    return v
# jsig TextNotificationUtil__clinit -> i64
fn TextNotificationUtil__clinit ()
    returning i64
    if ((deref TextNotificationUtil__sinit) != 0:i64)
        return 0:i64
    TextNotificationUtil__sinit = 1:i64
    (Object__clinit)
    TextNotificationUtil__sv_instance = (TextNotificationUtil__new_0)
    return 0:i64
# jsig TextNotificationUtil__initFields i64 -> i64
fn TextNotificationUtil__initFields (this)
    returning i64
    let this = (jI this)
    (TextNotificationUtil__uset_TWO this (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 2:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TextNotificationUtil__uset_FALSE this (jgetf_FALSE (BooleanFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TextNotificationUtil__uset_gameNotificationEventHandler this (GameNotificationEventHandler__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TextNotificationUtil__init_0 i64 -> i64
fn TextNotificationUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TextNotificationUtil__initFields this)
# jsig TextNotificationUtil__new_0 -> i64
fn TextNotificationUtil__new_0 ()
    returning i64
    (TextNotificationUtil__clinit)
    local this : i64 = (jnew (deref jcid_TextNotificationUtil) (deref jsize_TextNotificationUtil))
    (TextNotificationUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TextNotificationUtil__s_getInstance_0 -> i64
fn TextNotificationUtil__s_getInstance_0 ()
    returning i64
    (TextNotificationUtil__clinit)
    return (TextNotificationUtil__sget_instance)
# jsig TextNotificationUtil__m_fireError_1__pS i64 i64 -> i64
fn TextNotificationUtil__m_fireError_1__pS (this p_message)
    returning i64
    let this = (jI this)
    let p_message = (jI p_message)
    local l_message : i64 = p_message
    (jm_add_1__hU (PrimaryPlayerQueueFactory__s_getInstance_0) (ErrorSound__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fire_1__hS this (deref l_message))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TextNotificationUtil__m_fireNew_1__pS i64 i64 -> i64
fn TextNotificationUtil__m_fireNew_1__pS (this p_message)
    returning i64
    let this = (jI this)
    let p_message = (jI p_message)
    local l_message : i64 = p_message
    (jm_add_1__hU (PrimaryPlayerQueueFactory__s_getInstance_0) (SelectSound__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fire_1__hS this (deref l_message))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TextNotificationUtil__m_fireSuccess_1__pS i64 i64 -> i64
fn TextNotificationUtil__m_fireSuccess_1__pS (this p_message)
    returning i64
    let this = (jI this)
    let p_message = (jI p_message)
    local l_message : i64 = p_message
    (jm_add_1__hU (PrimaryPlayerQueueFactory__s_getInstance_0) (SelectSound__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fire_1__hS this (deref l_message))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TextNotificationUtil__m_fire_1__pS i64 i64 -> i64
fn TextNotificationUtil__m_fire_1__pS (this p_message)
    returning i64
    let this = (jI this)
    let p_message = (jI p_message)
    local l_message : i64 = p_message
    local l_gameNotificationEvent : i64 = (GameNotificationEvent__new_5 this (deref l_message) (TextNotificationUtil__uget_TWO this) (jgetf_RED (BasicColorFactory__s_getInstance_0)) (TextNotificationUtil__uget_FALSE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fireEvent_1__hO__xGameNotificationEvent (TextNotificationUtil__uget_gameNotificationEventHandler this) (deref l_gameNotificationEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

