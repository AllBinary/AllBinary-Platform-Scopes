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
# jclass ConstrainedMotionRectangles extends MotionRectangles
# jfield ConstrainedMotionRectangles logUtil motionRectangleConstraintsInterface
global ConstrainedMotionRectangles__sinit = 0:i64
global ConstrainedMotionRectangles__sv_NAME = 0:i64
# jsig ConstrainedMotionRectangles__sget_NAME -> i64
fn ConstrainedMotionRectangles__sget_NAME ()
    returning i64
    (ConstrainedMotionRectangles__clinit)
    return (deref ConstrainedMotionRectangles__sv_NAME)
# jsig ConstrainedMotionRectangles__sset_NAME i64 -> i64
fn ConstrainedMotionRectangles__sset_NAME (v)
    returning i64
    let v = (jI v)
    (ConstrainedMotionRectangles__clinit)
    ConstrainedMotionRectangles__sv_NAME = v
    return v
# jsig ConstrainedMotionRectangles__clinit -> i64
fn ConstrainedMotionRectangles__clinit ()
    returning i64
    if ((deref ConstrainedMotionRectangles__sinit) != 0:i64)
        return 0:i64
    ConstrainedMotionRectangles__sinit = 1:i64
    (MotionRectangles__clinit)
    ConstrainedMotionRectangles__sv_NAME = (jr_str "constrainedMotionRectangles_")
    return 0:i64
# jsig ConstrainedMotionRectangles__initFields i64 -> i64
fn ConstrainedMotionRectangles__initFields (this)
    returning i64
    let this = (jI this)
    (ConstrainedMotionRectangles__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ConstrainedMotionRectangles__init_2 i64 i64 i64 -> i64
fn ConstrainedMotionRectangles__init_2 (this p_motionRectangleConstraintsInterface p_motionRectangles)
    returning i64
    let this = (jI this)
    let p_motionRectangleConstraintsInterface = (jI p_motionRectangleConstraintsInterface)
    let p_motionRectangles = (jI p_motionRectangles)
    local l_motionRectangleConstraintsInterface : i64 = p_motionRectangleConstraintsInterface
    local l_motionRectangles : i64 = p_motionRectangles
    (MotionRectangles__init_2 this (ConstrainedMotionRectangles__uget_NAME this) (jm_getImageComparisonResult_0 (deref l_motionRectangles)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ConstrainedMotionRectangles__initFields this)
    (jm_setMotionRectangleConstraintsInterface_1__hO__xMotionRectangleConstraintsInterface this (deref l_motionRectangleConstraintsInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ConstrainedMotionRectangles__new_2 i64 i64 -> i64
fn ConstrainedMotionRectangles__new_2 (p_motionRectangleConstraintsInterface p_motionRectangles)
    returning i64
    let p_motionRectangleConstraintsInterface = (jI p_motionRectangleConstraintsInterface)
    let p_motionRectangles = (jI p_motionRectangles)
    (ConstrainedMotionRectangles__clinit)
    local this : i64 = (jnew (deref jcid_ConstrainedMotionRectangles) (deref jsize_ConstrainedMotionRectangles))
    (ConstrainedMotionRectangles__init_2 (deref this) p_motionRectangleConstraintsInterface p_motionRectangles)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ConstrainedMotionRectangles__m_applyMotionRectangleConstraints_1__pO__xMotionRectangles i64 i64 -> i64
fn ConstrainedMotionRectangles__m_applyMotionRectangleConstraints_1__pO__xMotionRectangles (this p_motionRectangles)
    returning i64
    let this = (jI this)
    let p_motionRectangles = (jI p_motionRectangles)
    local l_motionRectangles : i64 = p_motionRectangles
    (jm_putF_3__hSOS (ConstrainedMotionRectangles__uget_logUtil this) (jr_concat (jr_str "Start - Size Before: ") (jr_strOfLong (jm_size_0 (jm_getVector_0 (deref l_motionRectangles))))) this (jr_str "applyMotionRectangleConstraints"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bufferedImageArray : i64 = (jm_getBufferedImages_0 (jm_getImageComparisonResult_0 (deref l_motionRectangles)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bufferedImage : i64 = (jr_aget (deref l_bufferedImageArray) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_vector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_vector2 : i64 = (jm_getVector_0 (deref l_motionRectangles))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_vector2))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69605 : bool = true
    loop ()
        if (not (deref jfirst_N69605))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69605 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_motionRectangle : i64 = (jm_get_1__hI (deref l_vector2) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_rectangle : i64 = (jm_getRectangle_0 (deref l_motionRectangle))
        if ((deref jexc) != 0:i64)
            break;
        local l_isTooSmall : i64 = (jm_isTooSmall_1__hO__xRectangle (jm_getMotionRectangleConstraintsInterface_0 this) (deref l_rectangle))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (deref l_isTooSmall))
            repeat;
        local l_isAreaTooSmall : i64 = (jm_isAreaTooSmall_1__hO__xRectangle (jm_getMotionRectangleConstraintsInterface_0 this) (deref l_rectangle))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (deref l_isAreaTooSmall))
            repeat;
        local l_isTooBig : i64 = (jm_isTooBig_1__hO__xRectangle (jm_getMotionRectangleConstraintsInterface_0 this) (deref l_rectangle))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (deref l_isTooBig))
            repeat;
        local l_isValid : i64 = (jm_isValid_3__hUOU (jm_getMotionRectangleConstraintsInterface_0 this) (jm_getFrameTwo_0 (jm_getImageComparisonResult_0 this)) (deref l_bufferedImage) (jm_getRectangle_0 (deref l_motionRectangle)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (deref l_isValid)))
            repeat;
        if (jt (jb ((jt (jb ((jt (jb ((jt (jnot (deref l_isTooSmall))) and (jt (jnot (deref l_isAreaTooSmall)))))) and (jt (jnot (deref l_isTooBig)))))) and (jt (deref l_isValid)))))
            (jm_add_1__hO__xMotionRectangle (deref l_vector) (deref l_motionRectangle))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVector_1__hO__xBasicArrayList this (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ConstrainedMotionRectangles__m_getMotionRectangleConstraintsInterface_0 i64 -> i64
fn ConstrainedMotionRectangles__m_getMotionRectangleConstraintsInterface_0 (this)
    returning i64
    let this = (jI this)
    return (ConstrainedMotionRectangles__uget_motionRectangleConstraintsInterface this)
# jsig ConstrainedMotionRectangles__m_setMotionRectangleConstraintsInterface_1__pO__xMotionRectangleConstraintsInterface i64 i64 -> i64
fn ConstrainedMotionRectangles__m_setMotionRectangleConstraintsInterface_1__pO__xMotionRectangleConstraintsInterface (this p_motionRectangleConstraintsInterface)
    returning i64
    let this = (jI this)
    let p_motionRectangleConstraintsInterface = (jI p_motionRectangleConstraintsInterface)
    local l_motionRectangleConstraintsInterface : i64 = p_motionRectangleConstraintsInterface
    (ConstrainedMotionRectangles__uset_motionRectangleConstraintsInterface this (deref l_motionRectangleConstraintsInterface))
    return 0:i64

