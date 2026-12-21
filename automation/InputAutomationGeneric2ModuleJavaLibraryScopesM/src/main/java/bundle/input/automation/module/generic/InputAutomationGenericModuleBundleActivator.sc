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
# jpackage bundle.input.automation.module.generic
# jclass InputAutomationGenericModuleBundleActivator extends InputAutomationModuleBundleActivator
global InputAutomationGenericModuleBundleActivator__sinit = 0:i64
# jsig InputAutomationGenericModuleBundleActivator__clinit -> i64
fn InputAutomationGenericModuleBundleActivator__clinit ()
    returning i64
    if ((deref InputAutomationGenericModuleBundleActivator__sinit) != 0:i64)
        return 0:i64
    InputAutomationGenericModuleBundleActivator__sinit = 1:i64
    (InputAutomationModuleBundleActivator__clinit)
    return 0:i64
# jsig InputAutomationGenericModuleBundleActivator__initFields i64 -> i64
fn InputAutomationGenericModuleBundleActivator__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationGenericModuleBundleActivator__init_0 i64 -> i64
fn InputAutomationGenericModuleBundleActivator__init_0 (this)
    returning i64
    let this = (jI this)
    (InputAutomationModuleBundleActivator__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationGenericModuleBundleActivator__initFields this)
    return 0:i64
# jsig InputAutomationGenericModuleBundleActivator__new_0 -> i64
fn InputAutomationGenericModuleBundleActivator__new_0 ()
    returning i64
    (InputAutomationGenericModuleBundleActivator__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationGenericModuleBundleActivator) (deref jsize_InputAutomationGenericModuleBundleActivator))
    (InputAutomationGenericModuleBundleActivator__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationGenericModuleBundleActivator__m_init_0 i64 -> i64
fn InputAutomationGenericModuleBundleActivator__m_init_0 (this)
    returning i64
    let this = (jI this)
    local l_inputAutomationGenericModuleServiceFactory : i64 = (InputAutomationGenericModuleServiceFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setInputAutomationModuleInterface_1__hU this (jm_getInputAutomationModuleInterfaceArray_0 (deref l_inputAutomationGenericModuleServiceFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setServiceFactory_1__hO__xInputAutomationGenericModuleServiceFactory this (deref l_inputAutomationGenericModuleServiceFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

