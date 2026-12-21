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
# jpackage org.allbinary.logic.communication.smtp.event.modules.log
# jclass LogUserEmailEventListenerModule extends Object implements UserEmailEventListenerInterface
# jfield LogUserEmailEventListenerModule logUtil
global LogUserEmailEventListenerModule__sinit = 0:i64
# jsig LogUserEmailEventListenerModule__clinit -> i64
fn LogUserEmailEventListenerModule__clinit ()
    returning i64
    if ((deref LogUserEmailEventListenerModule__sinit) != 0:i64)
        return 0:i64
    LogUserEmailEventListenerModule__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LogUserEmailEventListenerModule__initFields i64 -> i64
fn LogUserEmailEventListenerModule__initFields (this)
    returning i64
    let this = (jI this)
    (LogUserEmailEventListenerModule__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogUserEmailEventListenerModule__init_0 i64 -> i64
fn LogUserEmailEventListenerModule__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogUserEmailEventListenerModule__initFields this)
    return 0:i64
# jsig LogUserEmailEventListenerModule__new_0 -> i64
fn LogUserEmailEventListenerModule__new_0 ()
    returning i64
    (LogUserEmailEventListenerModule__clinit)
    local this : i64 = (jnew (deref jcid_LogUserEmailEventListenerModule) (deref jsize_LogUserEmailEventListenerModule))
    (LogUserEmailEventListenerModule__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LogUserEmailEventListenerModule__m_onEmailSendRequest_1__pO__xEmailEvent i64 i64 -> i64
fn LogUserEmailEventListenerModule__m_onEmailSendRequest_1__pO__xEmailEvent (this p_userEmailInfoEvent)
    returning i64
    let this = (jI this)
    let p_userEmailInfoEvent = (jI p_userEmailInfoEvent)
    local l_userEmailInfoEvent : i64 = p_userEmailInfoEvent
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        local l_message : i64 = (jr_concat (jr_str "Logging EmailEvent - Temporary Listener for debugging.\x0A\x0A") (jm_toString_0 (deref l_userEmailInfoEvent)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (LogUserEmailEventListenerModule__uget_logUtil this) (deref l_message) this (jr_str "onEmailSendRequest"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

