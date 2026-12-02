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
# jpackage org.allbinary.game.configuration.persistance
# jclass GamePersistanceSingleton extends KeyValuePersistance
global GamePersistanceSingleton__sinit = 0:i64
global GamePersistanceSingleton__sv_GAME_PERSISTANCE = 0:i64
# jsig GamePersistanceSingleton__sget_GAME_PERSISTANCE -> i64
fn GamePersistanceSingleton__sget_GAME_PERSISTANCE ()
    returning i64
    (GamePersistanceSingleton__clinit)
    return (deref GamePersistanceSingleton__sv_GAME_PERSISTANCE)
# jsig GamePersistanceSingleton__sset_GAME_PERSISTANCE i64 -> i64
fn GamePersistanceSingleton__sset_GAME_PERSISTANCE (v)
    returning i64
    let v = (jI v)
    (GamePersistanceSingleton__clinit)
    GamePersistanceSingleton__sv_GAME_PERSISTANCE = v
    return v
# jsig GamePersistanceSingleton__clinit -> i64
fn GamePersistanceSingleton__clinit ()
    returning i64
    if ((deref GamePersistanceSingleton__sinit) != 0:i64)
        return 0:i64
    GamePersistanceSingleton__sinit = 1:i64
    (KeyValuePersistance__clinit)
    GamePersistanceSingleton__sv_GAME_PERSISTANCE = (GamePersistanceSingleton__new_0)
    return 0:i64
# jsig GamePersistanceSingleton__initFields i64 -> i64
fn GamePersistanceSingleton__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GamePersistanceSingleton__s_getInstance_0 -> i64
fn GamePersistanceSingleton__s_getInstance_0 ()
    returning i64
    (GamePersistanceSingleton__clinit)
    return (GamePersistanceSingleton__sget_GAME_PERSISTANCE)
# jsig GamePersistanceSingleton__init_0 i64 -> i64
fn GamePersistanceSingleton__init_0 (this)
    returning i64
    let this = (jI this)
    (KeyValuePersistance__init_1 this (jgetf_SAVED_GAME_RECORD_ID (GamePersistanceStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GamePersistanceSingleton__initFields this)
    return 0:i64
# jsig GamePersistanceSingleton__new_0 -> i64
fn GamePersistanceSingleton__new_0 ()
    returning i64
    (GamePersistanceSingleton__clinit)
    local this : i64 = (jnew (deref jcid_GamePersistanceSingleton) (deref jsize_GamePersistanceSingleton))
    (GamePersistanceSingleton__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

