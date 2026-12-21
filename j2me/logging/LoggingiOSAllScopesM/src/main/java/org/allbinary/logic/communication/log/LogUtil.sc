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
# jclass LogUtil extends Object
# jfield LogUtil logFormatUtil
global LogUtil__sinit = 0:i64
global LogUtil__sv_instance = 0:i64
# jsig LogUtil__sget_instance -> i64
fn LogUtil__sget_instance ()
    returning i64
    (LogUtil__clinit)
    return (deref LogUtil__sv_instance)
# jsig LogUtil__sset_instance i64 -> i64
fn LogUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (LogUtil__clinit)
    LogUtil__sv_instance = v
    return v
global LogUtil__sv_LOG_SUCCESS = 0:i64
# jsig LogUtil__sget_LOG_SUCCESS -> i64
fn LogUtil__sget_LOG_SUCCESS ()
    returning i64
    (LogUtil__clinit)
    return (deref LogUtil__sv_LOG_SUCCESS)
# jsig LogUtil__sset_LOG_SUCCESS i64 -> i64
fn LogUtil__sset_LOG_SUCCESS (v)
    returning i64
    let v = (jI v)
    (LogUtil__clinit)
    LogUtil__sv_LOG_SUCCESS = v
    return v
# jsig LogUtil__clinit -> i64
fn LogUtil__clinit ()
    returning i64
    if ((deref LogUtil__sinit) != 0:i64)
        return 0:i64
    LogUtil__sinit = 1:i64
    (Object__clinit)
    LogUtil__sv_instance = (LogUtil__new_0)
    LogUtil__sv_LOG_SUCCESS = (jr_str "org.allbinary: ")
    return 0:i64
# jsig LogUtil__initFields i64 -> i64
fn LogUtil__initFields (this)
    returning i64
    let this = (jI this)
    (LogUtil__uset_logFormatUtil this (LogFormatUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogUtil__s_getInstance_0 -> i64
fn LogUtil__s_getInstance_0 ()
    returning i64
    (LogUtil__clinit)
    return (LogUtil__sget_instance)
# jsig LogUtil__init_0 i64 -> i64
fn LogUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogUtil__initFields this)
    return 0:i64
# jsig LogUtil__new_0 -> i64
fn LogUtil__new_0 ()
    returning i64
    (LogUtil__clinit)
    local this : i64 = (jnew (deref jcid_LogUtil) (deref jsize_LogUtil))
    (LogUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LogUtil__m_putL_1__pO__xLog i64 i64 -> i64
fn LogUtil__m_putL_1__pO__xLog (this p_log)
    returning i64
    let this = (jI this)
    let p_log = (jI p_log)
    local l_log : i64 = p_log
    local l_specialMessage : i64 = (jm_getSpecialMessage_0 (deref l_log))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_anyType : i64 = (jm_getObject_0 (deref l_log))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_functionName : i64 = (jm_getFunctionName_0 (deref l_log))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_exception : i64 = (jm_getThrowable_0 (deref l_log))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_4__hSOSO__xString_Any_String_Any this (deref l_specialMessage) (deref l_anyType) (deref l_functionName) (deref l_exception))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogUtil__m_putF_3__pSOS__xString_Any_String i64 i64 i64 i64 -> i64
fn LogUtil__m_putF_3__pSOS__xString_Any_String (this p_specialMessage p_anyType p_functionName)
    returning i64
    let this = (jI this)
    let p_specialMessage = (jI p_specialMessage)
    let p_anyType = (jI p_anyType)
    let p_functionName = (jI p_functionName)
    local l_specialMessage : i64 = p_specialMessage
    local l_anyType : i64 = p_anyType
    local l_functionName : i64 = p_functionName
    local l_className : i64 = (jgetf_EMPTY (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jr_classNameOf (deref l_anyType)) != 0:i64)))
        l_className = (jr_newString1 (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_classNameOf (deref l_anyType))) (jgetf_COLON (CommonSeps__s_getInstance_0))) (Integer__s_toHexString_1__hI (jm_hashCode_1__hO__xAny (TsUtil__s_getInstance_0) (deref l_anyType))))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_message : i64 = (jm_getS_3__hSSS (LogUtil__uget_logFormatUtil this) (deref l_className) (deref l_functionName) (deref l_specialMessage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_print (LogUtil__sget_LOG_SUCCESS))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_println (deref l_message))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogUtil__m_putFS_3__pSSS i64 i64 i64 i64 -> i64
fn LogUtil__m_putFS_3__pSSS (this p_specialMessage p_className p_functionName)
    returning i64
    let this = (jI this)
    let p_specialMessage = (jI p_specialMessage)
    let p_className = (jI p_className)
    let p_functionName = (jI p_functionName)
    local l_specialMessage : i64 = p_specialMessage
    local l_className : i64 = p_className
    local l_functionName : i64 = p_functionName
    l_className = (jr_newString1 (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (deref l_className)) (jgetf_COLON (CommonSeps__s_getInstance_0))) (Integer__s_toHexString_1__hI (jm_hashCode_1__hU__xAny (TsUtil__s_getInstance_0) (LogUtil__uget_anyType this))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_message : i64 = (jm_getS_3__hSSS (LogUtil__uget_logFormatUtil this) (deref l_className) (deref l_functionName) (deref l_specialMessage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_print (LogUtil__sget_LOG_SUCCESS))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_println (deref l_message))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogUtil__m_put_4__pSOSO__xString_Any_String_Any i64 i64 i64 i64 i64 -> i64
fn LogUtil__m_put_4__pSOSO__xString_Any_String_Any (this p_specialMessage p_anyType p_functionName p_exception)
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
    local l_className : i64 = (jgetf_EMPTY (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jr_classNameOf (deref l_anyType)) != 0:i64)))
        l_className = (jr_newString1 (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_classNameOf (deref l_anyType))) (jgetf_COLON (CommonSeps__s_getInstance_0))) (Integer__s_toHexString_1__hI (jm_hashCode_1__hO__xAny (TsUtil__s_getInstance_0) (deref l_anyType))))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_message : i64 = (jm_get_4__hSSSO__xString_String_String_Any (LogUtil__uget_logFormatUtil this) (deref l_className) (deref l_functionName) (deref l_specialMessage) (deref l_exception))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_print (LogUtil__sget_LOG_SUCCESS))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_println (deref l_message))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

