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
# jclass GameInfoData extends Object
# jfield GameInfoData GAME_TYPE GAME_MODE PLAYER_TYPE HIGHEST_LEVEL CURRENT_LEVEL SOFTWARE_INFORMATION
global GameInfoData__sinit = 0:i64
global GameInfoData__sv_instance = 0:i64
# jsig GameInfoData__sget_instance -> i64
fn GameInfoData__sget_instance ()
    returning i64
    (GameInfoData__clinit)
    return (deref GameInfoData__sv_instance)
# jsig GameInfoData__sset_instance i64 -> i64
fn GameInfoData__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameInfoData__clinit)
    GameInfoData__sv_instance = v
    return v
# jsig GameInfoData__clinit -> i64
fn GameInfoData__clinit ()
    returning i64
    if ((deref GameInfoData__sinit) != 0:i64)
        return 0:i64
    GameInfoData__sinit = 1:i64
    (Object__clinit)
    GameInfoData__sv_instance = (GameInfoData__new_0)
    return 0:i64
# jsig GameInfoData__initFields i64 -> i64
fn GameInfoData__initFields (this)
    returning i64
    let this = (jI this)
    (GameInfoData__uset_GAME_TYPE this (jr_str "GAME_TYPE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInfoData__uset_GAME_MODE this (jr_str "GAME_MODE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInfoData__uset_PLAYER_TYPE this (jr_str "PLAYER_TYPE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInfoData__uset_HIGHEST_LEVEL this (jr_str "HIGHEST_LEVEL"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInfoData__uset_CURRENT_LEVEL this (jr_str "CURRENT_LEVEL"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInfoData__uset_SOFTWARE_INFORMATION this (jr_str "SOFTWARE_INFORMATION"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInfoData__s_getInstance_0 -> i64
fn GameInfoData__s_getInstance_0 ()
    returning i64
    (GameInfoData__clinit)
    return (GameInfoData__sget_instance)
# jsig GameInfoData__init_0 i64 -> i64
fn GameInfoData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInfoData__initFields this)
    return 0:i64
# jsig GameInfoData__new_0 -> i64
fn GameInfoData__new_0 ()
    returning i64
    (GameInfoData__clinit)
    local this : i64 = (jnew (deref jcid_GameInfoData) (deref jsize_GameInfoData))
    (GameInfoData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

