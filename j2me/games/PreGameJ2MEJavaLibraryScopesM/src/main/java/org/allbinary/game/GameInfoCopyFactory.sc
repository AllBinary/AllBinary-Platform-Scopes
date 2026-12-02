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
# jclass GameInfoCopyFactory extends Object
global GameInfoCopyFactory__sinit = 0:i64
# jsig GameInfoCopyFactory__clinit -> i64
fn GameInfoCopyFactory__clinit ()
    returning i64
    if ((deref GameInfoCopyFactory__sinit) != 0:i64)
        return 0:i64
    GameInfoCopyFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GameInfoCopyFactory__initFields i64 -> i64
fn GameInfoCopyFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameInfoCopyFactory__init_0 i64 -> i64
fn GameInfoCopyFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameInfoCopyFactory__initFields this)
# jsig GameInfoCopyFactory__new_0 -> i64
fn GameInfoCopyFactory__new_0 ()
    returning i64
    (GameInfoCopyFactory__clinit)
    local this : i64 = (jnew (deref jcid_GameInfoCopyFactory) (deref jsize_GameInfoCopyFactory))
    (GameInfoCopyFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameInfoCopyFactory__s_getInstanceMaxLevel_2__pOI i64 i64 -> i64
fn GameInfoCopyFactory__s_getInstanceMaxLevel_2__pOI (p_gameInfo p_maxLevel)
    returning i64
    let p_gameInfo = (jI p_gameInfo)
    let p_maxLevel = (jI p_maxLevel)
    (GameInfoCopyFactory__clinit)
    local l_gameInfo : i64 = p_gameInfo
    local l_maxLevel : i64 = p_maxLevel
    return (GameInfo__new_5 (jm_getGameType_0 (deref l_gameInfo)) (jm_getGameMode_0 (deref l_gameInfo)) (jm_getPlayerType_0 (deref l_gameInfo)) (deref l_maxLevel) (jm_getCurrentLevel_0 (deref l_gameInfo)))
# jsig GameInfoCopyFactory__s_getInstance_1__pO i64 -> i64
fn GameInfoCopyFactory__s_getInstance_1__pO (p_gameInfo)
    returning i64
    let p_gameInfo = (jI p_gameInfo)
    (GameInfoCopyFactory__clinit)
    local l_gameInfo : i64 = p_gameInfo
    return (GameInfo__new_5 (jm_getGameType_0 (deref l_gameInfo)) (jm_getGameMode_0 (deref l_gameInfo)) (jm_getPlayerType_0 (deref l_gameInfo)) (jm_getHighestLevel_0 (deref l_gameInfo)) (jm_getCurrentLevel_0 (deref l_gameInfo)))

