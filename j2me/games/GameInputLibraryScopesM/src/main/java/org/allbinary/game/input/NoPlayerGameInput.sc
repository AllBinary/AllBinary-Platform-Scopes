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
# jclass NoPlayerGameInput extends PlayerGameInput
global NoPlayerGameInput__sinit = 0:i64
global NoPlayerGameInput__sv_SINGLETON = 0:i64
# jsig NoPlayerGameInput__sget_SINGLETON -> i64
fn NoPlayerGameInput__sget_SINGLETON ()
    returning i64
    (NoPlayerGameInput__clinit)
    return (deref NoPlayerGameInput__sv_SINGLETON)
# jsig NoPlayerGameInput__sset_SINGLETON i64 -> i64
fn NoPlayerGameInput__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (NoPlayerGameInput__clinit)
    NoPlayerGameInput__sv_SINGLETON = v
    return v
# jsig NoPlayerGameInput__clinit -> i64
fn NoPlayerGameInput__clinit ()
    returning i64
    if ((deref NoPlayerGameInput__sinit) != 0:i64)
        return 0:i64
    NoPlayerGameInput__sinit = 1:i64
    (PlayerGameInput__clinit)
    NoPlayerGameInput__sv_SINGLETON = (NoPlayerGameInput__new_0)
    return 0:i64
# jsig NoPlayerGameInput__initFields i64 -> i64
fn NoPlayerGameInput__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoPlayerGameInput__s_getInstance_0 -> i64
fn NoPlayerGameInput__s_getInstance_0 ()
    returning i64
    (NoPlayerGameInput__clinit)
    return (NoPlayerGameInput__sget_SINGLETON)
# jsig NoPlayerGameInput__init_0 i64 -> i64
fn NoPlayerGameInput__init_0 (this)
    returning i64
    let this = (jI this)
    (PlayerGameInput__init_3 this (BasicArrayListD__new_0) (BasicArrayListD__new_0) -1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoPlayerGameInput__initFields this)
    return 0:i64
# jsig NoPlayerGameInput__new_0 -> i64
fn NoPlayerGameInput__new_0 ()
    returning i64
    (NoPlayerGameInput__clinit)
    local this : i64 = (jnew (deref jcid_NoPlayerGameInput) (deref jsize_NoPlayerGameInput))
    (NoPlayerGameInput__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoPlayerGameInput__m_onDownGameKeyEvent_1__pO__xGameKeyEvent i64 i64 -> i64
fn NoPlayerGameInput__m_onDownGameKeyEvent_1__pO__xGameKeyEvent (this p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    return 0:i64
# jsig NoPlayerGameInput__m_onUpGameKeyEvent_1__pO__xGameKeyEvent i64 i64 -> i64
fn NoPlayerGameInput__m_onUpGameKeyEvent_1__pO__xGameKeyEvent (this p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    return 0:i64

