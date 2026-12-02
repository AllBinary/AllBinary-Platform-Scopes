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
# jpackage org.allbinary.input.automation.module.actions.script.condition.processors.output
# jclass ImageActionScriptOutputData extends Object
global ImageActionScriptOutputData__sinit = 0:i64
global ImageActionScriptOutputData__sv_NAME = 0:i64
# jsig ImageActionScriptOutputData__sget_NAME -> i64
fn ImageActionScriptOutputData__sget_NAME ()
    returning i64
    (ImageActionScriptOutputData__clinit)
    return (deref ImageActionScriptOutputData__sv_NAME)
# jsig ImageActionScriptOutputData__sset_NAME i64 -> i64
fn ImageActionScriptOutputData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (ImageActionScriptOutputData__clinit)
    ImageActionScriptOutputData__sv_NAME = v
    return v
global ImageActionScriptOutputData__sv_SAVE = 0:i64
# jsig ImageActionScriptOutputData__sget_SAVE -> i64
fn ImageActionScriptOutputData__sget_SAVE ()
    returning i64
    (ImageActionScriptOutputData__clinit)
    return (deref ImageActionScriptOutputData__sv_SAVE)
# jsig ImageActionScriptOutputData__sset_SAVE i64 -> i64
fn ImageActionScriptOutputData__sset_SAVE (v)
    returning i64
    let v = (jI v)
    (ImageActionScriptOutputData__clinit)
    ImageActionScriptOutputData__sv_SAVE = v
    return v
global ImageActionScriptOutputData__sv_DISPLAY = 0:i64
# jsig ImageActionScriptOutputData__sget_DISPLAY -> i64
fn ImageActionScriptOutputData__sget_DISPLAY ()
    returning i64
    (ImageActionScriptOutputData__clinit)
    return (deref ImageActionScriptOutputData__sv_DISPLAY)
# jsig ImageActionScriptOutputData__sset_DISPLAY i64 -> i64
fn ImageActionScriptOutputData__sset_DISPLAY (v)
    returning i64
    let v = (jI v)
    (ImageActionScriptOutputData__clinit)
    ImageActionScriptOutputData__sv_DISPLAY = v
    return v
global ImageActionScriptOutputData__sv_TYPE = 0:i64
# jsig ImageActionScriptOutputData__sget_TYPE -> i64
fn ImageActionScriptOutputData__sget_TYPE ()
    returning i64
    (ImageActionScriptOutputData__clinit)
    return (deref ImageActionScriptOutputData__sv_TYPE)
# jsig ImageActionScriptOutputData__sset_TYPE i64 -> i64
fn ImageActionScriptOutputData__sset_TYPE (v)
    returning i64
    let v = (jI v)
    (ImageActionScriptOutputData__clinit)
    ImageActionScriptOutputData__sv_TYPE = v
    return v
global ImageActionScriptOutputData__sv_TYPES = 0:i64
# jsig ImageActionScriptOutputData__sget_TYPES -> i64
fn ImageActionScriptOutputData__sget_TYPES ()
    returning i64
    (ImageActionScriptOutputData__clinit)
    return (deref ImageActionScriptOutputData__sv_TYPES)
# jsig ImageActionScriptOutputData__sset_TYPES i64 -> i64
fn ImageActionScriptOutputData__sset_TYPES (v)
    returning i64
    let v = (jI v)
    (ImageActionScriptOutputData__clinit)
    ImageActionScriptOutputData__sv_TYPES = v
    return v
# jsig ImageActionScriptOutputData__clinit -> i64
fn ImageActionScriptOutputData__clinit ()
    returning i64
    if ((deref ImageActionScriptOutputData__sinit) != 0:i64)
        return 0:i64
    ImageActionScriptOutputData__sinit = 1:i64
    (Object__clinit)
    ImageActionScriptOutputData__sv_NAME = (jr_str "IMAGE_ACTION_OUTPUT_NAME")
    ImageActionScriptOutputData__sv_SAVE = (jr_str "SAVE_IMAGE_ACTION_OUTPUT_NAME")
    ImageActionScriptOutputData__sv_DISPLAY = (jr_str "DISPLAY_IMAGE_ACTION_OUTPUT_NAME")
    ImageActionScriptOutputData__sv_TYPE = (jr_str "TYPE_IMAGE_ACTION_OUTPUT_NAME")
    ImageActionScriptOutputData__sv_TYPES = (jr_str "TYPES_IMAGE_ACTION_OUTPUT_NAME")
    return 0:i64
# jsig ImageActionScriptOutputData__initFields i64 -> i64
fn ImageActionScriptOutputData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageActionScriptOutputData__init_0 i64 -> i64
fn ImageActionScriptOutputData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageActionScriptOutputData__initFields this)
    return 0:i64
# jsig ImageActionScriptOutputData__new_0 -> i64
fn ImageActionScriptOutputData__new_0 ()
    returning i64
    (ImageActionScriptOutputData__clinit)
    local this : i64 = (jnew (deref jcid_ImageActionScriptOutputData) (deref jsize_ImageActionScriptOutputData))
    (ImageActionScriptOutputData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

