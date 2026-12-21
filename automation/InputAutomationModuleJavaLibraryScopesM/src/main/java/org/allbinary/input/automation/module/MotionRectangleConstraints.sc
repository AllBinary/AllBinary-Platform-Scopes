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
# jpackage org.allbinary.input.automation.module
# jclass MotionRectangleConstraints extends Object implements MotionRectangleConstraintsInterface
# jfield MotionRectangleConstraints minDimension maxDimension maxMotionRectangles minArea
global MotionRectangleConstraints__sinit = 0:i64
# jsig MotionRectangleConstraints__clinit -> i64
fn MotionRectangleConstraints__clinit ()
    returning i64
    if ((deref MotionRectangleConstraints__sinit) != 0:i64)
        return 0:i64
    MotionRectangleConstraints__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MotionRectangleConstraints__initFields i64 -> i64
fn MotionRectangleConstraints__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MotionRectangleConstraints__init_0 i64 -> i64
fn MotionRectangleConstraints__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionRectangleConstraints__initFields this)
    return 0:i64
# jsig MotionRectangleConstraints__new_0 -> i64
fn MotionRectangleConstraints__new_0 ()
    returning i64
    (MotionRectangleConstraints__clinit)
    local this : i64 = (jnew (deref jcid_MotionRectangleConstraints) (deref jsize_MotionRectangleConstraints))
    (MotionRectangleConstraints__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MotionRectangleConstraints__m_getMinDimension_0 i64 -> i64
fn MotionRectangleConstraints__m_getMinDimension_0 (this)
    returning i64
    let this = (jI this)
    return (MotionRectangleConstraints__uget_minDimension this)
# jsig MotionRectangleConstraints__m_getMaxDimension_0 i64 -> i64
fn MotionRectangleConstraints__m_getMaxDimension_0 (this)
    returning i64
    let this = (jI this)
    return (MotionRectangleConstraints__uget_maxDimension this)
# jsig MotionRectangleConstraints__m_isTooSmall_1__pO__xRectangle i64 i64 -> i64
fn MotionRectangleConstraints__m_isTooSmall_1__pO__xRectangle (this p_rectangle)
    returning i64
    let this = (jI this)
    let p_rectangle = (jI p_rectangle)
    local l_rectangle : i64 = p_rectangle
    if (jt (jb ((jt (jb ((jgetf_width (deref l_rectangle)) < (jgetf_width (jm_getMinDimension_0 this))))) or (jt (jb ((jgetf_height (deref l_rectangle)) < (jgetf_height (jm_getMinDimension_0 this))))))))
        return 1:i64
    else
        return 0:i64
# jsig MotionRectangleConstraints__m_isAreaTooSmall_1__pO__xRectangle i64 i64 -> i64
fn MotionRectangleConstraints__m_isAreaTooSmall_1__pO__xRectangle (this p_rectangle)
    returning i64
    let this = (jI this)
    let p_rectangle = (jI p_rectangle)
    local l_rectangle : i64 = p_rectangle
    if (jt (jb ((ji ((jgetf_width (deref l_rectangle)) * (jgetf_height (deref l_rectangle)))) < (jm_getMinArea_0 this))))
        return 1:i64
    else
        return 0:i64
# jsig MotionRectangleConstraints__m_isTooBig_1__pO__xRectangle i64 i64 -> i64
fn MotionRectangleConstraints__m_isTooBig_1__pO__xRectangle (this p_rectangle)
    returning i64
    let this = (jI this)
    let p_rectangle = (jI p_rectangle)
    local l_rectangle : i64 = p_rectangle
    if (jt (jb ((jt (jb ((jgetf_width (deref l_rectangle)) > (jgetf_width (jm_getMaxDimension_0 this))))) or (jt (jb ((jgetf_height (deref l_rectangle)) > (jgetf_height (jm_getMaxDimension_0 this))))))))
        return 1:i64
    else
        return 0:i64
# jsig MotionRectangleConstraints__m_isValid_3__pOOO__xLong_BufferedImage_Rectangle i64 i64 i64 i64 -> i64
fn MotionRectangleConstraints__m_isValid_3__pOOO__xLong_BufferedImage_Rectangle (this p_frame p_bufferedImage p_rectangle)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_rectangle = (jI p_rectangle)
    local l_frame : i64 = p_frame
    local l_bufferedImage : i64 = p_bufferedImage
    local l_rectangle : i64 = p_rectangle
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MotionRectangleConstraints__m_setMinDimension_1__pO__xDimension i64 i64 -> i64
fn MotionRectangleConstraints__m_setMinDimension_1__pO__xDimension (this p_minDimension)
    returning i64
    let this = (jI this)
    let p_minDimension = (jI p_minDimension)
    local l_minDimension : i64 = p_minDimension
    (MotionRectangleConstraints__uset_minDimension this (deref l_minDimension))
    return 0:i64
# jsig MotionRectangleConstraints__m_setMaxDimension_1__pO__xDimension i64 i64 -> i64
fn MotionRectangleConstraints__m_setMaxDimension_1__pO__xDimension (this p_maxDimension)
    returning i64
    let this = (jI this)
    let p_maxDimension = (jI p_maxDimension)
    local l_maxDimension : i64 = p_maxDimension
    (MotionRectangleConstraints__uset_maxDimension this (deref l_maxDimension))
    return 0:i64
# jsig MotionRectangleConstraints__m_getMaxMotionRectangles_0 i64 -> i64
fn MotionRectangleConstraints__m_getMaxMotionRectangles_0 (this)
    returning i64
    let this = (jI this)
    return (MotionRectangleConstraints__uget_maxMotionRectangles this)
# jsig MotionRectangleConstraints__m_setMaxMotionRectangles_1__pI i64 i64 -> i64
fn MotionRectangleConstraints__m_setMaxMotionRectangles_1__pI (this p_maxMotionRectangles)
    returning i64
    let this = (jI this)
    let p_maxMotionRectangles = (jI p_maxMotionRectangles)
    local l_maxMotionRectangles : i64 = p_maxMotionRectangles
    (MotionRectangleConstraints__uset_maxMotionRectangles this (deref l_maxMotionRectangles))
    return 0:i64
# jsig MotionRectangleConstraints__m_getMinArea_0 i64 -> i64
fn MotionRectangleConstraints__m_getMinArea_0 (this)
    returning i64
    let this = (jI this)
    return (MotionRectangleConstraints__uget_minArea this)
# jsig MotionRectangleConstraints__m_setMinArea_1__pI i64 i64 -> i64
fn MotionRectangleConstraints__m_setMinArea_1__pI (this p_minArea)
    returning i64
    let this = (jI this)
    let p_minArea = (jI p_minArea)
    local l_minArea : i64 = p_minArea
    (MotionRectangleConstraints__uset_minArea this (deref l_minArea))
    return 0:i64

