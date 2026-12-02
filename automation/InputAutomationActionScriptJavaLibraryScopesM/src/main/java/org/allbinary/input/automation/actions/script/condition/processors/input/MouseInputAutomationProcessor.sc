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
# jpackage org.allbinary.input.automation.actions.script.condition.processors.input
# jclass MouseInputAutomationProcessor extends Object
global MouseInputAutomationProcessor__sinit = 0:i64
# jsig MouseInputAutomationProcessor__clinit -> i64
fn MouseInputAutomationProcessor__clinit ()
    returning i64
    if ((deref MouseInputAutomationProcessor__sinit) != 0:i64)
        return 0:i64
    MouseInputAutomationProcessor__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MouseInputAutomationProcessor__initFields i64 -> i64
fn MouseInputAutomationProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MouseInputAutomationProcessor__init_0 i64 -> i64
fn MouseInputAutomationProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MouseInputAutomationProcessor__initFields this)
    return 0:i64
# jsig MouseInputAutomationProcessor__new_0 -> i64
fn MouseInputAutomationProcessor__new_0 ()
    returning i64
    (MouseInputAutomationProcessor__clinit)
    local this : i64 = (jnew (deref jcid_MouseInputAutomationProcessor) (deref jsize_MouseInputAutomationProcessor))
    (MouseInputAutomationProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MouseInputAutomationProcessor__s_process_1__pO i64 -> i64
fn MouseInputAutomationProcessor__s_process_1__pO (p_mouseActionScriptInputInterface)
    returning i64
    let p_mouseActionScriptInputInterface = (jI p_mouseActionScriptInputInterface)
    (MouseInputAutomationProcessor__clinit)
    local l_mouseActionScriptInputInterface : i64 = p_mouseActionScriptInputInterface
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSSS (deref l_logUtil) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Start - Processing Mouse Input at: ")) (jm_toString_0 (jm_getPoint_0 (deref l_mouseActionScriptInputInterface)))) (jr_str " clicks: ")) (jm_getButtonClicks_0 (deref l_mouseActionScriptInputInterface)))) (jr_str "MouseInputAutomationProcessor") (jgetf_PROCESS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputRobotInterface : i64 = (jm_getInputRobotInterface_0 (deref l_mouseActionScriptInputInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jgetf_x (jm_getPoint_0 (deref l_mouseActionScriptInputInterface))) != -1:i64))) and (jt (jb ((jgetf_y (jm_getPoint_0 (deref l_mouseActionScriptInputInterface))) != -1:i64))))))
        (jm_mouseMove_1__hU (deref l_inputRobotInterface) (jm_getPoint_0 (deref l_mouseActionScriptInputInterface)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (Thread__s_sleep_1__hU (jm_getTime_0 (deref l_mouseActionScriptInputInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getButtonClicks_0 (deref l_mouseActionScriptInputInterface)) != 0:i64)))
        (jm_mousePress_1__hI (deref l_inputRobotInterface) (jm_getButtonClicks_0 (deref l_mouseActionScriptInputInterface)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (Thread__s_sleep_1__hU (jm_getTime_0 (deref l_mouseActionScriptInputInterface)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_mouseRelease_1__hI (deref l_inputRobotInterface) (jm_getButtonClicks_0 (deref l_mouseActionScriptInputInterface)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (Thread__s_sleep_1__hU (jm_getTime_0 (deref l_mouseActionScriptInputInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

