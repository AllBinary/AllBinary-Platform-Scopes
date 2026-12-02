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
# jpackage org.allbinary.game.state
# jclass GameStateFactory extends Object
# jfield GameStateFactory index NO_GAME_STATE PLAYING_GAME_STATE SHOW_END_RESULT_GAME_STATE SHOW_HIGH_SCORE_GAME_STATE
global GameStateFactory__sinit = 0:i64
global GameStateFactory__sv_instance = 0:i64
# jsig GameStateFactory__sget_instance -> i64
fn GameStateFactory__sget_instance ()
    returning i64
    (GameStateFactory__clinit)
    return (deref GameStateFactory__sv_instance)
# jsig GameStateFactory__sset_instance i64 -> i64
fn GameStateFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameStateFactory__clinit)
    GameStateFactory__sv_instance = v
    return v
# jsig GameStateFactory__clinit -> i64
fn GameStateFactory__clinit ()
    returning i64
    if ((deref GameStateFactory__sinit) != 0:i64)
        return 0:i64
    GameStateFactory__sinit = 1:i64
    (Object__clinit)
    GameStateFactory__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig GameStateFactory__initFields i64 -> i64
fn GameStateFactory__initFields (this)
    returning i64
    let this = (jI this)
    (GameStateFactory__uset_index this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameStateFactory__uset_NO_GAME_STATE this (jm_createGameState_1__hS this (jr_str "NO_GAME_STATE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameStateFactory__uset_PLAYING_GAME_STATE this (jm_createGameState_1__hS this (jr_str "PLAYING_GAME_STATE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameStateFactory__uset_SHOW_END_RESULT_GAME_STATE this (jm_createGameState_1__hS this (jr_str "SHOW_END_RESULT_GAME_STATE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameStateFactory__uset_SHOW_HIGH_SCORE_GAME_STATE this (jm_createGameState_1__hS this (jr_str "SHOW_HIGH_SCORE_GAME_STATE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameStateFactory__s_getInstance_0 -> i64
fn GameStateFactory__s_getInstance_0 ()
    returning i64
    (GameStateFactory__clinit)
    if (jt (jb ((GameStateFactory__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (GameStateFactory__sset_instance (GameStateFactory__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (GameStateFactory__sget_instance)
# jsig GameStateFactory__init_0 i64 -> i64
fn GameStateFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameStateFactory__initFields this)
    return 0:i64
# jsig GameStateFactory__new_0 -> i64
fn GameStateFactory__new_0 ()
    returning i64
    (GameStateFactory__clinit)
    local this : i64 = (jnew (deref jcid_GameStateFactory) (deref jsize_GameStateFactory))
    (GameStateFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameStateFactory__m_createGameState_1__pS i64 i64 -> i64
fn GameStateFactory__m_createGameState_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    return (GameState__new_2 (deref l_name) (ji ((GameStateFactory__uset_index this (ji ((GameStateFactory__uget_index this) + 1:i64))) - 1:i64)))

