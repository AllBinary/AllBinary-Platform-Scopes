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
# jclass VectorExplosionGenerator extends Object
# jfield VectorExplosionGenerator RANDOM ROTATION vectorAnimationUtil randomRotationFactory
global VectorExplosionGenerator__sinit = 0:i64
global VectorExplosionGenerator__sv_instance = 0:i64
# jsig VectorExplosionGenerator__sget_instance -> i64
fn VectorExplosionGenerator__sget_instance ()
    returning i64
    (VectorExplosionGenerator__clinit)
    return (deref VectorExplosionGenerator__sv_instance)
# jsig VectorExplosionGenerator__sset_instance i64 -> i64
fn VectorExplosionGenerator__sset_instance (v)
    returning i64
    let v = (jI v)
    (VectorExplosionGenerator__clinit)
    VectorExplosionGenerator__sv_instance = v
    return v
# jsig VectorExplosionGenerator__clinit -> i64
fn VectorExplosionGenerator__clinit ()
    returning i64
    if ((deref VectorExplosionGenerator__sinit) != 0:i64)
        return 0:i64
    VectorExplosionGenerator__sinit = 1:i64
    (Object__clinit)
    VectorExplosionGenerator__sv_instance = (VectorExplosionGenerator__new_0)
    return 0:i64
