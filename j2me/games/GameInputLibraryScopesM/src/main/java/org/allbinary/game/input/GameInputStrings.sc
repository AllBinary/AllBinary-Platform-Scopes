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
# jclass GameInputStrings extends Object
# jfield GameInputStrings PROCESS_INPUT KEY_PRESSED KEY_RELEASED KEY_REPEATED ON_PRESS_GAME_KEY ON_DOWN_GAME_KEY ON_UP_GAME_KEY NO_KEY ADD_KEY_EVENT REMOVE_KEY_EVENT STRAFE_LEFT STRAFE_RIGHT PROCESS_MOTION_INPUT UDPATE_CURRENT_TOUCH_INPUT_FACTORY ENABLE_PLAYER_GAME_INPUTS ENABLE_PLAYER_GAME_INPUT
global GameInputStrings__sinit = 0:i64
global GameInputStrings__sv_instance = 0:i64
# jsig GameInputStrings__sget_instance -> i64
fn GameInputStrings__sget_instance ()
    returning i64
    (GameInputStrings__clinit)
    return (deref GameInputStrings__sv_instance)
# jsig GameInputStrings__sset_instance i64 -> i64
fn GameInputStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameInputStrings__clinit)
    GameInputStrings__sv_instance = v
    return v
# jsig GameInputStrings__clinit -> i64
fn GameInputStrings__clinit ()
    returning i64
    if ((deref GameInputStrings__sinit) != 0:i64)
        return 0:i64
    GameInputStrings__sinit = 1:i64
    (Object__clinit)
    GameInputStrings__sv_instance = (GameInputStrings__new_0)
    return 0:i64
# jsig GameInputStrings__initFields i64 -> i64
fn GameInputStrings__initFields (this)
    returning i64
    let this = (jI this)
    (GameInputStrings__uset_PROCESS_INPUT this (jr_str "processInput"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputStrings__uset_KEY_PRESSED this (jr_str "keyPressed"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputStrings__uset_KEY_RELEASED this (jr_str "keyReleased"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputStrings__uset_KEY_REPEATED this (jr_str "keyRepeated"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputStrings__uset_ON_PRESS_GAME_KEY this (jr_str "onPressGameKeyEvent"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputStrings__uset_ON_DOWN_GAME_KEY this (jr_str "onDownGameKeyEvent"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputStrings__uset_ON_UP_GAME_KEY this (jr_str "onUpGameKeyEvent"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputStrings__uset_NO_KEY this (jr_str "Key Code Not Mapped For Game: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputStrings__uset_ADD_KEY_EVENT this (jr_str "addGameKeyEvent"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputStrings__uset_REMOVE_KEY_EVENT this (jr_str "removeGameKeyEvent"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputStrings__uset_STRAFE_LEFT this (jr_str "strafeLeft"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputStrings__uset_STRAFE_RIGHT this (jr_str "strafeRight"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputStrings__uset_PROCESS_MOTION_INPUT this (jr_str "processMotionInput"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputStrings__uset_UDPATE_CURRENT_TOUCH_INPUT_FACTORY this (jr_str "updateCurrentTouchInputFactory"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputStrings__uset_ENABLE_PLAYER_GAME_INPUTS this (jr_str "Enabling PlayerGameInputs: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputStrings__uset_ENABLE_PLAYER_GAME_INPUT this (jr_str "Enabling PlayerGameInput: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInputStrings__init_0 i64 -> i64
fn GameInputStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameInputStrings__initFields this)
# jsig GameInputStrings__new_0 -> i64
fn GameInputStrings__new_0 ()
    returning i64
    (GameInputStrings__clinit)
    local this : i64 = (jnew (deref jcid_GameInputStrings) (deref jsize_GameInputStrings))
    (GameInputStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameInputStrings__s_getInstance_0 -> i64
fn GameInputStrings__s_getInstance_0 ()
    returning i64
    (GameInputStrings__clinit)
    return (GameInputStrings__sget_instance)

