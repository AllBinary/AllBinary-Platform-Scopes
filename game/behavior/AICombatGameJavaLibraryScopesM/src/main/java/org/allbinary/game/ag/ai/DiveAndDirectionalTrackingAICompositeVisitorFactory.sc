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
# jpackage org.allbinary.game.ag.ai
# jclass DiveAndDirectionalTrackingAICompositeVisitorFactory extends Object
global DiveAndDirectionalTrackingAICompositeVisitorFactory__sinit = 0:i64
# jsig DiveAndDirectionalTrackingAICompositeVisitorFactory__clinit -> i64
fn DiveAndDirectionalTrackingAICompositeVisitorFactory__clinit ()
    returning i64
    if ((deref DiveAndDirectionalTrackingAICompositeVisitorFactory__sinit) != 0:i64)
        return 0:i64
    DiveAndDirectionalTrackingAICompositeVisitorFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig DiveAndDirectionalTrackingAICompositeVisitorFactory__initFields i64 -> i64
fn DiveAndDirectionalTrackingAICompositeVisitorFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DiveAndDirectionalTrackingAICompositeVisitorFactory__init_0 i64 -> i64
fn DiveAndDirectionalTrackingAICompositeVisitorFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DiveAndDirectionalTrackingAICompositeVisitorFactory__initFields this)
# jsig DiveAndDirectionalTrackingAICompositeVisitorFactory__new_0 -> i64
fn DiveAndDirectionalTrackingAICompositeVisitorFactory__new_0 ()
    returning i64
    (DiveAndDirectionalTrackingAICompositeVisitorFactory__clinit)
    local this : i64 = (jnew (deref jcid_DiveAndDirectionalTrackingAICompositeVisitorFactory) (deref jsize_DiveAndDirectionalTrackingAICompositeVisitorFactory))
    (DiveAndDirectionalTrackingAICompositeVisitorFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DiveAndDirectionalTrackingAICompositeVisitorFactory__m_getInstance_1__pO__xDiveAndDirectionalTrackingAI i64 i64 -> i64
fn DiveAndDirectionalTrackingAICompositeVisitorFactory__m_getInstance_1__pO__xDiveAndDirectionalTrackingAI (this p_diveBombAI)
    returning i64
    let this = (jI this)
    let p_diveBombAI = (jI p_diveBombAI)
    local l_diveBombAI : i64 = p_diveBombAI
    return (Visitor__s_getInstance_0)

