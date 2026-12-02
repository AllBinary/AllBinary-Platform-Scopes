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
# jclass GameRunnable extends Object implements Runnable
# jfield GameRunnable WAIT FAST waitInMillis
global GameRunnable__sinit = 0:i64
# jsig GameRunnable__clinit -> i64
fn GameRunnable__clinit ()
    returning i64
    if ((deref GameRunnable__sinit) != 0:i64)
        return 0:i64
    GameRunnable__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GameRunnable__initFields i64 -> i64
fn GameRunnable__initFields (this)
    returning i64
    let this = (jI this)
    (GameRunnable__uset_WAIT this 240:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameRunnable__uset_FAST this 60:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameRunnable__uset_waitInMillis this (GameRunnable__uget_WAIT this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameRunnable__init_0 i64 -> i64
fn GameRunnable__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameRunnable__initFields this)
    return 0:i64
# jsig GameRunnable__new_0 -> i64
fn GameRunnable__new_0 ()
    returning i64
    (GameRunnable__clinit)
    local this : i64 = (jnew (deref jcid_GameRunnable) (deref jsize_GameRunnable))
    (GameRunnable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameRunnable__m_run_0 i64 -> i64
fn GameRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    (jm_process_0 (DisplayInfoSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameRunnable__m_processLoopSleep_0 i64 -> i64
fn GameRunnable__m_processLoopSleep_0 (this)
    returning i64
    let this = (jI this)
    (Thread__s_sleep_1__hL (GameRunnable__uget_waitInMillis this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

