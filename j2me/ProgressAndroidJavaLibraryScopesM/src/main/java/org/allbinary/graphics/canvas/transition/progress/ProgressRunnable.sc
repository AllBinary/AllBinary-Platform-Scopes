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
# jclass ProgressRunnable extends ARunnable
# jfield ProgressRunnable midletActivity progressCanvas
global ProgressRunnable__sinit = 0:i64
# jsig ProgressRunnable__clinit -> i64
fn ProgressRunnable__clinit ()
    returning i64
    if ((deref ProgressRunnable__sinit) != 0:i64)
        return 0:i64
    ProgressRunnable__sinit = 1:i64
    (ARunnable__clinit)
    return 0:i64
# jsig ProgressRunnable__initFields i64 -> i64
fn ProgressRunnable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ProgressRunnable__init_2 i64 i64 i64 -> i64
fn ProgressRunnable__init_2 (this p_midletActivity p_progressCanvas)
    returning i64
    let this = (jI this)
    let p_midletActivity = (jI p_midletActivity)
    let p_progressCanvas = (jI p_progressCanvas)
    local l_midletActivity : i64 = p_midletActivity
    local l_progressCanvas : i64 = p_progressCanvas
    (ARunnable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressRunnable__initFields this)
    local l_midletActivity2 : i64 = (deref l_midletActivity)
    (ProgressRunnable__uset_midletActivity this (deref l_midletActivity2))
    (ProgressRunnable__uset_progressCanvas this (deref l_progressCanvas))
    return 0:i64
# jsig ProgressRunnable__new_2 i64 i64 -> i64
fn ProgressRunnable__new_2 (p_midletActivity p_progressCanvas)
    returning i64
    let p_midletActivity = (jI p_midletActivity)
    let p_progressCanvas = (jI p_progressCanvas)
    (ProgressRunnable__clinit)
    local this : i64 = (jnew (deref jcid_ProgressRunnable) (deref jsize_ProgressRunnable))
    (ProgressRunnable__init_2 (deref this) p_midletActivity p_progressCanvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ProgressRunnable__m_run_0 i64 -> i64
fn ProgressRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

