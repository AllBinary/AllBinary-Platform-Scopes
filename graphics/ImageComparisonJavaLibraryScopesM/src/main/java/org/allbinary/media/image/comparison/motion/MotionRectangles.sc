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
# jclass MotionRectangles extends Object
# jfield MotionRectangles name rectangleVector imageComparisonResult MAX_PIXEL_DISTANCE_THRESHOLD
global MotionRectangles__sinit = 0:i64
# jsig MotionRectangles__clinit -> i64
fn MotionRectangles__clinit ()
    returning i64
    if ((deref MotionRectangles__sinit) != 0:i64)
        return 0:i64
    MotionRectangles__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MotionRectangles__initFields i64 -> i64
fn MotionRectangles__initFields (this)
    returning i64
    let this = (jI this)
    (MotionRectangles__uset_MAX_PIXEL_DISTANCE_THRESHOLD this 2:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MotionRectangles__init_2 i64 i64 i64 -> i64
fn MotionRectangles__init_2 (this p_name p_imageComparisonResult)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_imageComparisonResult = (jI p_imageComparisonResult)
    local l_name : i64 = p_name
    local l_imageComparisonResult : i64 = p_imageComparisonResult
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionRectangles__initFields this)
    (MotionRectangles__uset_name this (deref l_name))
    (jm_setImageComparisonResult_1__hO__xImageComparisonResult this (deref l_imageComparisonResult))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVector_1__hO__xBasicArrayListD this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MotionRectangles__new_2 i64 i64 -> i64
fn MotionRectangles__new_2 (p_name p_imageComparisonResult)
    returning i64
    let p_name = (jI p_name)
    let p_imageComparisonResult = (jI p_imageComparisonResult)
    (MotionRectangles__clinit)
    local this : i64 = (jnew (deref jcid_MotionRectangles) (deref jsize_MotionRectangles))
    (MotionRectangles__init_2 (deref this) p_name p_imageComparisonResult)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MotionRectangles__m_getVector_0 i64 -> i64
fn MotionRectangles__m_getVector_0 (this)
    returning i64
    let this = (jI this)
    return (MotionRectangles__uget_rectangleVector this)
# jsig MotionRectangles__m_setVector_1__pO__xBasicArrayList i64 i64 -> i64
fn MotionRectangles__m_setVector_1__pO__xBasicArrayList (this p_rectangleVector)
    returning i64
    let this = (jI this)
    let p_rectangleVector = (jI p_rectangleVector)
    local l_rectangleVector : i64 = p_rectangleVector
    (MotionRectangles__uset_rectangleVector this (deref l_rectangleVector))
    return 0:i64
# jsig MotionRectangles__m_getName_0 i64 -> i64
fn MotionRectangles__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (MotionRectangles__uget_name this)
# jsig MotionRectangles__m_getImageComparisonResult_0 i64 -> i64
fn MotionRectangles__m_getImageComparisonResult_0 (this)
    returning i64
    let this = (jI this)
    return (MotionRectangles__uget_imageComparisonResult this)
# jsig MotionRectangles__m_setImageComparisonResult_1__pO__xImageComparisonResult i64 i64 -> i64
fn MotionRectangles__m_setImageComparisonResult_1__pO__xImageComparisonResult (this p_imageComparisonResult)
    returning i64
    let this = (jI this)
    let p_imageComparisonResult = (jI p_imageComparisonResult)
    local l_imageComparisonResult : i64 = p_imageComparisonResult
    (MotionRectangles__uset_imageComparisonResult this (deref l_imageComparisonResult))
    return 0:i64

