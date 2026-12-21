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
# jpackage org.allbinary.logic.java.exception
# jclass ExceptionUtil extends Object
# jfield ExceptionUtil NONE
global ExceptionUtil__sinit = 0:i64
global ExceptionUtil__sv_instance = 0:i64
# jsig ExceptionUtil__sget_instance -> i64
fn ExceptionUtil__sget_instance ()
    returning i64
    (ExceptionUtil__clinit)
    return (deref ExceptionUtil__sv_instance)
# jsig ExceptionUtil__sset_instance i64 -> i64
fn ExceptionUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ExceptionUtil__clinit)
    ExceptionUtil__sv_instance = v
    return v
global ExceptionUtil__sv_PRETEND_EXCEPTION = 0:i64
# jsig ExceptionUtil__sget_PRETEND_EXCEPTION -> i64
fn ExceptionUtil__sget_PRETEND_EXCEPTION ()
    returning i64
    (ExceptionUtil__clinit)
    return (deref ExceptionUtil__sv_PRETEND_EXCEPTION)
# jsig ExceptionUtil__sset_PRETEND_EXCEPTION i64 -> i64
fn ExceptionUtil__sset_PRETEND_EXCEPTION (v)
    returning i64
    let v = (jI v)
    (ExceptionUtil__clinit)
    ExceptionUtil__sv_PRETEND_EXCEPTION = v
    return v
# jsig ExceptionUtil__clinit -> i64
fn ExceptionUtil__clinit ()
    returning i64
    if ((deref ExceptionUtil__sinit) != 0:i64)
        return 0:i64
    ExceptionUtil__sinit = 1:i64
    (Object__clinit)
    ExceptionUtil__sv_instance = (ExceptionUtil__new_0)
    ExceptionUtil__sv_PRETEND_EXCEPTION = (Exception__new_1 (jr_str "Not Really An Exception"))
    return 0:i64
# jsig ExceptionUtil__initFields i64 -> i64
fn ExceptionUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ExceptionUtil__uset_NONE this (jr_str "No Stack Trace"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ExceptionUtil__s_getInstance_0 -> i64
fn ExceptionUtil__s_getInstance_0 ()
    returning i64
    (ExceptionUtil__clinit)
    return (ExceptionUtil__sget_instance)
# jsig ExceptionUtil__init_0 i64 -> i64
fn ExceptionUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ExceptionUtil__initFields this)
    return 0:i64
# jsig ExceptionUtil__new_0 -> i64
fn ExceptionUtil__new_0 ()
    returning i64
    (ExceptionUtil__clinit)
    local this : i64 = (jnew (deref jcid_ExceptionUtil) (deref jsize_ExceptionUtil))
    (ExceptionUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ExceptionUtil__m_getStackTrace_1__pO__xThrowable i64 i64 -> i64
fn ExceptionUtil__m_getStackTrace_1__pO__xThrowable (this p_e)
    returning i64
    let this = (jI this)
    let p_e = (jI p_e)
    local l_e : i64 = p_e
    if (jt (jb ((deref l_e) != 0:i64)))
        local l_byteArrayOutputStream : i64 = (ByteArrayOutputStream__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_printStream : i64 = (PrintStream__new_1 (deref l_byteArrayOutputStream))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_printStackTrace_1__hO__xPrintStream (deref l_e) (deref l_printStream))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_output : i64 = (jm_toString_0 (deref l_byteArrayOutputStream))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jr_newString1 (deref l_output))
    return (ExceptionUtil__uget_NONE this)

