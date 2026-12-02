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
# jclass TimeIntervalActionScriptConditionData extends Object
global TimeIntervalActionScriptConditionData__sinit = 0:i64
global TimeIntervalActionScriptConditionData__sv_NAME = 0:i64
# jsig TimeIntervalActionScriptConditionData__sget_NAME -> i64
fn TimeIntervalActionScriptConditionData__sget_NAME ()
    returning i64
    (TimeIntervalActionScriptConditionData__clinit)
    return (deref TimeIntervalActionScriptConditionData__sv_NAME)
# jsig TimeIntervalActionScriptConditionData__sset_NAME i64 -> i64
fn TimeIntervalActionScriptConditionData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (TimeIntervalActionScriptConditionData__clinit)
    TimeIntervalActionScriptConditionData__sv_NAME = v
    return v
global TimeIntervalActionScriptConditionData__sv_TIME = 0:i64
# jsig TimeIntervalActionScriptConditionData__sget_TIME -> i64
fn TimeIntervalActionScriptConditionData__sget_TIME ()
    returning i64
    (TimeIntervalActionScriptConditionData__clinit)
    return (deref TimeIntervalActionScriptConditionData__sv_TIME)
# jsig TimeIntervalActionScriptConditionData__sset_TIME i64 -> i64
fn TimeIntervalActionScriptConditionData__sset_TIME (v)
    returning i64
    let v = (jI v)
    (TimeIntervalActionScriptConditionData__clinit)
    TimeIntervalActionScriptConditionData__sv_TIME = v
    return v
# jsig TimeIntervalActionScriptConditionData__clinit -> i64
fn TimeIntervalActionScriptConditionData__clinit ()
    returning i64
    if ((deref TimeIntervalActionScriptConditionData__sinit) != 0:i64)
        return 0:i64
    TimeIntervalActionScriptConditionData__sinit = 1:i64
    (Object__clinit)
    TimeIntervalActionScriptConditionData__sv_NAME = (jr_str "TIME_INTERVAL_ACTION_CONDITION_NAME")
    TimeIntervalActionScriptConditionData__sv_TIME = (jr_str "TIME_INTERVAL_ACTION_CONDITION_TIME")
    return 0:i64
# jsig TimeIntervalActionScriptConditionData__initFields i64 -> i64
fn TimeIntervalActionScriptConditionData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TimeIntervalActionScriptConditionData__init_0 i64 -> i64
fn TimeIntervalActionScriptConditionData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeIntervalActionScriptConditionData__initFields this)
    return 0:i64
# jsig TimeIntervalActionScriptConditionData__new_0 -> i64
fn TimeIntervalActionScriptConditionData__new_0 ()
    returning i64
    (TimeIntervalActionScriptConditionData__clinit)
    local this : i64 = (jnew (deref jcid_TimeIntervalActionScriptConditionData) (deref jsize_TimeIntervalActionScriptConditionData))
    (TimeIntervalActionScriptConditionData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

