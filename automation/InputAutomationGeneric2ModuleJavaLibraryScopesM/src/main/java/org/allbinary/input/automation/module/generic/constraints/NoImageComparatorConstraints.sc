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
# jclass NoImageComparatorConstraints extends ImageComparatorConstraints
global NoImageComparatorConstraints__sinit = 0:i64
# jsig NoImageComparatorConstraints__clinit -> i64
fn NoImageComparatorConstraints__clinit ()
    returning i64
    if ((deref NoImageComparatorConstraints__sinit) != 0:i64)
        return 0:i64
    NoImageComparatorConstraints__sinit = 1:i64
    (ImageComparatorConstraints__clinit)
    return 0:i64
# jsig NoImageComparatorConstraints__initFields i64 -> i64
fn NoImageComparatorConstraints__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoImageComparatorConstraints__init_0 i64 -> i64
fn NoImageComparatorConstraints__init_0 (this)
    returning i64
    let this = (jI this)
    (ImageComparatorConstraints__init_1 this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoImageComparatorConstraints__initFields this)
    (jm_setMaxNonMatchingPixelDeltas_1__hI this (Integer__sget_MAX_VALUE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NoImageComparatorConstraints__new_0 -> i64
fn NoImageComparatorConstraints__new_0 ()
    returning i64
    (NoImageComparatorConstraints__clinit)
    local this : i64 = (jnew (deref jcid_NoImageComparatorConstraints) (deref jsize_NoImageComparatorConstraints))
    (NoImageComparatorConstraints__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoImageComparatorConstraints__m_isColorAllowed_3__pIOO__xint_GPoint_Color i64 i64 i64 i64 -> i64
fn NoImageComparatorConstraints__m_isColorAllowed_3__pIOO__xint_GPoint_Color (this p_frame p_point p_color)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    let p_point = (jI p_point)
    let p_color = (jI p_color)
    local l_frame : i64 = p_frame
    local l_point : i64 = p_point
    local l_color : i64 = p_color
    return 1:i64
# jsig NoImageComparatorConstraints__m_isImageValid_1__pO__xBufferedImage i64 i64 -> i64
fn NoImageComparatorConstraints__m_isImageValid_1__pO__xBufferedImage (this p_bufferedImage)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    local l_bufferedImage : i64 = p_bufferedImage
    return 1:i64

