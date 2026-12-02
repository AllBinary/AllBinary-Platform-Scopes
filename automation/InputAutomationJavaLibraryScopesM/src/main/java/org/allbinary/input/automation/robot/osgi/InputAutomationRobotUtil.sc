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
# jclass InputAutomationRobotUtil extends Object
global InputAutomationRobotUtil__sinit = 0:i64
# jsig InputAutomationRobotUtil__clinit -> i64
fn InputAutomationRobotUtil__clinit ()
    returning i64
    if ((deref InputAutomationRobotUtil__sinit) != 0:i64)
        return 0:i64
    InputAutomationRobotUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InputAutomationRobotUtil__initFields i64 -> i64
fn InputAutomationRobotUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationRobotUtil__init_0 i64 -> i64
fn InputAutomationRobotUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationRobotUtil__initFields this)
    return 0:i64
# jsig InputAutomationRobotUtil__new_0 -> i64
fn InputAutomationRobotUtil__new_0 ()
    returning i64
    (InputAutomationRobotUtil__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationRobotUtil) (deref jsize_InputAutomationRobotUtil))
    (InputAutomationRobotUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationRobotUtil__s_getChangeEvent_1__pO i64 -> i64
fn InputAutomationRobotUtil__s_getChangeEvent_1__pO (p_inputRobotInterface)
    returning i64
    let p_inputRobotInterface = (jI p_inputRobotInterface)
    (InputAutomationRobotUtil__clinit)
    local l_inputRobotInterface : i64 = p_inputRobotInterface
    local l_inputAutomationRobotInterfaceWrapper : i64 = (InputAutomationRobotInterfaceWrapper__new_1 (deref l_inputRobotInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputAutomationRobotChangeEvent : i64 = (InputAutomationRobotChangeEvent__new_1 (deref l_inputAutomationRobotInterfaceWrapper))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_inputAutomationRobotChangeEvent)

