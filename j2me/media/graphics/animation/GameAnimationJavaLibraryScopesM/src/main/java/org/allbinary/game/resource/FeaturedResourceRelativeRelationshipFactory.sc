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
# jpackage org.allbinary.game.resource
# jclass FeaturedResourceRelativeRelationshipFactory extends FeaturedResourceFactory
# jfield FeaturedResourceRelativeRelationshipFactory basicArrayListUtil
global FeaturedResourceRelativeRelationshipFactory__sinit = 0:i64
global FeaturedResourceRelativeRelationshipFactory__sv_INSTANCE = 0:i64
# jsig FeaturedResourceRelativeRelationshipFactory__sget_INSTANCE -> i64
fn FeaturedResourceRelativeRelationshipFactory__sget_INSTANCE ()
    returning i64
    (FeaturedResourceRelativeRelationshipFactory__clinit)
    return (deref FeaturedResourceRelativeRelationshipFactory__sv_INSTANCE)
# jsig FeaturedResourceRelativeRelationshipFactory__sset_INSTANCE i64 -> i64
fn FeaturedResourceRelativeRelationshipFactory__sset_INSTANCE (v)
    returning i64
    let v = (jI v)
    (FeaturedResourceRelativeRelationshipFactory__clinit)
    FeaturedResourceRelativeRelationshipFactory__sv_INSTANCE = v
    return v
# jsig FeaturedResourceRelativeRelationshipFactory__clinit -> i64
fn FeaturedResourceRelativeRelationshipFactory__clinit ()
    returning i64
    if ((deref FeaturedResourceRelativeRelationshipFactory__sinit) != 0:i64)
        return 0:i64
    FeaturedResourceRelativeRelationshipFactory__sinit = 1:i64
    (FeaturedResourceFactory__clinit)
    FeaturedResourceRelativeRelationshipFactory__sv_INSTANCE = (FeaturedResourceRelativeRelationshipFactory__new_0)
    return 0:i64
# jsig FeaturedResourceRelativeRelationshipFactory__initFields i64 -> i64
fn FeaturedResourceRelativeRelationshipFactory__initFields (this)
    returning i64
    let this = (jI this)
    (FeaturedResourceRelativeRelationshipFactory__uset_basicArrayListUtil this (BasicArrayListUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FeaturedResourceRelativeRelationshipFactory__init_0 i64 -> i64
fn FeaturedResourceRelativeRelationshipFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (FeaturedResourceFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FeaturedResourceRelativeRelationshipFactory__initFields this)
    return 0:i64
# jsig FeaturedResourceRelativeRelationshipFactory__new_0 -> i64
fn FeaturedResourceRelativeRelationshipFactory__new_0 ()
    returning i64
    (FeaturedResourceRelativeRelationshipFactory__clinit)
    local this : i64 = (jnew (deref jcid_FeaturedResourceRelativeRelationshipFactory) (deref jsize_FeaturedResourceRelativeRelationshipFactory))
    (FeaturedResourceRelativeRelationshipFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FeaturedResourceRelativeRelationshipFactory__s_getInstance_0 -> i64
fn FeaturedResourceRelativeRelationshipFactory__s_getInstance_0 ()
    returning i64
    (FeaturedResourceRelativeRelationshipFactory__clinit)
    return (FeaturedResourceRelativeRelationshipFactory__sget_INSTANCE)
# jsig FeaturedResourceRelativeRelationshipFactory__m_getRelativeRelationshipList_2__pSO__xString_AllBinaryLayer i64 i64 i64 -> i64
fn FeaturedResourceRelativeRelationshipFactory__m_getRelativeRelationshipList_2__pSO__xString_AllBinaryLayer (this p_resource p_layer)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    let p_layer = (jI p_layer)
    local l_resource : i64 = p_resource
    local l_layer : i64 = p_layer
    local l_featureReleaseList : i64 = (jm_getList_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (jm_getList_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69865 : bool = true
    loop ()
        if (not (deref jfirst_N69865))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69865 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_featureInterface : i64 = (jr_aget (jgetf_objectArray (deref l_featureReleaseList)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isFeature_0 (deref l_featureInterface)))
            local l_list : i64 = (jm_getResourceRelativeRelationshipList_1__hS (deref l_featureInterface) (deref l_resource))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_list) != (jm_getImmutableInstance_0 (FeaturedResourceRelativeRelationshipFactory__uget_basicArrayListUtil this)))))
                return (jm_duplicate_2__hOO__xBasicArrayList_AllBinaryLayer this (deref l_list) (deref l_layer))
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jthrow (Exception__new_1 (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Not available for current feature selection or Resource: ")) (deref l_resource)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FeaturedResourceRelativeRelationshipFactory__m_duplicate_2__pOO__xBasicArrayList_AllBinaryLayer i64 i64 i64 -> i64
fn FeaturedResourceRelativeRelationshipFactory__m_duplicate_2__pOO__xBasicArrayList_AllBinaryLayer (this p_list p_layer)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    let p_layer = (jI p_layer)
    local l_list : i64 = p_list
    local l_layer : i64 = p_layer
    local l_pointFactory : i64 = (PointFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_newList : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70457 : bool = true
    loop ()
        if (not (deref jfirst_N70457))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70457 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_relativeRelationship : i64 = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xRelativeLayerRelationship (deref l_newList) (RelativeLayerRelationship__new_3 (deref l_layer) (jm_createXY_2__hII (deref l_pointFactory) (jm_getX_0 (deref l_relativeRelationship)) (jm_getY_0 (deref l_relativeRelationship))) (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_newList)

