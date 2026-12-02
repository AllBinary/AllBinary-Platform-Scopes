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
# jclass ShowTitleProgressBarRunnable extends ProgressRunnable
# jfield ShowTitleProgressBarRunnable logUtil FADE_IN_HALF
global ShowTitleProgressBarRunnable__sinit = 0:i64
# jsig ShowTitleProgressBarRunnable__clinit -> i64
fn ShowTitleProgressBarRunnable__clinit ()
    returning i64
    if ((deref ShowTitleProgressBarRunnable__sinit) != 0:i64)
        return 0:i64
    ShowTitleProgressBarRunnable__sinit = 1:i64
    (ProgressRunnable__clinit)
    return 0:i64
# jsig ShowTitleProgressBarRunnable__initFields i64 -> i64
fn ShowTitleProgressBarRunnable__initFields (this)
    returning i64
    let this = (jI this)
    (ShowTitleProgressBarRunnable__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShowTitleProgressBarRunnable__uset_FADE_IN_HALF this (do (let ja1 = (jr_newArray 2:i64)) (jr_aput ja1 0:i64 (jgetf_FADE_IN_TO_HALF_ALPHA (TransistionTypes__s_getInstance_0))) (jr_aput ja1 1:i64 (jgetf_FADE_IN_FROM_HALF_ALPHA (TransistionTypes__s_getInstance_0))) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ShowTitleProgressBarRunnable__init_2 i64 i64 i64 -> i64
fn ShowTitleProgressBarRunnable__init_2 (this p_midletActivity p_progressCanvas)
    returning i64
    let this = (jI this)
    let p_midletActivity = (jI p_midletActivity)
    let p_progressCanvas = (jI p_progressCanvas)
    local l_midletActivity : i64 = p_midletActivity
    local l_progressCanvas : i64 = p_progressCanvas
    (ProgressRunnable__init_2 this (deref l_midletActivity) (deref l_progressCanvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShowTitleProgressBarRunnable__initFields this)
    return 0:i64
# jsig ShowTitleProgressBarRunnable__new_2 i64 i64 -> i64
fn ShowTitleProgressBarRunnable__new_2 (p_midletActivity p_progressCanvas)
    returning i64
    let p_midletActivity = (jI p_midletActivity)
    let p_progressCanvas = (jI p_progressCanvas)
    (ShowTitleProgressBarRunnable__clinit)
    local this : i64 = (jnew (deref jcid_ShowTitleProgressBarRunnable) (deref jsize_ShowTitleProgressBarRunnable))
    (ShowTitleProgressBarRunnable__init_2 (deref this) p_midletActivity p_progressCanvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ShowTitleProgressBarRunnable__m_run_0 i64 -> i64
fn ShowTitleProgressBarRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_onShowProgress_2__hZA (ShowTitleProgressBarRunnable__uget_midletActivity this) 0:i64 (ShowTitleProgressBarRunnable__uget_FADE_IN_HALF this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (ShowTitleProgressBarRunnable__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_RUN (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

