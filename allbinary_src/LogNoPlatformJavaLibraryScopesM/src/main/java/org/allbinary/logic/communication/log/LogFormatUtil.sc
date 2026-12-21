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
# jpackage org.allbinary.logic.communication.log
# jclass LogFormatUtil extends Object
global LogFormatUtil__sinit = 0:i64
global LogFormatUtil__sv_instance = 0:i64
# jsig LogFormatUtil__sget_instance -> i64
fn LogFormatUtil__sget_instance ()
    returning i64
    (LogFormatUtil__clinit)
    return (deref LogFormatUtil__sv_instance)
# jsig LogFormatUtil__sset_instance i64 -> i64
fn LogFormatUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (LogFormatUtil__clinit)
    LogFormatUtil__sv_instance = v
    return v
# jsig LogFormatUtil__clinit -> i64
fn LogFormatUtil__clinit ()
    returning i64
    if ((deref LogFormatUtil__sinit) != 0:i64)
        return 0:i64
    LogFormatUtil__sinit = 1:i64
    (Object__clinit)
    LogFormatUtil__sv_instance = (LogFormatUtil__new_0)
    return 0:i64
# jsig LogFormatUtil__initFields i64 -> i64
fn LogFormatUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LogFormatUtil__s_getInstance_0 -> i64
fn LogFormatUtil__s_getInstance_0 ()
    returning i64
    (LogFormatUtil__clinit)
    return (LogFormatUtil__sget_instance)
# jsig LogFormatUtil__init_0 i64 -> i64
fn LogFormatUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogFormatUtil__initFields this)
    return 0:i64
# jsig LogFormatUtil__new_0 -> i64
fn LogFormatUtil__new_0 ()
    returning i64
    (LogFormatUtil__clinit)
    local this : i64 = (jnew (deref jcid_LogFormatUtil) (deref jsize_LogFormatUtil))
    (LogFormatUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LogFormatUtil__m_get_4__pSSSO__xString_String_String_Any i64 i64 i64 i64 i64 -> i64
fn LogFormatUtil__m_get_4__pSSSO__xString_String_String_Any (this p_className p_functionName p_specialMessage p_exception)
    returning i64
    let this = (jI this)
    let p_className = (jI p_className)
    let p_functionName = (jI p_functionName)
    let p_specialMessage = (jI p_specialMessage)
    let p_exception = (jI p_exception)
    local l_className : i64 = p_className
    local l_functionName : i64 = p_functionName
    local l_specialMessage : i64 = p_specialMessage
    local l_exception : i64 = p_exception
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogFormatUtil__m_getS_3__pSSS i64 i64 i64 i64 -> i64
fn LogFormatUtil__m_getS_3__pSSS (this p_className p_functionName p_specialMessage)
    returning i64
    let this = (jI this)
    let p_className = (jI p_className)
    let p_functionName = (jI p_functionName)
    let p_specialMessage = (jI p_specialMessage)
    local l_className : i64 = p_className
    local l_functionName : i64 = p_functionName
    local l_specialMessage : i64 = p_specialMessage
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogFormatUtil__m_getO_1__pO__xAny i64 i64 -> i64
fn LogFormatUtil__m_getO_1__pO__xAny (this p_exception)
    returning i64
    let this = (jI this)
    let p_exception = (jI p_exception)
    local l_exception : i64 = p_exception
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

