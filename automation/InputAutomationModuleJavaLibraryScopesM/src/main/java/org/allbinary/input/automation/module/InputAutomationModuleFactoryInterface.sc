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
# jclass InputAutomationModuleFactoryInterface extends Object
global InputAutomationModuleFactoryInterface__sinit = 0:i64
# jsig InputAutomationModuleFactoryInterface__clinit -> i64
fn InputAutomationModuleFactoryInterface__clinit ()
    returning i64
    if ((deref InputAutomationModuleFactoryInterface__sinit) != 0:i64)
        return 0:i64
    InputAutomationModuleFactoryInterface__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InputAutomationModuleFactoryInterface__initFields i64 -> i64
fn InputAutomationModuleFactoryInterface__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationModuleFactoryInterface__init_0 i64 -> i64
fn InputAutomationModuleFactoryInterface__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (InputAutomationModuleFactoryInterface__initFields this)
# jsig InputAutomationModuleFactoryInterface__new_0 -> i64
fn InputAutomationModuleFactoryInterface__new_0 ()
    returning i64
    (InputAutomationModuleFactoryInterface__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationModuleFactoryInterface) (deref jsize_InputAutomationModuleFactoryInterface))
    (InputAutomationModuleFactoryInterface__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationModuleFactoryInterface__m_getName_0 i64 -> i64
fn InputAutomationModuleFactoryInterface__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationModuleFactoryInterface__m_getConfigurationJPanel_0 i64 -> i64
fn InputAutomationModuleFactoryInterface__m_getConfigurationJPanel_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationModuleFactoryInterface__m_getHelpSet_0 i64 -> i64
fn InputAutomationModuleFactoryInterface__m_getHelpSet_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationModuleFactoryInterface__m_getInstance_0 i64 -> i64
fn InputAutomationModuleFactoryInterface__m_getInstance_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

