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
# jpackage org.allbinary.animation.image.sprite
# jclass SpriteIndexedAnimation extends IndexedAnimation implements ColorCompositeInterface
# jfield SpriteIndexedAnimation sprite image basicColorArray
global SpriteIndexedAnimation__sinit = 0:i64
# jsig SpriteIndexedAnimation__clinit -> i64
fn SpriteIndexedAnimation__clinit ()
    returning i64
    if ((deref SpriteIndexedAnimation__sinit) != 0:i64)
        return 0:i64
    SpriteIndexedAnimation__sinit = 1:i64
    (IndexedAnimation__clinit)
    return 0:i64
# jsig SpriteIndexedAnimation__initFields i64 -> i64
fn SpriteIndexedAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpriteIndexedAnimation__init_4 i64 i64 i64 i64 i64 -> i64
fn SpriteIndexedAnimation__init_4 (this p_sprite p_image p_basicColorArray p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_sprite = (jI p_sprite)
    let p_image = (jI p_image)
    let p_basicColorArray = (jI p_basicColorArray)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_sprite : i64 = p_sprite
    local l_image : i64 = p_image
    local l_basicColorArray : i64 = p_basicColorArray
    local l_animationBehavior : i64 = p_animationBehavior
    (IndexedAnimation__init_1 this (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteIndexedAnimation__initFields this)
    (SpriteIndexedAnimation__uset_sprite this (deref l_sprite))
    (SpriteIndexedAnimation__uset_image this (deref l_image))
    (SpriteIndexedAnimation__uset_basicColorArray this (deref l_basicColorArray))
    if (jt (jb ((jt (jb ((jr_alen (SpriteIndexedAnimation__uget_basicColorArray this)) != 0:i64))) and (jt (jb ((jm_getSize_0 this) != (jr_alen (SpriteIndexedAnimation__uget_basicColorArray this))))))))
        (jthrow (Exception__new_1 (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jgetf_TOTAL_LABEL (CommonLabels__s_getInstance_0))) (jm_getSize_0 this)) (jr_str "!=")) (jr_alen (SpriteIndexedAnimation__uget_basicColorArray this))))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig SpriteIndexedAnimation__new_4 i64 i64 i64 i64 -> i64
fn SpriteIndexedAnimation__new_4 (p_sprite p_image p_basicColorArray p_animationBehavior)
    returning i64
    let p_sprite = (jI p_sprite)
    let p_image = (jI p_image)
    let p_basicColorArray = (jI p_basicColorArray)
    let p_animationBehavior = (jI p_animationBehavior)
    (SpriteIndexedAnimation__clinit)
    local this : i64 = (jnew (deref jcid_SpriteIndexedAnimation) (deref jsize_SpriteIndexedAnimation))
    (SpriteIndexedAnimation__init_4 (deref this) p_sprite p_image p_basicColorArray p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SpriteIndexedAnimation__m_getAnimationSize_0 i64 -> i64
fn SpriteIndexedAnimation__m_getAnimationSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getSize_0 this)
# jsig SpriteIndexedAnimation__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn SpriteIndexedAnimation__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    local l_index : i64 = 0:i64
    local jfirst_N73789 : bool = true
    loop ()
        if (not (deref jfirst_N73789))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73789 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (SpriteIndexedAnimation__uget_basicColorArray this))))))
            break;
        if (jt (jb ((deref l_basicColor) == (jr_aget (SpriteIndexedAnimation__uget_basicColorArray this) (deref l_index)))))
            (jm_setFrame_1__hI this (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SpriteIndexedAnimation__m_getBasicColorP_0 i64 -> i64
fn SpriteIndexedAnimation__m_getBasicColorP_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jr_alen (SpriteIndexedAnimation__uget_basicColorArray this)) < (jm_getFrame_0 this))))
        return (jr_aget (SpriteIndexedAnimation__uget_basicColorArray this) (jm_getFrame_0 this))
    else
        return (jgetf_WHITE (BasicColorFactory__s_getInstance_0))
# jsig SpriteIndexedAnimation__m_paintFrame_4__pOIII__xGraphics_int_int_int i64 i64 i64 i64 i64 -> i64
fn SpriteIndexedAnimation__m_paintFrame_4__pOIII__xGraphics_int_int_int (this p_graphics p_frame p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_frame = (jI p_frame)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_frame : i64 = p_frame
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_setFrame_1__hI this (deref l_frame))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPosition_2__hII (SpriteIndexedAnimation__uget_sprite this) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (SpriteIndexedAnimation__uget_sprite this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SpriteIndexedAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn SpriteIndexedAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_setPosition_2__hII (SpriteIndexedAnimation__uget_sprite this) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (SpriteIndexedAnimation__uget_sprite this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SpriteIndexedAnimation__m_paint_1__pO__xGraphics i64 i64 -> i64
fn SpriteIndexedAnimation__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paint_1__hO__xGraphics (SpriteIndexedAnimation__uget_sprite this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SpriteIndexedAnimation__m_nextFrame_0 i64 -> i64
fn SpriteIndexedAnimation__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    (jm_nextFrame_0 (SpriteIndexedAnimation__uget_sprite this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SpriteIndexedAnimation__m_previousFrame_0 i64 -> i64
fn SpriteIndexedAnimation__m_previousFrame_0 (this)
    returning i64
    let this = (jI this)
    (jm_prevFrame_0 (SpriteIndexedAnimation__uget_sprite this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SpriteIndexedAnimation__m_getSize_0 i64 -> i64
fn SpriteIndexedAnimation__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getRawFrameCount_0 (SpriteIndexedAnimation__uget_sprite this))
# jsig SpriteIndexedAnimation__m_setFrame_1__pI i64 i64 -> i64
fn SpriteIndexedAnimation__m_setFrame_1__pI (this p_frame)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    local l_frame : i64 = p_frame
    (jm_setFrame_1__hI (SpriteIndexedAnimation__uget_sprite this) (deref l_frame))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SpriteIndexedAnimation__m_getFrame_0 i64 -> i64
fn SpriteIndexedAnimation__m_getFrame_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getFrame_0 (SpriteIndexedAnimation__uget_sprite this))
# jsig SpriteIndexedAnimation__m_isLastFrame_0 i64 -> i64
fn SpriteIndexedAnimation__m_isLastFrame_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_getFrame_0 (SpriteIndexedAnimation__uget_sprite this)) == (ji ((jm_getSize_0 this) - 1:i64)))))
        return 1:i64
    else
        return 0:i64
# jsig SpriteIndexedAnimation__m_getLastFrame_0 i64 -> i64
fn SpriteIndexedAnimation__m_getLastFrame_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getSize_0 this)
# jsig SpriteIndexedAnimation__m_setSequence_1__pA__xintA i64 i64 -> i64
fn SpriteIndexedAnimation__m_setSequence_1__pA__xintA (this p_sequence)
    returning i64
    let this = (jI this)
    let p_sequence = (jI p_sequence)
    local l_sequence : i64 = p_sequence
    return 0:i64
# jsig SpriteIndexedAnimation__m_getSequence_0 i64 -> i64
fn SpriteIndexedAnimation__m_getSequence_0 (this)
    returning i64
    let this = (jI this)
    return (PrimitiveIntUtil__s_getArrayInstance_0)
# jsig SpriteIndexedAnimation__m_close_0 i64 -> i64
fn SpriteIndexedAnimation__m_close_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpriteIndexedAnimation__m_finalize_0 i64 -> i64
fn SpriteIndexedAnimation__m_finalize_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

