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
# jclass AcceptableResponse extends Object
# jfield AcceptableResponse logUtil commonStrings
global AcceptableResponse__sinit = 0:i64
# jsig AcceptableResponse__clinit -> i64
fn AcceptableResponse__clinit ()
    returning i64
    if ((deref AcceptableResponse__sinit) != 0:i64)
        return 0:i64
    AcceptableResponse__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AcceptableResponse__initFields i64 -> i64
fn AcceptableResponse__initFields (this)
    returning i64
    let this = (jI this)
    (AcceptableResponse__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AcceptableResponse__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AcceptableResponse__init_3 i64 i64 i64 i64 -> i64
fn AcceptableResponse__init_3 (this p_candidate p_tagName p_index)
    returning i64
    let this = (jI this)
    let p_candidate = (jI p_candidate)
    let p_tagName = (jI p_tagName)
    let p_index = (jI p_index)
    local l_candidate : i64 = p_candidate
    local l_tagName : i64 = p_tagName
    local l_index : i64 = p_index
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AcceptableResponse__initFields this)
    (jm_putF_3__hSOS (AcceptableResponse__uget_logUtil this) (deref l_tagName) this (jgetf_CONSTRUCTOR (AcceptableResponse__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_acceptableResponseUtil : i64 = (AcceptableResponseUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addAt_2__hIS (jgetf_candidateVector (deref l_acceptableResponseUtil)) (deref l_index) (deref l_candidate))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addAt_2__hIS (jgetf_tagNameVector (deref l_acceptableResponseUtil)) (deref l_index) (deref l_tagName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AcceptableResponse__new_3 i64 i64 i64 -> i64
fn AcceptableResponse__new_3 (p_candidate p_tagName p_index)
    returning i64
    let p_candidate = (jI p_candidate)
    let p_tagName = (jI p_tagName)
    let p_index = (jI p_index)
    (AcceptableResponse__clinit)
    local this : i64 = (jnew (deref jcid_AcceptableResponse) (deref jsize_AcceptableResponse))
    (AcceptableResponse__init_3 (deref this) p_candidate p_tagName p_index)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

