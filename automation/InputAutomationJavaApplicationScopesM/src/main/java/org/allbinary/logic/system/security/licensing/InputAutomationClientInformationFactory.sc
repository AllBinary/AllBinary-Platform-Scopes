#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.logic.system.security.licensing
# jclass InputAutomationClientInformationFactory extends Object
global InputAutomationClientInformationFactory__sinit = 0:i64
global InputAutomationClientInformationFactory__sv_instance = 0:i64
# jsig InputAutomationClientInformationFactory__sget_instance -> i64
fn InputAutomationClientInformationFactory__sget_instance ()
    returning i64
    (InputAutomationClientInformationFactory__clinit)
    return (deref InputAutomationClientInformationFactory__sv_instance)
# jsig InputAutomationClientInformationFactory__sset_instance i64 -> i64
fn InputAutomationClientInformationFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (InputAutomationClientInformationFactory__clinit)
    InputAutomationClientInformationFactory__sv_instance = v
    return v
# jsig InputAutomationClientInformationFactory__clinit -> i64
fn InputAutomationClientInformationFactory__clinit ()
    returning i64
    if ((deref InputAutomationClientInformationFactory__sinit) != 0:i64)
        return 0:i64
    InputAutomationClientInformationFactory__sinit = 1:i64
    (Object__clinit)
    InputAutomationClientInformationFactory__sv_instance = (InputAutomationClientInformation__new_0)
    return 0:i64
# jsig InputAutomationClientInformationFactory__initFields i64 -> i64
fn InputAutomationClientInformationFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationClientInformationFactory__init_0 i64 -> i64
fn InputAutomationClientInformationFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (InputAutomationClientInformationFactory__initFields this)
# jsig InputAutomationClientInformationFactory__new_0 -> i64
fn InputAutomationClientInformationFactory__new_0 ()
    returning i64
    (InputAutomationClientInformationFactory__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationClientInformationFactory) (deref jsize_InputAutomationClientInformationFactory))
    (InputAutomationClientInformationFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationClientInformationFactory__s_getInstance_0 -> i64
fn InputAutomationClientInformationFactory__s_getInstance_0 ()
    returning i64
    (InputAutomationClientInformationFactory__clinit)
    return (InputAutomationClientInformationFactory__sget_instance)

