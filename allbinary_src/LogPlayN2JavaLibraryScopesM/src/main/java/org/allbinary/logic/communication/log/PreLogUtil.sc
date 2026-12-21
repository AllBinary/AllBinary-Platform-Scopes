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
# jclass PreLogUtil extends Object
# jabstract PreLogUtil getClassName_1
global PreLogUtil__sinit = 0:i64
global PreLogUtil__sv_LOG_SUCCESS = 0:i64
# jsig PreLogUtil__sget_LOG_SUCCESS -> i64
fn PreLogUtil__sget_LOG_SUCCESS ()
    returning i64
    (PreLogUtil__clinit)
    return (deref PreLogUtil__sv_LOG_SUCCESS)
# jsig PreLogUtil__sset_LOG_SUCCESS i64 -> i64
fn PreLogUtil__sset_LOG_SUCCESS (v)
    returning i64
    let v = (jI v)
    (PreLogUtil__clinit)
    PreLogUtil__sv_LOG_SUCCESS = v
    return v
# jsig PreLogUtil__clinit -> i64
fn PreLogUtil__clinit ()
    returning i64
    if ((deref PreLogUtil__sinit) != 0:i64)
        return 0:i64
    PreLogUtil__sinit = 1:i64
    (Object__clinit)
    PreLogUtil__sv_LOG_SUCCESS = (jr_str "org.allbinary: ")
    return 0:i64
# jsig PreLogUtil__initFields i64 -> i64
fn PreLogUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PreLogUtil__init_0 i64 -> i64
fn PreLogUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreLogUtil__initFields this)
    return 0:i64
# jsig PreLogUtil__new_0 -> i64
fn PreLogUtil__new_0 ()
    returning i64
    (PreLogUtil__clinit)
    local this : i64 = (jnew (deref jcid_PreLogUtil) (deref jsize_PreLogUtil))
    (PreLogUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PreLogUtil__s_put_3__pSOS i64 i64 i64 -> i64
fn PreLogUtil__s_put_3__pSOS (p_specialMessage p_anyType p_functionName)
    returning i64
    let p_specialMessage = (jI p_specialMessage)
    let p_anyType = (jI p_anyType)
    let p_functionName = (jI p_functionName)
    (PreLogUtil__clinit)
    local l_specialMessage : i64 = p_specialMessage
    local l_anyType : i64 = p_anyType
    local l_functionName : i64 = p_functionName
    local l_className : i64 = (PreLogUtil__s_getClassName_1__hO__xAny (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_className) == 0:i64)))
        l_className = (jgetf_EMPTY (CommonStrings__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    l_className = (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (deref l_className)) (jgetf_FORWARD_SLASH (CommonSeps__s_getInstance_0))) (jm_toString_1__hO__xAny (StringUtil__s_getInstance_0) (deref l_anyType))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_message : i64 = (jm_getS_3__hSSS (LogFormatUtil__s_getInstance_0) (deref l_className) (deref l_functionName) (deref l_specialMessage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_debug_1__hS (jm_log_0 (PlayN__s_getInstance_0)) (jr_concat (PreLogUtil__sget_LOG_SUCCESS) (deref l_message)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PreLogUtil__s_putOE_4__pSOSO i64 i64 i64 i64 -> i64
fn PreLogUtil__s_putOE_4__pSOSO (p_specialMessage p_anyType p_functionName p_exception)
    returning i64
    let p_specialMessage = (jI p_specialMessage)
    let p_anyType = (jI p_anyType)
    let p_functionName = (jI p_functionName)
    let p_exception = (jI p_exception)
    (PreLogUtil__clinit)
    local l_specialMessage : i64 = p_specialMessage
    local l_anyType : i64 = p_anyType
    local l_functionName : i64 = p_functionName
    local l_exception : i64 = p_exception
    local l_className : i64 = (PreLogUtil__s_getClassName_1__hO__xAny (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_className) == 0:i64)))
        l_className = (jgetf_EMPTY (CommonStrings__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    l_className = (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (deref l_className)) (jgetf_FORWARD_SLASH (CommonSeps__s_getInstance_0))) (jm_toString_1__hO__xAny (StringUtil__s_getInstance_0) (deref l_anyType))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_message : i64 = (jm_get_4__hSSSO__xString_String_String_Any (LogFormatUtil__s_getInstance_0) (deref l_className) (deref l_functionName) (deref l_specialMessage) (deref l_exception))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_error_2__hSO__xString_Throwable (jm_log_0 (PlayN__s_getInstance_0)) (jr_concat (PreLogUtil__sget_LOG_SUCCESS) (deref l_message)) (deref l_exception))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PreLogUtil__s_putS_3__pSSS i64 i64 i64 -> i64
fn PreLogUtil__s_putS_3__pSSS (p_specialMessage p_className p_functionName)
    returning i64
    let p_specialMessage = (jI p_specialMessage)
    let p_className = (jI p_className)
    let p_functionName = (jI p_functionName)
    (PreLogUtil__clinit)
    local l_specialMessage : i64 = p_specialMessage
    local l_className : i64 = p_className
    local l_functionName : i64 = p_functionName
    local l_message : i64 = (jm_getS_3__hSSS (LogFormatUtil__s_getInstance_0) (deref l_className) (deref l_functionName) (deref l_specialMessage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_debug_1__hS (jm_log_0 (PlayN__s_getInstance_0)) (jr_concat (PreLogUtil__sget_LOG_SUCCESS) (deref l_message)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PreLogUtil__s_putSE_4__pSSSO i64 i64 i64 i64 -> i64
fn PreLogUtil__s_putSE_4__pSSSO (p_specialMessage p_className p_functionName p_exception)
    returning i64
    let p_specialMessage = (jI p_specialMessage)
    let p_className = (jI p_className)
    let p_functionName = (jI p_functionName)
    let p_exception = (jI p_exception)
    (PreLogUtil__clinit)
    local l_specialMessage : i64 = p_specialMessage
    local l_className : i64 = p_className
    local l_functionName : i64 = p_functionName
    local l_exception : i64 = p_exception
    local l_message : i64 = (jm_get_4__hSSSO__xString_String_String_Any (LogFormatUtil__s_getInstance_0) (deref l_className) (deref l_functionName) (deref l_specialMessage) (deref l_exception))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_error_2__hSO__xString_Throwable (jm_log_0 (PlayN__s_getInstance_0)) (jr_concat (PreLogUtil__sget_LOG_SUCCESS) (deref l_message)) (deref l_exception))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

