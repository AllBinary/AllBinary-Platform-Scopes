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
# jclass MotionRectangle extends Object implements Cloneable
# jfield MotionRectangle rectangle pixelDeltaVector
global MotionRectangle__sinit = 0:i64
# jsig MotionRectangle__clinit -> i64
fn MotionRectangle__clinit ()
    returning i64
    if ((deref MotionRectangle__sinit) != 0:i64)
        return 0:i64
    MotionRectangle__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MotionRectangle__initFields i64 -> i64
fn MotionRectangle__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MotionRectangle__init_1 i64 i64 -> i64
fn MotionRectangle__init_1 (this p_rectangle)
    returning i64
    let this = (jI this)
    let p_rectangle = (jI p_rectangle)
    local l_rectangle : i64 = p_rectangle
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionRectangle__initFields this)
    (jm_setRectangle_1__hO__xRectangle this (deref l_rectangle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPixelDeltaVector_1__hO__xBasicArrayListD this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MotionRectangle__new_1 i64 -> i64
fn MotionRectangle__new_1 (p_rectangle)
    returning i64
    let p_rectangle = (jI p_rectangle)
    (MotionRectangle__clinit)
    local this : i64 = (jnew (deref jcid_MotionRectangle) (deref jsize_MotionRectangle))
    (MotionRectangle__init_1 (deref this) p_rectangle)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MotionRectangle__m_getRectangle_0 i64 -> i64
fn MotionRectangle__m_getRectangle_0 (this)
    returning i64
    let this = (jI this)
    return (MotionRectangle__uget_rectangle this)
# jsig MotionRectangle__m_setRectangle_1__pO__xRectangle i64 i64 -> i64
fn MotionRectangle__m_setRectangle_1__pO__xRectangle (this p_rectangle)
    returning i64
    let this = (jI this)
    let p_rectangle = (jI p_rectangle)
    local l_rectangle : i64 = p_rectangle
    (MotionRectangle__uset_rectangle this (deref l_rectangle))
    return 0:i64
# jsig MotionRectangle__m_getPixelDeltaVector_0 i64 -> i64
fn MotionRectangle__m_getPixelDeltaVector_0 (this)
    returning i64
    let this = (jI this)
    return (MotionRectangle__uget_pixelDeltaVector this)
# jsig MotionRectangle__m_setPixelDeltaVector_1__pO__xBasicArrayList i64 i64 -> i64
fn MotionRectangle__m_setPixelDeltaVector_1__pO__xBasicArrayList (this p_pixelDeltaVector)
    returning i64
    let this = (jI this)
    let p_pixelDeltaVector = (jI p_pixelDeltaVector)
    local l_pixelDeltaVector : i64 = p_pixelDeltaVector
    (MotionRectangle__uset_pixelDeltaVector this (deref l_pixelDeltaVector))
    return 0:i64
# jsig MotionRectangle__m_clone_0 i64 -> i64
fn MotionRectangle__m_clone_0 (this)
    returning i64
    let this = (jI this)
    local l_motionRectangle : i64 = (MotionRectangle__new_1 (jm_clone_0 (jm_getRectangle_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPixelDeltaVector_1__hO__xBasicArrayList (deref l_motionRectangle) (jm_clone_0 (jm_getPixelDeltaVector_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_motionRectangle)

