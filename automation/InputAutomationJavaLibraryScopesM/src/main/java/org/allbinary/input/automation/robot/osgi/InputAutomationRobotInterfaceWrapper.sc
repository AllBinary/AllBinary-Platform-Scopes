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
# jpackage org.allbinary.input.automation.robot.osgi
# jclass InputAutomationRobotInterfaceWrapper extends Object
# jfield InputAutomationRobotInterfaceWrapper inputRobotInterface
global InputAutomationRobotInterfaceWrapper__sinit = 0:i64
# jsig InputAutomationRobotInterfaceWrapper__clinit -> i64
fn InputAutomationRobotInterfaceWrapper__clinit ()
    returning i64
    if ((deref InputAutomationRobotInterfaceWrapper__sinit) != 0:i64)
        return 0:i64
    InputAutomationRobotInterfaceWrapper__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InputAutomationRobotInterfaceWrapper__initFields i64 -> i64
fn InputAutomationRobotInterfaceWrapper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationRobotInterfaceWrapper__init_1 i64 i64 -> i64
fn InputAutomationRobotInterfaceWrapper__init_1 (this p_inputRobotInterface)
    returning i64
    let this = (jI this)
    let p_inputRobotInterface = (jI p_inputRobotInterface)
    local l_inputRobotInterface : i64 = p_inputRobotInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationRobotInterfaceWrapper__initFields this)
    (jm_setInputRobotInterface_1__hO__xInputRobotInterface this (deref l_inputRobotInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationRobotInterfaceWrapper__new_1 i64 -> i64
fn InputAutomationRobotInterfaceWrapper__new_1 (p_inputRobotInterface)
    returning i64
    let p_inputRobotInterface = (jI p_inputRobotInterface)
    (InputAutomationRobotInterfaceWrapper__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationRobotInterfaceWrapper) (deref jsize_InputAutomationRobotInterfaceWrapper))
    (InputAutomationRobotInterfaceWrapper__init_1 (deref this) p_inputRobotInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationRobotInterfaceWrapper__m_getInputRobotInterface_0 i64 -> i64
fn InputAutomationRobotInterfaceWrapper__m_getInputRobotInterface_0 (this)
    returning i64
    let this = (jI this)
    return (InputAutomationRobotInterfaceWrapper__uget_inputRobotInterface this)
# jsig InputAutomationRobotInterfaceWrapper__m_setInputRobotInterface_1__pO__xInputRobotInterface i64 i64 -> i64
fn InputAutomationRobotInterfaceWrapper__m_setInputRobotInterface_1__pO__xInputRobotInterface (this p_inputRobotInterface)
    returning i64
    let this = (jI this)
    let p_inputRobotInterface = (jI p_inputRobotInterface)
    local l_inputRobotInterface : i64 = p_inputRobotInterface
    (InputAutomationRobotInterfaceWrapper__uset_inputRobotInterface this (deref l_inputRobotInterface))
    return 0:i64

