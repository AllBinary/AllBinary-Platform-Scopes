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
# jclass GameConfigurationPersistanceSingleton extends KeyValuePersistance
global GameConfigurationPersistanceSingleton__sinit = 0:i64
global GameConfigurationPersistanceSingleton__sv_GAME_PERSISTANCE = 0:i64
# jsig GameConfigurationPersistanceSingleton__sget_GAME_PERSISTANCE -> i64
fn GameConfigurationPersistanceSingleton__sget_GAME_PERSISTANCE ()
    returning i64
    (GameConfigurationPersistanceSingleton__clinit)
    return (deref GameConfigurationPersistanceSingleton__sv_GAME_PERSISTANCE)
# jsig GameConfigurationPersistanceSingleton__sset_GAME_PERSISTANCE i64 -> i64
fn GameConfigurationPersistanceSingleton__sset_GAME_PERSISTANCE (v)
    returning i64
    let v = (jI v)
    (GameConfigurationPersistanceSingleton__clinit)
    GameConfigurationPersistanceSingleton__sv_GAME_PERSISTANCE = v
    return v
# jsig GameConfigurationPersistanceSingleton__clinit -> i64
fn GameConfigurationPersistanceSingleton__clinit ()
    returning i64
    if ((deref GameConfigurationPersistanceSingleton__sinit) != 0:i64)
        return 0:i64
    GameConfigurationPersistanceSingleton__sinit = 1:i64
    (KeyValuePersistance__clinit)
    GameConfigurationPersistanceSingleton__sv_GAME_PERSISTANCE = (GameConfigurationPersistanceSingleton__new_0)
    return 0:i64
# jsig GameConfigurationPersistanceSingleton__initFields i64 -> i64
fn GameConfigurationPersistanceSingleton__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameConfigurationPersistanceSingleton__s_getInstance_0 -> i64
fn GameConfigurationPersistanceSingleton__s_getInstance_0 ()
    returning i64
    (GameConfigurationPersistanceSingleton__clinit)
    return (GameConfigurationPersistanceSingleton__sget_GAME_PERSISTANCE)
# jsig GameConfigurationPersistanceSingleton__init_0 i64 -> i64
fn GameConfigurationPersistanceSingleton__init_0 (this)
    returning i64
    let this = (jI this)
    (KeyValuePersistance__init_1 this (jgetf_SAVED_GAME_CONFIGURATION_RECORD_ID (GamePersistanceStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationPersistanceSingleton__initFields this)
    return 0:i64
# jsig GameConfigurationPersistanceSingleton__new_0 -> i64
fn GameConfigurationPersistanceSingleton__new_0 ()
    returning i64
    (GameConfigurationPersistanceSingleton__clinit)
    local this : i64 = (jnew (deref jcid_GameConfigurationPersistanceSingleton) (deref jsize_GameConfigurationPersistanceSingleton))
    (GameConfigurationPersistanceSingleton__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

