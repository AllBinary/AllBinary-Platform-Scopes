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
# jclass RunnableCanvasSingleThreadStartRunnable extends GameRunnable
# jfield RunnableCanvasSingleThreadStartRunnable logUtil runnableCanvas
global RunnableCanvasSingleThreadStartRunnable__sinit = 0:i64
# jsig RunnableCanvasSingleThreadStartRunnable__clinit -> i64
fn RunnableCanvasSingleThreadStartRunnable__clinit ()
    returning i64
    if ((deref RunnableCanvasSingleThreadStartRunnable__sinit) != 0:i64)
        return 0:i64
    RunnableCanvasSingleThreadStartRunnable__sinit = 1:i64
    (GameRunnable__clinit)
    return 0:i64
# jsig RunnableCanvasSingleThreadStartRunnable__initFields i64 -> i64
fn RunnableCanvasSingleThreadStartRunnable__initFields (this)
    returning i64
    let this = (jI this)
    (RunnableCanvasSingleThreadStartRunnable__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RunnableCanvasSingleThreadStartRunnable__init_1 i64 i64 -> i64
fn RunnableCanvasSingleThreadStartRunnable__init_1 (this p_demoCanvas)
    returning i64
    let this = (jI this)
    let p_demoCanvas = (jI p_demoCanvas)
    local l_demoCanvas : i64 = p_demoCanvas
    (GameRunnable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RunnableCanvasSingleThreadStartRunnable__initFields this)
    (RunnableCanvasSingleThreadStartRunnable__uset_runnableCanvas this (deref l_demoCanvas))
    return 0:i64
# jsig RunnableCanvasSingleThreadStartRunnable__new_1 i64 -> i64
fn RunnableCanvasSingleThreadStartRunnable__new_1 (p_demoCanvas)
    returning i64
    let p_demoCanvas = (jI p_demoCanvas)
    (RunnableCanvasSingleThreadStartRunnable__clinit)
    local this : i64 = (jnew (deref jcid_RunnableCanvasSingleThreadStartRunnable) (deref jsize_RunnableCanvasSingleThreadStartRunnable))
    (RunnableCanvasSingleThreadStartRunnable__init_1 (deref this) p_demoCanvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RunnableCanvasSingleThreadStartRunnable__m_run_0 i64 -> i64
fn RunnableCanvasSingleThreadStartRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_run_0 (RunnableCanvasSingleThreadStartRunnable__uget_runnableCanvas this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (RunnableCanvasSingleThreadStartRunnable__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_RUN (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RunnableCanvasSingleThreadStartRunnable__m_processLoopSleep_0 i64 -> i64
fn RunnableCanvasSingleThreadStartRunnable__m_processLoopSleep_0 (this)
    returning i64
    let this = (jI this)
    (jm_processLoopSleep_0 (RunnableCanvasSingleThreadStartRunnable__uget_runnableCanvas this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

