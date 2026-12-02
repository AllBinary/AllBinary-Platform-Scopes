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
# jpackage org.allbinary.game
# jclass GameMode extends Object
# jfield GameMode name
global GameMode__sinit = 0:i64
global GameMode__sv_NONE = 0:i64
# jsig GameMode__sget_NONE -> i64
fn GameMode__sget_NONE ()
    returning i64
    (GameMode__clinit)
    return (deref GameMode__sv_NONE)
# jsig GameMode__sset_NONE i64 -> i64
fn GameMode__sset_NONE (v)
    returning i64
    let v = (jI v)
    (GameMode__clinit)
    GameMode__sv_NONE = v
    return v
global GameMode__sv_SERVER = 0:i64
# jsig GameMode__sget_SERVER -> i64
fn GameMode__sget_SERVER ()
    returning i64
    (GameMode__clinit)
    return (deref GameMode__sv_SERVER)
# jsig GameMode__sset_SERVER i64 -> i64
fn GameMode__sset_SERVER (v)
    returning i64
    let v = (jI v)
    (GameMode__clinit)
    GameMode__sv_SERVER = v
    return v
global GameMode__sv_CLIENT = 0:i64
# jsig GameMode__sget_CLIENT -> i64
fn GameMode__sget_CLIENT ()
    returning i64
    (GameMode__clinit)
    return (deref GameMode__sv_CLIENT)
# jsig GameMode__sset_CLIENT i64 -> i64
fn GameMode__sset_CLIENT (v)
    returning i64
    let v = (jI v)
    (GameMode__clinit)
    GameMode__sv_CLIENT = v
    return v
# jsig GameMode__clinit -> i64
fn GameMode__clinit ()
    returning i64
    if ((deref GameMode__sinit) != 0:i64)
        return 0:i64
    GameMode__sinit = 1:i64
    (Object__clinit)
    GameMode__sv_NONE = (GameMode__new_1 (jgetf_NULL_STRING (StringUtil__s_getInstance_0)))
    GameMode__sv_SERVER = (GameMode__new_1 (jr_str "Server"))
    GameMode__sv_CLIENT = (GameMode__new_1 (jr_str "Client"))
    return 0:i64
# jsig GameMode__initFields i64 -> i64
fn GameMode__initFields (this)
    returning i64
    let this = (jI this)
    (GameMode__uset_name this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMode__init_1 i64 i64 -> i64
fn GameMode__init_1 (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMode__initFields this)
    (jm_setName_1__hS this (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMode__new_1 i64 -> i64
fn GameMode__new_1 (p_name)
    returning i64
    let p_name = (jI p_name)
    (GameMode__clinit)
    local this : i64 = (jnew (deref jcid_GameMode) (deref jsize_GameMode))
    (GameMode__init_1 (deref this) p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameMode__m_setName_1__pS i64 i64 -> i64
fn GameMode__m_setName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (GameMode__uset_name this (deref l_name))
    return 0:i64
# jsig GameMode__m_getName_0 i64 -> i64
fn GameMode__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (GameMode__uget_name this)
# jsig GameMode__m_toString_0 i64 -> i64
fn GameMode__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getName_0 this)

