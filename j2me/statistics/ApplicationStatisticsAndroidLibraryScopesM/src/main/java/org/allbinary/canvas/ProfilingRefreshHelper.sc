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
# jpackage org.allbinary.canvas
# jclass ProfilingRefreshHelper extends AndroidGameStatistics
# jfield ProfilingRefreshHelper firstTime bestFrameProcessingTime worstFrameProcessingTime frameProcessingTimeElapsed
global ProfilingRefreshHelper__sinit = 0:i64
global ProfilingRefreshHelper__sv_instance = 0:i64
# jsig ProfilingRefreshHelper__sget_instance -> i64
fn ProfilingRefreshHelper__sget_instance ()
    returning i64
    (ProfilingRefreshHelper__clinit)
    return (deref ProfilingRefreshHelper__sv_instance)
# jsig ProfilingRefreshHelper__sset_instance i64 -> i64
fn ProfilingRefreshHelper__sset_instance (v)
    returning i64
    let v = (jI v)
    (ProfilingRefreshHelper__clinit)
    ProfilingRefreshHelper__sv_instance = v
    return v
# jsig ProfilingRefreshHelper__clinit -> i64
fn ProfilingRefreshHelper__clinit ()
    returning i64
    if ((deref ProfilingRefreshHelper__sinit) != 0:i64)
        return 0:i64
    ProfilingRefreshHelper__sinit = 1:i64
    (AndroidGameStatistics__clinit)
    ProfilingRefreshHelper__sv_instance = (ProfilingRefreshHelper__new_0)
    return 0:i64
# jsig ProfilingRefreshHelper__initFields i64 -> i64
fn ProfilingRefreshHelper__initFields (this)
    returning i64
    let this = (jI this)
    (ProfilingRefreshHelper__uset_firstTime this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ProfilingRefreshHelper__s_getInstance_0 -> i64
fn ProfilingRefreshHelper__s_getInstance_0 ()
    returning i64
    (ProfilingRefreshHelper__clinit)
    return (ProfilingRefreshHelper__sget_instance)
# jsig ProfilingRefreshHelper__init_0 i64 -> i64
fn ProfilingRefreshHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (AndroidGameStatistics__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProfilingRefreshHelper__initFields this)
    return 0:i64
# jsig ProfilingRefreshHelper__new_0 -> i64
fn ProfilingRefreshHelper__new_0 ()
    returning i64
    (ProfilingRefreshHelper__clinit)
    local this : i64 = (jnew (deref jcid_ProfilingRefreshHelper) (deref jsize_ProfilingRefreshHelper))
    (ProfilingRefreshHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ProfilingRefreshHelper__m_initView_1__pO__xView i64 i64 -> i64
fn ProfilingRefreshHelper__m_initView_1__pO__xView (this p_view)
    returning i64
    let this = (jI this)
    let p_view = (jI p_view)
    local l_view : i64 = p_view
    (AndroidGameStatistics__m_initView_1__hO__xView this (deref l_view))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProfilingRefreshHelper__uset_frameProcessingTimeElapsed this (jm_getStartTime_0 (jm_getTimeDelayHelper_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProfilingRefreshHelper__uset_bestFrameProcessingTime this (Integer__sget_MAX_VALUE))
    (ProfilingRefreshHelper__uset_worstFrameProcessingTime this 0:i64)
    return 0:i64
# jsig ProfilingRefreshHelper__m_nextFrame_0 i64 -> i64
fn ProfilingRefreshHelper__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    (ProfilingRefreshHelper__uset_frameProcessingTimeElapsed this (jlsub (System__s_currentTimeMillis_0) (ProfilingRefreshHelper__uget_frameProcessingTimeElapsed this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((ProfilingRefreshHelper__uget_firstTime this) != 1:i64)))
        if (jt (jb ((ProfilingRefreshHelper__uget_frameProcessingTimeElapsed this) > (ProfilingRefreshHelper__uget_worstFrameProcessingTime this))))
            (ProfilingRefreshHelper__uset_worstFrameProcessingTime this (ji (ProfilingRefreshHelper__uget_frameProcessingTimeElapsed this)))
            _;
        if (jt (jb ((ProfilingRefreshHelper__uget_frameProcessingTimeElapsed this) < (ProfilingRefreshHelper__uget_bestFrameProcessingTime this))))
            (ProfilingRefreshHelper__uset_bestFrameProcessingTime this (ji (ProfilingRefreshHelper__uget_frameProcessingTimeElapsed this)))
            _;
        _;
    else
        (ProfilingRefreshHelper__uset_firstTime this 0:i64)
        _;
    (AndroidGameStatistics__m_nextFrame_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ProfilingRefreshHelper__m_toString_0 i64 -> i64
fn ProfilingRefreshHelper__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (AndroidGameStatistics__m_toString_0 this)) (jr_str " Worst: ")) (ProfilingRefreshHelper__uget_worstFrameProcessingTime this)) (jr_str " Best: ")) (ProfilingRefreshHelper__uget_bestFrameProcessingTime this)))

