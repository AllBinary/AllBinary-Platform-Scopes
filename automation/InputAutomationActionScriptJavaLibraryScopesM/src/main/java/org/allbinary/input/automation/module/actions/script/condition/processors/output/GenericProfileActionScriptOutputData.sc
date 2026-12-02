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
# jclass GenericProfileActionScriptOutputData extends Object
global GenericProfileActionScriptOutputData__sinit = 0:i64
global GenericProfileActionScriptOutputData__sv_NAME = 0:i64
# jsig GenericProfileActionScriptOutputData__sget_NAME -> i64
fn GenericProfileActionScriptOutputData__sget_NAME ()
    returning i64
    (GenericProfileActionScriptOutputData__clinit)
    return (deref GenericProfileActionScriptOutputData__sv_NAME)
# jsig GenericProfileActionScriptOutputData__sset_NAME i64 -> i64
fn GenericProfileActionScriptOutputData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (GenericProfileActionScriptOutputData__clinit)
    GenericProfileActionScriptOutputData__sv_NAME = v
    return v
global GenericProfileActionScriptOutputData__sv_TYPE = 0:i64
# jsig GenericProfileActionScriptOutputData__sget_TYPE -> i64
fn GenericProfileActionScriptOutputData__sget_TYPE ()
    returning i64
    (GenericProfileActionScriptOutputData__clinit)
    return (deref GenericProfileActionScriptOutputData__sv_TYPE)
# jsig GenericProfileActionScriptOutputData__sset_TYPE i64 -> i64
fn GenericProfileActionScriptOutputData__sset_TYPE (v)
    returning i64
    let v = (jI v)
    (GenericProfileActionScriptOutputData__clinit)
    GenericProfileActionScriptOutputData__sv_TYPE = v
    return v
# jsig GenericProfileActionScriptOutputData__clinit -> i64
fn GenericProfileActionScriptOutputData__clinit ()
    returning i64
    if ((deref GenericProfileActionScriptOutputData__sinit) != 0:i64)
        return 0:i64
    GenericProfileActionScriptOutputData__sinit = 1:i64
    (Object__clinit)
    GenericProfileActionScriptOutputData__sv_NAME = (jr_str "GENERIC_CONFIGURATION_PROFILE_ACTION_OUTPUT_NAME")
    GenericProfileActionScriptOutputData__sv_TYPE = (jr_str "GENERIC_CONFIGURATION_PROFILE_ACTION_OUTPUT_TYPE")
    return 0:i64
# jsig GenericProfileActionScriptOutputData__initFields i64 -> i64
fn GenericProfileActionScriptOutputData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericProfileActionScriptOutputData__init_0 i64 -> i64
fn GenericProfileActionScriptOutputData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionScriptOutputData__initFields this)
    return 0:i64
# jsig GenericProfileActionScriptOutputData__new_0 -> i64
fn GenericProfileActionScriptOutputData__new_0 ()
    returning i64
    (GenericProfileActionScriptOutputData__clinit)
    local this : i64 = (jnew (deref jcid_GenericProfileActionScriptOutputData) (deref jsize_GenericProfileActionScriptOutputData))
    (GenericProfileActionScriptOutputData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

