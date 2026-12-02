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
# jclass AcceptableResponseUtil extends Object
# jfield AcceptableResponseUtil candidateVector tagNameVector
global AcceptableResponseUtil__sinit = 0:i64
global AcceptableResponseUtil__sv_instance = 0:i64
# jsig AcceptableResponseUtil__sget_instance -> i64
fn AcceptableResponseUtil__sget_instance ()
    returning i64
    (AcceptableResponseUtil__clinit)
    return (deref AcceptableResponseUtil__sv_instance)
# jsig AcceptableResponseUtil__sset_instance i64 -> i64
fn AcceptableResponseUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (AcceptableResponseUtil__clinit)
    AcceptableResponseUtil__sv_instance = v
    return v
# jsig AcceptableResponseUtil__clinit -> i64
fn AcceptableResponseUtil__clinit ()
    returning i64
    if ((deref AcceptableResponseUtil__sinit) != 0:i64)
        return 0:i64
    AcceptableResponseUtil__sinit = 1:i64
    (Object__clinit)
    AcceptableResponseUtil__sv_instance = (AcceptableResponseUtil__new_0)
    (jm_hashCode_1__hU (TsUtil__s_getInstance_0) (jgetf_HTML (AcceptableResponseFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AcceptableResponseUtil__initFields i64 -> i64
fn AcceptableResponseUtil__initFields (this)
    returning i64
    let this = (jI this)
    (AcceptableResponseUtil__uset_candidateVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AcceptableResponseUtil__uset_tagNameVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AcceptableResponseUtil__init_0 i64 -> i64
fn AcceptableResponseUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AcceptableResponseUtil__initFields this)
# jsig AcceptableResponseUtil__new_0 -> i64
fn AcceptableResponseUtil__new_0 ()
    returning i64
    (AcceptableResponseUtil__clinit)
    local this : i64 = (jnew (deref jcid_AcceptableResponseUtil) (deref jsize_AcceptableResponseUtil))
    (AcceptableResponseUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AcceptableResponseUtil__s_getInstance_0 -> i64
fn AcceptableResponseUtil__s_getInstance_0 ()
    returning i64
    (AcceptableResponseUtil__clinit)
    return (AcceptableResponseUtil__sget_instance)
# jsig AcceptableResponseUtil__m_get_1__pI i64 i64 -> i64
fn AcceptableResponseUtil__m_get_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (AcceptableResponseUtil__uget_candidateVector this) (deref l_index))
# jsig AcceptableResponseUtil__m_getTagName_1__pI i64 i64 -> i64
fn AcceptableResponseUtil__m_getTagName_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (AcceptableResponseUtil__uget_tagNameVector this) (deref l_index))
# jsig AcceptableResponseUtil__m_size_0 i64 -> i64
fn AcceptableResponseUtil__m_size_0 (this)
    returning i64
    let this = (jI this)
    return (jm_size_0 (AcceptableResponseUtil__uget_candidateVector this))

