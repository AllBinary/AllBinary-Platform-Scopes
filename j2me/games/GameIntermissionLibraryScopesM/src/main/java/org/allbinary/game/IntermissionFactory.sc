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
# jclass IntermissionFactory extends Object
# jfield IntermissionFactory START_LEVEL_INTERMISSION_GAME_STATE WAIT_LEVEL_INTERMISSION_GAME_STATE SHOW_RESULTS_LEVEL_INTERMISSION_GAME_STATE SHOW_HIGH_SCORE_LEVEL_INTERMISSION_GAME_STATE
global IntermissionFactory__sinit = 0:i64
global IntermissionFactory__sv_instance = 0:i64
# jsig IntermissionFactory__sget_instance -> i64
fn IntermissionFactory__sget_instance ()
    returning i64
    (IntermissionFactory__clinit)
    return (deref IntermissionFactory__sv_instance)
# jsig IntermissionFactory__sset_instance i64 -> i64
fn IntermissionFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (IntermissionFactory__clinit)
    IntermissionFactory__sv_instance = v
    return v
# jsig IntermissionFactory__clinit -> i64
fn IntermissionFactory__clinit ()
    returning i64
    if ((deref IntermissionFactory__sinit) != 0:i64)
        return 0:i64
    IntermissionFactory__sinit = 1:i64
    (Object__clinit)
    IntermissionFactory__sv_instance = (IntermissionFactory__new_0)
    return 0:i64
# jsig IntermissionFactory__initFields i64 -> i64
fn IntermissionFactory__initFields (this)
    returning i64
    let this = (jI this)
    (IntermissionFactory__uset_START_LEVEL_INTERMISSION_GAME_STATE this (jm_createGameState_1__hS (GameStateFactory__s_getInstance_0) (jr_str "START_LEVEL_INTERMISSION_GAME_STATE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (IntermissionFactory__uset_WAIT_LEVEL_INTERMISSION_GAME_STATE this (jm_createGameState_1__hS (GameStateFactory__s_getInstance_0) (jr_str "WAIT_LEVEL_INTERMISSION_GAME_STATE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (IntermissionFactory__uset_SHOW_RESULTS_LEVEL_INTERMISSION_GAME_STATE this (jm_createGameState_1__hS (GameStateFactory__s_getInstance_0) (jr_str "SHOW_RESULTS_LEVEL_INTERMISSION_GAME_STATE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (IntermissionFactory__uset_SHOW_HIGH_SCORE_LEVEL_INTERMISSION_GAME_STATE this (jm_createGameState_1__hS (GameStateFactory__s_getInstance_0) (jr_str "SHOW_HIGH_SCORE_LEVEL_INTERMISSION_GAME_STATE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig IntermissionFactory__init_0 i64 -> i64
fn IntermissionFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (IntermissionFactory__initFields this)
# jsig IntermissionFactory__new_0 -> i64
fn IntermissionFactory__new_0 ()
    returning i64
    (IntermissionFactory__clinit)
    local this : i64 = (jnew (deref jcid_IntermissionFactory) (deref jsize_IntermissionFactory))
    (IntermissionFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig IntermissionFactory__s_getInstance_0 -> i64
fn IntermissionFactory__s_getInstance_0 ()
    returning i64
    (IntermissionFactory__clinit)
    return (IntermissionFactory__sget_instance)

