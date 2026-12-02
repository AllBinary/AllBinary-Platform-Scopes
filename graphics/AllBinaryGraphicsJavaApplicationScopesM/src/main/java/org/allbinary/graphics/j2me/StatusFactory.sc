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
# jpackage org.allbinary.graphics.j2me
# jclass StatusFactory extends Object
# jfield StatusFactory logUtil SETSTATUS STATUS_LABEL
global StatusFactory__sinit = 0:i64
global StatusFactory__sv_instance = 0:i64
# jsig StatusFactory__sget_instance -> i64
fn StatusFactory__sget_instance ()
    returning i64
    (StatusFactory__clinit)
    return (deref StatusFactory__sv_instance)
# jsig StatusFactory__sset_instance i64 -> i64
fn StatusFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (StatusFactory__clinit)
    StatusFactory__sv_instance = v
    return v
# jsig StatusFactory__clinit -> i64
fn StatusFactory__clinit ()
    returning i64
    if ((deref StatusFactory__sinit) != 0:i64)
        return 0:i64
    StatusFactory__sinit = 1:i64
    (Object__clinit)
    StatusFactory__sv_instance = (StatusFactory__new_0)
    return 0:i64
# jsig StatusFactory__initFields i64 -> i64
fn StatusFactory__initFields (this)
    returning i64
    let this = (jI this)
    (StatusFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StatusFactory__uset_SETSTATUS this (jr_str "setStatus"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StatusFactory__uset_STATUS_LABEL this (jr_str "Status: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StatusFactory__init_0 i64 -> i64
fn StatusFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (StatusFactory__initFields this)
# jsig StatusFactory__new_0 -> i64
fn StatusFactory__new_0 ()
    returning i64
    (StatusFactory__clinit)
    local this : i64 = (jnew (deref jcid_StatusFactory) (deref jsize_StatusFactory))
    (StatusFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StatusFactory__s_getInstance_0 -> i64
fn StatusFactory__s_getInstance_0 ()
    returning i64
    (StatusFactory__clinit)
    return (StatusFactory__sget_instance)
# jsig StatusFactory__m_setStatusNoLog_1__pS i64 i64 -> i64
fn StatusFactory__m_setStatusNoLog_1__pS (this p_status)
    returning i64
    let this = (jI this)
    let p_status = (jI p_status)
    local l_status : i64 = p_status
    (jm_setText_1__hS (MyFrame__sget_statusJLabel) (deref l_status))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StatusFactory__m_setStatus_1__pS i64 i64 -> i64
fn StatusFactory__m_setStatus_1__pS (this p_status)
    returning i64
    let this = (jI this)
    let p_status = (jI p_status)
    local l_status : i64 = p_status
    (jm_setStatusNoLog_1__hS this (deref l_status))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (StatusFactory__uget_logUtil this) (jr_concat (StatusFactory__uget_STATUS_LABEL this) (deref l_status)) this (StatusFactory__uget_SETSTATUS this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

