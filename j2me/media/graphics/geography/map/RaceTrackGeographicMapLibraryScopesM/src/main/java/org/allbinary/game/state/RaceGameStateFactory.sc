#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.game.state
# jclass RaceGameStateFactory extends Object
# jfield RaceGameStateFactory START_GAME_STATE YELLOW_LIGHT_GAME_STATE RED_LIGHT_GAME_STATE
global RaceGameStateFactory__sinit = 0:i64
global RaceGameStateFactory__sv_instance = 0:i64
# jsig RaceGameStateFactory__sget_instance -> i64
fn RaceGameStateFactory__sget_instance ()
    returning i64
    (RaceGameStateFactory__clinit)
    return (deref RaceGameStateFactory__sv_instance)
# jsig RaceGameStateFactory__sset_instance i64 -> i64
fn RaceGameStateFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (RaceGameStateFactory__clinit)
    RaceGameStateFactory__sv_instance = v
    return v
# jsig RaceGameStateFactory__clinit -> i64
fn RaceGameStateFactory__clinit ()
    returning i64
    if ((deref RaceGameStateFactory__sinit) != 0:i64)
        return 0:i64
    RaceGameStateFactory__sinit = 1:i64
    (Object__clinit)
    RaceGameStateFactory__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig RaceGameStateFactory__initFields i64 -> i64
fn RaceGameStateFactory__initFields (this)
    returning i64
    let this = (jI this)
    (RaceGameStateFactory__uset_START_GAME_STATE this (jm_createGameState_1__hS (GameStateFactory__s_getInstance_0) (jr_str "START_GAME_STATE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceGameStateFactory__uset_YELLOW_LIGHT_GAME_STATE this (jm_createGameState_1__hS (GameStateFactory__s_getInstance_0) (jr_str "YELLOW_LIGHT_GAME_STATE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceGameStateFactory__uset_RED_LIGHT_GAME_STATE this (jm_createGameState_1__hS (GameStateFactory__s_getInstance_0) (jr_str "RED_LIGHT_GAME_STATE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RaceGameStateFactory__init_0 i64 -> i64
fn RaceGameStateFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RaceGameStateFactory__initFields this)
# jsig RaceGameStateFactory__new_0 -> i64
fn RaceGameStateFactory__new_0 ()
    returning i64
    (RaceGameStateFactory__clinit)
    local this : i64 = (jnew (deref jcid_RaceGameStateFactory) (deref jsize_RaceGameStateFactory))
    (RaceGameStateFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RaceGameStateFactory__s_getInstance_0 -> i64
fn RaceGameStateFactory__s_getInstance_0 ()
    returning i64
    (RaceGameStateFactory__clinit)
    if (jt (jb ((RaceGameStateFactory__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (RaceGameStateFactory__sset_instance (RaceGameStateFactory__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (RaceGameStateFactory__sget_instance)

