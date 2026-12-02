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
# jclass GenericProfileActionScriptInputData extends Object
global GenericProfileActionScriptInputData__sinit = 0:i64
global GenericProfileActionScriptInputData__sv_NAME = 0:i64
# jsig GenericProfileActionScriptInputData__sget_NAME -> i64
fn GenericProfileActionScriptInputData__sget_NAME ()
    returning i64
    (GenericProfileActionScriptInputData__clinit)
    return (deref GenericProfileActionScriptInputData__sv_NAME)
# jsig GenericProfileActionScriptInputData__sset_NAME i64 -> i64
fn GenericProfileActionScriptInputData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (GenericProfileActionScriptInputData__clinit)
    GenericProfileActionScriptInputData__sv_NAME = v
    return v
global GenericProfileActionScriptInputData__sv_TYPE = 0:i64
# jsig GenericProfileActionScriptInputData__sget_TYPE -> i64
fn GenericProfileActionScriptInputData__sget_TYPE ()
    returning i64
    (GenericProfileActionScriptInputData__clinit)
    return (deref GenericProfileActionScriptInputData__sv_TYPE)
# jsig GenericProfileActionScriptInputData__sset_TYPE i64 -> i64
fn GenericProfileActionScriptInputData__sset_TYPE (v)
    returning i64
    let v = (jI v)
    (GenericProfileActionScriptInputData__clinit)
    GenericProfileActionScriptInputData__sv_TYPE = v
    return v
global GenericProfileActionScriptInputData__sv_DELAY = 0:i64
# jsig GenericProfileActionScriptInputData__sget_DELAY -> i64
fn GenericProfileActionScriptInputData__sget_DELAY ()
    returning i64
    (GenericProfileActionScriptInputData__clinit)
    return (deref GenericProfileActionScriptInputData__sv_DELAY)
# jsig GenericProfileActionScriptInputData__sset_DELAY i64 -> i64
fn GenericProfileActionScriptInputData__sset_DELAY (v)
    returning i64
    let v = (jI v)
    (GenericProfileActionScriptInputData__clinit)
    GenericProfileActionScriptInputData__sv_DELAY = v
    return v
# jsig GenericProfileActionScriptInputData__clinit -> i64
fn GenericProfileActionScriptInputData__clinit ()
    returning i64
    if ((deref GenericProfileActionScriptInputData__sinit) != 0:i64)
        return 0:i64
    GenericProfileActionScriptInputData__sinit = 1:i64
    (Object__clinit)
    GenericProfileActionScriptInputData__sv_NAME = (jr_str "GENERIC_CONFIGURATION_PROFILE_ACTION_INPUT_NAME")
    GenericProfileActionScriptInputData__sv_TYPE = (jr_str "GENERIC_CONFIGURATION_PROFILE_ACTION_INPUT_TYPE")
    GenericProfileActionScriptInputData__sv_DELAY = (jr_str "GENERIC_CONFIGURATION_PROFILE_ACTION_INPUT_DELAY")
    return 0:i64
# jsig GenericProfileActionScriptInputData__initFields i64 -> i64
fn GenericProfileActionScriptInputData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericProfileActionScriptInputData__init_0 i64 -> i64
fn GenericProfileActionScriptInputData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionScriptInputData__initFields this)
    return 0:i64
# jsig GenericProfileActionScriptInputData__new_0 -> i64
fn GenericProfileActionScriptInputData__new_0 ()
    returning i64
    (GenericProfileActionScriptInputData__clinit)
    local this : i64 = (jnew (deref jcid_GenericProfileActionScriptInputData) (deref jsize_GenericProfileActionScriptInputData))
    (GenericProfileActionScriptInputData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

