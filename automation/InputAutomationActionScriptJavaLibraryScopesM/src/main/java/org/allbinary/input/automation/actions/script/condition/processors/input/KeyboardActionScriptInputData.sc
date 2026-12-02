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
# jclass KeyboardActionScriptInputData extends Object
global KeyboardActionScriptInputData__sinit = 0:i64
global KeyboardActionScriptInputData__sv_NAME = 0:i64
# jsig KeyboardActionScriptInputData__sget_NAME -> i64
fn KeyboardActionScriptInputData__sget_NAME ()
    returning i64
    (KeyboardActionScriptInputData__clinit)
    return (deref KeyboardActionScriptInputData__sv_NAME)
# jsig KeyboardActionScriptInputData__sset_NAME i64 -> i64
fn KeyboardActionScriptInputData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (KeyboardActionScriptInputData__clinit)
    KeyboardActionScriptInputData__sv_NAME = v
    return v
global KeyboardActionScriptInputData__sv_KEY = 0:i64
# jsig KeyboardActionScriptInputData__sget_KEY -> i64
fn KeyboardActionScriptInputData__sget_KEY ()
    returning i64
    (KeyboardActionScriptInputData__clinit)
    return (deref KeyboardActionScriptInputData__sv_KEY)
# jsig KeyboardActionScriptInputData__sset_KEY i64 -> i64
fn KeyboardActionScriptInputData__sset_KEY (v)
    returning i64
    let v = (jI v)
    (KeyboardActionScriptInputData__clinit)
    KeyboardActionScriptInputData__sv_KEY = v
    return v
global KeyboardActionScriptInputData__sv_DELAY_BETWEEN_KEYS = 0:i64
# jsig KeyboardActionScriptInputData__sget_DELAY_BETWEEN_KEYS -> i64
fn KeyboardActionScriptInputData__sget_DELAY_BETWEEN_KEYS ()
    returning i64
    (KeyboardActionScriptInputData__clinit)
    return (deref KeyboardActionScriptInputData__sv_DELAY_BETWEEN_KEYS)
# jsig KeyboardActionScriptInputData__sset_DELAY_BETWEEN_KEYS i64 -> i64
fn KeyboardActionScriptInputData__sset_DELAY_BETWEEN_KEYS (v)
    returning i64
    let v = (jI v)
    (KeyboardActionScriptInputData__clinit)
    KeyboardActionScriptInputData__sv_DELAY_BETWEEN_KEYS = v
    return v
global KeyboardActionScriptInputData__sv_PRESS = 0:i64
# jsig KeyboardActionScriptInputData__sget_PRESS -> i64
fn KeyboardActionScriptInputData__sget_PRESS ()
    returning i64
    (KeyboardActionScriptInputData__clinit)
    return (deref KeyboardActionScriptInputData__sv_PRESS)
# jsig KeyboardActionScriptInputData__sset_PRESS i64 -> i64
fn KeyboardActionScriptInputData__sset_PRESS (v)
    returning i64
    let v = (jI v)
    (KeyboardActionScriptInputData__clinit)
    KeyboardActionScriptInputData__sv_PRESS = v
    return v
global KeyboardActionScriptInputData__sv_RELEASE = 0:i64
# jsig KeyboardActionScriptInputData__sget_RELEASE -> i64
fn KeyboardActionScriptInputData__sget_RELEASE ()
    returning i64
    (KeyboardActionScriptInputData__clinit)
    return (deref KeyboardActionScriptInputData__sv_RELEASE)
# jsig KeyboardActionScriptInputData__sset_RELEASE i64 -> i64
fn KeyboardActionScriptInputData__sset_RELEASE (v)
    returning i64
    let v = (jI v)
    (KeyboardActionScriptInputData__clinit)
    KeyboardActionScriptInputData__sv_RELEASE = v
    return v
# jsig KeyboardActionScriptInputData__clinit -> i64
fn KeyboardActionScriptInputData__clinit ()
    returning i64
    if ((deref KeyboardActionScriptInputData__sinit) != 0:i64)
        return 0:i64
    KeyboardActionScriptInputData__sinit = 1:i64
    (Object__clinit)
    KeyboardActionScriptInputData__sv_NAME = (jr_str "KEY_ACTION_INPUT_NAME")
    KeyboardActionScriptInputData__sv_KEY = (jr_str "KEY_ACTION_INPUT_KEY")
    KeyboardActionScriptInputData__sv_DELAY_BETWEEN_KEYS = (jr_str "KEY_ACTION_INPUT_DELAY_BETWEEN_KEYS")
    KeyboardActionScriptInputData__sv_PRESS = (jr_str "KEY_ACTION_INPUT_PRESS")
    KeyboardActionScriptInputData__sv_RELEASE = (jr_str "KEY_ACTION_INPUT_RELEASE")
    return 0:i64
# jsig KeyboardActionScriptInputData__initFields i64 -> i64
fn KeyboardActionScriptInputData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig KeyboardActionScriptInputData__init_0 i64 -> i64
fn KeyboardActionScriptInputData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (KeyboardActionScriptInputData__initFields this)
    return 0:i64
# jsig KeyboardActionScriptInputData__new_0 -> i64
fn KeyboardActionScriptInputData__new_0 ()
    returning i64
    (KeyboardActionScriptInputData__clinit)
    local this : i64 = (jnew (deref jcid_KeyboardActionScriptInputData) (deref jsize_KeyboardActionScriptInputData))
    (KeyboardActionScriptInputData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

