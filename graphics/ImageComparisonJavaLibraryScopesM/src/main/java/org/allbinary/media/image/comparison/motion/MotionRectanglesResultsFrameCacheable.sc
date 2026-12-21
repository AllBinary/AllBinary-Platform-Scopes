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
# jclass MotionRectanglesResultsFrameCacheable extends Object implements CacheableInterface
# jfield MotionRectanglesResultsFrameCacheable motionRectangles frame
global MotionRectanglesResultsFrameCacheable__sinit = 0:i64
# jsig MotionRectanglesResultsFrameCacheable__clinit -> i64
fn MotionRectanglesResultsFrameCacheable__clinit ()
    returning i64
    if ((deref MotionRectanglesResultsFrameCacheable__sinit) != 0:i64)
        return 0:i64
    MotionRectanglesResultsFrameCacheable__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MotionRectanglesResultsFrameCacheable__initFields i64 -> i64
fn MotionRectanglesResultsFrameCacheable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MotionRectanglesResultsFrameCacheable__init_2 i64 i64 i64 -> i64
fn MotionRectanglesResultsFrameCacheable__init_2 (this p_motionRectangles p_frame)
    returning i64
    let this = (jI this)
    let p_motionRectangles = (jI p_motionRectangles)
    let p_frame = (jI p_frame)
    local l_motionRectangles : i64 = p_motionRectangles
    local l_frame : i64 = p_frame
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionRectanglesResultsFrameCacheable__initFields this)
    (MotionRectanglesResultsFrameCacheable__uset_frame this (deref l_frame))
    (jm_setMotionRectangles_1__hO__xMotionRectangles this (deref l_motionRectangles))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MotionRectanglesResultsFrameCacheable__new_2 i64 i64 -> i64
fn MotionRectanglesResultsFrameCacheable__new_2 (p_motionRectangles p_frame)
    returning i64
    let p_motionRectangles = (jI p_motionRectangles)
    let p_frame = (jI p_frame)
    (MotionRectanglesResultsFrameCacheable__clinit)
    local this : i64 = (jnew (deref jcid_MotionRectanglesResultsFrameCacheable) (deref jsize_MotionRectanglesResultsFrameCacheable))
    (MotionRectanglesResultsFrameCacheable__init_2 (deref this) p_motionRectangles p_frame)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MotionRectanglesResultsFrameCacheable__m_getKey_0 i64 -> i64
fn MotionRectanglesResultsFrameCacheable__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (MotionRectanglesResultsFrameCacheable__uget_frame this)
# jsig MotionRectanglesResultsFrameCacheable__m_getMotionRectangles_0 i64 -> i64
fn MotionRectanglesResultsFrameCacheable__m_getMotionRectangles_0 (this)
    returning i64
    let this = (jI this)
    return (MotionRectanglesResultsFrameCacheable__uget_motionRectangles this)
# jsig MotionRectanglesResultsFrameCacheable__m_setMotionRectangles_1__pO__xMotionRectangles i64 i64 -> i64
fn MotionRectanglesResultsFrameCacheable__m_setMotionRectangles_1__pO__xMotionRectangles (this p_motionRectangles)
    returning i64
    let this = (jI this)
    let p_motionRectangles = (jI p_motionRectangles)
    local l_motionRectangles : i64 = p_motionRectangles
    (MotionRectanglesResultsFrameCacheable__uset_motionRectangles this (deref l_motionRectangles))
    return 0:i64
# jsig MotionRectanglesResultsFrameCacheable__m_toString_0 i64 -> i64
fn MotionRectanglesResultsFrameCacheable__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_classNameOf this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Frame: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jm_getKey_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

