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
# jfield LogUtil MESSAGE isFirstException timeDelayHelper abeClientInformation stringBuffer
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
# jsig LogUtil__clinit -> i64
fn LogUtil__clinit ()
    returning i64
    if ((deref LogUtil__sinit) != 0:i64)
        return 0:i64
    LogUtil__sinit = 1:i64
    (Object__clinit)
    LogUtil__sv_instance = (LogUtil__new_0)
    return 0:i64
# jsig LogUtil__initFields i64 -> i64
fn LogUtil__initFields (this)
    returning i64
    let this = (jI this)
    (LogUtil__uset_MESSAGE this (jr_str "message"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogUtil__uset_isFirstException this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogUtil__uset_timeDelayHelper this (TimeDelayHelper__new_1 200000:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogUtil__uset_stringBuffer this (StringMaker__new_0))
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
    if (jt (jb ((deref l_log) == 0:i64)))
        return 0:i64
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
    if (jt (jb ((deref l_exception) != 0:i64)))
        if (jt (jb ((jm_compareTo_1__hS (jr_classNameOf (deref l_exception)) (jm_getName_0 (jr_str "XmlRpcException"))) == 0:i64)))
            return 0:i64
        if (jt (jb ((jm_compareTo_1__hS (jr_classNameOf (deref l_exception)) (jm_getName_0 (jr_str "IOException"))) == 0:i64)))
            return 0:i64
        if (jt (jb ((jt (LogUtil__uget_isFirstException this)) or (jt (jm_isTimeTNT_0 (LogUtil__uget_timeDelayHelper this))))))
            local l_className : i64 = (jgetf_EMPTY (CommonStrings__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (LogUtil__uset_isFirstException this 0:i64)
            if (jt (jb ((jt (jb ((deref l_anyType) != 0:i64))) and (jt (jb ((jr_classNameOf (deref l_anyType)) != 0:i64))))))
                l_className = (jr_newString1 (jr_classNameOf (deref l_anyType)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            local l_message : i64 = (jm_get_4__hSSSO__xString_String_String_Any (LogFormatUtil__s_getInstance_0) (deref l_className) (deref l_functionName) (deref l_specialMessage) (deref l_exception))
            if ((deref jexc) != 0:i64)
                return 0:i64
            loop ()
                (jr_println (jr_str "Eeeek"))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((LogUtil__uget_abeClientInformation this) == 0:i64)))
                    (jthrow (RuntimeException__new_0))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                local l_hashtable : i64 = (jm_toHashtable_0 (LogUtil__uget_abeClientInformation this))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_delete_2__hII (LogUtil__uget_stringBuffer this) 0:i64 (jm_length_0 (LogUtil__uget_stringBuffer this)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (LogUtil__uget_stringBuffer this) (deref l_message))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (LogUtil__uget_stringBuffer this) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (LogUtil__uget_stringBuffer this) (jm_get_0 (SpecialMessageUtil__s_getInstance_0)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_put_2__hSS (deref l_hashtable) (LogUtil__uget_MESSAGE this) (jm_toString_0 (LogUtil__uget_stringBuffer this)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_get_1__hO__xABHashtable (XmlRpcRemoteLogClient__new_1 (LogUtil__uget_abeClientInformation this)) (deref l_hashtable))
                if ((deref jexc) != 0:i64)
                    break;
                break;
            if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Throwable)))
                local l_e : i64 = (deref jexc)
                jexc = 0:i64
                (jr_println (jr_str "Exception"))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_printStackTrace_0 (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64

