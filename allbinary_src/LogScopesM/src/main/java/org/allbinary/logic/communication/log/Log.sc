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
# jclass Log extends Object
# jfield Log logFormatUtil specialMessage anyType functionName exception
global Log__sinit = 0:i64
# jsig Log__clinit -> i64
fn Log__clinit ()
    returning i64
    if ((deref Log__sinit) != 0:i64)
        return 0:i64
    Log__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Log__initFields i64 -> i64
fn Log__initFields (this)
    returning i64
    let this = (jI this)
    (Log__uset_logFormatUtil this (LogFormatUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Log__init_4 i64 i64 i64 i64 i64 -> i64
fn Log__init_4 (this p_specialMessage p_anyType p_functionName p_exception)
    returning i64
    let this = (jI this)
    let p_specialMessage = (jI p_specialMessage)
    let p_anyType = (jI p_anyType)
    let p_functionName = (jI p_functionName)
    let p_exception = (jI p_exception)
    local l_specialMessage : i64 = p_specialMessage
    local l_anyType : i64 = p_anyType
    local l_functionName : i64 = p_functionName
    local l_exception : i64 = p_exception
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Log__initFields this)
    (Log__uset_specialMessage this (deref l_specialMessage))
    (Log__uset_anyType this (deref l_anyType))
    (Log__uset_functionName this (deref l_functionName))
    (Log__uset_exception this (deref l_exception))
    return 0:i64
# jsig Log__new_4 i64 i64 i64 i64 -> i64
fn Log__new_4 (p_specialMessage p_anyType p_functionName p_exception)
    returning i64
    let p_specialMessage = (jI p_specialMessage)
    let p_anyType = (jI p_anyType)
    let p_functionName = (jI p_functionName)
    let p_exception = (jI p_exception)
    (Log__clinit)
    local this : i64 = (jnew (deref jcid_Log) (deref jsize_Log))
    (Log__init_4 (deref this) p_specialMessage p_anyType p_functionName p_exception)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Log__m_getSpecialMessage_0 i64 -> i64
fn Log__m_getSpecialMessage_0 (this)
    returning i64
    let this = (jI this)
    return (Log__uget_specialMessage this)
# jsig Log__m_getObject_0 i64 -> i64
fn Log__m_getObject_0 (this)
    returning i64
    let this = (jI this)
    return (Log__uget_anyType this)
# jsig Log__m_getFunctionName_0 i64 -> i64
fn Log__m_getFunctionName_0 (this)
    returning i64
    let this = (jI this)
    return (Log__uget_functionName this)
# jsig Log__m_getThrowable_0 i64 -> i64
fn Log__m_getThrowable_0 (this)
    returning i64
    let this = (jI this)
    return (Log__uget_exception this)
# jsig Log__m_toString_0 i64 -> i64
fn Log__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_className : i64 = (jgetf_EMPTY (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_clazz : i64 = (jr_classNameOf (Log__uget_anyType this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getName_0 (deref l_clazz)) != 0:i64)))
        l_className = (jm_getName_0 (deref l_clazz))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (jm_get_4__hSSSO (Log__uget_logFormatUtil this) (deref l_className) (Log__uget_functionName this) (Log__uget_specialMessage this) (Log__uget_exception this))

