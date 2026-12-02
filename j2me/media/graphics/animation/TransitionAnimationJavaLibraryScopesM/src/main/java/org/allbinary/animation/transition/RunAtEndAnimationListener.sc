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
# jpackage org.allbinary.animation.transition
# jclass RunAtEndAnimationListener extends Object implements AnimationListenerInterface
# jfield RunAtEndAnimationListener runnable
global RunAtEndAnimationListener__sinit = 0:i64
# jsig RunAtEndAnimationListener__clinit -> i64
fn RunAtEndAnimationListener__clinit ()
    returning i64
    if ((deref RunAtEndAnimationListener__sinit) != 0:i64)
        return 0:i64
    RunAtEndAnimationListener__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig RunAtEndAnimationListener__initFields i64 -> i64
fn RunAtEndAnimationListener__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RunAtEndAnimationListener__init_1 i64 i64 -> i64
fn RunAtEndAnimationListener__init_1 (this p_runnable)
    returning i64
    let this = (jI this)
    let p_runnable = (jI p_runnable)
    local l_runnable : i64 = p_runnable
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RunAtEndAnimationListener__initFields this)
    (RunAtEndAnimationListener__uset_runnable this (deref l_runnable))
    return 0:i64
# jsig RunAtEndAnimationListener__new_1 i64 -> i64
fn RunAtEndAnimationListener__new_1 (p_runnable)
    returning i64
    let p_runnable = (jI p_runnable)
    (RunAtEndAnimationListener__clinit)
    local this : i64 = (jnew (deref jcid_RunAtEndAnimationListener) (deref jsize_RunAtEndAnimationListener))
    (RunAtEndAnimationListener__init_1 (deref this) p_runnable)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RunAtEndAnimationListener__m_onPlatformAnimationStart_0 i64 -> i64
fn RunAtEndAnimationListener__m_onPlatformAnimationStart_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RunAtEndAnimationListener__m_onPlatformAnimationEnd_0 i64 -> i64
fn RunAtEndAnimationListener__m_onPlatformAnimationEnd_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RunAtEndAnimationListener__m_onPlatformAnimationRepeat_0 i64 -> i64
fn RunAtEndAnimationListener__m_onPlatformAnimationRepeat_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

