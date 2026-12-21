#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2006 AllBinary 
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
# jpackage org.allbinary.game.layer.unit
# jclass UnitItemArrayFactory extends Object implements ItemArraySingletonFactoryInterface
# jfield UnitItemArrayFactory commonSeps basicColor resources
global UnitItemArrayFactory__sinit = 0:i64
global UnitItemArrayFactory__sv_ITEMS = 0:i64
# jsig UnitItemArrayFactory__sget_ITEMS -> i64
fn UnitItemArrayFactory__sget_ITEMS ()
    returning i64
    (UnitItemArrayFactory__clinit)
    return (deref UnitItemArrayFactory__sv_ITEMS)
# jsig UnitItemArrayFactory__sset_ITEMS i64 -> i64
fn UnitItemArrayFactory__sset_ITEMS (v)
    returning i64
    let v = (jI v)
    (UnitItemArrayFactory__clinit)
    UnitItemArrayFactory__sv_ITEMS = v
    return v
# jsig UnitItemArrayFactory__clinit -> i64
fn UnitItemArrayFactory__clinit ()
    returning i64
    if ((deref UnitItemArrayFactory__sinit) != 0:i64)
        return 0:i64
    UnitItemArrayFactory__sinit = 1:i64
    (Object__clinit)
    UnitItemArrayFactory__sv_ITEMS = (jgetf_CUSTOM_ITEM_ARRAY (CustomItemUtil__s_getInstance_0))
    return 0:i64
# jsig UnitItemArrayFactory__initFields i64 -> i64
fn UnitItemArrayFactory__initFields (this)
    returning i64
    let this = (jI this)
    (UnitItemArrayFactory__uset_commonSeps this (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitItemArrayFactory__uset_basicColor this (jgetf_WHITE (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitItemArrayFactory__init_1 i64 i64 -> i64
fn UnitItemArrayFactory__init_1 (this p_resources)
    returning i64
    let this = (jI this)
    let p_resources = (jI p_resources)
    local l_resources : i64 = p_resources
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitItemArrayFactory__initFields this)
    (UnitItemArrayFactory__uset_resources this (deref l_resources))
    return 0:i64
# jsig UnitItemArrayFactory__new_1 i64 -> i64
fn UnitItemArrayFactory__new_1 (p_resources)
    returning i64
    let p_resources = (jI p_resources)
    (UnitItemArrayFactory__clinit)
    local this : i64 = (jnew (deref jcid_UnitItemArrayFactory) (deref jsize_UnitItemArrayFactory))
    (UnitItemArrayFactory__init_1 (deref this) p_resources)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UnitItemArrayFactory__m_createFlagItem_2__pOO__xFlagGameResources_LayerInterfaceFactoryInterface i64 i64 i64 -> i64
fn UnitItemArrayFactory__m_createFlagItem_2__pOO__xFlagGameResources_LayerInterfaceFactoryInterface (this p_flagResources p_layerInterfaceFactoryInterface)
    returning i64
    let this = (jI this)
    let p_flagResources = (jI p_flagResources)
    let p_layerInterfaceFactoryInterface = (jI p_layerInterfaceFactoryInterface)
    local l_flagResources : i64 = p_flagResources
    local l_layerInterfaceFactoryInterface : i64 = p_layerInterfaceFactoryInterface
    local l_name : i64 = (jgetf_NAME (deref l_flagResources))
    local l_index : i64 = (jm_indexOf_1__hS (deref l_name) (jgetf_SPACE (UnitItemArrayFactory__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_index) >= 0:i64)))
        l_name = (jm_substring_1__hI (deref l_name) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (jm_createNamedFlagItem_3__hOSO__xFlagGameResources_String_LayerInterfaceFactoryInterface this (deref l_flagResources) (deref l_name) (deref l_layerInterfaceFactoryInterface))
# jsig UnitItemArrayFactory__m_createNamedFlagItem_3__pOSO__xFlagGameResources_String_LayerInterfaceFactoryInterface i64 i64 i64 i64 -> i64
fn UnitItemArrayFactory__m_createNamedFlagItem_3__pOSO__xFlagGameResources_String_LayerInterfaceFactoryInterface (this p_flagResources p_name p_layerInterfaceFactoryInterface)
    returning i64
    let this = (jI this)
    let p_flagResources = (jI p_flagResources)
    let p_name = (jI p_name)
    let p_layerInterfaceFactoryInterface = (jI p_layerInterfaceFactoryInterface)
    local l_flagResources : i64 = p_flagResources
    local l_name : i64 = p_name
    local l_layerInterfaceFactoryInterface : i64 = p_layerInterfaceFactoryInterface
    local l_IMAGE_CACHE : i64 = (GameFeatureImageCacheFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_image : i64 = (jm_getWithKey_1__hS (deref l_IMAGE_CACHE) (jgetf_RESOURCE_ICON (deref l_flagResources)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_item : i64 = (LayerInterfaceFactoryImageItem__new_7 (deref l_name) (deref l_image) (LcduiImageItem__sget_LAYOUT_DEFAULT) (jgetf_NAME (deref l_flagResources)) (UnitItemArrayFactory__uget_basicColor this) (do (let ja1 = (jr_newArray 1:i64)) (jr_aput ja1 0:i64 (RTSLayerTextAnimation__new_2 (jgetf_DRAGGABLE (RTSGameStrings__s_getInstance_0)) (deref l_image))) ja1) (deref l_layerInterfaceFactoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_item)
# jsig UnitItemArrayFactory__m_getItems_0 i64 -> i64
fn UnitItemArrayFactory__m_getItems_0 (this)
    returning i64
    let this = (jI this)
    return (UnitItemArrayFactory__sget_ITEMS)
# jsig UnitItemArrayFactory__m_getResources_0 i64 -> i64
fn UnitItemArrayFactory__m_getResources_0 (this)
    returning i64
    let this = (jI this)
    return (UnitItemArrayFactory__uget_resources this)
# jsig UnitItemArrayFactory__m_indexOf_1__pO__xBasicGameResources i64 i64 -> i64
fn UnitItemArrayFactory__m_indexOf_1__pO__xBasicGameResources (this p_basicGameResources)
    returning i64
    let this = (jI this)
    let p_basicGameResources = (jI p_basicGameResources)
    local l_basicGameResources : i64 = p_basicGameResources
    local l_index : i64 = (ji ((jr_alen (UnitItemArrayFactory__uget_resources this)) - 1:i64))
    local jfirst_N79039 : bool = true
    loop ()
        if (not (deref jfirst_N79039))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N79039 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        if (jt (jb ((jr_aget (UnitItemArrayFactory__uget_resources this) (deref l_index)) == (deref l_basicGameResources))))
            return (deref l_index)
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return -1:i64

