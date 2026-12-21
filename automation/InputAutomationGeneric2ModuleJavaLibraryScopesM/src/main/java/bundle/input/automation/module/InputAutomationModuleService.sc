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
# jpackage bundle.input.automation.module
# jclass InputAutomationModuleService extends Object implements InputAutomationModuleServiceInterface
# jfield InputAutomationModuleService inputAutomationModuleInterfaceArray
global InputAutomationModuleService__sinit = 0:i64
# jsig InputAutomationModuleService__clinit -> i64
fn InputAutomationModuleService__clinit ()
    returning i64
    if ((deref InputAutomationModuleService__sinit) != 0:i64)
        return 0:i64
    InputAutomationModuleService__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InputAutomationModuleService__initFields i64 -> i64
fn InputAutomationModuleService__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationModuleService__init_1 i64 i64 -> i64
fn InputAutomationModuleService__init_1 (this p_inputAutomationModuleInterfaceArray)
    returning i64
    let this = (jI this)
    let p_inputAutomationModuleInterfaceArray = (jI p_inputAutomationModuleInterfaceArray)
    local l_inputAutomationModuleInterfaceArray : i64 = p_inputAutomationModuleInterfaceArray
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationModuleService__initFields this)
    (jm_setInputAutomationModuleInterfaceArray_1__hA__xInputAutomationModuleFactoryInterfaceA this (deref l_inputAutomationModuleInterfaceArray))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationModuleService__new_1 i64 -> i64
fn InputAutomationModuleService__new_1 (p_inputAutomationModuleInterfaceArray)
    returning i64
    let p_inputAutomationModuleInterfaceArray = (jI p_inputAutomationModuleInterfaceArray)
    (InputAutomationModuleService__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationModuleService) (deref jsize_InputAutomationModuleService))
    (InputAutomationModuleService__init_1 (deref this) p_inputAutomationModuleInterfaceArray)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationModuleService__m_getInputAutomationModuleInterfaceArray_0 i64 -> i64
fn InputAutomationModuleService__m_getInputAutomationModuleInterfaceArray_0 (this)
    returning i64
    let this = (jI this)
    return (InputAutomationModuleService__uget_inputAutomationModuleInterfaceArray this)
# jsig InputAutomationModuleService__m_setInputAutomationModuleInterfaceArray_1__pA__xInputAutomationModuleFactoryInterfaceA i64 i64 -> i64
fn InputAutomationModuleService__m_setInputAutomationModuleInterfaceArray_1__pA__xInputAutomationModuleFactoryInterfaceA (this p_inputAutomationModuleInterfaceArray)
    returning i64
    let this = (jI this)
    let p_inputAutomationModuleInterfaceArray = (jI p_inputAutomationModuleInterfaceArray)
    local l_inputAutomationModuleInterfaceArray : i64 = p_inputAutomationModuleInterfaceArray
    (InputAutomationModuleService__uset_inputAutomationModuleInterfaceArray this (deref l_inputAutomationModuleInterfaceArray))
    return 0:i64

