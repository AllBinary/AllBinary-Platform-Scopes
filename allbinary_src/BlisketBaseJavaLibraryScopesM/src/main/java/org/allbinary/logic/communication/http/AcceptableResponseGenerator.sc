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
# jpackage org.allbinary.logic.communication.http
# jclass AcceptableResponseGenerator extends Object
# jfield AcceptableResponseGenerator logUtil
global AcceptableResponseGenerator__sinit = 0:i64
global AcceptableResponseGenerator__sv_instance = 0:i64
# jsig AcceptableResponseGenerator__sget_instance -> i64
fn AcceptableResponseGenerator__sget_instance ()
    returning i64
    (AcceptableResponseGenerator__clinit)
    return (deref AcceptableResponseGenerator__sv_instance)
# jsig AcceptableResponseGenerator__sset_instance i64 -> i64
fn AcceptableResponseGenerator__sset_instance (v)
    returning i64
    let v = (jI v)
    (AcceptableResponseGenerator__clinit)
    AcceptableResponseGenerator__sv_instance = v
    return v
# jsig AcceptableResponseGenerator__clinit -> i64
fn AcceptableResponseGenerator__clinit ()
    returning i64
    if ((deref AcceptableResponseGenerator__sinit) != 0:i64)
        return 0:i64
    AcceptableResponseGenerator__sinit = 1:i64
    (Object__clinit)
    AcceptableResponseGenerator__sv_instance = (AcceptableResponseGenerator__new_0)
    return 0:i64
# jsig AcceptableResponseGenerator__initFields i64 -> i64
fn AcceptableResponseGenerator__initFields (this)
    returning i64
    let this = (jI this)
    (AcceptableResponseGenerator__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AcceptableResponseGenerator__s_getInstance_0 -> i64
fn AcceptableResponseGenerator__s_getInstance_0 ()
    returning i64
    (AcceptableResponseGenerator__clinit)
    return (AcceptableResponseGenerator__sget_instance)
# jsig AcceptableResponseGenerator__init_0 i64 -> i64
fn AcceptableResponseGenerator__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AcceptableResponseGenerator__initFields this)
    return 0:i64
# jsig AcceptableResponseGenerator__new_0 -> i64
fn AcceptableResponseGenerator__new_0 ()
    returning i64
    (AcceptableResponseGenerator__clinit)
    local this : i64 = (jnew (deref jcid_AcceptableResponseGenerator) (deref jsize_AcceptableResponseGenerator))
    (AcceptableResponseGenerator__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AcceptableResponseGenerator__m_get_1__pO__xHttpServletRequest i64 i64 -> i64
fn AcceptableResponseGenerator__m_get_1__pO__xHttpServletRequest (this p_httpServletRequest)
    returning i64
    let this = (jI this)
    let p_httpServletRequest = (jI p_httpServletRequest)
    local l_httpServletRequest : i64 = p_httpServletRequest
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_acceptableResponseUtil : i64 = (AcceptableResponseUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_acceptable : i64 = (jm_getHeader_1__hS (deref l_httpServletRequest) (jr_str "accept"))
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_getTagName_1__hI (deref l_acceptableResponseUtil) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTP (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AcceptableResponseGenerator__uget_logUtil this) (jr_concat (jr_str "Request Type: ") (deref l_acceptable)) this (jgetf_GET (deref l_commonStrings)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((deref l_acceptable) != 0:i64)))
            local l_size : i64 = (jm_size_0 (deref l_acceptableResponseUtil))
            if ((deref jexc) != 0:i64)
                break;
            local l_index : i64 = 0:i64
            local jfirst_N68742 : bool = true
            loop ()
                if (not (deref jfirst_N68742))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N68742 = false
                if (not (jt (jb ((deref l_index) < (deref l_size)))))
                    break;
                if (jt (jb ((jm_compareTo_1__hU (deref l_acceptable) (jm_get_1__hI (deref l_acceptableResponseUtil) (deref l_index))) == 0:i64)))
                    l_result = (jm_getTagName_1__hI (deref l_acceptableResponseUtil) (deref l_index))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTP (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AcceptableResponseGenerator__uget_logUtil this) (jr_concat (jr_str "Response Type: ") (deref l_result)) this (jgetf_GET (deref l_commonStrings)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AcceptableResponseGenerator__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_GET (deref l_commonStrings)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

