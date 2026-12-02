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
# jpackage org.allbinary.graphics.canvas.transition.progress
# jclass DismissTitleProgressBarRunnable extends ProgressRunnable
# jfield DismissTitleProgressBarRunnable logUtil ZOOM_OUT_AND_IN
global DismissTitleProgressBarRunnable__sinit = 0:i64
# jsig DismissTitleProgressBarRunnable__clinit -> i64
fn DismissTitleProgressBarRunnable__clinit ()
    returning i64
    if ((deref DismissTitleProgressBarRunnable__sinit) != 0:i64)
        return 0:i64
    DismissTitleProgressBarRunnable__sinit = 1:i64
    (ProgressRunnable__clinit)
    return 0:i64
# jsig DismissTitleProgressBarRunnable__initFields i64 -> i64
fn DismissTitleProgressBarRunnable__initFields (this)
    returning i64
    let this = (jI this)
    (DismissTitleProgressBarRunnable__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DismissTitleProgressBarRunnable__uset_ZOOM_OUT_AND_IN this (do (let ja1 = (jr_newArray 2:i64)) (jr_aput ja1 0:i64 (jgetf_ZOOM_OUT (TransistionTypes__s_getInstance_0))) (jr_aput ja1 1:i64 (jgetf_ZOOM_IN (TransistionTypes__s_getInstance_0))) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DismissTitleProgressBarRunnable__init_2 i64 i64 i64 -> i64
fn DismissTitleProgressBarRunnable__init_2 (this p_midletActivity p_progressCanvas)
    returning i64
    let this = (jI this)
    let p_midletActivity = (jI p_midletActivity)
    let p_progressCanvas = (jI p_progressCanvas)
    local l_midletActivity : i64 = p_midletActivity
    local l_progressCanvas : i64 = p_progressCanvas
    (ProgressRunnable__init_2 this (deref l_midletActivity) (deref l_progressCanvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DismissTitleProgressBarRunnable__initFields this)
    return 0:i64
# jsig DismissTitleProgressBarRunnable__new_2 i64 i64 -> i64
fn DismissTitleProgressBarRunnable__new_2 (p_midletActivity p_progressCanvas)
    returning i64
    let p_midletActivity = (jI p_midletActivity)
    let p_progressCanvas = (jI p_progressCanvas)
    (DismissTitleProgressBarRunnable__clinit)
    local this : i64 = (jnew (deref jcid_DismissTitleProgressBarRunnable) (deref jsize_DismissTitleProgressBarRunnable))
    (DismissTitleProgressBarRunnable__init_2 (deref this) p_midletActivity p_progressCanvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DismissTitleProgressBarRunnable__m_run_0 i64 -> i64
fn DismissTitleProgressBarRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_onDismissProgress_1__hA (DismissTitleProgressBarRunnable__uget_midletActivity this) (DismissTitleProgressBarRunnable__uget_ZOOM_OUT_AND_IN this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (DismissTitleProgressBarRunnable__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_RUN (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

