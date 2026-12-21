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
# jclass NoMenuInputProcessor extends BasicMenuInputProcessor
global NoMenuInputProcessor__sinit = 0:i64
global NoMenuInputProcessor__sv_SINGLETON = 0:i64
# jsig NoMenuInputProcessor__sget_SINGLETON -> i64
fn NoMenuInputProcessor__sget_SINGLETON ()
    returning i64
    (NoMenuInputProcessor__clinit)
    return (deref NoMenuInputProcessor__sv_SINGLETON)
# jsig NoMenuInputProcessor__sset_SINGLETON i64 -> i64
fn NoMenuInputProcessor__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (NoMenuInputProcessor__clinit)
    NoMenuInputProcessor__sv_SINGLETON = v
    return v
# jsig NoMenuInputProcessor__clinit -> i64
fn NoMenuInputProcessor__clinit ()
    returning i64
    if ((deref NoMenuInputProcessor__sinit) != 0:i64)
        return 0:i64
    NoMenuInputProcessor__sinit = 1:i64
    (BasicMenuInputProcessor__clinit)
    NoMenuInputProcessor__sv_SINGLETON = (NoMenuInputProcessor__new_0)
    return 0:i64
# jsig NoMenuInputProcessor__initFields i64 -> i64
fn NoMenuInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoMenuInputProcessor__s_getInstance_0 -> i64
fn NoMenuInputProcessor__s_getInstance_0 ()
    returning i64
    (NoMenuInputProcessor__clinit)
    return (NoMenuInputProcessor__sget_SINGLETON)
# jsig NoMenuInputProcessor__init_0 i64 -> i64
fn NoMenuInputProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicMenuInputProcessor__init_3 this (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0)) -1:i64 (NullCanvas__sget_NULL_CANVAS))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoMenuInputProcessor__initFields this)
    return 0:i64
# jsig NoMenuInputProcessor__new_0 -> i64
fn NoMenuInputProcessor__new_0 ()
    returning i64
    (NoMenuInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_NoMenuInputProcessor) (deref jsize_NoMenuInputProcessor))
    (NoMenuInputProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoMenuInputProcessor__m_onDownGameKeyEvent_1__pO__xGameKeyEvent i64 i64 -> i64
fn NoMenuInputProcessor__m_onDownGameKeyEvent_1__pO__xGameKeyEvent (this p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    return 0:i64
# jsig NoMenuInputProcessor__m_onUpGameKeyEvent_1__pO__xGameKeyEvent i64 i64 -> i64
fn NoMenuInputProcessor__m_onUpGameKeyEvent_1__pO__xGameKeyEvent (this p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    return 0:i64
# jsig NoMenuInputProcessor__m_onMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn NoMenuInputProcessor__m_onMotionGestureEvent_1__pO__xMotionGestureEvent (this p_motionGestureEvent)
    returning i64
    let this = (jI this)
    let p_motionGestureEvent = (jI p_motionGestureEvent)
    local l_motionGestureEvent : i64 = p_motionGestureEvent
    return 0:i64

