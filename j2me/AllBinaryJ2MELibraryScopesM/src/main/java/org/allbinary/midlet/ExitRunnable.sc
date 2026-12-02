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
# jpackage org.allbinary.midlet
# jclass ExitRunnable extends Object implements Runnable
# jfield ExitRunnable logUtil commonStrings midlet processor isProgress
global ExitRunnable__sinit = 0:i64
# jsig ExitRunnable__clinit -> i64
fn ExitRunnable__clinit ()
    returning i64
    if ((deref ExitRunnable__sinit) != 0:i64)
        return 0:i64
    ExitRunnable__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ExitRunnable__initFields i64 -> i64
fn ExitRunnable__initFields (this)
    returning i64
    let this = (jI this)
    (ExitRunnable__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ExitRunnable__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ExitRunnable__init_3 i64 i64 i64 i64 -> i64
fn ExitRunnable__init_3 (this p_midlet p_processor p_isProgress)
    returning i64
    let this = (jI this)
    let p_midlet = (jI p_midlet)
    let p_processor = (jI p_processor)
    let p_isProgress = (jI p_isProgress)
    local l_midlet : i64 = p_midlet
    local l_processor : i64 = p_processor
    local l_isProgress : i64 = p_isProgress
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ExitRunnable__initFields this)
    (ExitRunnable__uset_midlet this (deref l_midlet))
    (ExitRunnable__uset_isProgress this (deref l_isProgress))
    (ExitRunnable__uset_processor this (deref l_processor))
    return 0:i64
# jsig ExitRunnable__new_3 i64 i64 i64 -> i64
fn ExitRunnable__new_3 (p_midlet p_processor p_isProgress)
    returning i64
    let p_midlet = (jI p_midlet)
    let p_processor = (jI p_processor)
    let p_isProgress = (jI p_isProgress)
    (ExitRunnable__clinit)
    local this : i64 = (jnew (deref jcid_ExitRunnable) (deref jsize_ExitRunnable))
    (ExitRunnable__init_3 (deref this) p_midlet p_processor p_isProgress)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ExitRunnable__m_run_0 i64 -> i64
fn ExitRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (ExitRunnable__uget_logUtil this) (jgetf_START_RUNNABLE (ExitRunnable__uget_commonStrings this)) this (jgetf_RUN (ExitRunnable__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_destroyAppInRunnable_2__hZZ (ExitRunnable__uget_midlet this) 0:i64 (ExitRunnable__uget_isProgress this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setDisplay_1__hU (ExitRunnable__uget_midlet this) (NullCanvas__sget_NULL_CANVAS))
        if ((deref jexc) != 0:i64)
            break;
        (jm_notifyDestroyed_0 (ExitRunnable__uget_midlet this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (ExitRunnable__uget_logUtil this) (jgetf_END_RUNNABLE (ExitRunnable__uget_commonStrings this)) this (jgetf_RUN (ExitRunnable__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_process_0 (ExitRunnable__uget_processor this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ExitRunnable__uget_logUtil this) (jgetf_EXCEPTION (ExitRunnable__uget_commonStrings this)) this (jgetf_RUN (ExitRunnable__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        loop ()
            (jm_process_0 (ExitRunnable__uget_processor this))
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e2 : i64 = (deref jexc)
            jexc = 0:i64
            (jm_put_4__hSOSU (ExitRunnable__uget_logUtil this) (jgetf_EXCEPTION (ExitRunnable__uget_commonStrings this)) this (jgetf_RUN (ExitRunnable__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

