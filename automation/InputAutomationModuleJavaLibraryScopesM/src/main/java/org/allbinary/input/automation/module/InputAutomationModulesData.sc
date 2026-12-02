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
# jclass InputAutomationModulesData extends Object
global InputAutomationModulesData__sinit = 0:i64
global InputAutomationModulesData__sv_NAME = 0:i64
# jsig InputAutomationModulesData__sget_NAME -> i64
fn InputAutomationModulesData__sget_NAME ()
    returning i64
    (InputAutomationModulesData__clinit)
    return (deref InputAutomationModulesData__sv_NAME)
# jsig InputAutomationModulesData__sset_NAME i64 -> i64
fn InputAutomationModulesData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (InputAutomationModulesData__clinit)
    InputAutomationModulesData__sv_NAME = v
    return v
# jsig InputAutomationModulesData__clinit -> i64
fn InputAutomationModulesData__clinit ()
    returning i64
    if ((deref InputAutomationModulesData__sinit) != 0:i64)
        return 0:i64
    InputAutomationModulesData__sinit = 1:i64
    (Object__clinit)
    InputAutomationModulesData__sv_NAME = (jr_str "INPUT_AUTOMATION_MODULES")
    return 0:i64
# jsig InputAutomationModulesData__initFields i64 -> i64
fn InputAutomationModulesData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationModulesData__init_0 i64 -> i64
fn InputAutomationModulesData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationModulesData__initFields this)
    return 0:i64
# jsig InputAutomationModulesData__new_0 -> i64
fn InputAutomationModulesData__new_0 ()
    returning i64
    (InputAutomationModulesData__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationModulesData) (deref jsize_InputAutomationModulesData))
    (InputAutomationModulesData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

