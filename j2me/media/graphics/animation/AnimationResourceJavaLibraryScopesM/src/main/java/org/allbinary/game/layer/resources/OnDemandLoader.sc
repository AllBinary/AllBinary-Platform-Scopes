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
# jpackage org.allbinary.game.layer.resources
# jclass OnDemandLoader extends Object
# jfield OnDemandLoader onDemandResourcesFactory gameLayerPlacementInterfaceBasicArrayListFactoryInterfaceFactory resourceAnimationInterfaceFactoryInterfaceFactory
global OnDemandLoader__sinit = 0:i64
# jsig OnDemandLoader__clinit -> i64
fn OnDemandLoader__clinit ()
    returning i64
    if ((deref OnDemandLoader__sinit) != 0:i64)
        return 0:i64
    OnDemandLoader__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig OnDemandLoader__initFields i64 -> i64
fn OnDemandLoader__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OnDemandLoader__init_3 i64 i64 i64 i64 -> i64
fn OnDemandLoader__init_3 (this p_onDemandResourcesFactory p_gameLayerPlacementInterfaceBasicArrayListFactoryInterfaceFactory p_resourceAnimationInterfaceFactoryInterfaceFactory)
    returning i64
    let this = (jI this)
    let p_onDemandResourcesFactory = (jI p_onDemandResourcesFactory)
    let p_gameLayerPlacementInterfaceBasicArrayListFactoryInterfaceFactory = (jI p_gameLayerPlacementInterfaceBasicArrayListFactoryInterfaceFactory)
    let p_resourceAnimationInterfaceFactoryInterfaceFactory = (jI p_resourceAnimationInterfaceFactoryInterfaceFactory)
    local l_onDemandResourcesFactory : i64 = p_onDemandResourcesFactory
    local l_gameLayerPlacementInterfaceBasicArrayListFactoryInterfaceFactory : i64 = p_gameLayerPlacementInterfaceBasicArrayListFactoryInterfaceFactory
    local l_resourceAnimationInterfaceFactoryInterfaceFactory : i64 = p_resourceAnimationInterfaceFactoryInterfaceFactory
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OnDemandLoader__initFields this)
    (OnDemandLoader__uset_onDemandResourcesFactory this (deref l_onDemandResourcesFactory))
    (OnDemandLoader__uset_gameLayerPlacementInterfaceBasicArrayListFactoryInterfaceFactory this (deref l_gameLayerPlacementInterfaceBasicArrayListFactoryInterfaceFactory))
    (OnDemandLoader__uset_resourceAnimationInterfaceFactoryInterfaceFactory this (deref l_resourceAnimationInterfaceFactoryInterfaceFactory))
    return 0:i64
# jsig OnDemandLoader__new_3 i64 i64 i64 -> i64
fn OnDemandLoader__new_3 (p_onDemandResourcesFactory p_gameLayerPlacementInterfaceBasicArrayListFactoryInterfaceFactory p_resourceAnimationInterfaceFactoryInterfaceFactory)
    returning i64
    let p_onDemandResourcesFactory = (jI p_onDemandResourcesFactory)
    let p_gameLayerPlacementInterfaceBasicArrayListFactoryInterfaceFactory = (jI p_gameLayerPlacementInterfaceBasicArrayListFactoryInterfaceFactory)
    let p_resourceAnimationInterfaceFactoryInterfaceFactory = (jI p_resourceAnimationInterfaceFactoryInterfaceFactory)
    (OnDemandLoader__clinit)
    local this : i64 = (jnew (deref jcid_OnDemandLoader) (deref jsize_OnDemandLoader))
    (OnDemandLoader__init_3 (deref this) p_onDemandResourcesFactory p_gameLayerPlacementInterfaceBasicArrayListFactoryInterfaceFactory p_resourceAnimationInterfaceFactoryInterfaceFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OnDemandLoader__m_init_3__pOIS__xImageCache_int_String i64 i64 i64 i64 -> i64
fn OnDemandLoader__m_init_3__pOIS__xImageCache_int_String (this p_imageCache p_level p_loadingString)
    returning i64
    let this = (jI this)
    let p_imageCache = (jI p_imageCache)
    let p_level = (jI p_level)
    let p_loadingString = (jI p_loadingString)
    local l_imageCache : i64 = p_imageCache
    local l_level : i64 = p_level
    local l_loadingString : i64 = p_loadingString
    local l_resourceLoadingLevelFactory : i64 = (ResourceLoadingLevelFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isFeature_1__hU (Features__s_getInstance_0) (jgetf_LOAD_ALL (MainFeatureFactory__s_getInstance_0))))
        if (jt (jm_isInitialized_0 (OnDemandLoader__uget_resourceAnimationInterfaceFactoryInterfaceFactory this)))
            return 0:i64
        (jm_initAll_2__hOS__xImageCache_String this (deref l_imageCache) (deref l_loadingString))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((deref l_level) != (jm_getLevel_0 (jgetf_LOAD_ALL (deref l_resourceLoadingLevelFactory))))))
            local l_layerPlacementInterfaceBasicArrayListFactoryInterface : i64 = (jm_getInstance_1__hI (OnDemandLoader__uget_gameLayerPlacementInterfaceBasicArrayListFactoryInterfaceFactory this) (deref l_level))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_initLevel_4__hOOIS__xLayerPlacementInterfaceBasicArrayListFactoryInterface_ImageCache_int_String this (deref l_layerPlacementInterfaceBasicArrayListFactoryInterface) (deref l_imageCache) (deref l_level) (deref l_loadingString))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig OnDemandLoader__m_initAll_2__pOS__xImageCache_String i64 i64 i64 -> i64
