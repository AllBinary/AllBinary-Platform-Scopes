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
# jclass NewInputAutomationModulesData extends Object
global NewInputAutomationModulesData__sinit = 0:i64
global NewInputAutomationModulesData__sv_NAME = 0:i64
# jsig NewInputAutomationModulesData__sget_NAME -> i64
fn NewInputAutomationModulesData__sget_NAME ()
    returning i64
    (NewInputAutomationModulesData__clinit)
    return (deref NewInputAutomationModulesData__sv_NAME)
# jsig NewInputAutomationModulesData__sset_NAME i64 -> i64
fn NewInputAutomationModulesData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (NewInputAutomationModulesData__clinit)
    NewInputAutomationModulesData__sv_NAME = v
    return v
# jsig NewInputAutomationModulesData__clinit -> i64
fn NewInputAutomationModulesData__clinit ()
    returning i64
    if ((deref NewInputAutomationModulesData__sinit) != 0:i64)
        return 0:i64
    NewInputAutomationModulesData__sinit = 1:i64
    (Object__clinit)
    NewInputAutomationModulesData__sv_NAME = (jr_str "NEW_INPUT_AUTOMATION_MODULES")
    return 0:i64
# jsig NewInputAutomationModulesData__initFields i64 -> i64
fn NewInputAutomationModulesData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NewInputAutomationModulesData__init_0 i64 -> i64
fn NewInputAutomationModulesData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NewInputAutomationModulesData__initFields this)
    return 0:i64
# jsig NewInputAutomationModulesData__new_0 -> i64
fn NewInputAutomationModulesData__new_0 ()
    returning i64
    (NewInputAutomationModulesData__clinit)
    local this : i64 = (jnew (deref jcid_NewInputAutomationModulesData) (deref jsize_NewInputAutomationModulesData))
    (NewInputAutomationModulesData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

