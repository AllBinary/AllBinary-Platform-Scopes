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
# jpackage org.allbinary.logic.communication.http.request
# jclass HttpRequestUtil extends Object
global HttpRequestUtil__sinit = 0:i64
global HttpRequestUtil__sv_instance = 0:i64
# jsig HttpRequestUtil__sget_instance -> i64
fn HttpRequestUtil__sget_instance ()
    returning i64
    (HttpRequestUtil__clinit)
    return (deref HttpRequestUtil__sv_instance)
# jsig HttpRequestUtil__sset_instance i64 -> i64
fn HttpRequestUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (HttpRequestUtil__clinit)
    HttpRequestUtil__sv_instance = v
    return v
# jsig HttpRequestUtil__clinit -> i64
fn HttpRequestUtil__clinit ()
    returning i64
    if ((deref HttpRequestUtil__sinit) != 0:i64)
        return 0:i64
    HttpRequestUtil__sinit = 1:i64
    (Object__clinit)
    HttpRequestUtil__sv_instance = (HttpRequestUtil__new_0)
    return 0:i64
# jsig HttpRequestUtil__initFields i64 -> i64
fn HttpRequestUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HttpRequestUtil__s_getInstance_0 -> i64
fn HttpRequestUtil__s_getInstance_0 ()
    returning i64
    (HttpRequestUtil__clinit)
    return (HttpRequestUtil__sget_instance)
# jsig HttpRequestUtil__init_0 i64 -> i64
fn HttpRequestUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HttpRequestUtil__initFields this)
    return 0:i64
# jsig HttpRequestUtil__new_0 -> i64
fn HttpRequestUtil__new_0 ()
    returning i64
    (HttpRequestUtil__clinit)
    local this : i64 = (jnew (deref jcid_HttpRequestUtil) (deref jsize_HttpRequestUtil))
    (HttpRequestUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HttpRequestUtil__m_getLastSeparatorIndex_1__pS i64 i64 -> i64
fn HttpRequestUtil__m_getLastSeparatorIndex_1__pS (this p_requestPath)
    returning i64
    let this = (jI this)
    let p_requestPath = (jI p_requestPath)
    local l_requestPath : i64 = p_requestPath
    local l_beginIndex : i64 = (jm_lastIndexOf_1__hS (deref l_requestPath) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_beginIndex) < 0:i64)))
        l_beginIndex = (jm_lastIndexOf_1__hS (deref l_requestPath) (jr_str "\\"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_beginIndex)
# jsig HttpRequestUtil__m_generateFileName_1__pS i64 i64 -> i64
fn HttpRequestUtil__m_generateFileName_1__pS (this p_requestPath)
    returning i64
    let this = (jI this)
    let p_requestPath = (jI p_requestPath)
    local l_requestPath : i64 = p_requestPath
    local l_beginIndex : i64 = (jm_getLastSeparatorIndex_1__hS this (deref l_requestPath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_beginIndex) < 0:i64)))
        return (deref l_requestPath)
    else
        return (jm_substring_1__hI (deref l_requestPath) (ji ((deref l_beginIndex) + 1:i64)))

