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
# jclass TitleProgressBarPortionSetProgressRunnable extends ProgressRunnable
# jfield TitleProgressBarPortionSetProgressRunnable logUtil
global TitleProgressBarPortionSetProgressRunnable__sinit = 0:i64
# jsig TitleProgressBarPortionSetProgressRunnable__clinit -> i64
fn TitleProgressBarPortionSetProgressRunnable__clinit ()
    returning i64
    if ((deref TitleProgressBarPortionSetProgressRunnable__sinit) != 0:i64)
        return 0:i64
    TitleProgressBarPortionSetProgressRunnable__sinit = 1:i64
    (ProgressRunnable__clinit)
    return 0:i64
# jsig TitleProgressBarPortionSetProgressRunnable__initFields i64 -> i64
fn TitleProgressBarPortionSetProgressRunnable__initFields (this)
    returning i64
    let this = (jI this)
    (TitleProgressBarPortionSetProgressRunnable__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TitleProgressBarPortionSetProgressRunnable__init_2 i64 i64 i64 -> i64
fn TitleProgressBarPortionSetProgressRunnable__init_2 (this p_midletActivity p_progressCanvas)
    returning i64
    let this = (jI this)
    let p_midletActivity = (jI p_midletActivity)
    let p_progressCanvas = (jI p_progressCanvas)
    local l_midletActivity : i64 = p_midletActivity
    local l_progressCanvas : i64 = p_progressCanvas
    (ProgressRunnable__init_2 this (deref l_midletActivity) (deref l_progressCanvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TitleProgressBarPortionSetProgressRunnable__initFields this)
    return 0:i64
# jsig TitleProgressBarPortionSetProgressRunnable__new_2 i64 i64 -> i64
fn TitleProgressBarPortionSetProgressRunnable__new_2 (p_midletActivity p_progressCanvas)
    returning i64
    let p_midletActivity = (jI p_midletActivity)
    let p_progressCanvas = (jI p_progressCanvas)
    (TitleProgressBarPortionSetProgressRunnable__clinit)
    local this : i64 = (jnew (deref jcid_TitleProgressBarPortionSetProgressRunnable) (deref jsize_TitleProgressBarPortionSetProgressRunnable))
    (TitleProgressBarPortionSetProgressRunnable__init_2 (deref this) p_midletActivity p_progressCanvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TitleProgressBarPortionSetProgressRunnable__m_run_0 i64 -> i64
fn TitleProgressBarPortionSetProgressRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_progressCanvas : i64 = (TitleProgressBarPortionSetProgressRunnable__uget_progressCanvas this)
        (jm_onSetProgress_2__hIS (TitleProgressBarPortionSetProgressRunnable__uget_midletActivity this) (jr_d2i (jd2f (jd ((jf (jm_getValue_0 (TitleProgressBarPortionSetProgressRunnable__uget_progressCanvas this))) + (jf (jd2f (jd ((jf (jm_getMaxValue_0 (TitleProgressBarPortionSetProgressRunnable__uget_progressCanvas this))) / (jf (jd2f (jl2d (jm_getPortion_0 (deref l_progressCanvas))))))))))))) (jm_getText_0 (TitleProgressBarPortionSetProgressRunnable__uget_progressCanvas this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (TitleProgressBarPortionSetProgressRunnable__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_RUN (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

