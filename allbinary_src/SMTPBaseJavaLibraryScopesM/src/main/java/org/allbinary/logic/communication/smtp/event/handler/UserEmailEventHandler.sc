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
# jclass UserEmailEventHandler extends Object
# jfield UserEmailEventHandler emailVector emailInfo userEmailEventNameData
global UserEmailEventHandler__sinit = 0:i64
# jsig UserEmailEventHandler__clinit -> i64
fn UserEmailEventHandler__clinit ()
    returning i64
    if ((deref UserEmailEventHandler__sinit) != 0:i64)
        return 0:i64
    UserEmailEventHandler__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig UserEmailEventHandler__initFields i64 -> i64
fn UserEmailEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UserEmailEventHandler__init_0 i64 -> i64
fn UserEmailEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailEventHandler__initFields this)
    (UserEmailEventHandler__uset_emailVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEmailEventHandler__new_0 -> i64
fn UserEmailEventHandler__new_0 ()
    returning i64
    (UserEmailEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_UserEmailEventHandler) (deref jsize_UserEmailEventHandler))
    (UserEmailEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserEmailEventHandler__m_receiveEmailInfo_2__pOO__xUserEmailEventNameData_EmailInfo i64 i64 i64 -> i64
fn UserEmailEventHandler__m_receiveEmailInfo_2__pOO__xUserEmailEventNameData_EmailInfo (this p_userEmailEventNameData p_emailInfo)
    returning i64
    let this = (jI this)
    let p_userEmailEventNameData = (jI p_userEmailEventNameData)
    let p_emailInfo = (jI p_emailInfo)
    local l_userEmailEventNameData : i64 = p_userEmailEventNameData
    local l_emailInfo : i64 = p_emailInfo
    (UserEmailEventHandler__uset_userEmailEventNameData this (deref l_userEmailEventNameData))
    (UserEmailEventHandler__uset_emailInfo this (deref l_emailInfo))
    (jm_fireEmailEvent_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEmailEventHandler__m_addListener_1__pO__xBasicArrayList i64 i64 -> i64
fn UserEmailEventHandler__m_addListener_1__pO__xBasicArrayList (this p_vector)
    returning i64
    let this = (jI this)
    let p_vector = (jI p_vector)
    local l_vector : i64 = p_vector
    local l_size : i64 = (jm_size_0 (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N68325 : bool = true
    loop ()
        if (not (deref jfirst_N68325))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68325 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_userEmailEventListenerInterface : i64 = (jm_get_1__hI (deref l_vector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addListener_1__hO__xUserEmailEventListenerInterface this (deref l_userEmailEventListenerInterface))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEmailEventHandler__m_addListener_1__pO__xUserEmailEventListenerInterface i64 i64 -> i64
fn UserEmailEventHandler__m_addListener_1__pO__xUserEmailEventListenerInterface (this p_emailEventListenerInterface)
    returning i64
    let this = (jI this)
    let p_emailEventListenerInterface = (jI p_emailEventListenerInterface)
    local l_emailEventListenerInterface : i64 = p_emailEventListenerInterface
    (jm_add_1__hO__xUserEmailEventListenerInterface (UserEmailEventHandler__uget_emailVector this) (deref l_emailEventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEmailEventHandler__m_removeListener_1__pO__xUserEmailEventListenerInterface i64 i64 -> i64
fn UserEmailEventHandler__m_removeListener_1__pO__xUserEmailEventListenerInterface (this p_emailEventListenerInterface)
    returning i64
    let this = (jI this)
    let p_emailEventListenerInterface = (jI p_emailEventListenerInterface)
    local l_emailEventListenerInterface : i64 = p_emailEventListenerInterface
    (jm_remove_1__hO__xUserEmailEventListenerInterface (UserEmailEventHandler__uget_emailVector this) (deref l_emailEventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserEmailEventHandler__m_fireEmailEvent_0 i64 -> i64
fn UserEmailEventHandler__m_fireEmailEvent_0 (this)
    returning i64
    let this = (jI this)
    local l_emailEvent : i64 = (EmailEvent__new_4 this (UserEmailEventHandler__uget_userEmailEventNameData this) (UserEmailEventHandler__uget_emailInfo this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (UserEmailEventHandler__uget_emailVector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N68826 : bool = true
    loop ()
        if (not (deref jfirst_N68826))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68826 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_emailEventListenerInterface : i64 = (jm_get_1__hI (UserEmailEventHandler__uget_emailVector this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_onEmailSendRequest_1__hO__xEmailEvent (deref l_emailEventListenerInterface) (deref l_emailEvent))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

