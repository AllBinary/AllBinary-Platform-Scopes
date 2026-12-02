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
# jclass GameFrameRunnable extends GameRunnable
# jfield GameFrameRunnable logUtil gameTickDisplayInfoSingleton allBinaryGameCanvas gameTickTimeDelayHelper
global GameFrameRunnable__sinit = 0:i64
# jsig GameFrameRunnable__clinit -> i64
fn GameFrameRunnable__clinit ()
    returning i64
    if ((deref GameFrameRunnable__sinit) != 0:i64)
        return 0:i64
    GameFrameRunnable__sinit = 1:i64
    (GameRunnable__clinit)
    return 0:i64
# jsig GameFrameRunnable__initFields i64 -> i64
fn GameFrameRunnable__initFields (this)
    returning i64
    let this = (jI this)
    (GameFrameRunnable__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFrameRunnable__uset_gameTickDisplayInfoSingleton this (GameTickDisplayInfoSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFrameRunnable__uset_gameTickTimeDelayHelper this (GameTickTimeDelayHelperFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameFrameRunnable__init_1 i64 i64 -> i64
fn GameFrameRunnable__init_1 (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    (GameRunnable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFrameRunnable__initFields this)
    (GameFrameRunnable__uset_allBinaryGameCanvas this (deref l_allBinaryGameCanvas))
    return 0:i64
# jsig GameFrameRunnable__new_1 i64 -> i64
fn GameFrameRunnable__new_1 (p_allBinaryGameCanvas)
    returning i64
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    (GameFrameRunnable__clinit)
    local this : i64 = (jnew (deref jcid_GameFrameRunnable) (deref jsize_GameFrameRunnable))
    (GameFrameRunnable__init_1 (deref this) p_allBinaryGameCanvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameFrameRunnable__m_run_0 i64 -> i64
fn GameFrameRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_allBinaryGameCanvas : i64 = (GameFrameRunnable__uget_allBinaryGameCanvas this)
        (jm_setStartTime_1__hL (jm_getLoopTimeHelperP_0 (deref l_allBinaryGameCanvas)) (jm_setStartTime_0 (GameFrameRunnable__uget_gameTickTimeDelayHelper this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_update_0 (GameFrameRunnable__uget_gameTickDisplayInfoSingleton this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_processGame_0 (deref l_allBinaryGameCanvas))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jnot (jm_isRunning_0 (deref l_allBinaryGameCanvas)))) or (jt (jm_isPaused_0 (deref l_allBinaryGameCanvas))))))
            (jm_notifyDonePainting_0 (deref l_allBinaryGameCanvas))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (GameFrameRunnable__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_RUN (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

