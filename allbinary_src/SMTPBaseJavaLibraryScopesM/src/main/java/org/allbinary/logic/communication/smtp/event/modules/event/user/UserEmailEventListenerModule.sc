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
# jpackage org.allbinary.logic.communication.smtp.event.modules.event.user
# jclass UserEmailEventListenerModule extends Object implements UserEmailEventListenerInterface
# jfield UserEmailEventListenerModule logUtil userInterface
global UserEmailEventListenerModule__sinit = 0:i64
# jsig UserEmailEventListenerModule__clinit -> i64
fn UserEmailEventListenerModule__clinit ()
    returning i64
    if ((deref UserEmailEventListenerModule__sinit) != 0:i64)
        return 0:i64
    UserEmailEventListenerModule__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig UserEmailEventListenerModule__initFields i64 -> i64
fn UserEmailEventListenerModule__initFields (this)
    returning i64
    let this = (jI this)
    (UserEmailEventListenerModule__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEmailEventListenerModule__init_1 i64 i64 -> i64
fn UserEmailEventListenerModule__init_1 (this p_userInterface)
    returning i64
    let this = (jI this)
    let p_userInterface = (jI p_userInterface)
    local l_userInterface : i64 = p_userInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailEventListenerModule__initFields this)
    (UserEmailEventListenerModule__uset_userInterface this (deref l_userInterface))
    return 0:i64
# jsig UserEmailEventListenerModule__new_1 i64 -> i64
fn UserEmailEventListenerModule__new_1 (p_userInterface)
    returning i64
    let p_userInterface = (jI p_userInterface)
    (UserEmailEventListenerModule__clinit)
    local this : i64 = (jnew (deref jcid_UserEmailEventListenerModule) (deref jsize_UserEmailEventListenerModule))
    (UserEmailEventListenerModule__init_1 (deref this) p_userInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserEmailEventListenerModule__m_onEmailSendFailure_1__pO__xEmailEvent i64 i64 -> i64
fn UserEmailEventListenerModule__m_onEmailSendFailure_1__pO__xEmailEvent (this p_emailEvent)
    returning i64
    let this = (jI this)
    let p_emailEvent = (jI p_emailEvent)
    local l_emailEvent : i64 = p_emailEvent
    local l_to : i64 = (jm_getSecondaryEmail_0 (UserEmailEventListenerModule__uget_userInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_email : i64 = (BasicEmail__new_2 (jm_getEmailInfo_0 (deref l_emailEvent)) (deref l_to))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_offer_1__hO__xEmailInterface (EmailQueueFactory__s_getInstance_0) (jm_getEmail_0 (deref l_email)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEmailEventListenerModule__m_onEmailSendRequest_1__pO__xEmailEvent i64 i64 -> i64
fn UserEmailEventListenerModule__m_onEmailSendRequest_1__pO__xEmailEvent (this p_emailEvent)
    returning i64
    let this = (jI this)
    let p_emailEvent = (jI p_emailEvent)
    local l_emailEvent : i64 = p_emailEvent
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (UserEmailEventListenerModule__uget_logUtil this) (jr_concat (jr_str "Add Email To Que For Sending: ") (jm_toString_0 (deref l_emailEvent))) this (jr_str "onEmailSendRequest"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_to : i64 = (jm_getMainEmail_0 (UserEmailEventListenerModule__uget_userInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_email : i64 = (BasicEmail__new_2 (jm_getEmailInfo_0 (deref l_emailEvent)) (deref l_to))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_offer_1__hO__xEmailInterface (EmailQueueFactory__s_getInstance_0) (jm_getEmail_0 (deref l_email)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

