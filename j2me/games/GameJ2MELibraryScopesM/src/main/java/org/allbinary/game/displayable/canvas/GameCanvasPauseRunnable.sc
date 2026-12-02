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
# jclass GameCanvasPauseRunnable extends GameRunnable
# jfield GameCanvasPauseRunnable logUtil allBinaryGameCanvas
global GameCanvasPauseRunnable__sinit = 0:i64
# jsig GameCanvasPauseRunnable__clinit -> i64
fn GameCanvasPauseRunnable__clinit ()
    returning i64
    if ((deref GameCanvasPauseRunnable__sinit) != 0:i64)
        return 0:i64
    GameCanvasPauseRunnable__sinit = 1:i64
    (GameRunnable__clinit)
    return 0:i64
# jsig GameCanvasPauseRunnable__initFields i64 -> i64
fn GameCanvasPauseRunnable__initFields (this)
    returning i64
    let this = (jI this)
    (GameCanvasPauseRunnable__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameCanvasPauseRunnable__init_1 i64 i64 -> i64
fn GameCanvasPauseRunnable__init_1 (this p_allBinaryGameCanvas)
    returning i64
    let this = (jI this)
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    local l_allBinaryGameCanvas : i64 = p_allBinaryGameCanvas
    (GameRunnable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCanvasPauseRunnable__initFields this)
    (GameCanvasPauseRunnable__uset_allBinaryGameCanvas this (deref l_allBinaryGameCanvas))
    return 0:i64
# jsig GameCanvasPauseRunnable__new_1 i64 -> i64
fn GameCanvasPauseRunnable__new_1 (p_allBinaryGameCanvas)
    returning i64
    let p_allBinaryGameCanvas = (jI p_allBinaryGameCanvas)
    (GameCanvasPauseRunnable__clinit)
    local this : i64 = (jnew (deref jcid_GameCanvasPauseRunnable) (deref jsize_GameCanvasPauseRunnable))
    (GameCanvasPauseRunnable__init_1 (deref this) p_allBinaryGameCanvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameCanvasPauseRunnable__m_run_0 i64 -> i64
fn GameCanvasPauseRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameCanvasPauseRunnable__m_processLoopSleep_0 i64 -> i64
fn GameCanvasPauseRunnable__m_processLoopSleep_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_features : i64 = (Features__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_isOpenGL : i64 = (jm_isDefault_1__hU (deref l_features) (jgetf_OPENGL (OpenGLFeatureFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (deref l_isOpenGL))
            (jm_processSleep_0 (GameCanvasPauseRunnable__uget_allBinaryGameCanvas this))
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
        (jm_put_4__hSOSU (GameCanvasPauseRunnable__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_RUN (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

