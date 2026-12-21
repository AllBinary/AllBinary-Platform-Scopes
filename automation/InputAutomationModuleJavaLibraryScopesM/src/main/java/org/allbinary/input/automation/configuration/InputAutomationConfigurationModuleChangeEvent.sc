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
# jclass InputAutomationConfigurationModuleChangeEvent extends Object
# jfield InputAutomationConfigurationModuleChangeEvent inputAutomationModuleConfiguration
global InputAutomationConfigurationModuleChangeEvent__sinit = 0:i64
# jsig InputAutomationConfigurationModuleChangeEvent__clinit -> i64
fn InputAutomationConfigurationModuleChangeEvent__clinit ()
    returning i64
    if ((deref InputAutomationConfigurationModuleChangeEvent__sinit) != 0:i64)
        return 0:i64
    InputAutomationConfigurationModuleChangeEvent__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InputAutomationConfigurationModuleChangeEvent__initFields i64 -> i64
fn InputAutomationConfigurationModuleChangeEvent__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationConfigurationModuleChangeEvent__init_1 i64 i64 -> i64
fn InputAutomationConfigurationModuleChangeEvent__init_1 (this p_inputAutomationModuleConfiguration)
    returning i64
    let this = (jI this)
    let p_inputAutomationModuleConfiguration = (jI p_inputAutomationModuleConfiguration)
    local l_inputAutomationModuleConfiguration : i64 = p_inputAutomationModuleConfiguration
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationConfigurationModuleChangeEvent__initFields this)
    (jm_setInputAutomationModuleConfiguration_1__hO__xInputAutomationModuleConfiguration this (deref l_inputAutomationModuleConfiguration))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationConfigurationModuleChangeEvent__new_1 i64 -> i64
fn InputAutomationConfigurationModuleChangeEvent__new_1 (p_inputAutomationModuleConfiguration)
    returning i64
    let p_inputAutomationModuleConfiguration = (jI p_inputAutomationModuleConfiguration)
    (InputAutomationConfigurationModuleChangeEvent__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationConfigurationModuleChangeEvent) (deref jsize_InputAutomationConfigurationModuleChangeEvent))
    (InputAutomationConfigurationModuleChangeEvent__init_1 (deref this) p_inputAutomationModuleConfiguration)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationConfigurationModuleChangeEvent__m_getInputAutomationModuleConfiguration_0 i64 -> i64
fn InputAutomationConfigurationModuleChangeEvent__m_getInputAutomationModuleConfiguration_0 (this)
    returning i64
    let this = (jI this)
    return (InputAutomationConfigurationModuleChangeEvent__uget_inputAutomationModuleConfiguration this)
# jsig InputAutomationConfigurationModuleChangeEvent__m_setInputAutomationModuleConfiguration_1__pO__xInputAutomationModuleConfiguration i64 i64 -> i64
fn InputAutomationConfigurationModuleChangeEvent__m_setInputAutomationModuleConfiguration_1__pO__xInputAutomationModuleConfiguration (this p_inputAutomationModuleConfiguration)
    returning i64
    let this = (jI this)
    let p_inputAutomationModuleConfiguration = (jI p_inputAutomationModuleConfiguration)
    local l_inputAutomationModuleConfiguration : i64 = p_inputAutomationModuleConfiguration
    (InputAutomationConfigurationModuleChangeEvent__uset_inputAutomationModuleConfiguration this (deref l_inputAutomationModuleConfiguration))
    return 0:i64

