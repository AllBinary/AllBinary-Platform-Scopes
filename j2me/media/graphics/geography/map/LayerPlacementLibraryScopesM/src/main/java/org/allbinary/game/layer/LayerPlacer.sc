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
# jpackage org.allbinary.game.layer
# jclass LayerPlacer extends Object
# jfield LayerPlacer enumerationUtil layerInterfaceVisitor dimension
global LayerPlacer__sinit = 0:i64
# jsig LayerPlacer__clinit -> i64
fn LayerPlacer__clinit ()
    returning i64
    if ((deref LayerPlacer__sinit) != 0:i64)
        return 0:i64
    LayerPlacer__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LayerPlacer__initFields i64 -> i64
fn LayerPlacer__initFields (this)
    returning i64
    let this = (jI this)
    (LayerPlacer__uset_enumerationUtil this (EnumerationUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerPlacer__init_2 i64 i64 i64 -> i64
fn LayerPlacer__init_2 (this p_layerInterfaceVisitor p_dimension)
    returning i64
    let this = (jI this)
    let p_layerInterfaceVisitor = (jI p_layerInterfaceVisitor)
    let p_dimension = (jI p_dimension)
    local l_layerInterfaceVisitor : i64 = p_layerInterfaceVisitor
    local l_dimension : i64 = p_dimension
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerPlacer__initFields this)
    (LayerPlacer__uset_layerInterfaceVisitor this (deref l_layerInterfaceVisitor))
    (LayerPlacer__uset_dimension this (deref l_dimension))
    return 0:i64
# jsig LayerPlacer__new_2 i64 i64 -> i64
fn LayerPlacer__new_2 (p_layerInterfaceVisitor p_dimension)
    returning i64
    let p_layerInterfaceVisitor = (jI p_layerInterfaceVisitor)
    let p_dimension = (jI p_dimension)
    (LayerPlacer__clinit)
    local this : i64 = (jnew (deref jcid_LayerPlacer) (deref jsize_LayerPlacer))
    (LayerPlacer__init_2 (deref this) p_layerInterfaceVisitor p_dimension)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LayerPlacer__m_processList_1__pO__xBasicArrayList i64 i64 -> i64
fn LayerPlacer__m_processList_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layerPlacementInterface : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70072 : bool = true
    loop ()
        if (not (deref jfirst_N70072))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70072 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_layerPlacementInterface = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_process_1__hO__xLayerPlacementInterface this (deref l_layerPlacementInterface))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerPlacer__m_process_1__pO__xLayerPlacementInterface i64 i64 -> i64
fn LayerPlacer__m_process_1__pO__xLayerPlacementInterface (this p_layerPlacementInterface)
    returning i64
    let this = (jI this)
    let p_layerPlacementInterface = (jI p_layerPlacementInterface)
    local l_layerPlacementInterface : i64 = p_layerPlacementInterface
    local l_relativePoint : i64 = (jm_getPoint_1__hO__xLayerPlacementInterface this (deref l_layerPlacementInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layerInterfaceFactory : i64 = (LayerInterfaceFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashtable : i64 = (jm_getInstance_0 (deref l_layerPlacementInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_enumeration : i64 = (jm_keys_0 (deref l_hashtable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_point : i64 = 0:i64
    local l_layerHashtable : i64 = 0:i64
    local l_x : i64 = 0:i64
    local l_y : i64 = 0:i64
    local l_z : i64 = 0:i64
    local l_layerInterface : i64 = 0:i64
    loop ()
        if (jt (jm_hasMoreElements_1__hO__xEnumeration (LayerPlacer__uget_enumerationUtil this) (deref l_enumeration)))
            l_point = (jm_nextElement_1__hO__xEnumeration (LayerPlacer__uget_enumerationUtil this) (deref l_enumeration))
            if ((deref jexc) != 0:i64)
                break;
            l_layerHashtable = (jm_get_1__hO__xGPoint (deref l_hashtable) (deref l_point))
            if ((deref jexc) != 0:i64)
                break;
            l_x = (ji ((jm_getX_0 (deref l_point)) + (jm_getX_0 (deref l_relativePoint))))
            if ((deref jexc) != 0:i64)
                break;
            l_y = (ji ((jm_getY_0 (deref l_point)) + (jm_getY_0 (deref l_relativePoint))))
            if ((deref jexc) != 0:i64)
                break;
            l_z = (ji ((jm_getZ_0 (deref l_point)) + (jm_getZ_0 (deref l_relativePoint))))
            if ((deref jexc) != 0:i64)
                break;
            l_layerInterface = (jm_getNexInstance_4__hOIII__xABHashtable_int_int_int (deref l_layerInterfaceFactory) (deref l_layerHashtable) (deref l_x) (deref l_y) (deref l_z))
            if ((deref jexc) != 0:i64)
                break;
            (jm_visit_1__hO__xAllBinaryLayer (LayerPlacer__uget_layerInterfaceVisitor this) (deref l_layerInterface))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerPlacer__m_getPoint_1__pO__xLayerPlacementInterface i64 i64 -> i64
fn LayerPlacer__m_getPoint_1__pO__xLayerPlacementInterface (this p_layerPlacementInterface)
    returning i64
    let this = (jI this)
    let p_layerPlacementInterface = (jI p_layerPlacementInterface)
    local l_layerPlacementInterface : i64 = p_layerPlacementInterface
    local l_pointFactory : i64 = (PointFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layerPlacementType : i64 = (jm_getLayerType_0 (deref l_layerPlacementInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_layerPlacementType) == (jgetf_MAP (LayerPlacementTypeFactory__s_getInstance_0)))))
        local l_width : i64 = (jm_getWidth_0 (deref l_layerPlacementInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_height : i64 = (jm_getHeight_0 (deref l_layerPlacementInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_x : i64 = (jidiv (ji ((jm_getX_0 (LayerPlacer__uget_dimension this)) - (deref l_width))) 2:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_y : i64 = (jidiv (ji ((jm_getY_0 (LayerPlacer__uget_dimension this)) - (deref l_height))) 2:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jm_createXY_2__hII (deref l_pointFactory) (deref l_x) (deref l_y))
    else
        if (jt (jb ((deref l_layerPlacementType) == (jgetf_UP (LayerPlacementTypeFactory__s_getInstance_0)))))
            local l_width : i64 = (jm_getWidth_0 (deref l_layerPlacementInterface))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_height : i64 = (jm_getHeight_0 (deref l_layerPlacementInterface))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_x : i64 = (jidiv (ji ((jm_getX_0 (LayerPlacer__uget_dimension this)) - (deref l_width))) 2:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_y : i64 = (ji (0:i64 - (deref l_height)))
            return (jm_createXY_2__hII (deref l_pointFactory) (deref l_x) (deref l_y))
        else
            (jthrow (Exception__new_1 (jr_str "PlacementType Not Recognized")))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64

