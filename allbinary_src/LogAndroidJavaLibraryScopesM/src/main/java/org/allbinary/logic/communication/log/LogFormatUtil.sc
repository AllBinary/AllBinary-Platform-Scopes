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
# jfield LogFormatUtil timeStampUtil commonSeps NONE LOG_ERROR EMPTY STACK_TRACE TIME CLASS_NAME FUNCTION_CALL SPECIAL_MESSAGE stringUtil exceptionUtil nullUtil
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
    (LogFormatUtil__uset_timeStampUtil this (TimeStampUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogFormatUtil__uset_commonSeps this (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogFormatUtil__uset_NONE this (jr_str "None"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogFormatUtil__uset_LOG_ERROR this (jr_str "\x0ALog-Error: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogFormatUtil__uset_EMPTY this (jr_str "Empty"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogFormatUtil__uset_STACK_TRACE this (jr_str "\x0AStack Trace: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogFormatUtil__uset_TIME this (jr_str "Time: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogFormatUtil__uset_CLASS_NAME this (jgetf_SPACE (LogFormatUtil__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogFormatUtil__uset_FUNCTION_CALL this (jgetf_COLON_SEP (CommonLabels__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogFormatUtil__uset_SPECIAL_MESSAGE this (jr_str "> "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogFormatUtil__uset_stringUtil this (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogFormatUtil__uset_exceptionUtil this (ExceptionUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogFormatUtil__uset_nullUtil this (NullUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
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
    local l_stringBuffer : i64 = (jm_getF_2__hSS this (deref l_className) (deref l_functionName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getO_1__hO__xAny this (deref l_exception))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (LogFormatUtil__uget_SPECIAL_MESSAGE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_specialMessage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (LogFormatUtil__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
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
    local l_stringBuffer : i64 = (jm_getF_2__hSS this (deref l_className) (deref l_functionName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (LogFormatUtil__uget_SPECIAL_MESSAGE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_specialMessage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (LogFormatUtil__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig LogFormatUtil__m_getF_2__pSS i64 i64 i64 -> i64
fn LogFormatUtil__m_getF_2__pSS (this p_className p_functionName)
    returning i64
    let this = (jI this)
    let p_className = (jI p_className)
    let p_functionName = (jI p_functionName)
    local l_className : i64 = p_className
    local l_functionName : i64 = p_functionName
    if (jt (jb ((deref l_functionName) == 0:i64)))
        l_functionName = (LogFormatUtil__uget_NONE this)
        _;
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (LogFormatUtil__uget_TIME this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getAsString_0 (LogFormatUtil__uget_timeStampUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (LogFormatUtil__uget_CLASS_NAME this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_className))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (LogFormatUtil__uget_FUNCTION_CALL this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_functionName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_stringBuffer)
# jsig LogFormatUtil__m_getO_1__pO__xAny i64 i64 -> i64
fn LogFormatUtil__m_getO_1__pO__xAny (this p_exception)
    returning i64
    let this = (jI this)
    let p_exception = (jI p_exception)
    local l_exception : i64 = p_exception
    if (jt (jb ((deref l_exception) != (jgetf_NULL_OBJECT (LogFormatUtil__uget_nullUtil this)))))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (LogFormatUtil__uget_LOG_ERROR this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_exceptionAsString : i64 = (jm_toString_0 (deref l_exception))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_exceptionAsString) != 0:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (deref l_exceptionAsString))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jm_append_1__hS (deref l_stringBuffer) (LogFormatUtil__uget_EMPTY this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_append_1__hS (deref l_stringBuffer) (LogFormatUtil__uget_STACK_TRACE this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_exception) != (jgetf_NULL_OBJECT (LogFormatUtil__uget_nullUtil this)))))
            (jm_append_1__hS (deref l_stringBuffer) (jm_getStackTrace_1__hO__xThrowable (LogFormatUtil__uget_exceptionUtil this) (deref l_exception)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_NULL_STRING (LogFormatUtil__uget_stringUtil this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jm_toString_0 (deref l_stringBuffer))
    else
        return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))

