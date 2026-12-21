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
# jclass BasicMenuInputProcessor extends PlayerGameInput implements BaseMotionGestureEventListener
# jfield BasicMenuInputProcessor motionGestureEventList canvas
global BasicMenuInputProcessor__sinit = 0:i64
# jsig BasicMenuInputProcessor__clinit -> i64
fn BasicMenuInputProcessor__clinit ()
    returning i64
    if ((deref BasicMenuInputProcessor__sinit) != 0:i64)
        return 0:i64
    BasicMenuInputProcessor__sinit = 1:i64
    (PlayerGameInput__clinit)
    return 0:i64
# jsig BasicMenuInputProcessor__initFields i64 -> i64
fn BasicMenuInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (BasicMenuInputProcessor__uset_motionGestureEventList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicMenuInputProcessor__uset_canvas this (NullCanvas__sget_NULL_CANVAS))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicMenuInputProcessor__init_3 i64 i64 i64 i64 -> i64
fn BasicMenuInputProcessor__init_3 (this p_gameKeyEventList p_playerInputId p_gameCanvas)
    returning i64
    let this = (jI this)
    let p_gameKeyEventList = (jI p_gameKeyEventList)
    let p_playerInputId = (jI p_playerInputId)
    let p_gameCanvas = (jI p_gameCanvas)
    local l_gameKeyEventList : i64 = p_gameKeyEventList
    local l_playerInputId : i64 = p_playerInputId
    local l_gameCanvas : i64 = p_gameCanvas
    (PlayerGameInput__init_3 this (deref l_gameKeyEventList) (BasicArrayListD__new_0) (deref l_playerInputId))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicMenuInputProcessor__initFields this)
    (BasicMenuInputProcessor__uset_canvas this (deref l_gameCanvas))
    return 0:i64
# jsig BasicMenuInputProcessor__new_3 i64 i64 i64 -> i64
fn BasicMenuInputProcessor__new_3 (p_gameKeyEventList p_playerInputId p_gameCanvas)
    returning i64
    let p_gameKeyEventList = (jI p_gameKeyEventList)
    let p_playerInputId = (jI p_playerInputId)
    let p_gameCanvas = (jI p_gameCanvas)
    (BasicMenuInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_BasicMenuInputProcessor) (deref jsize_BasicMenuInputProcessor))
    (BasicMenuInputProcessor__init_3 (deref this) p_gameKeyEventList p_playerInputId p_gameCanvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicMenuInputProcessor__m_onMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn BasicMenuInputProcessor__m_onMotionGestureEvent_1__pO__xMotionGestureEvent (this p_motionGestureEvent)
    returning i64
    let this = (jI this)
    let p_motionGestureEvent = (jI p_motionGestureEvent)
    local l_motionGestureEvent : i64 = p_motionGestureEvent
    (jm_add_1__hO__xMotionGestureEvent (BasicMenuInputProcessor__uget_motionGestureEventList this) (deref l_motionGestureEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicMenuInputProcessor__m_onScrolledMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn BasicMenuInputProcessor__m_onScrolledMotionGestureEvent_1__pO__xMotionGestureEvent (this p_motionGestureEvent)
    returning i64
    let this = (jI this)
    let p_motionGestureEvent = (jI p_motionGestureEvent)
    local l_motionGestureEvent : i64 = p_motionGestureEvent
    return 0:i64
# jsig BasicMenuInputProcessor__m_setCanvas_1__pO__xMyCanvas i64 i64 -> i64
fn BasicMenuInputProcessor__m_setCanvas_1__pO__xMyCanvas (this p_canvas)
    returning i64
    let this = (jI this)
    let p_canvas = (jI p_canvas)
    local l_canvas : i64 = p_canvas
    (BasicMenuInputProcessor__uset_canvas this (deref l_canvas))
    return 0:i64
# jsig BasicMenuInputProcessor__m_getCanvas_0 i64 -> i64
fn BasicMenuInputProcessor__m_getCanvas_0 (this)
    returning i64
    let this = (jI this)
    return (BasicMenuInputProcessor__uget_canvas this)
# jsig BasicMenuInputProcessor__m_processInputList_0 i64 -> i64
fn BasicMenuInputProcessor__m_processInputList_0 (this)
    returning i64
    let this = (jI this)
    return -1:i64

