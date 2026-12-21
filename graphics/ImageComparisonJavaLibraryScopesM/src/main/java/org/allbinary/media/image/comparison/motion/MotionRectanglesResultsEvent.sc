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
# jpackage org.allbinary.media.image.comparison.motion
# jclass MotionRectanglesResultsEvent extends AllBinaryEventObject
# jfield MotionRectanglesResultsEvent frame motionRectangles
global MotionRectanglesResultsEvent__sinit = 0:i64
# jsig MotionRectanglesResultsEvent__clinit -> i64
fn MotionRectanglesResultsEvent__clinit ()
    returning i64
    if ((deref MotionRectanglesResultsEvent__sinit) != 0:i64)
        return 0:i64
    MotionRectanglesResultsEvent__sinit = 1:i64
    (AllBinaryEventObject__clinit)
    return 0:i64
# jsig MotionRectanglesResultsEvent__initFields i64 -> i64
fn MotionRectanglesResultsEvent__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MotionRectanglesResultsEvent__init_3 i64 i64 i64 i64 -> i64
fn MotionRectanglesResultsEvent__init_3 (this p_anyType p_frame p_motionRectangles)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    let p_frame = (jI p_frame)
    let p_motionRectangles = (jI p_motionRectangles)
    local l_anyType : i64 = p_anyType
    local l_frame : i64 = p_frame
    local l_motionRectangles : i64 = p_motionRectangles
    (AllBinaryEventObject__init_1 this (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionRectanglesResultsEvent__initFields this)
    (MotionRectanglesResultsEvent__uset_frame this (deref l_frame))
    (jm_setMotionRectangles_1__hO__xMotionRectangles this (deref l_motionRectangles))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MotionRectanglesResultsEvent__new_3 i64 i64 i64 -> i64
fn MotionRectanglesResultsEvent__new_3 (p_anyType p_frame p_motionRectangles)
    returning i64
    let p_anyType = (jI p_anyType)
    let p_frame = (jI p_frame)
    let p_motionRectangles = (jI p_motionRectangles)
    (MotionRectanglesResultsEvent__clinit)
    local this : i64 = (jnew (deref jcid_MotionRectanglesResultsEvent) (deref jsize_MotionRectanglesResultsEvent))
    (MotionRectanglesResultsEvent__init_3 (deref this) p_anyType p_frame p_motionRectangles)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MotionRectanglesResultsEvent__m_getMotionRectangles_0 i64 -> i64
fn MotionRectanglesResultsEvent__m_getMotionRectangles_0 (this)
    returning i64
    let this = (jI this)
    return (MotionRectanglesResultsEvent__uget_motionRectangles this)
# jsig MotionRectanglesResultsEvent__m_setMotionRectangles_1__pO__xMotionRectangles i64 i64 -> i64
fn MotionRectanglesResultsEvent__m_setMotionRectangles_1__pO__xMotionRectangles (this p_motionRectangles)
    returning i64
    let this = (jI this)
    let p_motionRectangles = (jI p_motionRectangles)
    local l_motionRectangles : i64 = p_motionRectangles
    (MotionRectanglesResultsEvent__uset_motionRectangles this (deref l_motionRectangles))
    return 0:i64
# jsig MotionRectanglesResultsEvent__m_getFrame_0 i64 -> i64
fn MotionRectanglesResultsEvent__m_getFrame_0 (this)
    returning i64
    let this = (jI this)
    return (MotionRectanglesResultsEvent__uget_frame this)

