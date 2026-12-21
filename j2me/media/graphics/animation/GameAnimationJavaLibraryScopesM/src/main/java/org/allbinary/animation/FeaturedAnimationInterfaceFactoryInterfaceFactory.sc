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
# jclass FeaturedAnimationInterfaceFactoryInterfaceFactory extends FeaturedResourceFactory
global FeaturedAnimationInterfaceFactoryInterfaceFactory__sinit = 0:i64
global FeaturedAnimationInterfaceFactoryInterfaceFactory__sv_INSTANCE = 0:i64
# jsig FeaturedAnimationInterfaceFactoryInterfaceFactory__sget_INSTANCE -> i64
fn FeaturedAnimationInterfaceFactoryInterfaceFactory__sget_INSTANCE ()
    returning i64
    (FeaturedAnimationInterfaceFactoryInterfaceFactory__clinit)
    return (deref FeaturedAnimationInterfaceFactoryInterfaceFactory__sv_INSTANCE)
# jsig FeaturedAnimationInterfaceFactoryInterfaceFactory__sset_INSTANCE i64 -> i64
fn FeaturedAnimationInterfaceFactoryInterfaceFactory__sset_INSTANCE (v)
    returning i64
    let v = (jI v)
    (FeaturedAnimationInterfaceFactoryInterfaceFactory__clinit)
    FeaturedAnimationInterfaceFactoryInterfaceFactory__sv_INSTANCE = v
    return v
