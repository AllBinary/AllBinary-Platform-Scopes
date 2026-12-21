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
# jpackage org.allbinary.bounds
# jclass LayerBounds extends Object implements BoundsChangeEventListener
# jfield LayerBounds logUtil rectangle
global LayerBounds__sinit = 0:i64
# jsig LayerBounds__clinit -> i64
fn LayerBounds__clinit ()
    returning i64
    if ((deref LayerBounds__sinit) != 0:i64)
        return 0:i64
    LayerBounds__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LayerBounds__initFields i64 -> i64
fn LayerBounds__initFields (this)
    returning i64
    let this = (jI this)
    (LayerBounds__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerBounds__init_1 i64 i64 -> i64
fn LayerBounds__init_1 (this p_rectangle)
    returning i64
    let this = (jI this)
    let p_rectangle = (jI p_rectangle)
    local l_rectangle : i64 = p_rectangle
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerBounds__initFields this)
    (LayerBounds__uset_rectangle this (deref l_rectangle))
    return 0:i64
# jsig LayerBounds__new_1 i64 -> i64
fn LayerBounds__new_1 (p_rectangle)
    returning i64
    let p_rectangle = (jI p_rectangle)
    (LayerBounds__clinit)
    local this : i64 = (jnew (deref jcid_LayerBounds) (deref jsize_LayerBounds))
    (LayerBounds__init_1 (deref this) p_rectangle)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LayerBounds__m_getRectangleP_0 i64 -> i64
fn LayerBounds__m_getRectangleP_0 (this)
    returning i64
    let this = (jI this)
    return (LayerBounds__uget_rectangle this)
# jsig LayerBounds__m_visit_1__pO__xBoundsVisitorInterface i64 i64 -> i64
fn LayerBounds__m_visit_1__pO__xBoundsVisitorInterface (this p_boundsVisitorInterface)
    returning i64
    let this = (jI this)
    let p_boundsVisitorInterface = (jI p_boundsVisitorInterface)
    local l_boundsVisitorInterface : i64 = p_boundsVisitorInterface
    return 0:i64
# jsig LayerBounds__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn LayerBounds__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerBounds__m_onBoundsChangeEvent_1__pO__xBoundsChangeEvent i64 i64 -> i64
fn LayerBounds__m_onBoundsChangeEvent_1__pO__xBoundsChangeEvent (this p_boundsChangeEvent)
    returning i64
    let this = (jI this)
    let p_boundsChangeEvent = (jI p_boundsChangeEvent)
    local l_boundsChangeEvent : i64 = p_boundsChangeEvent
    (LayerBounds__uset_rectangle this (jm_getRectangle_0 (deref l_boundsChangeEvent)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

