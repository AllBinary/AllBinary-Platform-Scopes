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
# jpackage org.allbinary.input.automation.actions.script.condition.processors
# jclass GenericProfileActionScriptProcessorData extends Object
global GenericProfileActionScriptProcessorData__sinit = 0:i64
global GenericProfileActionScriptProcessorData__sv_NAME = 0:i64
# jsig GenericProfileActionScriptProcessorData__sget_NAME -> i64
fn GenericProfileActionScriptProcessorData__sget_NAME ()
    returning i64
    (GenericProfileActionScriptProcessorData__clinit)
    return (deref GenericProfileActionScriptProcessorData__sv_NAME)
# jsig GenericProfileActionScriptProcessorData__sset_NAME i64 -> i64
fn GenericProfileActionScriptProcessorData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (GenericProfileActionScriptProcessorData__clinit)
    GenericProfileActionScriptProcessorData__sv_NAME = v
    return v
# jsig GenericProfileActionScriptProcessorData__clinit -> i64
fn GenericProfileActionScriptProcessorData__clinit ()
    returning i64
    if ((deref GenericProfileActionScriptProcessorData__sinit) != 0:i64)
        return 0:i64
    GenericProfileActionScriptProcessorData__sinit = 1:i64
    (Object__clinit)
    GenericProfileActionScriptProcessorData__sv_NAME = (jr_str "GENERIC_CONFIGURATION_PROFILE_ACTION_PROCESSOR_NAME")
    return 0:i64
# jsig GenericProfileActionScriptProcessorData__initFields i64 -> i64
fn GenericProfileActionScriptProcessorData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericProfileActionScriptProcessorData__init_0 i64 -> i64
fn GenericProfileActionScriptProcessorData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionScriptProcessorData__initFields this)
    return 0:i64
# jsig GenericProfileActionScriptProcessorData__new_0 -> i64
fn GenericProfileActionScriptProcessorData__new_0 ()
    returning i64
    (GenericProfileActionScriptProcessorData__clinit)
    local this : i64 = (jnew (deref jcid_GenericProfileActionScriptProcessorData) (deref jsize_GenericProfileActionScriptProcessorData))
    (GenericProfileActionScriptProcessorData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

