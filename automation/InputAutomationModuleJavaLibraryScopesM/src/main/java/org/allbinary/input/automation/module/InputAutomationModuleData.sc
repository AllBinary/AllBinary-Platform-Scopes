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
# jpackage org.allbinary.input.automation.module
# jclass InputAutomationModuleData extends Object
global InputAutomationModuleData__sinit = 0:i64
global InputAutomationModuleData__sv_NAME = 0:i64
# jsig InputAutomationModuleData__sget_NAME -> i64
fn InputAutomationModuleData__sget_NAME ()
    returning i64
    (InputAutomationModuleData__clinit)
    return (deref InputAutomationModuleData__sv_NAME)
# jsig InputAutomationModuleData__sset_NAME i64 -> i64
fn InputAutomationModuleData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (InputAutomationModuleData__clinit)
    InputAutomationModuleData__sv_NAME = v
    return v
global InputAutomationModuleData__sv_MODULE_NAME_END = 0:i64
# jsig InputAutomationModuleData__sget_MODULE_NAME_END -> i64
fn InputAutomationModuleData__sget_MODULE_NAME_END ()
    returning i64
    (InputAutomationModuleData__clinit)
    return (deref InputAutomationModuleData__sv_MODULE_NAME_END)
# jsig InputAutomationModuleData__sset_MODULE_NAME_END i64 -> i64
fn InputAutomationModuleData__sset_MODULE_NAME_END (v)
    returning i64
    let v = (jI v)
    (InputAutomationModuleData__clinit)
    InputAutomationModuleData__sv_MODULE_NAME_END = v
    return v
# jsig InputAutomationModuleData__clinit -> i64
fn InputAutomationModuleData__clinit ()
    returning i64
    if ((deref InputAutomationModuleData__sinit) != 0:i64)
        return 0:i64
    InputAutomationModuleData__sinit = 1:i64
    (Object__clinit)
    InputAutomationModuleData__sv_NAME = (jr_str "INPUT_AUTOMATION_MODULE")
    InputAutomationModuleData__sv_MODULE_NAME_END = (jr_str " Module")
    return 0:i64
# jsig InputAutomationModuleData__initFields i64 -> i64
fn InputAutomationModuleData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationModuleData__init_0 i64 -> i64
fn InputAutomationModuleData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationModuleData__initFields this)
    return 0:i64
# jsig InputAutomationModuleData__new_0 -> i64
fn InputAutomationModuleData__new_0 ()
    returning i64
    (InputAutomationModuleData__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationModuleData) (deref jsize_InputAutomationModuleData))
    (InputAutomationModuleData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

