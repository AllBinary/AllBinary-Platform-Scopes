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
# jpackage org.allbinary.graphics.pipeline
# jclass BasicGraphicsPipeline extends Object
# jfield BasicGraphicsPipeline pointBasicArrayList noDecimalTrigTable
global BasicGraphicsPipeline__sinit = 0:i64
# jsig BasicGraphicsPipeline__clinit -> i64
fn BasicGraphicsPipeline__clinit ()
    returning i64
    if ((deref BasicGraphicsPipeline__sinit) != 0:i64)
        return 0:i64
    BasicGraphicsPipeline__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicGraphicsPipeline__initFields i64 -> i64
fn BasicGraphicsPipeline__initFields (this)
    returning i64
    let this = (jI this)
    (BasicGraphicsPipeline__uset_noDecimalTrigTable this (NoDecimalTrigTable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGraphicsPipeline__init_1 i64 i64 -> i64
fn BasicGraphicsPipeline__init_1 (this p_points)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    local l_points : i64 = p_points
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGraphicsPipeline__initFields this)
    (BasicGraphicsPipeline__uset_pointBasicArrayList this (deref l_points))
    return 0:i64
# jsig BasicGraphicsPipeline__new_1 i64 -> i64
fn BasicGraphicsPipeline__new_1 (p_points)
    returning i64
    let p_points = (jI p_points)
    (BasicGraphicsPipeline__clinit)
    local this : i64 = (jnew (deref jcid_BasicGraphicsPipeline) (deref jsize_BasicGraphicsPipeline))
    (BasicGraphicsPipeline__init_1 (deref this) p_points)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicGraphicsPipeline__m_setInitMatrix_1__pO__xBasicArrayList i64 i64 -> i64
fn BasicGraphicsPipeline__m_setInitMatrix_1__pO__xBasicArrayList (this p_points)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    local l_points : i64 = p_points
    (BasicGraphicsPipeline__uset_pointBasicArrayList this (deref l_points))
    return 0:i64
# jsig BasicGraphicsPipeline__m_createMatrix_0 i64 -> i64
fn BasicGraphicsPipeline__m_createMatrix_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicGraphicsPipeline__m_translate_2__pII i64 i64 i64 -> i64
fn BasicGraphicsPipeline__m_translate_2__pII (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_newBasicArrayList : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (BasicGraphicsPipeline__uget_pointBasicArrayList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pointFactory : i64 = (PointFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_secondPoint : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N67185 : bool = true
    loop ()
        if (not (deref jfirst_N67185))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67185 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_secondPoint = (jr_aget (jgetf_objectArray (BasicGraphicsPipeline__uget_pointBasicArrayList this)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getX_0 (deref l_secondPoint)) != 1000:i64)))
            (jm_add_1__hU (deref l_newBasicArrayList) (jm_createXY_2__hII (deref l_pointFactory) (ji ((jm_getX_0 (deref l_secondPoint)) + (deref l_x))) (ji ((jm_getY_0 (deref l_secondPoint)) + (deref l_y)))))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_add_1__hO__xGPoint (deref l_newBasicArrayList) (deref l_secondPoint))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGraphicsPipeline__uset_pointBasicArrayList this (deref l_newBasicArrayList))
    return 0:i64
