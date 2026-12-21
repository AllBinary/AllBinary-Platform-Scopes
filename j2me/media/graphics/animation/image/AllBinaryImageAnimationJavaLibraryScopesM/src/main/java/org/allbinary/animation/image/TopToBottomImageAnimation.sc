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
# jclass TopToBottomImageAnimation extends ImageSegmentAnimation
# jfield TopToBottomImageAnimation currentHeight anchor
global TopToBottomImageAnimation__sinit = 0:i64
# jsig TopToBottomImageAnimation__clinit -> i64
fn TopToBottomImageAnimation__clinit ()
    returning i64
    if ((deref TopToBottomImageAnimation__sinit) != 0:i64)
        return 0:i64
    TopToBottomImageAnimation__sinit = 1:i64
    (ImageSegmentAnimation__clinit)
    return 0:i64
# jsig TopToBottomImageAnimation__initFields i64 -> i64
fn TopToBottomImageAnimation__initFields (this)
    returning i64
    let this = (jI this)
    (TopToBottomImageAnimation__uset_anchor this (Anchor__sget_TOP_LEFT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TopToBottomImageAnimation__init_3 i64 i64 i64 i64 -> i64
fn TopToBottomImageAnimation__init_3 (this p_image p_sequenceArray p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_sequenceArray = (jI p_sequenceArray)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_image : i64 = p_image
    local l_sequenceArray : i64 = p_sequenceArray
    local l_animationBehavior : i64 = p_animationBehavior
    (ImageSegmentAnimation__init_3 this (deref l_image) (deref l_sequenceArray) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TopToBottomImageAnimation__initFields this)
    (TopToBottomImageAnimation__uset_currentHeight this 0:i64)
    if (jt (jb ((jr_aget (jm_getSequence_0 this) 0:i64) == -1:i64)))
        (jm_setFrame_1__hI this (ji ((jm_getSize_0 this) - 1:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig TopToBottomImageAnimation__new_3 i64 i64 i64 -> i64
fn TopToBottomImageAnimation__new_3 (p_image p_sequenceArray p_animationBehavior)
    returning i64
    let p_image = (jI p_image)
    let p_sequenceArray = (jI p_sequenceArray)
    let p_animationBehavior = (jI p_animationBehavior)
    (TopToBottomImageAnimation__clinit)
    local this : i64 = (jnew (deref jcid_TopToBottomImageAnimation) (deref jsize_TopToBottomImageAnimation))
    (TopToBottomImageAnimation__init_3 (deref this) p_image p_sequenceArray p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TopToBottomImageAnimation__m_nextFrame_0 i64 -> i64
fn TopToBottomImageAnimation__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jr_aget (jm_getSequence_0 this) 0:i64) == -1:i64)))
        (ImageSegmentAnimation__m_previousFrame_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (ImageSegmentAnimation__m_nextFrame_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TopToBottomImageAnimation__m_previousFrame_0 i64 -> i64
fn TopToBottomImageAnimation__m_previousFrame_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jr_aget (jm_getSequence_0 this) 0:i64) == -1:i64)))
        (ImageSegmentAnimation__m_nextFrame_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (ImageSegmentAnimation__m_previousFrame_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TopToBottomImageAnimation__m_setFrame_1__pI i64 i64 -> i64
fn TopToBottomImageAnimation__m_setFrame_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (ImageSegmentAnimation__m_setFrame_1__hI this (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TopToBottomImageAnimation__m_update_0 i64 -> i64
fn TopToBottomImageAnimation__m_update_0 (this)
    returning i64
    let this = (jI this)
    (TopToBottomImageAnimation__uset_currentHeight this (jidiv (ji ((jm_getDrawHeight_0 this) * (jm_getFrame_0 this))) (jm_getSize_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TopToBottomImageAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn TopToBottomImageAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_drawRegion_9__hUIIIIIIII (deref l_graphics) (jm_getImage_0 this) (jm_getStartX_0 this) (jm_getStartY_0 this) (jm_getDrawWidth_0 this) (TopToBottomImageAnimation__uget_currentHeight this) (Sprite__sget_TRANS_NONE) (deref l_x) (deref l_y) (TopToBottomImageAnimation__uget_anchor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

