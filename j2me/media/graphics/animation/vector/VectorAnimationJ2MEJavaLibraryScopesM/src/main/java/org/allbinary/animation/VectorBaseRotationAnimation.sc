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
# jclass VectorBaseRotationAnimation extends RotationAnimation implements VectorAnimationInterface
# jfield VectorBaseRotationAnimation currentPoints
global VectorBaseRotationAnimation__sinit = 0:i64
# jsig VectorBaseRotationAnimation__clinit -> i64
fn VectorBaseRotationAnimation__clinit ()
    returning i64
    if ((deref VectorBaseRotationAnimation__sinit) != 0:i64)
        return 0:i64
    VectorBaseRotationAnimation__sinit = 1:i64
    (RotationAnimation__clinit)
    return 0:i64
# jsig VectorBaseRotationAnimation__initFields i64 -> i64
fn VectorBaseRotationAnimation__initFields (this)
    returning i64
    let this = (jI this)
    (VectorBaseRotationAnimation__uset_currentPoints this (jgetf_NULL_INT_ARRAY_ARRAY_ARRAY (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorBaseRotationAnimation__init_4 i64 i64 i64 i64 i64 -> i64
fn VectorBaseRotationAnimation__init_4 (this p_angleInfo p_currentPoints p_basicColor p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_angleInfo = (jI p_angleInfo)
    let p_currentPoints = (jI p_currentPoints)
    let p_basicColor = (jI p_basicColor)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_angleInfo : i64 = p_angleInfo
    local l_currentPoints : i64 = p_currentPoints
    local l_basicColor : i64 = p_basicColor
    local l_animationBehavior : i64 = p_animationBehavior
    (RotationAnimation__init_3 this (deref l_angleInfo) (CircularIndexUtil__s_createInstance_1__hI (jidiv 360:i64 (jm_getAngleIncrement_0 (jm_getAngleIncrementInfo_0 (deref l_angleInfo))))) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorBaseRotationAnimation__initFields this)
    (jm_setPoints_1__hA__xintAAA this (deref l_currentPoints))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorBaseRotationAnimation__new_4 i64 i64 i64 i64 -> i64
fn VectorBaseRotationAnimation__new_4 (p_angleInfo p_currentPoints p_basicColor p_animationBehavior)
    returning i64
    let p_angleInfo = (jI p_angleInfo)
    let p_currentPoints = (jI p_currentPoints)
    let p_basicColor = (jI p_basicColor)
    let p_animationBehavior = (jI p_animationBehavior)
    (VectorBaseRotationAnimation__clinit)
    local this : i64 = (jnew (deref jcid_VectorBaseRotationAnimation) (deref jsize_VectorBaseRotationAnimation))
    (VectorBaseRotationAnimation__init_4 (deref this) p_angleInfo p_currentPoints p_basicColor p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig VectorBaseRotationAnimation__m_getAnimationSize_0 i64 -> i64
fn VectorBaseRotationAnimation__m_getAnimationSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getSize_0 this)
# jsig VectorBaseRotationAnimation__m_getFrame_0 i64 -> i64
fn VectorBaseRotationAnimation__m_getFrame_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getIndex_0 (VectorBaseRotationAnimation__uget_circularIndexUtil this))
# jsig VectorBaseRotationAnimation__m_setFrame_1__pI i64 i64 -> i64
fn VectorBaseRotationAnimation__m_setFrame_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (jm_setIndex_1__hI (VectorBaseRotationAnimation__uget_circularIndexUtil this) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorBaseRotationAnimation__m_nextFrame_0 i64 -> i64
fn VectorBaseRotationAnimation__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    (jm_next_0 (VectorBaseRotationAnimation__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorBaseRotationAnimation__m_previousFrame_0 i64 -> i64
fn VectorBaseRotationAnimation__m_previousFrame_0 (this)
    returning i64
    let this = (jI this)
    (jm_previous_0 (VectorBaseRotationAnimation__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorBaseRotationAnimation__m_getSize_0 i64 -> i64
fn VectorBaseRotationAnimation__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return (jr_alen (VectorBaseRotationAnimation__uget_currentPoints this))
# jsig VectorBaseRotationAnimation__m_setSequence_1__pA__xintA i64 i64 -> i64
fn VectorBaseRotationAnimation__m_setSequence_1__pA__xintA (this p_sequence)
    returning i64
    let this = (jI this)
    let p_sequence = (jI p_sequence)
    local l_sequence : i64 = p_sequence
    return 0:i64
# jsig VectorBaseRotationAnimation__m_getSequence_0 i64 -> i64
fn VectorBaseRotationAnimation__m_getSequence_0 (this)
    returning i64
    let this = (jI this)
    return (PrimitiveIntUtil__s_getArrayInstance_0)
# jsig VectorBaseRotationAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn VectorBaseRotationAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_setBasicColorP_2__hOU (VectorBaseRotationAnimation__uget_basicSetColorUtil this) (deref l_graphics) (VectorBaseRotationAnimation__uget_basicColor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_nextPointX : i64 = 0:i64
        local l_nextPointY : i64 = 0:i64
        local l_nextPoint : i64 = 0:i64
        local l_point : i64 = 0:i64
        local l_currentPointsFrame : i64 = (jr_aget (VectorBaseRotationAnimation__uget_currentPoints this) (jm_getIndex_0 (VectorBaseRotationAnimation__uget_circularIndexUtil this)))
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
        (jm_put_4__hSOSU (VectorBaseRotationAnimation__uget_logUtil this) (jgetf_EXCEPTION (VectorBaseRotationAnimation__uget_commonStrings this)) this (jr_str "paintVectors") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorBaseRotationAnimation__m_getPoints_1__pI i64 i64 -> i64
fn VectorBaseRotationAnimation__m_getPoints_1__pI (this p_frame)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    local l_frame : i64 = p_frame
    return (jr_aget (VectorBaseRotationAnimation__uget_currentPoints this) (deref l_frame))
# jsig VectorBaseRotationAnimation__m_setPoints_1__pA__xintAAA i64 i64 -> i64
fn VectorBaseRotationAnimation__m_setPoints_1__pA__xintAAA (this p_currentPoints)
    returning i64
    let this = (jI this)
    let p_currentPoints = (jI p_currentPoints)
    local l_currentPoints : i64 = p_currentPoints
    (VectorBaseRotationAnimation__uset_currentPoints this (deref l_currentPoints))
    (VectorBaseRotationAnimation__uset_circularIndexUtil this (CircularIndexUtil__s_createInstance_1__hI (jr_alen (VectorBaseRotationAnimation__uget_currentPoints this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorBaseRotationAnimation__m_getBasicColorP_0 i64 -> i64
fn VectorBaseRotationAnimation__m_getBasicColorP_0 (this)
    returning i64
    let this = (jI this)
    return (RotationAnimation__m_getBasicColorP_0 this)
# jsig VectorBaseRotationAnimation__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn VectorBaseRotationAnimation__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (RotationAnimation__m_setBasicColorP_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

