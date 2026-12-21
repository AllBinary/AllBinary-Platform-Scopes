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
# jclass VectorAnimationUtil extends Object
global VectorAnimationUtil__sinit = 0:i64
global VectorAnimationUtil__sv_instance = 0:i64
# jsig VectorAnimationUtil__sget_instance -> i64
fn VectorAnimationUtil__sget_instance ()
    returning i64
    (VectorAnimationUtil__clinit)
    return (deref VectorAnimationUtil__sv_instance)
# jsig VectorAnimationUtil__sset_instance i64 -> i64
fn VectorAnimationUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (VectorAnimationUtil__clinit)
    VectorAnimationUtil__sv_instance = v
    return v
# jsig VectorAnimationUtil__clinit -> i64
fn VectorAnimationUtil__clinit ()
    returning i64
    if ((deref VectorAnimationUtil__sinit) != 0:i64)
        return 0:i64
    VectorAnimationUtil__sinit = 1:i64
    (Object__clinit)
    VectorAnimationUtil__sv_instance = (VectorAnimationUtil__new_0)
    return 0:i64
# jsig VectorAnimationUtil__initFields i64 -> i64
fn VectorAnimationUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig VectorAnimationUtil__s_getInstance_0 -> i64
fn VectorAnimationUtil__s_getInstance_0 ()
    returning i64
    (VectorAnimationUtil__clinit)
    return (VectorAnimationUtil__sget_instance)
# jsig VectorAnimationUtil__init_0 i64 -> i64
fn VectorAnimationUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorAnimationUtil__initFields this)
    return 0:i64
# jsig VectorAnimationUtil__new_0 -> i64
fn VectorAnimationUtil__new_0 ()
    returning i64
    (VectorAnimationUtil__clinit)
    local this : i64 = (jnew (deref jcid_VectorAnimationUtil) (deref jsize_VectorAnimationUtil))
    (VectorAnimationUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig VectorAnimationUtil__m_toAnimationArrayFromListOfPointListWithPointsPerFrame_2__pOI__xBasicArrayList_int i64 i64 i64 -> i64
fn VectorAnimationUtil__m_toAnimationArrayFromListOfPointListWithPointsPerFrame_2__pOI__xBasicArrayList_int (this p_vector p_pointsPerFrame)
    returning i64
    let this = (jI this)
    let p_vector = (jI p_vector)
    let p_pointsPerFrame = (jI p_pointsPerFrame)
    local l_vector : i64 = p_vector
    local l_pointsPerFrame : i64 = p_pointsPerFrame
    local l_size : i64 = (jm_size_0 (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_points : i64 = (jr_newArray3 (deref l_size) (deref l_pointsPerFrame) 2:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nextBasicArrayList : i64 = 0:i64
    local l_framePoints : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N66680 : bool = true
    loop ()
        if (not (deref jfirst_N66680))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N66680 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_nextBasicArrayList = (jr_aget (jgetf_objectArray (deref l_vector)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_framePoints = (jm_toFrameArrayFromPointBasicArrayList_1__hO__xBasicArrayList this (deref l_nextBasicArrayList))
        if ((deref jexc) != 0:i64)
            break;
        local l_pointIndex : i64 = 0:i64
        local jfirst_N66784 : bool = true
        loop ()
            if (not (deref jfirst_N66784))
                l_pointIndex = (ji ((deref l_pointIndex) + 1:i64))
                _;
            jfirst_N66784 = false
            if (not (jt (jb ((deref l_pointIndex) < (jr_alen (deref l_framePoints))))))
                break;
            (jr_aset (jr_aget (jr_aget (deref l_points) (deref l_index)) (deref l_pointIndex)) 0:i64 (jr_aget (jr_aget (deref l_framePoints) (deref l_pointIndex)) 0:i64))
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (jr_aget (jr_aget (deref l_points) (deref l_index)) (deref l_pointIndex)) 1:i64 (jr_aget (jr_aget (deref l_framePoints) (deref l_pointIndex)) 1:i64))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_points)
# jsig VectorAnimationUtil__m_toAnimationArrayFromListOfPointList_1__pO__xBasicArrayList i64 i64 -> i64
fn VectorAnimationUtil__m_toAnimationArrayFromListOfPointList_1__pO__xBasicArrayList (this p_vector)
    returning i64
    let this = (jI this)
    let p_vector = (jI p_vector)
    local l_vector : i64 = p_vector
    local l_size : i64 = (jm_size_0 (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_points : i64 = (jr_newArray3 (deref l_size) 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nextBasicArrayList : i64 = 0:i64
    local l_framePoints : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N67376 : bool = true
    loop ()
        if (not (deref jfirst_N67376))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67376 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_nextBasicArrayList = (jr_aget (jgetf_objectArray (deref l_vector)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_framePoints = (jm_toFrameArrayFromPointBasicArrayList_1__hO__xBasicArrayList this (deref l_nextBasicArrayList))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_points) (deref l_index) (jr_newArray2 (jr_alen (deref l_framePoints)) 2:i64))
        if ((deref jexc) != 0:i64)
            break;
        local l_pointIndex : i64 = 0:i64
        local jfirst_N67548 : bool = true
        loop ()
            if (not (deref jfirst_N67548))
                l_pointIndex = (ji ((deref l_pointIndex) + 1:i64))
                _;
            jfirst_N67548 = false
            if (not (jt (jb ((deref l_pointIndex) < (jr_alen (deref l_framePoints))))))
                break;
            (jr_aset (jr_aget (jr_aget (deref l_points) (deref l_index)) (deref l_pointIndex)) 0:i64 (jr_aget (jr_aget (deref l_framePoints) (deref l_pointIndex)) 0:i64))
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (jr_aget (jr_aget (deref l_points) (deref l_index)) (deref l_pointIndex)) 1:i64 (jr_aget (jr_aget (deref l_framePoints) (deref l_pointIndex)) 1:i64))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_points)
# jsig VectorAnimationUtil__m_toFrameArrayFromPointBasicArrayList_1__pO__xBasicArrayList i64 i64 -> i64
fn VectorAnimationUtil__m_toFrameArrayFromPointBasicArrayList_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    local l_points : i64 = (jr_newArray2 (jm_size_0 (deref l_list)) 2:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N68045 : bool = true
    loop ()
        if (not (deref jfirst_N68045))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68045 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_nextPoint : i64 = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (jr_aget (deref l_points) (deref l_index)) 0:i64 (jm_getX_0 (deref l_nextPoint)))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (jr_aget (deref l_points) (deref l_index)) 1:i64 (jm_getY_0 (deref l_nextPoint)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_points)

