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
# jpackage org.allbinary.game.multiplayer.layer
# jclass MultiplayerBehavior extends Object
global MultiplayerBehavior__sinit = 0:i64
global MultiplayerBehavior__sv_NULL_MULTIPLAYER_BEHAVIOR = 0:i64
# jsig MultiplayerBehavior__sget_NULL_MULTIPLAYER_BEHAVIOR -> i64
fn MultiplayerBehavior__sget_NULL_MULTIPLAYER_BEHAVIOR ()
    returning i64
    (MultiplayerBehavior__clinit)
    return (deref MultiplayerBehavior__sv_NULL_MULTIPLAYER_BEHAVIOR)
# jsig MultiplayerBehavior__sset_NULL_MULTIPLAYER_BEHAVIOR i64 -> i64
fn MultiplayerBehavior__sset_NULL_MULTIPLAYER_BEHAVIOR (v)
    returning i64
    let v = (jI v)
    (MultiplayerBehavior__clinit)
    MultiplayerBehavior__sv_NULL_MULTIPLAYER_BEHAVIOR = v
    return v
# jsig MultiplayerBehavior__clinit -> i64
fn MultiplayerBehavior__clinit ()
    returning i64
    if ((deref MultiplayerBehavior__sinit) != 0:i64)
        return 0:i64
    MultiplayerBehavior__sinit = 1:i64
    (Object__clinit)
    MultiplayerBehavior__sv_NULL_MULTIPLAYER_BEHAVIOR = (MultiplayerBehavior__new_1 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    return 0:i64
# jsig MultiplayerBehavior__initFields i64 -> i64
fn MultiplayerBehavior__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MultiplayerBehavior__init_1 i64 i64 -> i64
fn MultiplayerBehavior__init_1 (this p_username)
    returning i64
    let this = (jI this)
    let p_username = (jI p_username)
    local l_username : i64 = p_username
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultiplayerBehavior__initFields this)
    return 0:i64
# jsig MultiplayerBehavior__new_1 i64 -> i64
fn MultiplayerBehavior__new_1 (p_username)
    returning i64
    let p_username = (jI p_username)
    (MultiplayerBehavior__clinit)
    local this : i64 = (jnew (deref jcid_MultiplayerBehavior) (deref jsize_MultiplayerBehavior))
    (MultiplayerBehavior__init_1 (deref this) p_username)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MultiplayerBehavior__m_startTick_0 i64 -> i64
fn MultiplayerBehavior__m_startTick_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MultiplayerBehavior__m_endTick_0 i64 -> i64
fn MultiplayerBehavior__m_endTick_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MultiplayerBehavior__m_getApproximateElapsed_0 i64 -> i64
fn MultiplayerBehavior__m_getApproximateElapsed_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

