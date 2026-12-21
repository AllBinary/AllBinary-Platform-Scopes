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
# jpackage org.allbinary.animation.special
# jclass TitleAnimation extends SpecialAnimation
# jfield TitleAnimation systemWrapper deltaX deltaY deltaZ basicColorArray dxArray dyArray widthP animationInterfaceArray sizeP y lastFrameStartTime displayInfoSingleton CLEAR_COLOR
global TitleAnimation__sinit = 0:i64
# jsig TitleAnimation__clinit -> i64
fn TitleAnimation__clinit ()
    returning i64
    if ((deref TitleAnimation__sinit) != 0:i64)
        return 0:i64
    TitleAnimation__sinit = 1:i64
    (SpecialAnimation__clinit)
    return 0:i64
# jsig TitleAnimation__initFields i64 -> i64
fn TitleAnimation__initFields (this)
    returning i64
    let this = (jI this)
    (TitleAnimation__uset_systemWrapper this (ABSystemWrapper__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TitleAnimation__uset_displayInfoSingleton this (DisplayInfoSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TitleAnimation__uset_CLEAR_COLOR this (jgetf_CLEAR_COLOR (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TitleAnimation__s_createAnimation_6__pAAAAII i64 i64 i64 i64 i64 i64 -> i64
fn TitleAnimation__s_createAnimation_6__pAAAAII (p_animationInterfaceArray p_basicColorArray p_dxArray p_dyArray p_y p_width)
    returning i64
    let p_animationInterfaceArray = (jI p_animationInterfaceArray)
    let p_basicColorArray = (jI p_basicColorArray)
    let p_dxArray = (jI p_dxArray)
    let p_dyArray = (jI p_dyArray)
    let p_y = (jI p_y)
    let p_width = (jI p_width)
    (TitleAnimation__clinit)
    local l_animationInterfaceArray : i64 = p_animationInterfaceArray
    local l_basicColorArray : i64 = p_basicColorArray
    local l_dxArray : i64 = p_dxArray
    local l_dyArray : i64 = p_dyArray
    local l_y : i64 = p_y
    local l_width : i64 = p_width
    return (TitleAnimation__new_7 (deref l_animationInterfaceArray) (deref l_basicColorArray) (deref l_dxArray) (deref l_dyArray) (deref l_y) (deref l_width) (IndexedAnimationBehavior__new_2 1:i64 250:i64))
# jsig TitleAnimation__init_7 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn TitleAnimation__init_7 (this p_animationInterfaceArray p_basicColorArray p_dxArray p_dyArray p_y p_width p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_animationInterfaceArray = (jI p_animationInterfaceArray)
    let p_basicColorArray = (jI p_basicColorArray)
    let p_dxArray = (jI p_dxArray)
    let p_dyArray = (jI p_dyArray)
    let p_y = (jI p_y)
    let p_width = (jI p_width)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_animationInterfaceArray : i64 = p_animationInterfaceArray
    local l_basicColorArray : i64 = p_basicColorArray
    local l_dxArray : i64 = p_dxArray
    local l_dyArray : i64 = p_dyArray
    local l_y : i64 = p_y
    local l_width : i64 = p_width
    local l_animationBehavior : i64 = p_animationBehavior
    (SpecialAnimation__init_1 this (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TitleAnimation__initFields this)
    (TitleAnimation__uset_lastFrameStartTime this (jm_currentTimeMillis_0 (TitleAnimation__uget_systemWrapper this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TitleAnimation__uset_animationInterfaceArray this (deref l_animationInterfaceArray))
    (TitleAnimation__uset_sizeP this (jr_alen (TitleAnimation__uget_animationInterfaceArray this)))
    (TitleAnimation__uset_basicColorArray this (deref l_basicColorArray))
    (TitleAnimation__uset_dxArray this (deref l_dxArray))
    (TitleAnimation__uset_dyArray this (deref l_dyArray))
    (TitleAnimation__uset_y this (deref l_y))
    (TitleAnimation__uset_widthP this (deref l_width))
    (jm_reset_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TitleAnimation__new_7 i64 i64 i64 i64 i64 i64 i64 -> i64
fn TitleAnimation__new_7 (p_animationInterfaceArray p_basicColorArray p_dxArray p_dyArray p_y p_width p_animationBehavior)
    returning i64
    let p_animationInterfaceArray = (jI p_animationInterfaceArray)
    let p_basicColorArray = (jI p_basicColorArray)
    let p_dxArray = (jI p_dxArray)
    let p_dyArray = (jI p_dyArray)
    let p_y = (jI p_y)
    let p_width = (jI p_width)
    let p_animationBehavior = (jI p_animationBehavior)
    (TitleAnimation__clinit)
    local this : i64 = (jnew (deref jcid_TitleAnimation) (deref jsize_TitleAnimation))
    (TitleAnimation__init_7 (deref this) p_animationInterfaceArray p_basicColorArray p_dxArray p_dyArray p_y p_width p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TitleAnimation__m_nextFrame_0 i64 -> i64
fn TitleAnimation__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    local l_currentTime : i64 = (jm_currentTimeMillis_0 (TitleAnimation__uget_systemWrapper this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_totalTimeElapsed : i64 = (jlsub (deref l_currentTime) (TitleAnimation__uget_lastFrameStartTime this))
    local l_indexedAnimationBehavior : i64 = (jm_getAnimationBehavior_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_totalTimeElapsed) > (jgetf_frameDelayTime (deref l_indexedAnimationBehavior)))))
        (jm_previousFrame_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (TitleAnimation__uset_lastFrameStartTime this (deref l_currentTime))
        _;
    if (jt (jb ((jm_getFrame_0 (jr_aget (TitleAnimation__uget_animationInterfaceArray this) 0:i64)) == 0:i64)))
        (jsetf_loopIndex (deref l_indexedAnimationBehavior) (ji ((jgetf_loopIndex (deref l_indexedAnimationBehavior)) + 1:i64)))
        _;
    return 0:i64
# jsig TitleAnimation__m_isComplete_0 i64 -> i64
fn TitleAnimation__m_isComplete_0 (this)
    returning i64
    let this = (jI this)
    local l_indexedAnimationBehavior : i64 = (jm_getAnimationBehavior_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jt (jb ((jgetf_loopTotal (deref l_indexedAnimationBehavior)) == -1:i64))) or (jt (jb ((jgetf_loopIndex (deref l_indexedAnimationBehavior)) < (jgetf_loopTotal (deref l_indexedAnimationBehavior)))))))) or (jt (jb ((jm_getFrame_0 this) != 0:i64))))))
        return 0:i64
    else
        return 1:i64
# jsig TitleAnimation__m_setSequence_1__pA__xintA i64 i64 -> i64
fn TitleAnimation__m_setSequence_1__pA__xintA (this p_sequence)
    returning i64
    let this = (jI this)
    let p_sequence = (jI p_sequence)
    local l_sequence : i64 = p_sequence
    return 0:i64
# jsig TitleAnimation__m_getSequence_0 i64 -> i64
fn TitleAnimation__m_getSequence_0 (this)
    returning i64
    let this = (jI this)
    return (PrimitiveIntUtil__s_getArrayInstance_0)
# jsig TitleAnimation__m_getSize_0 i64 -> i64
fn TitleAnimation__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getSize_0 (jr_aget (TitleAnimation__uget_animationInterfaceArray this) 0:i64))
# jsig TitleAnimation__m_getFrame_0 i64 -> i64
fn TitleAnimation__m_getFrame_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getFrame_0 (jr_aget (TitleAnimation__uget_animationInterfaceArray this) 0:i64))
# jsig TitleAnimation__m_setFrame_1__pI i64 i64 -> i64
fn TitleAnimation__m_setFrame_1__pI (this p_frame)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    local l_frame : i64 = p_frame
    local l_index : i64 = 0:i64
    local jfirst_N71363 : bool = true
    loop ()
        if (not (deref jfirst_N71363))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71363 = false
        if (not (jt (jb ((deref l_index) < (TitleAnimation__uget_sizeP this)))))
            break;
        (jm_setFrame_1__hI (jr_aget (TitleAnimation__uget_animationInterfaceArray this) (deref l_index)) (deref l_frame))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TitleAnimation__m_setLastFrame_0 i64 -> i64
fn TitleAnimation__m_setLastFrame_0 (this)
    returning i64
    let this = (jI this)
    (jm_setFrame_1__hI this (ji ((jm_getSize_0 this) - 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TitleAnimation__m_reset_0 i64 -> i64
fn TitleAnimation__m_reset_0 (this)
    returning i64
    let this = (jI this)
    (jm_setLastFrame_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_indexedAnimationBehavior : i64 = (jm_getAnimationBehavior_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_reset_0 (deref l_indexedAnimationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TitleAnimation__m_previousFrame_0 i64 -> i64
fn TitleAnimation__m_previousFrame_0 (this)
    returning i64
    let this = (jI this)
    local l_index : i64 = 0:i64
    local jfirst_N71755 : bool = true
    loop ()
        if (not (deref jfirst_N71755))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71755 = false
        if (not (jt (jb ((deref l_index) < (TitleAnimation__uget_sizeP this)))))
            break;
        (jm_previousFrame_0 (jr_aget (TitleAnimation__uget_animationInterfaceArray this) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TitleAnimation__m_paintFrameXY_4__pOIII__xGraphics_int_int_int i64 i64 i64 i64 i64 -> i64
fn TitleAnimation__m_paintFrameXY_4__pOIII__xGraphics_int_int_int (this p_graphics p_frame p_x p_y)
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
    (jm_paintXY_3__hOII__xGraphics_int_int this (deref l_graphics) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TitleAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn TitleAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_ax p_ay)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_ax = (jI p_ax)
    let p_ay = (jI p_ay)
    local l_graphics : i64 = p_graphics
    local l_ax : i64 = p_ax
    local l_ay : i64 = p_ay
    local l_x : i64 = 0:i64
    if (jt (jb ((TitleAnimation__uget_widthP this) != (Integer__sget_MIN_VALUE))))
        l_x = (jidiv (ji ((jm_getLastWidth_0 (TitleAnimation__uget_displayInfoSingleton this)) - (TitleAnimation__uget_widthP this))) 2:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_deltaX : i64 = 0:i64
    local l_deltaY : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N72338 : bool = true
    loop ()
        if (not (deref jfirst_N72338))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72338 = false
        if (not (jt (jb ((deref l_index) < (TitleAnimation__uget_sizeP this)))))
            break;
        l_deltaX = (ji ((jr_aget (TitleAnimation__uget_dxArray this) (deref l_index)) + (deref l_x)))
        if ((deref jexc) != 0:i64)
            break;
        l_deltaY = (ji ((jr_aget (TitleAnimation__uget_dyArray this) (deref l_index)) + (TitleAnimation__uget_y this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jr_aget (TitleAnimation__uget_basicColorArray this) (deref l_index)) != (TitleAnimation__uget_CLEAR_COLOR this))))
            (jm_setBasicColorP_2__hOO (TitleAnimation__uget_basicSetColorUtil this) (deref l_graphics) (jr_aget (TitleAnimation__uget_basicColorArray this) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_paintXY_3__hOII__xGraphics_int_int (jr_aget (TitleAnimation__uget_animationInterfaceArray this) (deref l_index)) (deref l_graphics) (deref l_deltaX) (deref l_deltaY))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

