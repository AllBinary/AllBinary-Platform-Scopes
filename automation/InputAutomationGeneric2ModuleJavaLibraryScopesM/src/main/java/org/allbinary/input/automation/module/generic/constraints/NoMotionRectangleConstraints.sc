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
# jpackage org.allbinary.input.automation.module.generic.constraints
# jclass NoMotionRectangleConstraints extends MotionRectangleConstraints
global NoMotionRectangleConstraints__sinit = 0:i64
# jsig NoMotionRectangleConstraints__clinit -> i64
fn NoMotionRectangleConstraints__clinit ()
    returning i64
    if ((deref NoMotionRectangleConstraints__sinit) != 0:i64)
        return 0:i64
    NoMotionRectangleConstraints__sinit = 1:i64
    (MotionRectangleConstraints__clinit)
    return 0:i64
# jsig NoMotionRectangleConstraints__initFields i64 -> i64
fn NoMotionRectangleConstraints__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoMotionRectangleConstraints__init_0 i64 -> i64
fn NoMotionRectangleConstraints__init_0 (this)
    returning i64
    let this = (jI this)
    (MotionRectangleConstraints__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoMotionRectangleConstraints__initFields this)
    (jm_setMinDimension_1__hO__xDimension this (Dimension__new_2 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinArea_1__hI this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMaxDimension_1__hO__xDimension this (Dimension__new_2 (Integer__sget_MAX_VALUE) (Integer__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMaxMotionRectangles_1__hI this (Integer__sget_MAX_VALUE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NoMotionRectangleConstraints__new_0 -> i64
fn NoMotionRectangleConstraints__new_0 ()
    returning i64
    (NoMotionRectangleConstraints__clinit)
    local this : i64 = (jnew (deref jcid_NoMotionRectangleConstraints) (deref jsize_NoMotionRectangleConstraints))
    (NoMotionRectangleConstraints__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoMotionRectangleConstraints__m_isValid_3__pOOO__xLong_BufferedImage_Rectangle i64 i64 i64 i64 -> i64
fn NoMotionRectangleConstraints__m_isValid_3__pOOO__xLong_BufferedImage_Rectangle (this p_frame p_bufferedImage p_rectangle)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_rectangle = (jI p_rectangle)
    local l_frame : i64 = p_frame
    local l_bufferedImage : i64 = p_bufferedImage
    local l_rectangle : i64 = p_rectangle
    return 1:i64

