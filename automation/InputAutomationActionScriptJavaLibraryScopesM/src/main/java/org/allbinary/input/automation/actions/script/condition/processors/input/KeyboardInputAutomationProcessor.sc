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
# jclass KeyboardInputAutomationProcessor extends Object
global KeyboardInputAutomationProcessor__sinit = 0:i64
# jsig KeyboardInputAutomationProcessor__clinit -> i64
fn KeyboardInputAutomationProcessor__clinit ()
    returning i64
    if ((deref KeyboardInputAutomationProcessor__sinit) != 0:i64)
        return 0:i64
    KeyboardInputAutomationProcessor__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig KeyboardInputAutomationProcessor__initFields i64 -> i64
fn KeyboardInputAutomationProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig KeyboardInputAutomationProcessor__init_0 i64 -> i64
fn KeyboardInputAutomationProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (KeyboardInputAutomationProcessor__initFields this)
    return 0:i64
# jsig KeyboardInputAutomationProcessor__new_0 -> i64
fn KeyboardInputAutomationProcessor__new_0 ()
    returning i64
    (KeyboardInputAutomationProcessor__clinit)
    local this : i64 = (jnew (deref jcid_KeyboardInputAutomationProcessor) (deref jsize_KeyboardInputAutomationProcessor))
    (KeyboardInputAutomationProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig KeyboardInputAutomationProcessor__s_process_1__pO i64 -> i64
fn KeyboardInputAutomationProcessor__s_process_1__pO (p_keyActionScriptInputInterface)
    returning i64
    let p_keyActionScriptInputInterface = (jI p_keyActionScriptInputInterface)
    (KeyboardInputAutomationProcessor__clinit)
    local l_keyActionScriptInputInterface : i64 = p_keyActionScriptInputInterface
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSSS (deref l_logUtil) (jr_concat (jgetf_START (CommonLabels__s_getInstance_0)) (jm_toString_0 (deref l_keyActionScriptInputInterface))) (jr_str "KeyInputAutomationProcessor") (jgetf_PROCESS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputRobotInterface : i64 = (jm_getInputRobotInterface_0 (deref l_keyActionScriptInputInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_integer : i64 = (jm_getKeyArray_0 (deref l_keyActionScriptInputInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getDelayBetweenKeys_0 (deref l_keyActionScriptInputInterface)) == 0:i64)))
        local l_index : i64 = 0:i64
        local jfirst_N70549 : bool = true
        loop ()
            if (not (deref jfirst_N70549))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N70549 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (jm_getKeyArray_0 (deref l_keyActionScriptInputInterface)))))))
                break;
            if (jt (jm_isPress_0 (deref l_keyActionScriptInputInterface)))
                (jm_keyPress_1__hO (deref l_inputRobotInterface) (jr_aget (deref l_integer) (deref l_index)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        (Thread__s_sleep_1__hU (jm_getTime_0 (deref l_keyActionScriptInputInterface)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = (ji ((jr_alen (jm_getKeyArray_0 (deref l_keyActionScriptInputInterface))) - 1:i64))
        local jfirst_N70748 : bool = true
        loop ()
            if (not (deref jfirst_N70748))
                l_index = (ji ((deref l_index) - 1:i64))
                _;
            jfirst_N70748 = false
            if (not (jt (jb ((deref l_index) >= 0:i64))))
                break;
            if (jt (jm_isRelease_0 (deref l_keyActionScriptInputInterface)))
                (jm_keyRelease_1__hO (deref l_inputRobotInterface) (jr_aget (deref l_integer) (deref l_index)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_index : i64 = 0:i64
        local jfirst_N70090 : bool = true
        loop ()
            if (not (deref jfirst_N70090))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N70090 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (jm_getKeyArray_0 (deref l_keyActionScriptInputInterface)))))))
                break;
            if (jt (jm_isPress_0 (deref l_keyActionScriptInputInterface)))
                (jm_keyPress_1__hO (deref l_inputRobotInterface) (jr_aget (deref l_integer) (deref l_index)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            (Thread__s_sleep_1__hU (jm_getTime_0 (deref l_keyActionScriptInputInterface)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_isRelease_0 (deref l_keyActionScriptInputInterface)))
                (jm_keyRelease_1__hO (deref l_inputRobotInterface) (jr_aget (deref l_integer) (deref l_index)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            local l_timeHelper : i64 = (TimeDelayHelper__new_1 (jm_getDelayBetweenKeys_0 (deref l_keyActionScriptInputInterface)))
            if ((deref jexc) != 0:i64)
                break;
            local l_toLong : i64 = 0:i64
            loop ()
                if (jt (jb ((jt (jnot (jm_isTimeTNT_0 (deref l_timeHelper)))) or (jt (jb ((deref l_toLong) > 6000:i64))))))
                    l_toLong = (ji ((deref l_toLong) + 1:i64))
                    (Thread__s_sleep_1__hI 50:i64)
                    if ((deref jexc) != 0:i64)
                        break;
                    repeat;
                else
                    break;
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

