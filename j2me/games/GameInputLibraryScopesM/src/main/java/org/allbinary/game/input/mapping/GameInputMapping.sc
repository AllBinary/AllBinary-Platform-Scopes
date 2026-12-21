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
# jpackage org.allbinary.game.input.mapping
# jclass GameInputMapping extends Object
# jfield GameInputMapping name gameKey
global GameInputMapping__sinit = 0:i64
# jsig GameInputMapping__clinit -> i64
fn GameInputMapping__clinit ()
    returning i64
    if ((deref GameInputMapping__sinit) != 0:i64)
        return 0:i64
    GameInputMapping__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GameInputMapping__initFields i64 -> i64
fn GameInputMapping__initFields (this)
    returning i64
    let this = (jI this)
    (GameInputMapping__uset_name this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputMapping__uset_gameKey this (GameKey__sget_NULL_GAME_KEY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInputMapping__init_2 i64 i64 i64 -> i64
fn GameInputMapping__init_2 (this p_name p_gameKey)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_gameKey = (jI p_gameKey)
    local l_name : i64 = p_name
    local l_gameKey : i64 = p_gameKey
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputMapping__initFields this)
    (jm_setName_1__hS this (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameKey_1__hO__xGameKey this (deref l_gameKey))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInputMapping__new_2 i64 i64 -> i64
fn GameInputMapping__new_2 (p_name p_gameKey)
    returning i64
    let p_name = (jI p_name)
    let p_gameKey = (jI p_gameKey)
    (GameInputMapping__clinit)
    local this : i64 = (jnew (deref jcid_GameInputMapping) (deref jsize_GameInputMapping))
    (GameInputMapping__init_2 (deref this) p_name p_gameKey)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameInputMapping__m_setGameKey_1__pO__xGameKey i64 i64 -> i64
fn GameInputMapping__m_setGameKey_1__pO__xGameKey (this p_gameKey)
    returning i64
    let this = (jI this)
    let p_gameKey = (jI p_gameKey)
    local l_gameKey : i64 = p_gameKey
    (GameInputMapping__uset_gameKey this (deref l_gameKey))
    return 0:i64
# jsig GameInputMapping__m_getGameKey_0 i64 -> i64
fn GameInputMapping__m_getGameKey_0 (this)
    returning i64
    let this = (jI this)
    return (GameInputMapping__uget_gameKey this)
# jsig GameInputMapping__m_setName_1__pS i64 i64 -> i64
fn GameInputMapping__m_setName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (GameInputMapping__uset_name this (deref l_name))
    return 0:i64
# jsig GameInputMapping__m_getName_0 i64 -> i64
fn GameInputMapping__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (GameInputMapping__uget_name this)

