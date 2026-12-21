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
# jclass LogFactory extends Object
global LogFactory__sinit = 0:i64
# jsig LogFactory__clinit -> i64
fn LogFactory__clinit ()
    returning i64
    if ((deref LogFactory__sinit) != 0:i64)
        return 0:i64
    LogFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LogFactory__initFields i64 -> i64
fn LogFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LogFactory__init_0 i64 -> i64
fn LogFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LogFactory__initFields this)
# jsig LogFactory__new_0 -> i64
fn LogFactory__new_0 ()
    returning i64
    (LogFactory__clinit)
    local this : i64 = (jnew (deref jcid_LogFactory) (deref jsize_LogFactory))
    (LogFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LogFactory__s_getInstance_4__pSOSO i64 i64 i64 i64 -> i64
fn LogFactory__s_getInstance_4__pSOSO (p_specialMessage p_anyType p_functionName p_exception)
    returning i64
    let p_specialMessage = (jI p_specialMessage)
    let p_anyType = (jI p_anyType)
    let p_functionName = (jI p_functionName)
    let p_exception = (jI p_exception)
    (LogFactory__clinit)
    local l_specialMessage : i64 = p_specialMessage
    local l_anyType : i64 = p_anyType
    local l_functionName : i64 = p_functionName
    local l_exception : i64 = p_exception
    return (Log__new_4 (deref l_specialMessage) (deref l_anyType) (deref l_functionName) (deref l_exception))
# jsig LogFactory__s_getInstanceF_3__pSOS i64 i64 i64 -> i64
fn LogFactory__s_getInstanceF_3__pSOS (p_specialMessage p_anyType p_functionName)
    returning i64
    let p_specialMessage = (jI p_specialMessage)
    let p_anyType = (jI p_anyType)
    let p_functionName = (jI p_functionName)
    (LogFactory__clinit)
    local l_specialMessage : i64 = p_specialMessage
    local l_anyType : i64 = p_anyType
    local l_functionName : i64 = p_functionName
    return 0:i64
# jsig LogFactory__s_getInstanceSE_4__pSSSO i64 i64 i64 i64 -> i64
fn LogFactory__s_getInstanceSE_4__pSSSO (p_specialMessage p_className p_functionName p_exception)
    returning i64
    let p_specialMessage = (jI p_specialMessage)
    let p_className = (jI p_className)
    let p_functionName = (jI p_functionName)
    let p_exception = (jI p_exception)
    (LogFactory__clinit)
    local l_specialMessage : i64 = p_specialMessage
    local l_className : i64 = p_className
    local l_functionName : i64 = p_functionName
    local l_exception : i64 = p_exception
    return (LogFactory__s_getInstance_4__hSSSO__xString_String_String_Any (deref l_specialMessage) (deref l_className) (deref l_functionName) (deref l_exception))

