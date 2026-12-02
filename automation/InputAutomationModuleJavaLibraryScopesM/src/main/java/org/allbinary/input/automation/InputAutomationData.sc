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
# jpackage org.allbinary.input.automation
# jclass InputAutomationData extends Object
global InputAutomationData__sinit = 0:i64
global InputAutomationData__sv_NAME = 0:i64
# jsig InputAutomationData__sget_NAME -> i64
fn InputAutomationData__sget_NAME ()
    returning i64
    (InputAutomationData__clinit)
    return (deref InputAutomationData__sv_NAME)
# jsig InputAutomationData__sset_NAME i64 -> i64
fn InputAutomationData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (InputAutomationData__clinit)
    InputAutomationData__sv_NAME = v
    return v
global InputAutomationData__sv_INSTALLATION = 0:i64
# jsig InputAutomationData__sget_INSTALLATION -> i64
fn InputAutomationData__sget_INSTALLATION ()
    returning i64
    (InputAutomationData__clinit)
    return (deref InputAutomationData__sv_INSTALLATION)
# jsig InputAutomationData__sset_INSTALLATION i64 -> i64
fn InputAutomationData__sset_INSTALLATION (v)
    returning i64
    let v = (jI v)
    (InputAutomationData__clinit)
    InputAutomationData__sv_INSTALLATION = v
    return v
# jsig InputAutomationData__clinit -> i64
fn InputAutomationData__clinit ()
    returning i64
    if ((deref InputAutomationData__sinit) != 0:i64)
        return 0:i64
    InputAutomationData__sinit = 1:i64
    (Object__clinit)
    InputAutomationData__sv_NAME = (jr_str "INPUT_AUTOMATION")
    InputAutomationData__sv_INSTALLATION = (jr_str "INPUT_AUTOMATION_INSTALLATION")
    return 0:i64
# jsig InputAutomationData__initFields i64 -> i64
fn InputAutomationData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationData__init_0 i64 -> i64
fn InputAutomationData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationData__initFields this)
    return 0:i64
# jsig InputAutomationData__new_0 -> i64
fn InputAutomationData__new_0 ()
    returning i64
    (InputAutomationData__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationData) (deref jsize_InputAutomationData))
    (InputAutomationData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