# jsig FeaturedAnimationInterfaceFactoryInterfaceFactory__clinit -> i64
fn FeaturedAnimationInterfaceFactoryInterfaceFactory__clinit ()
    returning i64
    if ((deref FeaturedAnimationInterfaceFactoryInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    FeaturedAnimationInterfaceFactoryInterfaceFactory__sinit = 1:i64
    (FeaturedResourceFactory__clinit)
    FeaturedAnimationInterfaceFactoryInterfaceFactory__sv_INSTANCE = (FeaturedAnimationInterfaceFactoryInterfaceFactory__new_0)
    return 0:i64
# jsig FeaturedAnimationInterfaceFactoryInterfaceFactory__initFields i64 -> i64
fn FeaturedAnimationInterfaceFactoryInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FeaturedAnimationInterfaceFactoryInterfaceFactory__init_0 i64 -> i64
fn FeaturedAnimationInterfaceFactoryInterfaceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (FeaturedResourceFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FeaturedAnimationInterfaceFactoryInterfaceFactory__initFields this)
    return 0:i64
# jsig FeaturedAnimationInterfaceFactoryInterfaceFactory__new_0 -> i64
fn FeaturedAnimationInterfaceFactoryInterfaceFactory__new_0 ()
    returning i64
    (FeaturedAnimationInterfaceFactoryInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_FeaturedAnimationInterfaceFactoryInterfaceFactory) (deref jsize_FeaturedAnimationInterfaceFactoryInterfaceFactory))
    (FeaturedAnimationInterfaceFactoryInterfaceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0 -> i64
fn FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0 ()
    returning i64
    (FeaturedAnimationInterfaceFactoryInterfaceFactory__clinit)
    return (FeaturedAnimationInterfaceFactoryInterfaceFactory__sget_INSTANCE)
# jsig FeaturedAnimationInterfaceFactoryInterfaceFactory__m_getRectangle_1__pS i64 i64 -> i64
fn FeaturedAnimationInterfaceFactoryInterfaceFactory__m_getRectangle_1__pS (this p_resource)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    local l_resource : i64 = p_resource
    return (jm_getRectangleXY_3__hSII this (deref l_resource) 0:i64 0:i64)
# jsig FeaturedAnimationInterfaceFactoryInterfaceFactory__m_getRectangleXY_3__pSII i64 i64 i64 i64 -> i64
fn FeaturedAnimationInterfaceFactoryInterfaceFactory__m_getRectangleXY_3__pSII (this p_resource p_x p_y)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_resource : i64 = p_resource
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_pointFactory : i64 = (PointFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_list : i64 = (jm_getList_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_scale : i64 = (jm_intValue_0 (jm_getValue_0 (jgetf_SCALE (GameConfigurationCentral__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (jm_getList_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69194 : bool = true
    loop ()
        if (not (deref jfirst_N69194))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69194 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_featureInterface : i64 = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isFeature_0 (deref l_featureInterface)))
            local l_rectangle : i64 = (jm_getRectangle_1__hS (deref l_featureInterface) (deref l_resource))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_rectangle) != (RectangleFactory__sget_SINGLETON))))
                return (Rectangle__new_3 (jm_createXY_2__hII (deref l_pointFactory) (deref l_x) (deref l_y)) (jishr (ji ((jm_getWidth_0 (deref l_rectangle)) * (deref l_scale))) 1:i64) (jishr (ji ((jm_getHeight_0 (deref l_rectangle)) * (deref l_scale))) 1:i64))
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jthrow (Exception__new_1 (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "No rectangle available for current feature selection or Resource: ")) (deref l_resource)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FeaturedAnimationInterfaceFactoryInterfaceFactory__m_getProcedural_1__pS i64 i64 -> i64
fn FeaturedAnimationInterfaceFactoryInterfaceFactory__m_getProcedural_1__pS (this p_resource)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    local l_resource : i64 = p_resource
    return (jm_getBasicAnimationInterfaceFactoryInstance_1__hS this (deref l_resource))
# jsig FeaturedAnimationInterfaceFactoryInterfaceFactory__m_get_1__pS i64 i64 -> i64
fn FeaturedAnimationInterfaceFactoryInterfaceFactory__m_get_1__pS (this p_resource)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    local l_resource : i64 = p_resource
    return (jm_getBasicAnimationInterfaceFactoryInstance_1__hS this (deref l_resource))
# jsig FeaturedAnimationInterfaceFactoryInterfaceFactory__m_getBasicAnimationInterfaceFactoryInstance_1__pS i64 i64 -> i64
fn FeaturedAnimationInterfaceFactoryInterfaceFactory__m_getBasicAnimationInterfaceFactoryInstance_1__pS (this p_resource)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    local l_resource : i64 = p_resource
    local l_list : i64 = (jm_getList_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_resourceTypeAvailableList : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (jm_getList_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_featureInterface : i64 = 0:i64
    local l_animationInterfaceFactoryInterface : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70186 : bool = true
    loop ()
        if (not (deref jfirst_N70186))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70186 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_featureInterface = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isFeature_0 (deref l_featureInterface)))
            (jm_add_1__hO__xFeatureResourceAnimationInterfaceFactoryInterface (deref l_resourceTypeAvailableList) (deref l_featureInterface))
            if ((deref jexc) != 0:i64)
                break;
            l_animationInterfaceFactoryInterface = (jm_getBasicAnimationInterfaceFactoryInstance_1__hS (deref l_featureInterface) (deref l_resource))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_animationInterfaceFactoryInterface) != (NullAnimationFactory__sget_NULL_NOT_FOR_USE_ANIMATION_FACTORY))))
                return (deref l_animationInterfaceFactoryInterface)
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_size_0 (deref l_resourceTypeAvailableList)) > 0:i64)))
        local l_NO_ANIMATION_AVAILABLE_FROM : i64 = (jr_str "No animation available from: ")
        local l_FOR_FACTORIES : i64 = (jr_str " factories: ")
        local l_FOR_RESOURCE : i64 = (jr_str " for Resource: ")
        local l_HAS_KEY : i64 = (jr_str " has: ")
        local l_RESOURCES_LABEL : i64 = (jr_str " resources ")
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (deref l_NO_ANIMATION_AVAILABLE_FROM))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (deref l_resourceTypeAvailableList)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_FORWARD_SLASH (CommonSeps__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (deref l_size))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (deref l_FOR_FACTORIES))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_size2 : i64 = (jm_size_0 (deref l_resourceTypeAvailableList))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N71431 : bool = true
        loop ()
            if (not (deref jfirst_N71431))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N71431 = false
            if (not (jt (jb ((deref l_index) < (deref l_size2)))))
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jm_get_1__hI (deref l_resourceTypeAvailableList) (deref l_index))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA_SEP (CommonSeps__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (deref l_FOR_RESOURCE))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (deref l_resource))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N71672 : bool = true
        loop ()
            if (not (deref jfirst_N71672))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N71672 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            l_featureInterface = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_isFeature_0 (deref l_featureInterface)))
                (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO__xFeatureResourceAnimationInterfaceFactoryInterface (StringUtil__s_getInstance_0) (deref l_featureInterface)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (deref l_HAS_KEY))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (jm_getHashtable_0 (deref l_featureInterface))))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (deref l_RESOURCES_LABEL))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (Exception__new_1 (jm_toString_0 (deref l_stringBuffer))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N70550 : bool = true
        loop ()
            if (not (deref jfirst_N70550))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N70550 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            l_featureInterface = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_featureInterface)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_result : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (Exception__new_1 (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jr_str "No feature resource type available for Resource: ")) (deref l_resource)) (jr_str " Resource Factories Available: ")) (deref l_result)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

