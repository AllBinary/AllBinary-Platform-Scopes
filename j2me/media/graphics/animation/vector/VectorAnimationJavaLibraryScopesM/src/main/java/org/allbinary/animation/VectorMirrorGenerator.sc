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
# jclass VectorMirrorGenerator extends Object
# jfield VectorMirrorGenerator logUtil vectorAnimationUtil
global VectorMirrorGenerator__sinit = 0:i64
global VectorMirrorGenerator__sv_instance = 0:i64
# jsig VectorMirrorGenerator__sget_instance -> i64
fn VectorMirrorGenerator__sget_instance ()
    returning i64
    (VectorMirrorGenerator__clinit)
    return (deref VectorMirrorGenerator__sv_instance)
# jsig VectorMirrorGenerator__sset_instance i64 -> i64
fn VectorMirrorGenerator__sset_instance (v)
    returning i64
    let v = (jI v)
    (VectorMirrorGenerator__clinit)
    VectorMirrorGenerator__sv_instance = v
    return v
# jsig VectorMirrorGenerator__clinit -> i64
fn VectorMirrorGenerator__clinit ()
    returning i64
    if ((deref VectorMirrorGenerator__sinit) != 0:i64)
        return 0:i64
    VectorMirrorGenerator__sinit = 1:i64
    (Object__clinit)
    VectorMirrorGenerator__sv_instance = (VectorMirrorGenerator__new_0)
    return 0:i64
# jsig VectorMirrorGenerator__initFields i64 -> i64
fn VectorMirrorGenerator__initFields (this)
    returning i64
    let this = (jI this)
    (VectorMirrorGenerator__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorMirrorGenerator__uset_vectorAnimationUtil this (VectorAnimationUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorMirrorGenerator__s_getInstance_0 -> i64
fn VectorMirrorGenerator__s_getInstance_0 ()
    returning i64
    (VectorMirrorGenerator__clinit)
    return (VectorMirrorGenerator__sget_instance)
# jsig VectorMirrorGenerator__init_0 i64 -> i64
fn VectorMirrorGenerator__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorMirrorGenerator__initFields this)
    return 0:i64
# jsig VectorMirrorGenerator__new_0 -> i64
fn VectorMirrorGenerator__new_0 ()
    returning i64
    (VectorMirrorGenerator__clinit)
    local this : i64 = (jnew (deref jcid_VectorMirrorGenerator) (deref jsize_VectorMirrorGenerator))
    (VectorMirrorGenerator__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig VectorMirrorGenerator__m_getInstance_2__pAI__xintAAA_int i64 i64 i64 -> i64
fn VectorMirrorGenerator__m_getInstance_2__pAI__xintAAA_int (this p_points p_width)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    let p_width = (jI p_width)
    local l_points : i64 = p_points
    local l_width : i64 = p_width
    loop ()
        local l_pointFactory : i64 = (PointFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_pointBasicArrayList : i64 = 0:i64
        local l_nextPoints : i64 = 0:i64
        local l_size2 : i64 = 0:i64
        local l_size : i64 = (jr_alen (deref l_points))
        local l_pointsBasicArrayList : i64 = (BasicArrayListS__new_1 (deref l_size))
        if ((deref jexc) != 0:i64)
            break;
        local l_frame : i64 = 0:i64
        local jfirst_N68710 : bool = true
        loop ()
            if (not (deref jfirst_N68710))
                l_frame = (ji ((deref l_frame) + 1:i64))
                _;
            jfirst_N68710 = false
            if (not (jt (jb ((deref l_frame) < (deref l_size)))))
                break;
            l_nextPoints = (jr_aget (deref l_points) (deref l_frame))
            if ((deref jexc) != 0:i64)
                break;
            l_size2 = (jr_alen (deref l_nextPoints))
            l_pointBasicArrayList = (BasicArrayListS__new_1 (deref l_size2))
            if ((deref jexc) != 0:i64)
                break;
            local l_index : i64 = 0:i64
            local jfirst_N68828 : bool = true
            loop ()
                if (not (deref jfirst_N68828))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N68828 = false
                if (not (jt (jb ((deref l_index) < (deref l_size2)))))
                    break;
                (jm_add_1__hU (deref l_pointBasicArrayList) (jm_createXY_2__hUU (deref l_pointFactory) (jr_aget (jr_aget (deref l_nextPoints) (deref l_index)) 0:i64) (jr_aget (jr_aget (deref l_nextPoints) (deref l_index)) 1:i64)))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hO__xBasicArrayList (deref l_pointsBasicArrayList) (deref l_pointBasicArrayList))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N69097 : bool = true
        loop ()
            if (not (deref jfirst_N69097))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N69097 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_points))))))
                break;
            (jm_add_1__hU (deref l_pointsBasicArrayList) (jm_getInstance_2__hOI__xBasicArrayList_int this (jr_aget (jgetf_objectArray (deref l_pointsBasicArrayList)) (deref l_index)) (deref l_width)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        local l_newPoints : i64 = (jm_toAnimationArrayFromListOfPointList_1__hO__xBasicArrayList (VectorMirrorGenerator__uget_vectorAnimationUtil this) (deref l_pointsBasicArrayList))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_newPoints)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (VectorMirrorGenerator__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_GET_INSTANCE (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jgetf_NULL_INT_ARRAY_ARRAY_ARRAY (NullUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorMirrorGenerator__m_getInstance_2__pOI__xBasicArrayList_int i64 i64 i64 -> i64
fn VectorMirrorGenerator__m_getInstance_2__pOI__xBasicArrayList_int (this p_pointBasicArrayList p_width)
    returning i64
    let this = (jI this)
    let p_pointBasicArrayList = (jI p_pointBasicArrayList)
    let p_width = (jI p_width)
    local l_pointBasicArrayList : i64 = p_pointBasicArrayList
    local l_width : i64 = p_width
    local l_graphicsPipe : i64 = (BasicGraphicsPipeline__new_1 (deref l_pointBasicArrayList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_createMatrix_0 (deref l_graphicsPipe))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_mirror_1__hI (deref l_graphicsPipe) (deref l_width))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getMatrix_0 (deref l_graphicsPipe))

