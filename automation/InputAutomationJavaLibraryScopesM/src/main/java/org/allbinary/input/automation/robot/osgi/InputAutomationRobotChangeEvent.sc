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
# jclass InputAutomationRobotChangeEvent extends Object
# jfield InputAutomationRobotChangeEvent inputAutomationRobotInterfaceWrapper
global InputAutomationRobotChangeEvent__sinit = 0:i64
# jsig InputAutomationRobotChangeEvent__clinit -> i64
fn InputAutomationRobotChangeEvent__clinit ()
    returning i64
    if ((deref InputAutomationRobotChangeEvent__sinit) != 0:i64)
        return 0:i64
    InputAutomationRobotChangeEvent__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InputAutomationRobotChangeEvent__initFields i64 -> i64
fn InputAutomationRobotChangeEvent__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationRobotChangeEvent__init_1 i64 i64 -> i64
fn InputAutomationRobotChangeEvent__init_1 (this p_inputAutomationRobotInterfaceWrapper)
    returning i64
    let this = (jI this)
    let p_inputAutomationRobotInterfaceWrapper = (jI p_inputAutomationRobotInterfaceWrapper)
    local l_inputAutomationRobotInterfaceWrapper : i64 = p_inputAutomationRobotInterfaceWrapper
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationRobotChangeEvent__initFields this)
    (jm_setInputAutomationRobotInterfaceWrapper_1__hO__xInputAutomationRobotInterfaceWrapper this (deref l_inputAutomationRobotInterfaceWrapper))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationRobotChangeEvent__new_1 i64 -> i64
fn InputAutomationRobotChangeEvent__new_1 (p_inputAutomationRobotInterfaceWrapper)
    returning i64
    let p_inputAutomationRobotInterfaceWrapper = (jI p_inputAutomationRobotInterfaceWrapper)
    (InputAutomationRobotChangeEvent__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationRobotChangeEvent) (deref jsize_InputAutomationRobotChangeEvent))
    (InputAutomationRobotChangeEvent__init_1 (deref this) p_inputAutomationRobotInterfaceWrapper)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationRobotChangeEvent__m_getInputAutomationRobotInterfaceWrapper_0 i64 -> i64
fn InputAutomationRobotChangeEvent__m_getInputAutomationRobotInterfaceWrapper_0 (this)
    returning i64
    let this = (jI this)
    return (InputAutomationRobotChangeEvent__uget_inputAutomationRobotInterfaceWrapper this)
# jsig InputAutomationRobotChangeEvent__m_setInputAutomationRobotInterfaceWrapper_1__pO__xInputAutomationRobotInterfaceWrapper i64 i64 -> i64
fn InputAutomationRobotChangeEvent__m_setInputAutomationRobotInterfaceWrapper_1__pO__xInputAutomationRobotInterfaceWrapper (this p_inputAutomationRobotInterfaceWrapper)
    returning i64
    let this = (jI this)
    let p_inputAutomationRobotInterfaceWrapper = (jI p_inputAutomationRobotInterfaceWrapper)
    local l_inputAutomationRobotInterfaceWrapper : i64 = p_inputAutomationRobotInterfaceWrapper
    (InputAutomationRobotChangeEvent__uset_inputAutomationRobotInterfaceWrapper this (deref l_inputAutomationRobotInterfaceWrapper))
    return 0:i64

