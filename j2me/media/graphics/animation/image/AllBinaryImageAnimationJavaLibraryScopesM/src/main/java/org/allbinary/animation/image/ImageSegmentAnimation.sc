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
# jpackage org.allbinary.animation.image
# jclass ImageSegmentAnimation extends ImageAnimation
# jfield ImageSegmentAnimation startX startY drawWidth drawHeight circularIndexUtil sequenceArray
global ImageSegmentAnimation__sinit = 0:i64
# jsig ImageSegmentAnimation__clinit -> i64
fn ImageSegmentAnimation__clinit ()
    returning i64
    if ((deref ImageSegmentAnimation__sinit) != 0:i64)
        return 0:i64
    ImageSegmentAnimation__sinit = 1:i64
    (ImageAnimation__clinit)
    return 0:i64
# jsig ImageSegmentAnimation__initFields i64 -> i64
fn ImageSegmentAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageSegmentAnimation__init_3 i64 i64 i64 i64 -> i64
fn ImageSegmentAnimation__init_3 (this p_image p_sequenceArray p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_sequenceArray = (jI p_sequenceArray)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_image : i64 = p_image
    local l_sequenceArray : i64 = p_sequenceArray
    local l_animationBehavior : i64 = p_animationBehavior
    (ImageAnimation__init_2 this (deref l_image) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageSegmentAnimation__initFields this)
    (ImageSegmentAnimation__uset_startX this 0:i64)
    (ImageSegmentAnimation__uset_startY this 0:i64)
    (ImageSegmentAnimation__uset_drawWidth this (jm_getWidth_0 (jm_getImage_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageSegmentAnimation__uset_drawHeight this (jm_getHeight_0 (jm_getImage_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageSegmentAnimation__uset_circularIndexUtil this (CircularIndexUtil__s_createInstance_1__hI (ImageSegmentAnimation__uget_drawHeight this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageSegmentAnimation__uset_sequenceArray this (deref l_sequenceArray))
    return 0:i64
# jsig ImageSegmentAnimation__new_3 i64 i64 i64 -> i64
fn ImageSegmentAnimation__new_3 (p_image p_sequenceArray p_animationBehavior)
    returning i64
    let p_image = (jI p_image)
    let p_sequenceArray = (jI p_sequenceArray)
    let p_animationBehavior = (jI p_animationBehavior)
    (ImageSegmentAnimation__clinit)
    local this : i64 = (jnew (deref jcid_ImageSegmentAnimation) (deref jsize_ImageSegmentAnimation))
    (ImageSegmentAnimation__init_3 (deref this) p_image p_sequenceArray p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageSegmentAnimation__m_nextFrame_0 i64 -> i64
fn ImageSegmentAnimation__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    (jm_next_0 (ImageSegmentAnimation__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageSegmentAnimation__m_previousFrame_0 i64 -> i64
fn ImageSegmentAnimation__m_previousFrame_0 (this)
    returning i64
    let this = (jI this)
    (jm_previous_0 (ImageSegmentAnimation__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageSegmentAnimation__m_setFrame_1__pI i64 i64 -> i64
fn ImageSegmentAnimation__m_setFrame_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (jm_setIndex_1__hI (ImageSegmentAnimation__uget_circularIndexUtil this) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageSegmentAnimation__m_getFrame_0 i64 -> i64
fn ImageSegmentAnimation__m_getFrame_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getIndex_0 (ImageSegmentAnimation__uget_circularIndexUtil this))
# jsig ImageSegmentAnimation__m_getSize_0 i64 -> i64
fn ImageSegmentAnimation__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getSize_0 (ImageSegmentAnimation__uget_circularIndexUtil this))
# jsig ImageSegmentAnimation__m_setSequence_1__pA__xintA i64 i64 -> i64
fn ImageSegmentAnimation__m_setSequence_1__pA__xintA (this p_sequenceArray)
    returning i64
    let this = (jI this)
    let p_sequenceArray = (jI p_sequenceArray)
    local l_sequenceArray : i64 = p_sequenceArray
    (ImageSegmentAnimation__uset_sequenceArray this (deref l_sequenceArray))
    return 0:i64
# jsig ImageSegmentAnimation__m_getSequence_0 i64 -> i64
fn ImageSegmentAnimation__m_getSequence_0 (this)
    returning i64
    let this = (jI this)
    return (ImageSegmentAnimation__uget_sequenceArray this)
# jsig ImageSegmentAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn ImageSegmentAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    return 0:i64
# jsig ImageSegmentAnimation__m_getStartX_0 i64 -> i64
fn ImageSegmentAnimation__m_getStartX_0 (this)
    returning i64
    let this = (jI this)
    return (ImageSegmentAnimation__uget_startX this)
# jsig ImageSegmentAnimation__m_setStartX_1__pI i64 i64 -> i64
fn ImageSegmentAnimation__m_setStartX_1__pI (this p_startX)
    returning i64
    let this = (jI this)
    let p_startX = (jI p_startX)
    local l_startX : i64 = p_startX
    (ImageSegmentAnimation__uset_startX this (deref l_startX))
    return 0:i64
# jsig ImageSegmentAnimation__m_getStartY_0 i64 -> i64
fn ImageSegmentAnimation__m_getStartY_0 (this)
    returning i64
    let this = (jI this)
    return (ImageSegmentAnimation__uget_startY this)
# jsig ImageSegmentAnimation__m_setStartY_1__pI i64 i64 -> i64
fn ImageSegmentAnimation__m_setStartY_1__pI (this p_startY)
    returning i64
    let this = (jI this)
    let p_startY = (jI p_startY)
    local l_startY : i64 = p_startY
    (ImageSegmentAnimation__uset_startY this (deref l_startY))
    return 0:i64
# jsig ImageSegmentAnimation__m_getDrawWidth_0 i64 -> i64
fn ImageSegmentAnimation__m_getDrawWidth_0 (this)
    returning i64
    let this = (jI this)
    return (ImageSegmentAnimation__uget_drawWidth this)
# jsig ImageSegmentAnimation__m_setDrawWidth_1__pI i64 i64 -> i64
fn ImageSegmentAnimation__m_setDrawWidth_1__pI (this p_drawWidth)
    returning i64
    let this = (jI this)
    let p_drawWidth = (jI p_drawWidth)
    local l_drawWidth : i64 = p_drawWidth
    (ImageSegmentAnimation__uset_drawWidth this (deref l_drawWidth))
    return 0:i64
# jsig ImageSegmentAnimation__m_getDrawHeight_0 i64 -> i64
fn ImageSegmentAnimation__m_getDrawHeight_0 (this)
    returning i64
    let this = (jI this)
    return (ImageSegmentAnimation__uget_drawHeight this)
# jsig ImageSegmentAnimation__m_setDrawHeight_1__pI i64 i64 -> i64
fn ImageSegmentAnimation__m_setDrawHeight_1__pI (this p_drawHeight)
    returning i64
    let this = (jI this)
    let p_drawHeight = (jI p_drawHeight)
    local l_drawHeight : i64 = p_drawHeight
    (ImageSegmentAnimation__uset_drawHeight this (deref l_drawHeight))
    return 0:i64