# jsig BasicGraphicsPipeline__m_rotateToAngle_1__pO__xAngle i64 i64 -> i64
fn BasicGraphicsPipeline__m_rotateToAngle_1__pO__xAngle (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    (jm_rotate_1__hI this (jm_getValue_0 (deref l_angle)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGraphicsPipeline__m_rotate_1__pI i64 i64 -> i64
fn BasicGraphicsPipeline__m_rotate_1__pI (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    local l_newBasicArrayList : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_secondPoint : i64 = 0:i64
    local l_y : i64 = 0:i64
    local l_secondX : i64 = 0:i64
    local l_secondY : i64 = 0:i64
    local l_point : i64 = 0:i64
    local l_pointFactory : i64 = (PointFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (BasicGraphicsPipeline__uget_pointBasicArrayList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_sin : i64 = 0:i64
    local l_cos : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N68031 : bool = true
    loop ()
        if (not (deref jfirst_N68031))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68031 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_secondPoint = (jr_aget (jgetf_objectArray (BasicGraphicsPipeline__uget_pointBasicArrayList this)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getX_0 (deref l_secondPoint)) != 1000:i64)))
            l_sin = (jm_sin_1__hI (BasicGraphicsPipeline__uget_noDecimalTrigTable this) (deref l_angle))
            if ((deref jexc) != 0:i64)
                break;
            l_cos = (jm_cos_1__hI (BasicGraphicsPipeline__uget_noDecimalTrigTable this) (deref l_angle))
            if ((deref jexc) != 0:i64)
                break;
            l_y = (jlmul (jm_getY_0 (deref l_secondPoint)) (deref l_sin))
            if ((deref jexc) != 0:i64)
                break;
            l_secondX = (jlsub (jlmul (jm_getX_0 (deref l_secondPoint)) (deref l_cos)) (deref l_y))
            if ((deref jexc) != 0:i64)
                break;
            l_secondY = (jladd (jlmul (jm_getX_0 (deref l_secondPoint)) (deref l_sin)) (jlmul (jm_getY_0 (deref l_secondPoint)) (deref l_cos)))
            if ((deref jexc) != 0:i64)
                break;
            l_point = (jm_createXY_2__hII (deref l_pointFactory) (jidiv (ji (deref l_secondX)) 10000:i64) (jidiv (ji (deref l_secondY)) 10000:i64))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hO__xGPoint (deref l_newBasicArrayList) (deref l_point))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_add_1__hO__xGPoint (deref l_newBasicArrayList) (deref l_secondPoint))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGraphicsPipeline__uset_pointBasicArrayList this (deref l_newBasicArrayList))
    return 0:i64
# jsig BasicGraphicsPipeline__m_mirror_1__pI i64 i64 -> i64
fn BasicGraphicsPipeline__m_mirror_1__pI (this p_width)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    local l_width : i64 = p_width
    local l_pointFactory : i64 = (PointFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_halfWidth : i64 = (jishr (deref l_width) 1:i64)
    local l_newBasicArrayList : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_secondPoint : i64 = 0:i64
    local l_newX : i64 = 0:i64
    local l_point : i64 = 0:i64
    local l_size : i64 = (jm_size_0 (BasicGraphicsPipeline__uget_pointBasicArrayList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69012 : bool = true
    loop ()
        if (not (deref jfirst_N69012))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69012 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_secondPoint = (jr_aget (jgetf_objectArray (BasicGraphicsPipeline__uget_pointBasicArrayList this)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getX_0 (deref l_secondPoint)) != 1000:i64)))
            l_newX = 0:i64
            if (jt (jb ((jm_getX_0 (deref l_secondPoint)) > (deref l_halfWidth))))
                l_newX = (ji ((deref l_halfWidth) - (ji ((jm_getX_0 (deref l_secondPoint)) - (deref l_halfWidth)))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                l_newX = (ji ((deref l_halfWidth) + (ji ((deref l_halfWidth) - (jm_getX_0 (deref l_secondPoint))))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            l_point = (jm_createXY_2__hII (deref l_pointFactory) (deref l_newX) (jm_getY_0 (deref l_secondPoint)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hO__xGPoint (deref l_newBasicArrayList) (deref l_point))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_add_1__hO__xGPoint (deref l_newBasicArrayList) (deref l_secondPoint))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGraphicsPipeline__uset_pointBasicArrayList this (deref l_newBasicArrayList))
    return 0:i64
# jsig BasicGraphicsPipeline__m_getMatrix_0 i64 -> i64
fn BasicGraphicsPipeline__m_getMatrix_0 (this)
    returning i64
    let this = (jI this)
    return (BasicGraphicsPipeline__uget_pointBasicArrayList this)

