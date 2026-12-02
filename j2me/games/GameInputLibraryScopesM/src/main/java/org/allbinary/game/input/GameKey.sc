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
# jpackage org.allbinary.game.input
# jclass GameKey extends Input
global GameKey__sinit = 0:i64
global GameKey__sv_NULL_GAME_KEY = 0:i64
# jsig GameKey__sget_NULL_GAME_KEY -> i64
fn GameKey__sget_NULL_GAME_KEY ()
    returning i64
    (GameKey__clinit)
    return (deref GameKey__sv_NULL_GAME_KEY)
# jsig GameKey__sset_NULL_GAME_KEY i64 -> i64
fn GameKey__sset_NULL_GAME_KEY (v)
    returning i64
    let v = (jI v)
    (GameKey__clinit)
    GameKey__sv_NULL_GAME_KEY = v
    return v
# jsig GameKey__clinit -> i64
fn GameKey__clinit ()
    returning i64
    if ((deref GameKey__sinit) != 0:i64)
        return 0:i64
    GameKey__sinit = 1:i64
    (Input__clinit)
    GameKey__sv_NULL_GAME_KEY = (GameKey__new_2 -1:i64 (jgetf_NULL_STRING (StringUtil__s_getInstance_0)))
    return 0:i64
# jsig GameKey__initFields i64 -> i64
fn GameKey__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameKey__init_2 i64 i64 i64 -> i64
fn GameKey__init_2 (this p_key p_name)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    let p_name = (jI p_name)
    local l_key : i64 = p_key
    local l_name : i64 = p_name
    (Input__init_2 this (deref l_key) (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKey__initFields this)
    return 0:i64
# jsig GameKey__new_2 i64 i64 -> i64
fn GameKey__new_2 (p_key p_name)
    returning i64
    let p_key = (jI p_key)
    let p_name = (jI p_name)
    (GameKey__clinit)
    local this : i64 = (jnew (deref jcid_GameKey) (deref jsize_GameKey))
    (GameKey__init_2 (deref this) p_key p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameKey__m_toString_0 i64 -> i64
fn GameKey__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "GameKey ")) (Input__m_toString_0 this)))

