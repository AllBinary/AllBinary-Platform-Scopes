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
# jpackage org.allbinary.logic.communication.smtp.event
# jclass EmailEvent extends EventObject
# jfield EmailEvent emailInfo userEmailEventNameData attempts
global EmailEvent__sinit = 0:i64
# jsig EmailEvent__clinit -> i64
fn EmailEvent__clinit ()
    returning i64
    if ((deref EmailEvent__sinit) != 0:i64)
        return 0:i64
    EmailEvent__sinit = 1:i64
    (EventObject__clinit)
    return 0:i64
# jsig EmailEvent__initFields i64 -> i64
fn EmailEvent__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig EmailEvent__init_4 i64 i64 i64 i64 i64 -> i64
fn EmailEvent__init_4 (this p_emailEventHandler p_userEmailEventNameData p_emailInfo p_attempts)
    returning i64
    let this = (jI this)
    let p_emailEventHandler = (jI p_emailEventHandler)
    let p_userEmailEventNameData = (jI p_userEmailEventNameData)
    let p_emailInfo = (jI p_emailInfo)
    let p_attempts = (jI p_attempts)
    local l_emailEventHandler : i64 = p_emailEventHandler
    local l_userEmailEventNameData : i64 = p_userEmailEventNameData
    local l_emailInfo : i64 = p_emailInfo
    local l_attempts : i64 = p_attempts
    (EventObject__init_1 this (deref l_emailEventHandler))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EmailEvent__initFields this)
    (EmailEvent__uset_userEmailEventNameData this (deref l_userEmailEventNameData))
    (EmailEvent__uset_emailInfo this (deref l_emailInfo))
    return 0:i64
# jsig EmailEvent__new_4 i64 i64 i64 i64 -> i64
fn EmailEvent__new_4 (p_emailEventHandler p_userEmailEventNameData p_emailInfo p_attempts)
    returning i64
    let p_emailEventHandler = (jI p_emailEventHandler)
    let p_userEmailEventNameData = (jI p_userEmailEventNameData)
    let p_emailInfo = (jI p_emailInfo)
    let p_attempts = (jI p_attempts)
    (EmailEvent__clinit)
    local this : i64 = (jnew (deref jcid_EmailEvent) (deref jsize_EmailEvent))
    (EmailEvent__init_4 (deref this) p_emailEventHandler p_userEmailEventNameData p_emailInfo p_attempts)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig EmailEvent__m_getEmailInfo_0 i64 -> i64
fn EmailEvent__m_getEmailInfo_0 (this)
    returning i64
    let this = (jI this)
    return (EmailEvent__uget_emailInfo this)
# jsig EmailEvent__m_getAttempts_0 i64 -> i64
fn EmailEvent__m_getAttempts_0 (this)
    returning i64
    let this = (jI this)
    return (EmailEvent__uget_attempts this)
# jsig EmailEvent__m_setAttempts_1__pI i64 i64 -> i64
fn EmailEvent__m_setAttempts_1__pI (this p_attempts)
    returning i64
    let this = (jI this)
    let p_attempts = (jI p_attempts)
    local l_attempts : i64 = p_attempts
    (EmailEvent__uset_attempts this (deref l_attempts))
    return 0:i64
# jsig EmailEvent__m_toString_0 i64 -> i64
fn EmailEvent__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "EmailEvent Log: \x0A"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Event Name: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (EmailEvent__uget_userEmailEventNameData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jm_getEmailInfo_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0ANumber of Attempts: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getAttempts_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

