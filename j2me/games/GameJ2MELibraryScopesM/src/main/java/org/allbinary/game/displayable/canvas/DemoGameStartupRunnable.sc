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
# jpackage org.allbinary.game.displayable.canvas
# jclass DemoGameStartupRunnable extends ABRunnable
# jfield DemoGameStartupRunnable logUtil demoCanvas
global DemoGameStartupRunnable__sinit = 0:i64
global DemoGameStartupRunnable__sv_TYPE = 0:i64
# jsig DemoGameStartupRunnable__sget_TYPE -> i64
fn DemoGameStartupRunnable__sget_TYPE ()
    returning i64
    (DemoGameStartupRunnable__clinit)
    return (deref DemoGameStartupRunnable__sv_TYPE)
# jsig DemoGameStartupRunnable__sset_TYPE i64 -> i64
fn DemoGameStartupRunnable__sset_TYPE (v)
    returning i64
    let v = (jI v)
    (DemoGameStartupRunnable__clinit)
    DemoGameStartupRunnable__sv_TYPE = v
    return v
# jsig DemoGameStartupRunnable__clinit -> i64
fn DemoGameStartupRunnable__clinit ()
    returning i64
    if ((deref DemoGameStartupRunnable__sinit) != 0:i64)
        return 0:i64
    DemoGameStartupRunnable__sinit = 1:i64
    (ABRunnable__clinit)
    DemoGameStartupRunnable__sv_TYPE = 4:i64
    return 0:i64
# jsig DemoGameStartupRunnable__initFields i64 -> i64
fn DemoGameStartupRunnable__initFields (this)
    returning i64
    let this = (jI this)
    (DemoGameStartupRunnable__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoGameStartupRunnable__init_1 i64 i64 -> i64
fn DemoGameStartupRunnable__init_1 (this p_demoCanvas)
    returning i64
    let this = (jI this)
    let p_demoCanvas = (jI p_demoCanvas)
    local l_demoCanvas : i64 = p_demoCanvas
    (ABRunnable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoGameStartupRunnable__initFields this)
    (DemoGameStartupRunnable__uset_demoCanvas this (deref l_demoCanvas))
    return 0:i64
# jsig DemoGameStartupRunnable__new_1 i64 -> i64
fn DemoGameStartupRunnable__new_1 (p_demoCanvas)
    returning i64
    let p_demoCanvas = (jI p_demoCanvas)
    (DemoGameStartupRunnable__clinit)
    local this : i64 = (jnew (deref jcid_DemoGameStartupRunnable) (deref jsize_DemoGameStartupRunnable))
    (DemoGameStartupRunnable__init_1 (deref this) p_demoCanvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DemoGameStartupRunnable__m_run_0 i64 -> i64
fn DemoGameStartupRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_setRunning_1__hZ this 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jm_stopGameDemo_0 (DemoGameStartupRunnable__uget_demoCanvas this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_create_0 (DemoGameStartupRunnable__uget_demoCanvas this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_start_0 (DemoGameStartupRunnable__uget_demoCanvas this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setRunning_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_setRunning_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (DemoGameStartupRunnable__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_RUN (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoGameStartupRunnable__m_getType_0 i64 -> i64
fn DemoGameStartupRunnable__m_getType_0 (this)
    returning i64
    let this = (jI this)
    return (DemoGameStartupRunnable__sget_TYPE)

