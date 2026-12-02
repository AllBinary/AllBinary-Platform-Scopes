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
# jclass GameStrings extends Object
# jfield GameStrings PROCESS_TICK ON_GAME_INITIALIZED UPDATESURFACE ON_SET_DISPLAYABLE UNPAUSE TOGGLE_MENU SET_GAME_OVER GAME_STATE SET_GAME_STATE STOP_GAME_CANVAS_RUNNABLE_INTERFACE
global GameStrings__sinit = 0:i64
global GameStrings__sv_instance = 0:i64
# jsig GameStrings__sget_instance -> i64
fn GameStrings__sget_instance ()
    returning i64
    (GameStrings__clinit)
    return (deref GameStrings__sv_instance)
# jsig GameStrings__sset_instance i64 -> i64
fn GameStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameStrings__clinit)
    GameStrings__sv_instance = v
    return v
# jsig GameStrings__clinit -> i64
fn GameStrings__clinit ()
    returning i64
    if ((deref GameStrings__sinit) != 0:i64)
        return 0:i64
    GameStrings__sinit = 1:i64
    (Object__clinit)
    GameStrings__sv_instance = (GameStrings__new_0)
    return 0:i64
# jsig GameStrings__initFields i64 -> i64
fn GameStrings__initFields (this)
    returning i64
    let this = (jI this)
    (GameStrings__uset_PROCESS_TICK this (jr_str "processTick"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameStrings__uset_ON_GAME_INITIALIZED this (jr_str "onGameInitialized"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameStrings__uset_UPDATESURFACE this (jr_str "updateSurface"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameStrings__uset_ON_SET_DISPLAYABLE this (jr_str "onSetDisplayable"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameStrings__uset_UNPAUSE this (jr_str "unPause"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameStrings__uset_TOGGLE_MENU this (jr_str "toggleMenu"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameStrings__uset_SET_GAME_OVER this (jr_str "setGameOver"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameStrings__uset_GAME_STATE this (jr_str "Game State: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameStrings__uset_SET_GAME_STATE this (jr_str "setGameState"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameStrings__uset_STOP_GAME_CANVAS_RUNNABLE_INTERFACE this (jr_str "stopGameCanvasRunnableInterface"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameStrings__init_0 i64 -> i64
fn GameStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameStrings__initFields this)
# jsig GameStrings__new_0 -> i64
fn GameStrings__new_0 ()
    returning i64
    (GameStrings__clinit)
    local this : i64 = (jnew (deref jcid_GameStrings) (deref jsize_GameStrings))
    (GameStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameStrings__s_getInstance_0 -> i64
fn GameStrings__s_getInstance_0 ()
    returning i64
    (GameStrings__clinit)
    return (GameStrings__sget_instance)

