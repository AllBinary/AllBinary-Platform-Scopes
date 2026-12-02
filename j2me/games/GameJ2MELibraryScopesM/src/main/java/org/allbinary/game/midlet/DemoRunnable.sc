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
# jpackage org.allbinary.game.midlet
# jclass DemoRunnable extends Object implements Runnable
# jfield DemoRunnable logUtil commonStrings demoGameMidlet startDemoGameMidletEvent
global DemoRunnable__sinit = 0:i64
# jsig DemoRunnable__clinit -> i64
fn DemoRunnable__clinit ()
    returning i64
    if ((deref DemoRunnable__sinit) != 0:i64)
        return 0:i64
    DemoRunnable__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig DemoRunnable__initFields i64 -> i64
fn DemoRunnable__initFields (this)
    returning i64
    let this = (jI this)
    (DemoRunnable__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoRunnable__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoRunnable__init_1 i64 i64 -> i64
fn DemoRunnable__init_1 (this p_demoGameMidlet)
    returning i64
    let this = (jI this)
    let p_demoGameMidlet = (jI p_demoGameMidlet)
    local l_demoGameMidlet : i64 = p_demoGameMidlet
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoRunnable__initFields this)
    (DemoRunnable__uset_demoGameMidlet this (deref l_demoGameMidlet))
    (DemoRunnable__uset_startDemoGameMidletEvent this (DemoGameMidletEvent__new_2 (DemoRunnable__uget_demoGameMidlet this) (jgetf_START_DEMO (DemoGameMidletStateFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoRunnable__new_1 i64 -> i64
fn DemoRunnable__new_1 (p_demoGameMidlet)
    returning i64
    let p_demoGameMidlet = (jI p_demoGameMidlet)
    (DemoRunnable__clinit)
    local this : i64 = (jnew (deref jcid_DemoRunnable) (deref jsize_DemoRunnable))
    (DemoRunnable__init_1 (deref this) p_demoGameMidlet)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DemoRunnable__m_run_0 i64 -> i64
fn DemoRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (DemoRunnable__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_START_LABEL (CommonLabels__s_getInstance_0))) (jr_str "GameCanvasRunnableInterface"))) this (jgetf_RUN (DemoRunnable__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_commandAction_2__hUU (DemoRunnable__uget_demoGameMidlet this) (jgetf_SET_DISPLAYABLE (MyCommandsFactory__s_getInstance_0)) (ProgressCanvasFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setGameCanvasRunnableInterface_1__hU (DemoRunnable__uget_demoGameMidlet this) (jm_createDemoGameCanvasRunnableInterface_0 (DemoRunnable__uget_demoGameMidlet this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_demoSetup_0 (DemoRunnable__uget_demoGameMidlet this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_fireEvent_1__hO (DemoGameMidletEventHandler__s_getInstance_0) (DemoRunnable__uget_startDemoGameMidletEvent this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_startGameCanvasRunnableInterface_0 (DemoRunnable__uget_demoGameMidlet this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_postDemoSetup_0 (DemoRunnable__uget_demoGameMidlet this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (DemoRunnable__uget_logUtil this) (jgetf_END_RUNNABLE (DemoRunnable__uget_commonStrings this)) this (jgetf_RUN (DemoRunnable__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (DemoRunnable__uget_logUtil this) (jgetf_EXCEPTION (DemoRunnable__uget_commonStrings this)) this (jgetf_RUN (DemoRunnable__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

