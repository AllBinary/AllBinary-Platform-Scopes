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
# jclass GraphicsPipeline extends BasicGraphicsPipeline
global GraphicsPipeline__sinit = 0:i64
# jsig GraphicsPipeline__clinit -> i64
fn GraphicsPipeline__clinit ()
    returning i64
    if ((deref GraphicsPipeline__sinit) != 0:i64)
        return 0:i64
    GraphicsPipeline__sinit = 1:i64
    (BasicGraphicsPipeline__clinit)
    return 0:i64
# jsig GraphicsPipeline__initFields i64 -> i64
fn GraphicsPipeline__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GraphicsPipeline__init_1 i64 i64 -> i64
fn GraphicsPipeline__init_1 (this p_points)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    local l_points : i64 = p_points
    (BasicGraphicsPipeline__init_1 this (deref l_points))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GraphicsPipeline__initFields this)
    return 0:i64
# jsig GraphicsPipeline__new_1 i64 -> i64
fn GraphicsPipeline__new_1 (p_points)
    returning i64
    let p_points = (jI p_points)
    (GraphicsPipeline__clinit)
    local this : i64 = (jnew (deref jcid_GraphicsPipeline) (deref jsize_GraphicsPipeline))
    (GraphicsPipeline__init_1 (deref this) p_points)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GraphicsPipeline__m_rotateTheta_1__pD i64 i64 -> i64
fn GraphicsPipeline__m_rotateTheta_1__pD (this p_aTheta)
    returning i64
    let this = (jI this)
    let p_aTheta = (jI p_aTheta)
    local l_aTheta : i64 = p_aTheta
    local l_newVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (GraphicsPipeline__uget_pointBasicArrayList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N67010 : bool = true
    loop ()
        if (not (deref jfirst_N67010))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67010 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_secondPoint : i64 = (jm_get_1__hI (GraphicsPipeline__uget_pointBasicArrayList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_secondX : i64 = (jd ((jf (jd ((jf (jl2d (jm_getX_0 (deref l_secondPoint)))) * (jf (Math__s_cos_1 (deref l_aTheta)))))) - (jf (jd ((jf (jl2d (jm_getY_0 (deref l_secondPoint)))) * (jf (Math__s_sin_1 (deref l_aTheta))))))))
        if ((deref jexc) != 0:i64)
            break;
        local l_secondY : i64 = (jd ((jf (jd ((jf (jl2d (jm_getX_0 (deref l_secondPoint)))) * (jf (Math__s_sin_1 (deref l_aTheta)))))) + (jf (jd ((jf (jl2d (jm_getY_0 (deref l_secondPoint)))) * (jf (Math__s_cos_1 (deref l_aTheta))))))))
        if ((deref jexc) != 0:i64)
            break;
        local l_point : i64 = (jm_createXY_2__hII (PointFactory__s_getInstance_0) (jr_d2i (deref l_secondX)) (jr_d2i (deref l_secondY)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xGPoint (deref l_newVector) (deref l_point))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GraphicsPipeline__uset_pointBasicArrayList this (deref l_newVector))
    return 0:i64

