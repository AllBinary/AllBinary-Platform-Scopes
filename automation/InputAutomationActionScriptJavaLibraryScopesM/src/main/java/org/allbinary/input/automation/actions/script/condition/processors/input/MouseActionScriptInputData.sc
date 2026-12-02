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
# jpackage org.allbinary.input.automation.actions.script.condition.processors.input
# jclass MouseActionScriptInputData extends Object
global MouseActionScriptInputData__sinit = 0:i64
global MouseActionScriptInputData__sv_NAME = 0:i64
# jsig MouseActionScriptInputData__sget_NAME -> i64
fn MouseActionScriptInputData__sget_NAME ()
    returning i64
    (MouseActionScriptInputData__clinit)
    return (deref MouseActionScriptInputData__sv_NAME)
# jsig MouseActionScriptInputData__sset_NAME i64 -> i64
fn MouseActionScriptInputData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (MouseActionScriptInputData__clinit)
    MouseActionScriptInputData__sv_NAME = v
    return v
global MouseActionScriptInputData__sv_BUTTONS = 0:i64
# jsig MouseActionScriptInputData__sget_BUTTONS -> i64
fn MouseActionScriptInputData__sget_BUTTONS ()
    returning i64
    (MouseActionScriptInputData__clinit)
    return (deref MouseActionScriptInputData__sv_BUTTONS)
# jsig MouseActionScriptInputData__sset_BUTTONS i64 -> i64
fn MouseActionScriptInputData__sset_BUTTONS (v)
    returning i64
    let v = (jI v)
    (MouseActionScriptInputData__clinit)
    MouseActionScriptInputData__sv_BUTTONS = v
    return v
global MouseActionScriptInputData__sv_MOVE = 0:i64
# jsig MouseActionScriptInputData__sget_MOVE -> i64
fn MouseActionScriptInputData__sget_MOVE ()
    returning i64
    (MouseActionScriptInputData__clinit)
    return (deref MouseActionScriptInputData__sv_MOVE)
# jsig MouseActionScriptInputData__sset_MOVE i64 -> i64
fn MouseActionScriptInputData__sset_MOVE (v)
    returning i64
    let v = (jI v)
    (MouseActionScriptInputData__clinit)
    MouseActionScriptInputData__sv_MOVE = v
    return v
global MouseActionScriptInputData__sv_MOVE_X = 0:i64
# jsig MouseActionScriptInputData__sget_MOVE_X -> i64
fn MouseActionScriptInputData__sget_MOVE_X ()
    returning i64
    (MouseActionScriptInputData__clinit)
    return (deref MouseActionScriptInputData__sv_MOVE_X)
# jsig MouseActionScriptInputData__sset_MOVE_X i64 -> i64
fn MouseActionScriptInputData__sset_MOVE_X (v)
    returning i64
    let v = (jI v)
    (MouseActionScriptInputData__clinit)
    MouseActionScriptInputData__sv_MOVE_X = v
    return v
global MouseActionScriptInputData__sv_MOVE_Y = 0:i64
# jsig MouseActionScriptInputData__sget_MOVE_Y -> i64
fn MouseActionScriptInputData__sget_MOVE_Y ()
    returning i64
    (MouseActionScriptInputData__clinit)
    return (deref MouseActionScriptInputData__sv_MOVE_Y)
# jsig MouseActionScriptInputData__sset_MOVE_Y i64 -> i64
fn MouseActionScriptInputData__sset_MOVE_Y (v)
    returning i64
    let v = (jI v)
    (MouseActionScriptInputData__clinit)
    MouseActionScriptInputData__sv_MOVE_Y = v
    return v
# jsig MouseActionScriptInputData__clinit -> i64
fn MouseActionScriptInputData__clinit ()
    returning i64
    if ((deref MouseActionScriptInputData__sinit) != 0:i64)
        return 0:i64
    MouseActionScriptInputData__sinit = 1:i64
    (Object__clinit)
    MouseActionScriptInputData__sv_NAME = (jr_str "MOUSE_ACTION_INPUT_NAME")
    MouseActionScriptInputData__sv_BUTTONS = (jr_str "MOUSE_ACTION_INPUT_BUTTONS")
    MouseActionScriptInputData__sv_MOVE = (jr_str "MOUSE_ACTION_INPUT_MOVE")
    MouseActionScriptInputData__sv_MOVE_X = (jr_str "MOUSE_ACTION_INPUT_MOVE_X")
    MouseActionScriptInputData__sv_MOVE_Y = (jr_str "MOUSE_ACTION_INPUT_MOVE_Y")
    return 0:i64
# jsig MouseActionScriptInputData__initFields i64 -> i64
fn MouseActionScriptInputData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MouseActionScriptInputData__init_0 i64 -> i64
fn MouseActionScriptInputData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseActionScriptInputData__initFields this)
    return 0:i64
# jsig MouseActionScriptInputData__new_0 -> i64
fn MouseActionScriptInputData__new_0 ()
    returning i64
    (MouseActionScriptInputData__clinit)
    local this : i64 = (jnew (deref jcid_MouseActionScriptInputData) (deref jsize_MouseActionScriptInputData))
    (MouseActionScriptInputData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