fn OnDemandLoader__m_initAll_2__pOS__xImageCache_String (this p_imageCache p_loadingString)
    returning i64
    let this = (jI this)
    let p_imageCache = (jI p_imageCache)
    let p_loadingString = (jI p_loadingString)
    local l_imageCache : i64 = p_imageCache
    local l_loadingString : i64 = p_loadingString
    local l_index : i64 = 0:i64
    local l_portion : i64 = 120:i64
    local l_onDemandResources : i64 = 0:i64
    local l_onDemandIndex : i64 = (jm_size_0 (OnDemandLoader__uget_onDemandResourcesFactory this))
    local jfirst_N70819 : bool = true
    loop ()
        jfirst_N70819 = false
        if (not (jt (jb ((do (l_onDemandIndex = (ji ((deref l_onDemandIndex) - 1:i64))) (deref l_onDemandIndex)) >= 0:i64))))
            break;
        l_onDemandResources = (jm_removeAt_1 (OnDemandLoader__uget_onDemandResourcesFactory this) (deref l_onDemandIndex))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_onDemandResources) != (OnDemandResources__sget_NULL_ON_DEMAND_RESOURCES))))
            l_index = (jm_initAt_5__hOOISI (deref l_onDemandResources) (deref l_imageCache) (OnDemandLoader__uget_resourceAnimationInterfaceFactoryInterfaceFactory this) (deref l_portion) (deref l_loadingString) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OnDemandLoader__m_initLevel_4__pOOIS__xLayerPlacementInterfaceBasicArrayListFactoryInterface_ImageCache_int_String i64 i64 i64 i64 i64 -> i64
fn OnDemandLoader__m_initLevel_4__pOOIS__xLayerPlacementInterfaceBasicArrayListFactoryInterface_ImageCache_int_String (this p_layerPlacementInterfaceBasicArrayListFactoryInterface p_imageCache p_level p_loadingString)
    returning i64
    let this = (jI this)
    let p_layerPlacementInterfaceBasicArrayListFactoryInterface = (jI p_layerPlacementInterfaceBasicArrayListFactoryInterface)
    let p_imageCache = (jI p_imageCache)
    let p_level = (jI p_level)
    let p_loadingString = (jI p_loadingString)
    local l_layerPlacementInterfaceBasicArrayListFactoryInterface : i64 = p_layerPlacementInterfaceBasicArrayListFactoryInterface
    local l_imageCache : i64 = p_imageCache
    local l_level : i64 = p_level
    local l_loadingString : i64 = p_loadingString
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_portion : i64 = 120:i64
    local l_index : i64 = 0:i64
    local l_onDemandArray : i64 = (jm_getOnDemandResources_0 (deref l_layerPlacementInterfaceBasicArrayListFactoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jgetf_START (deref l_commonStrings))) (jr_alen (deref l_onDemandArray)))) this (jr_str "initLevel"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_onDemandResources : i64 = 0:i64
    local l_onDemandIndex : i64 = (jr_alen (deref l_onDemandArray))
    local jfirst_N71443 : bool = true
    loop ()
        jfirst_N71443 = false
        if (not (jt (jb ((do (l_onDemandIndex = (ji ((deref l_onDemandIndex) - 1:i64))) (deref l_onDemandIndex)) >= 0:i64))))
            break;
        l_onDemandResources = (jm_removeAt_1 (OnDemandLoader__uget_onDemandResourcesFactory this) (jr_aget (deref l_onDemandArray) (deref l_onDemandIndex)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_onDemandResources) != (OnDemandResources__sget_NULL_ON_DEMAND_RESOURCES))))
            l_index = (jm_initAt_5__hOOISI (deref l_onDemandResources) (deref l_imageCache) (OnDemandLoader__uget_resourceAnimationInterfaceFactoryInterfaceFactory this) (deref l_portion) (deref l_loadingString) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