# jsig VectorExplosionGenerator__initFields i64 -> i64
fn VectorExplosionGenerator__initFields (this)
    returning i64
    let this = (jI this)
    (VectorExplosionGenerator__uset_RANDOM this (VectorExplosionType__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorExplosionGenerator__uset_ROTATION this (VectorExplosionType__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorExplosionGenerator__uset_vectorAnimationUtil this (VectorAnimationUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorExplosionGenerator__uset_randomRotationFactory this (RandomRotationFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorExplosionGenerator__s_getInstance_0 -> i64
fn VectorExplosionGenerator__s_getInstance_0 ()
    returning i64
    (VectorExplosionGenerator__clinit)
    return (VectorExplosionGenerator__sget_instance)
# jsig VectorExplosionGenerator__init_0 i64 -> i64
fn VectorExplosionGenerator__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorExplosionGenerator__initFields this)
    return 0:i64
# jsig VectorExplosionGenerator__new_0 -> i64
fn VectorExplosionGenerator__new_0 ()
    returning i64
    (VectorExplosionGenerator__clinit)
    local this : i64 = (jnew (deref jcid_VectorExplosionGenerator) (deref jsize_VectorExplosionGenerator))
    (VectorExplosionGenerator__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig VectorExplosionGenerator__m_createList_3__pOIO__xBasicArrayList_int_VectorExplosionType i64 i64 i64 i64 -> i64
fn VectorExplosionGenerator__m_createList_3__pOIO__xBasicArrayList_int_VectorExplosionType (this p_list p_howMuch p_type)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    let p_howMuch = (jI p_howMuch)
    let p_type = (jI p_type)
    local l_list : i64 = p_list
    local l_howMuch : i64 = p_howMuch
    local l_type : i64 = p_type
    local l_point : i64 = 0:i64
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_points : i64 = (jr_newArray2 (deref l_size) 2:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N67412 : bool = true
    loop ()
        if (not (deref jfirst_N67412))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67412 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_point = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (jr_aget (deref l_points) (deref l_index)) 0:i64 (jm_getX_0 (deref l_point)))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (jr_aget (deref l_points) (deref l_index)) 1:i64 (jm_getY_0 (deref l_point)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_createListFromPoints_4__hOAIO__xBasicArrayList_intAA_int_VectorExplosionType this (deref l_list) (deref l_points) (deref l_howMuch) (deref l_type))
# jsig VectorExplosionGenerator__m_getInstance_3__pAIO__xintAA_int_VectorExplosionType i64 i64 i64 i64 -> i64
fn VectorExplosionGenerator__m_getInstance_3__pAIO__xintAA_int_VectorExplosionType (this p_points p_howMuch p_type)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    let p_howMuch = (jI p_howMuch)
    let p_type = (jI p_type)
    local l_points : i64 = p_points
    local l_howMuch : i64 = p_howMuch
    local l_type : i64 = p_type
    local l_pointsBasicArrayList : i64 = (jm_getInstanceStartFrame_4__hAIOZ__xintAA_int_VectorExplosionType_boolean this (deref l_points) (deref l_howMuch) (deref l_type) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_tempBasicArrayList : i64 = (jr_aget (jgetf_objectArray (deref l_pointsBasicArrayList)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_newPoints : i64 = (jm_toAnimationArrayFromListOfPointListWithPointsPerFrame_2__hOI__xBasicArrayList_int (VectorExplosionGenerator__uget_vectorAnimationUtil this) (deref l_pointsBasicArrayList) (jm_size_0 (deref l_tempBasicArrayList)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_newPoints)
# jsig VectorExplosionGenerator__m_getInstanceStartFrame_4__pAIOZ__xintAA_int_VectorExplosionType_boolean i64 i64 i64 i64 i64 -> i64
fn VectorExplosionGenerator__m_getInstanceStartFrame_4__pAIOZ__xintAA_int_VectorExplosionType_boolean (this p_points p_howMuch p_type p_startFrame)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    let p_howMuch = (jI p_howMuch)
    let p_type = (jI p_type)
    let p_startFrame = (jI p_startFrame)
    local l_points : i64 = p_points
    local l_howMuch : i64 = p_howMuch
    local l_type : i64 = p_type
    local l_startFrame : i64 = p_startFrame
    loop ()
        local l_pointsBasicArrayList : i64 = (BasicArrayListS__new_1 (deref l_howMuch))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO (deref l_pointsBasicArrayList) (jm_createPointsBasicArrayList_1__hA__xintAA this (deref l_points)))
        if ((deref jexc) != 0:i64)
            break;
        local l_frameIndex : i64 = 0:i64
        local l_tempBasicArrayList : i64 = 0:i64
        local l_pointBasicArrayList : i64 = 0:i64
        loop ()
            if (jt (jb ((deref l_frameIndex) < (deref l_howMuch))))
                l_tempBasicArrayList = (jr_aget (jgetf_objectArray (deref l_pointsBasicArrayList)) (deref l_frameIndex))
                if ((deref jexc) != 0:i64)
                    break;
                l_pointBasicArrayList = (jm_createListFromPoints_4__hOAIO__xBasicArrayList_intAA_int_VectorExplosionType this (deref l_tempBasicArrayList) (deref l_points) (deref l_howMuch) (deref l_type))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_add_1__hO__xBasicArrayList (deref l_pointsBasicArrayList) (deref l_pointBasicArrayList))
                if ((deref jexc) != 0:i64)
                    break;
                l_frameIndex = (ji ((deref l_frameIndex) + 1:i64))
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (deref l_startFrame)))
            (jm_removeAt_1__hI (deref l_pointsBasicArrayList) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_pointsBasicArrayList)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorExplosionGenerator__m_createListFromPoints_4__pOAIO__xBasicArrayList_intAA_int_VectorExplosionType i64 i64 i64 i64 i64 -> i64
fn VectorExplosionGenerator__m_createListFromPoints_4__pOAIO__xBasicArrayList_intAA_int_VectorExplosionType (this p_tempBasicArrayList p_points p_howMuch p_type)
    returning i64
    let this = (jI this)
    let p_tempBasicArrayList = (jI p_tempBasicArrayList)
    let p_points = (jI p_points)
    let p_howMuch = (jI p_howMuch)
    let p_type = (jI p_type)
    local l_tempBasicArrayList : i64 = p_tempBasicArrayList
    local l_points : i64 = p_points
    local l_howMuch : i64 = p_howMuch
    local l_type : i64 = p_type
    local l_index : i64 = 0:i64
    local l_pointBasicArrayList : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_sectionBasicArrayList : i64 = 0:i64
    loop ()
        if (jt (jb ((deref l_index) < (jr_alen (deref l_points)))))
            l_sectionBasicArrayList = (BasicArrayListD__new_0)
            if ((deref jexc) != 0:i64)
                break;
            loop ()
                if (jt (jb ((jr_aget (jr_aget (deref l_points) (deref l_index)) 0:i64) != 1000:i64)))
                    (jm_add_1__hU (deref l_sectionBasicArrayList) (jr_aget (jgetf_objectArray (deref l_tempBasicArrayList)) (deref l_index)))
                    if ((deref jexc) != 0:i64)
                        break;
                    l_index = (ji ((deref l_index) + 1:i64))
                    if (jt (jb ((deref l_index) >= (jr_alen (deref l_points)))))
                        break;
                    repeat;
                else
                    break;
            if ((deref jexc) != 0:i64)
                break;
            l_sectionBasicArrayList = (RandomTranslation__s_getInstance_2__hOI__xBasicArrayList_int (deref l_sectionBasicArrayList) (deref l_howMuch))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_type) == (VectorExplosionGenerator__uget_ROTATION this))))
                l_sectionBasicArrayList = (jm_getInstanceList_2__hOI__xBasicArrayList_int (VectorExplosionGenerator__uget_randomRotationFactory this) (deref l_sectionBasicArrayList) (deref l_howMuch))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            local l_size : i64 = (jm_size_0 (deref l_sectionBasicArrayList))
            if ((deref jexc) != 0:i64)
                break;
            local l_index2 : i64 = 0:i64
            local jfirst_N69374 : bool = true
            loop ()
                if (not (deref jfirst_N69374))
                    l_index2 = (ji ((deref l_index2) + 1:i64))
                    _;
                jfirst_N69374 = false
                if (not (jt (jb ((deref l_index2) < (deref l_size)))))
                    break;
                (jm_add_1__hU (deref l_pointBasicArrayList) (jr_aget (jgetf_objectArray (deref l_sectionBasicArrayList)) (deref l_index2)))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_index) >= (jr_alen (deref l_points)))))
                break;
            else
                if (jt (jb ((jr_aget (jr_aget (deref l_points) (deref l_index)) 0:i64) == 1000:i64)))
                    (jm_add_1__hU (deref l_pointBasicArrayList) (jr_aget (jgetf_objectArray (deref l_tempBasicArrayList)) (deref l_index)))
                    if ((deref jexc) != 0:i64)
                        break;
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                _;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_pointBasicArrayList)
# jsig VectorExplosionGenerator__m_createPointsBasicArrayList_1__pA__xintAA i64 i64 -> i64
fn VectorExplosionGenerator__m_createPointsBasicArrayList_1__pA__xintAA (this p_points)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    local l_points : i64 = p_points
    if (jt (jb ((jr_alen (deref l_points)) == 0:i64)))
        (jthrow (Exception__new_1 (jr_str "Not Points Provided")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_firstPointBasicArrayList : i64 = (BasicArrayListS__new_1 (jr_alen (deref l_points)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pointFactory : i64 = (PointFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70022 : bool = true
    loop ()
        if (not (deref jfirst_N70022))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70022 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_points))))))
            break;
        (jm_add_1__hU (deref l_firstPointBasicArrayList) (jm_createXY_2__hUU (deref l_pointFactory) (jr_aget (jr_aget (deref l_points) (deref l_index)) 0:i64) (jr_aget (jr_aget (deref l_points) (deref l_index)) 1:i64)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_firstPointBasicArrayList)

