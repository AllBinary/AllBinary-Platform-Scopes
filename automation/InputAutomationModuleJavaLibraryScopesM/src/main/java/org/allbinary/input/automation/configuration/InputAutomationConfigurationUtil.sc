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
# jpackage org.allbinary.input.automation.configuration
# jclass InputAutomationConfigurationUtil extends Object
global InputAutomationConfigurationUtil__sinit = 0:i64
# jsig InputAutomationConfigurationUtil__clinit -> i64
fn InputAutomationConfigurationUtil__clinit ()
    returning i64
    if ((deref InputAutomationConfigurationUtil__sinit) != 0:i64)
        return 0:i64
    InputAutomationConfigurationUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InputAutomationConfigurationUtil__initFields i64 -> i64
fn InputAutomationConfigurationUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationConfigurationUtil__init_0 i64 -> i64
fn InputAutomationConfigurationUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationConfigurationUtil__initFields this)
    return 0:i64
# jsig InputAutomationConfigurationUtil__new_0 -> i64
fn InputAutomationConfigurationUtil__new_0 ()
    returning i64
    (InputAutomationConfigurationUtil__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationConfigurationUtil) (deref jsize_InputAutomationConfigurationUtil))
    (InputAutomationConfigurationUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationConfigurationUtil__s_getChangeEvent_1__pO i64 -> i64
fn InputAutomationConfigurationUtil__s_getChangeEvent_1__pO (p_inputAutomationModuleInterface)
    returning i64
    let p_inputAutomationModuleInterface = (jI p_inputAutomationModuleInterface)
    (InputAutomationConfigurationUtil__clinit)
    local l_inputAutomationModuleInterface : i64 = p_inputAutomationModuleInterface
    local l_inputAutomationModuleConfiguration : i64 = (InputAutomationModuleConfiguration__new_1 (deref l_inputAutomationModuleInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputAutomationConfigurationModuleChangeEvent : i64 = (InputAutomationConfigurationModuleChangeEvent__new_1 (deref l_inputAutomationModuleConfiguration))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_inputAutomationConfigurationModuleChangeEvent)

