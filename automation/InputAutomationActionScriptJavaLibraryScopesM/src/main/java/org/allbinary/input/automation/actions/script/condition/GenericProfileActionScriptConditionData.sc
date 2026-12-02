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
# jpackage org.allbinary.input.automation.actions.script.condition
# jclass GenericProfileActionScriptConditionData extends Object
global GenericProfileActionScriptConditionData__sinit = 0:i64
global GenericProfileActionScriptConditionData__sv_NAME = 0:i64
# jsig GenericProfileActionScriptConditionData__sget_NAME -> i64
fn GenericProfileActionScriptConditionData__sget_NAME ()
    returning i64
    (GenericProfileActionScriptConditionData__clinit)
    return (deref GenericProfileActionScriptConditionData__sv_NAME)
# jsig GenericProfileActionScriptConditionData__sset_NAME i64 -> i64
fn GenericProfileActionScriptConditionData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (GenericProfileActionScriptConditionData__clinit)
    GenericProfileActionScriptConditionData__sv_NAME = v
    return v
# jsig GenericProfileActionScriptConditionData__clinit -> i64
fn GenericProfileActionScriptConditionData__clinit ()
    returning i64
    if ((deref GenericProfileActionScriptConditionData__sinit) != 0:i64)
        return 0:i64
    GenericProfileActionScriptConditionData__sinit = 1:i64
    (Object__clinit)
    GenericProfileActionScriptConditionData__sv_NAME = (jr_str "GENERIC_CONFIGURATION_PROFILE_ACTION_IF_NAME")
    return 0:i64
# jsig GenericProfileActionScriptConditionData__initFields i64 -> i64
fn GenericProfileActionScriptConditionData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericProfileActionScriptConditionData__init_0 i64 -> i64
fn GenericProfileActionScriptConditionData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionScriptConditionData__initFields this)
    return 0:i64
# jsig GenericProfileActionScriptConditionData__new_0 -> i64
fn GenericProfileActionScriptConditionData__new_0 ()
    returning i64
    (GenericProfileActionScriptConditionData__clinit)
    local this : i64 = (jnew (deref jcid_GenericProfileActionScriptConditionData) (deref jsize_GenericProfileActionScriptConditionData))
    (GenericProfileActionScriptConditionData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

