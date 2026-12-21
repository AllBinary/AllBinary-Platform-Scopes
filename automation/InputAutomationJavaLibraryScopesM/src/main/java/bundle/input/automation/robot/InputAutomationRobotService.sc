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
# jpackage bundle.input.automation.robot
# jclass InputAutomationRobotService extends Object implements InputAutomationRobotServiceInterface
# jfield InputAutomationRobotService inputRobotInterfaceArray
global InputAutomationRobotService__sinit = 0:i64
# jsig InputAutomationRobotService__clinit -> i64
fn InputAutomationRobotService__clinit ()
    returning i64
    if ((deref InputAutomationRobotService__sinit) != 0:i64)
        return 0:i64
    InputAutomationRobotService__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InputAutomationRobotService__initFields i64 -> i64
fn InputAutomationRobotService__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationRobotService__init_1 i64 i64 -> i64
fn InputAutomationRobotService__init_1 (this p_inputRobotInterfaceArray)
    returning i64
    let this = (jI this)
    let p_inputRobotInterfaceArray = (jI p_inputRobotInterfaceArray)
    local l_inputRobotInterfaceArray : i64 = p_inputRobotInterfaceArray
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationRobotService__initFields this)
    (jm_setInputRobotInterfaceArray_1__hA__xInputRobotInterfaceA this (deref l_inputRobotInterfaceArray))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationRobotService__new_1 i64 -> i64
fn InputAutomationRobotService__new_1 (p_inputRobotInterfaceArray)
    returning i64
    let p_inputRobotInterfaceArray = (jI p_inputRobotInterfaceArray)
    (InputAutomationRobotService__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationRobotService) (deref jsize_InputAutomationRobotService))
    (InputAutomationRobotService__init_1 (deref this) p_inputRobotInterfaceArray)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationRobotService__m_getInputRobotInterfaceArray_0 i64 -> i64
fn InputAutomationRobotService__m_getInputRobotInterfaceArray_0 (this)
    returning i64
    let this = (jI this)
    return (InputAutomationRobotService__uget_inputRobotInterfaceArray this)
# jsig InputAutomationRobotService__m_setInputRobotInterfaceArray_1__pA__xInputRobotInterfaceA i64 i64 -> i64
fn InputAutomationRobotService__m_setInputRobotInterfaceArray_1__pA__xInputRobotInterfaceA (this p_inputRobotInterfaceArray)
    returning i64
    let this = (jI this)
    let p_inputRobotInterfaceArray = (jI p_inputRobotInterfaceArray)
    local l_inputRobotInterfaceArray : i64 = p_inputRobotInterfaceArray
    (InputAutomationRobotService__uset_inputRobotInterfaceArray this (deref l_inputRobotInterfaceArray))
    return 0:i64

