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
# jpackage org.allbinary.animation
# jclass VectorAnimation extends IndexedAnimation implements VectorAnimationInterface
# jfield VectorAnimation currentPoints circularIndexUtil
global VectorAnimation__sinit = 0:i64
# jsig VectorAnimation__clinit -> i64
fn VectorAnimation__clinit ()
    returning i64
    if ((deref VectorAnimation__sinit) != 0:i64)
        return 0:i64
    VectorAnimation__sinit = 1:i64
    (IndexedAnimation__clinit)
    return 0:i64
# jsig VectorAnimation__initFields i64 -> i64
fn VectorAnimation__initFields (this)
    returning i64
    let this = (jI this)
    (VectorAnimation__uset_currentPoints this (jgetf_NULL_INT_ARRAY_ARRAY_ARRAY (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorAnimation__uset_circularIndexUtil this (CircularIndexUtil__s_createInstance_1__hI 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorAnimation__s_createVectorAnimation_3__pAOO i64 i64 i64 -> i64
fn VectorAnimation__s_createVectorAnimation_3__pAOO (p_currentPoints2 p_basicColor p_animationBehavior)
    returning i64
    let p_currentPoints2 = (jI p_currentPoints2)
    let p_basicColor = (jI p_basicColor)
    let p_animationBehavior = (jI p_animationBehavior)
    (VectorAnimation__clinit)
    local l_currentPoints2 : i64 = p_currentPoints2
    local l_basicColor : i64 = p_basicColor
    local l_animationBehavior : i64 = p_animationBehavior
    local l_currentPoints : i64 = (jr_newArray3 1:i64 (jr_alen (deref l_currentPoints2)) 2:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_currentPoints2))
    local l_index : i64 = 0:i64
    local jfirst_N69151 : bool = true
    loop ()
        if (not (deref jfirst_N69151))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69151 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jr_aset (jr_aget (jr_aget (deref l_currentPoints) 0:i64) (deref l_index)) 0:i64 (jr_aget (jr_aget (deref l_currentPoints2) (deref l_index)) 0:i64))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (jr_aget (jr_aget (deref l_currentPoints) 0:i64) (deref l_index)) 1:i64 (jr_aget (jr_aget (deref l_currentPoints2) (deref l_index)) 1:i64))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (VectorAnimation__new_3 (deref l_currentPoints) (deref l_basicColor) (deref l_animationBehavior))
# jsig VectorAnimation__init_3 i64 i64 i64 i64 -> i64
fn VectorAnimation__init_3 (this p_currentPoints p_basicColor p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_currentPoints = (jI p_currentPoints)
    let p_basicColor = (jI p_basicColor)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_currentPoints : i64 = p_currentPoints
    local l_basicColor : i64 = p_basicColor
    local l_animationBehavior : i64 = p_animationBehavior
    (IndexedAnimation__init_1 this (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorAnimation__initFields this)
    (jm_setPoints_1__hA__xintAAA this (deref l_currentPoints))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorAnimation__new_3 i64 i64 i64 -> i64
fn VectorAnimation__new_3 (p_currentPoints p_basicColor p_animationBehavior)
    returning i64
    let p_currentPoints = (jI p_currentPoints)
    let p_basicColor = (jI p_basicColor)
    let p_animationBehavior = (jI p_animationBehavior)
    (VectorAnimation__clinit)
    local this : i64 = (jnew (deref jcid_VectorAnimation) (deref jsize_VectorAnimation))
    (VectorAnimation__init_3 (deref this) p_currentPoints p_basicColor p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig VectorAnimation__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn VectorAnimation__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    local l_changed : i64 = 0:i64
    if (jt (jb ((jt (jb ((jm_getBasicColorP_0 this) == 0:i64))) or (jt (jb ((jm_intValue_0 (jm_getBasicColorP_0 this)) != (jm_intValue_0 (deref l_basicColor))))))))
        l_changed = 1:i64
        _;
    (IndexedAnimation__m_setBasicColorP_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_changed))
        (jm_updateModifiers_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig VectorAnimation__m_changeBasicColor_1__pO__xBasicColor i64 i64 -> i64
fn VectorAnimation__m_changeBasicColor_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    local l_changed : i64 = 0:i64
    if (jt (jb ((jt (jb ((jm_getChangeBasicColor_0 this) == 0:i64))) or (jt (jb ((jm_intValue_0 (jm_getChangeBasicColor_0 this)) != (jm_intValue_0 (deref l_basicColor))))))))
        l_changed = 1:i64
        _;
    (IndexedAnimation__m_changeBasicColor_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_changed))
        (jm_updateModifiers_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig VectorAnimation__m_setAlpha_1__pI i64 i64 -> i64
fn VectorAnimation__m_setAlpha_1__pI (this p_alpha)
    returning i64
    let this = (jI this)
    let p_alpha = (jI p_alpha)
    local l_alpha : i64 = p_alpha
    local l_changed : i64 = 0:i64
    if (jt (jb ((VectorAnimation__uget_alphaP this) != (deref l_alpha))))
        l_changed = 1:i64
        _;
    (IndexedAnimation__m_setAlpha_1__hI this (deref l_alpha))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_changed))
        (jm_updateModifiers_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig VectorAnimation__m_setScale_2__pDD i64 i64 i64 -> i64
fn VectorAnimation__m_setScale_2__pDD (this p_scaleX p_scaleY)
    returning i64
    let this = (jI this)
    let p_scaleX = (jI p_scaleX)
    let p_scaleY = (jI p_scaleY)
    local l_scaleX : i64 = p_scaleX
    local l_scaleY : i64 = p_scaleY
    return 0:i64
# jsig VectorAnimation__m_setMaxScale_2__pDD i64 i64 i64 -> i64
fn VectorAnimation__m_setMaxScale_2__pDD (this p_maxScaleX p_maxScaleY)
    returning i64
    let this = (jI this)
    let p_maxScaleX = (jI p_maxScaleX)
    let p_maxScaleY = (jI p_maxScaleY)
    local l_maxScaleX : i64 = p_maxScaleX
    local l_maxScaleY : i64 = p_maxScaleY
    return 0:i64
# jsig VectorAnimation__m_updateModifiers_0 i64 -> i64
fn VectorAnimation__m_updateModifiers_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig VectorAnimation__m_getAnimationSize_0 i64 -> i64
fn VectorAnimation__m_getAnimationSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getSize_0 this)
# jsig VectorAnimation__m_getSize_0 i64 -> i64
fn VectorAnimation__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return (jr_alen (VectorAnimation__uget_currentPoints this))
# jsig VectorAnimation__m_setSequence_1__pA__xintA i64 i64 -> i64
fn VectorAnimation__m_setSequence_1__pA__xintA (this p_sequence)
    returning i64
    let this = (jI this)
    let p_sequence = (jI p_sequence)
    local l_sequence : i64 = p_sequence
    return 0:i64
# jsig VectorAnimation__m_getSequence_0 i64 -> i64
fn VectorAnimation__m_getSequence_0 (this)
    returning i64
    let this = (jI this)
    return (PrimitiveIntUtil__s_getArrayInstance_0)
# jsig VectorAnimation__m_nextFrame_0 i64 -> i64
fn VectorAnimation__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    (jm_next_0 (VectorAnimation__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorAnimation__m_previousFrame_0 i64 -> i64
fn VectorAnimation__m_previousFrame_0 (this)
    returning i64
    let this = (jI this)
    (jm_previous_0 (VectorAnimation__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorAnimation__m_paintVectors_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn VectorAnimation__m_paintVectors_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    loop ()
        local l_nextPointX : i64 = 0:i64
        local l_nextPointY : i64 = 0:i64
        local l_nextPoint : i64 = 0:i64
        local l_point : i64 = 0:i64
        local l_currentPointsFrame : i64 = (jr_aget (VectorAnimation__uget_currentPoints this) (jm_getIndex_0 (VectorAnimation__uget_circularIndexUtil this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (deref l_currentPointsFrame))
        local l_index : i64 = (ji ((deref l_size) - 2:i64))
        loop ()
            if (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64)))
                l_nextPoint = (jr_aget (deref l_currentPointsFrame) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                l_point = (jr_aget (deref l_currentPointsFrame) (ji ((deref l_index) + 1:i64)))
                if ((deref jexc) != 0:i64)
                    break;
                l_nextPointX = (jr_aget (deref l_nextPoint) 0:i64)
                if ((deref jexc) != 0:i64)
                    break;
                l_nextPointY = (jr_aget (deref l_nextPoint) 1:i64)
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_nextPointX) != 1000:i64)))
                    (jm_drawLine_4__hIIII (deref l_graphics) (ji ((jr_aget (deref l_point) 0:i64) + (deref l_x))) (ji ((jr_aget (deref l_point) 1:i64) + (deref l_y))) (ji ((deref l_nextPointX) + (deref l_x))) (ji ((deref l_nextPointY) + (deref l_y))))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    l_index = (ji ((deref l_index) - 1:i64))
                    _;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (VectorAnimation__uget_logUtil this) (jgetf_EXCEPTION (VectorAnimation__uget_commonStrings this)) this (jr_str "paintVectors") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn VectorAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_setBasicColorP_2__hOU (VectorAnimation__uget_basicSetColorUtil this) (deref l_graphics) (VectorAnimation__uget_basicColor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paintVectors_3__hOII__xGraphics_int_int this (deref l_graphics) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorAnimation__m_getFrame_0 i64 -> i64
fn VectorAnimation__m_getFrame_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getIndex_0 (VectorAnimation__uget_circularIndexUtil this))
# jsig VectorAnimation__m_setFrame_1__pI i64 i64 -> i64
fn VectorAnimation__m_setFrame_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (jm_setIndex_1__hI (VectorAnimation__uget_circularIndexUtil this) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorAnimation__m_getPoints_1__pI i64 i64 -> i64
fn VectorAnimation__m_getPoints_1__pI (this p_frame)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    local l_frame : i64 = p_frame
    return (jr_aget (VectorAnimation__uget_currentPoints this) (deref l_frame))
# jsig VectorAnimation__m_setPoints_1__pA__xintAAA i64 i64 -> i64
fn VectorAnimation__m_setPoints_1__pA__xintAAA (this p_currentPoints)
    returning i64
    let this = (jI this)
    let p_currentPoints = (jI p_currentPoints)
    local l_currentPoints : i64 = p_currentPoints
    (VectorAnimation__uset_currentPoints this (deref l_currentPoints))
    (VectorAnimation__uset_circularIndexUtil this (CircularIndexUtil__s_createInstance_1__hI (jr_alen (deref l_currentPoints))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorAnimation__m_getBasicColorP_0 i64 -> i64
fn VectorAnimation__m_getBasicColorP_0 (this)
    returning i64
    let this = (jI this)
    return (IndexedAnimation__m_getBasicColorP_0 this)

