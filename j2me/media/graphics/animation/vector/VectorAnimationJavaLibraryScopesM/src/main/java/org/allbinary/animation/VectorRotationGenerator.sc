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
# jclass VectorRotationGenerator extends Object
# jfield VectorRotationGenerator logUtil vectorAnimationUtil angleFactory
global VectorRotationGenerator__sinit = 0:i64
global VectorRotationGenerator__sv_instance = 0:i64
# jsig VectorRotationGenerator__sget_instance -> i64
fn VectorRotationGenerator__sget_instance ()
    returning i64
    (VectorRotationGenerator__clinit)
    return (deref VectorRotationGenerator__sv_instance)
# jsig VectorRotationGenerator__sset_instance i64 -> i64
fn VectorRotationGenerator__sset_instance (v)
    returning i64
    let v = (jI v)
    (VectorRotationGenerator__clinit)
    VectorRotationGenerator__sv_instance = v
    return v
# jsig VectorRotationGenerator__clinit -> i64
fn VectorRotationGenerator__clinit ()
    returning i64
    if ((deref VectorRotationGenerator__sinit) != 0:i64)
        return 0:i64
    VectorRotationGenerator__sinit = 1:i64
    (Object__clinit)
    VectorRotationGenerator__sv_instance = (VectorRotationGenerator__new_0)
    return 0:i64
# jsig VectorRotationGenerator__initFields i64 -> i64
fn VectorRotationGenerator__initFields (this)
    returning i64
    let this = (jI this)
    (VectorRotationGenerator__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorRotationGenerator__uset_vectorAnimationUtil this (VectorAnimationUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorRotationGenerator__uset_angleFactory this (AngleFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorRotationGenerator__s_getInstance_0 -> i64
fn VectorRotationGenerator__s_getInstance_0 ()
    returning i64
    (VectorRotationGenerator__clinit)
    return (VectorRotationGenerator__sget_instance)
# jsig VectorRotationGenerator__init_0 i64 -> i64
fn VectorRotationGenerator__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorRotationGenerator__initFields this)
    return 0:i64
# jsig VectorRotationGenerator__new_0 -> i64
fn VectorRotationGenerator__new_0 ()
    returning i64
    (VectorRotationGenerator__clinit)
    local this : i64 = (jnew (deref jcid_VectorRotationGenerator) (deref jsize_VectorRotationGenerator))
    (VectorRotationGenerator__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig VectorRotationGenerator__m_getInstance_1__pO__xVectorInfo i64 i64 -> i64
fn VectorRotationGenerator__m_getInstance_1__pO__xVectorInfo (this p_vectorRotationInfo)
    returning i64
    let this = (jI this)
    let p_vectorRotationInfo = (jI p_vectorRotationInfo)
    local l_vectorRotationInfo : i64 = p_vectorRotationInfo
    return (jm_getInstanceFrames_4__hIIUI this (jm_getWidth_0 (deref l_vectorRotationInfo)) (jm_getHeight_0 (deref l_vectorRotationInfo)) (jm_getPoints_0 (deref l_vectorRotationInfo)) (jm_getTotalFrames_0 (deref l_vectorRotationInfo)))
# jsig VectorRotationGenerator__m_getInstanceFrames_4__pIIAI__xint_int_intAA_int i64 i64 i64 i64 i64 -> i64
fn VectorRotationGenerator__m_getInstanceFrames_4__pIIAI__xint_int_intAA_int (this p_width p_height p_points p_frames)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_points = (jI p_points)
    let p_frames = (jI p_frames)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_points : i64 = p_points
    local l_frames : i64 = p_frames
    loop ()
        local l_totalAngle : i64 = (jgetf_TOTAL_ANGLE (VectorRotationGenerator__uget_angleFactory this))
        local l_angleIncrement : i64 = (jidiv (deref l_totalAngle) (deref l_frames))
        local l_pointsBasicArrayList : i64 = (BasicArrayListS__new_1 (jidiv (deref l_totalAngle) (deref l_angleIncrement)))
        if ((deref jexc) != 0:i64)
            break;
        local l_pointBasicArrayList : i64 = (BasicArrayListS__new_1 (jr_alen (deref l_points)))
        if ((deref jexc) != 0:i64)
            break;
        local l_pointFactory : i64 = (PointFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (deref l_points))
        local l_index : i64 = 0:i64
        local jfirst_N69311 : bool = true
        loop ()
            if (not (deref jfirst_N69311))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N69311 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            (jm_add_1__hU (deref l_pointBasicArrayList) (jm_createXY_2__hUU (deref l_pointFactory) (jr_aget (jr_aget (deref l_points) (deref l_index)) 0:i64) (jr_aget (jr_aget (deref l_points) (deref l_index)) 1:i64)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        loop ()
            if (jt (jb ((deref l_index) < (deref l_totalAngle))))
                (jm_add_1__hO (deref l_pointsBasicArrayList) (jm_getListAtAngle_4__hIIOU this (deref l_width) (deref l_height) (deref l_pointBasicArrayList) (jm_getAt_1__hI (VectorRotationGenerator__uget_angleFactory this) (deref l_index))))
                if ((deref jexc) != 0:i64)
                    break;
                l_index = (ji ((deref l_index) + (deref l_angleIncrement)))
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        local l_newPoints : i64 = (jm_toAnimationArrayFromListOfPointListWithPointsPerFrame_2__hOI__xBasicArrayList_int (VectorRotationGenerator__uget_vectorAnimationUtil this) (deref l_pointsBasicArrayList) (jm_size_0 (deref l_pointBasicArrayList)))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_newPoints)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (VectorRotationGenerator__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_GET_INSTANCE (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jgetf_NULL_INT_ARRAY_ARRAY_ARRAY (NullUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorRotationGenerator__m_getListAtAngle_4__pIIOO__xint_int_BasicArrayList_Angle i64 i64 i64 i64 i64 -> i64
fn VectorRotationGenerator__m_getListAtAngle_4__pIIOO__xint_int_BasicArrayList_Angle (this p_width p_height p_pointBasicArrayList p_angle)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_pointBasicArrayList = (jI p_pointBasicArrayList)
    let p_angle = (jI p_angle)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_pointBasicArrayList : i64 = p_pointBasicArrayList
    local l_angle : i64 = p_angle
    local l_graphicsPipe : i64 = (BasicGraphicsPipeline__new_1 (deref l_pointBasicArrayList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_createMatrix_0 (deref l_graphicsPipe))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_translate_2__hII (deref l_graphicsPipe) (ji (0:i64 - (jishr (deref l_width) 1:i64))) (ji (0:i64 - (jishr (deref l_height) 1:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_rotateToAngle_1__hO__xAngle (deref l_graphicsPipe) (deref l_angle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_translate_2__hII (deref l_graphicsPipe) (jishr (deref l_width) 1:i64) (jishr (deref l_height) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getMatrix_0 (deref l_graphicsPipe))

