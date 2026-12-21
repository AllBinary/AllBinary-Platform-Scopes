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
# jclass CollidableUnitBehavior extends CollidableRTSBehavior
# jfield CollidableUnitBehavior layerPartialCellPositionsUtil simpleSteeringVisitor
global CollidableUnitBehavior__sinit = 0:i64
# jsig CollidableUnitBehavior__clinit -> i64
fn CollidableUnitBehavior__clinit ()
    returning i64
    if ((deref CollidableUnitBehavior__sinit) != 0:i64)
        return 0:i64
    CollidableUnitBehavior__sinit = 1:i64
    (CollidableRTSBehavior__clinit)
    return 0:i64
# jsig CollidableUnitBehavior__initFields i64 -> i64
fn CollidableUnitBehavior__initFields (this)
    returning i64
    let this = (jI this)
    (CollidableUnitBehavior__uset_layerPartialCellPositionsUtil this (LayerPartialCellPositionsUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollidableUnitBehavior__uset_simpleSteeringVisitor this (SimpleSteeringVisitor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CollidableUnitBehavior__init_1 i64 i64 -> i64
fn CollidableUnitBehavior__init_1 (this p_collidable)
    returning i64
    let this = (jI this)
    let p_collidable = (jI p_collidable)
    local l_collidable : i64 = p_collidable
    (CollidableRTSBehavior__init_1 this (deref l_collidable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollidableUnitBehavior__initFields this)
    return 0:i64
# jsig CollidableUnitBehavior__new_1 i64 -> i64
fn CollidableUnitBehavior__new_1 (p_collidable)
    returning i64
    let p_collidable = (jI p_collidable)
    (CollidableUnitBehavior__clinit)
    local this : i64 = (jnew (deref jcid_CollidableUnitBehavior) (deref jsize_CollidableUnitBehavior))
    (CollidableUnitBehavior__init_1 (deref this) p_collidable)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CollidableUnitBehavior__m_collideNone_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer i64 i64 i64 -> i64
fn CollidableUnitBehavior__m_collideNone_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer (this p_ownerLayer p_collidableInterfaceCompositeInterface)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_collidableInterfaceCompositeInterface = (jI p_collidableInterfaceCompositeInterface)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_collidableInterfaceCompositeInterface : i64 = p_collidableInterfaceCompositeInterface
    (jm_chase_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer this (deref l_ownerLayer) (deref l_collidableInterfaceCompositeInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rtsLayer : i64 = (deref l_collidableInterfaceCompositeInterface)
    if (jt (jb ((jm_getType_0 (deref l_rtsLayer)) == (UnitLayer__s_getStaticType_0))))
        (jm_collideUnit_2__hOO__xCollidableCompositeLayer_UnitLayer this (deref l_ownerLayer) (deref l_rtsLayer))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig CollidableUnitBehavior__m_steer_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer i64 i64 i64 -> i64
fn CollidableUnitBehavior__m_steer_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer (this p_ownerLayer p_collidableInterfaceCompositeInterface)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_collidableInterfaceCompositeInterface = (jI p_collidableInterfaceCompositeInterface)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_collidableInterfaceCompositeInterface : i64 = p_collidableInterfaceCompositeInterface
    local l_ownerUnitLayer : i64 = (deref l_ownerLayer)
    local l_unitLayer : i64 = (deref l_collidableInterfaceCompositeInterface)
    local l_angleInfo2 : i64 = (jm_getAngleInfoP_0 (jm_getRotationAnimationInterface_0 (deref l_unitLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_angleInfo : i64 = (jm_getAngleInfoP_0 (jm_getRotationAnimationInterface_0 (deref l_ownerUnitLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_angle : i64 = (ji ((jm_getAngle_0 (deref l_angleInfo)) - (jm_getAngle_0 (deref l_angleInfo2))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((deref l_angle) < 90:i64))) or (jt (jb ((deref l_angle) > 270:i64))))))
        return 1:i64
    else
        if (jt (jb ((jt (jb ((deref l_angle) >= 90:i64))) or (jt (jb ((deref l_angle) <= 270:i64))))))
            (jm_add_1__hU (jm_getGameKeyEventList_0 (deref l_ownerUnitLayer)) (jm_getInstanceForKey_2__hOU (GameKeyEventFactory__s_getInstance_0) (deref l_ownerUnitLayer) (Canvas__sget_RIGHT)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return 0:i64
        _;
    (jthrow (Exception__new_1 (jr_str "Error")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CollidableUnitBehavior__m_chase_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer i64 i64 i64 -> i64
fn CollidableUnitBehavior__m_chase_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer (this p_ownerLayer p_collidableInterfaceCompositeInterface)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_collidableInterfaceCompositeInterface = (jI p_collidableInterfaceCompositeInterface)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_collidableInterfaceCompositeInterface : i64 = p_collidableInterfaceCompositeInterface
    local l_rtsLayer : i64 = (deref l_collidableInterfaceCompositeInterface)
    if (jt (jb ((jm_getType_0 (deref l_rtsLayer)) == (UnitLayer__s_getStaticType_0))))
        if (jt (jnot (jm_contains_1__hO__xCollidableCompositeLayer (jm_getList_0 (CollidableUnitBehavior__uget_simpleSteeringVisitor this)) (deref l_collidableInterfaceCompositeInterface))))
            (jm_add_1__hO__xCollidableCompositeLayer (jm_getList_0 (CollidableUnitBehavior__uget_simpleSteeringVisitor this)) (deref l_collidableInterfaceCompositeInterface))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        local l_ownerUnitLayer : i64 = (deref l_ownerLayer)
        local l_list : i64 = (jm_getSteeringVisitorList_0 (jm_getUnitWaypointBehavior_0 (deref l_ownerUnitLayer)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jnot (jm_contains_1__hO (deref l_list) (CollidableUnitBehavior__uget_simpleSteeringVisitor this))))
            (jm_add_1__hO (deref l_list) (CollidableUnitBehavior__uget_simpleSteeringVisitor this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig CollidableUnitBehavior__m_collideUnit_2__pOO__xCollidableCompositeLayer_UnitLayer i64 i64 i64 -> i64
fn CollidableUnitBehavior__m_collideUnit_2__pOO__xCollidableCompositeLayer_UnitLayer (this p_ownerLayer p_unitLayer)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_unitLayer = (jI p_unitLayer)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_unitLayer : i64 = p_unitLayer
    local l_ownerUnitLayer : i64 = (deref l_ownerLayer)
    local l_partialPositionList : i64 = (UnitLayer__s_getPartialpositionlist_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapCompositeInterface : i64 = (jgetf_allBinaryGameLayerManagerP (deref l_ownerUnitLayer))
    local l_geographicMapInterface : i64 = (jr_aget (jm_getGeographicMapInterface_0 (deref l_geographicMapCompositeInterface)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_basicGeographicMap : i64 = (deref l_geographicMapInterface)
    local l_dropCellPositionHistory : i64 = (DropCellPositionHistory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_tiledLayerUtil : i64 = (TiledLayerUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_tiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (deref l_basicGeographicMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jm_getXP_0 (deref l_ownerLayer)) < (jm_getXP_0 (deref l_unitLayer))))) and (jt (jb ((jm_getX2_0 (deref l_ownerLayer)) > (jm_getXP_0 (deref l_unitLayer))))))))
        local l_diff : i64 = (ji ((jm_getWidth_0 (deref l_ownerLayer)) + 1:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_getAllDXY_5__hOOIIO__xBasicGeographicMap_CollidableCompositeLayer_int_int_BasicArrayList (CollidableUnitBehavior__uget_layerPartialCellPositionsUtil this) (deref l_basicGeographicMap) (deref l_ownerLayer) (ji (0:i64 - (deref l_diff))) 0:i64 (deref l_partialPositionList))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jnot (jm_anyCellPositionWithDrop_1__hO__xBasicArrayList (deref l_dropCellPositionHistory) (deref l_partialPositionList))))
            local l_x : i64 = (ji ((jm_getXP_0 (deref l_unitLayer)) - (deref l_diff)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_y : i64 = (jm_getYP_0 (deref l_ownerLayer))
            if ((deref jexc) != 0:i64)
                return 0:i64
            l_x = (jm_keepOnMapX_3__hOII__xAllBinaryTiledLayer_int_int (deref l_tiledLayerUtil) (deref l_tiledLayer) (deref l_x) (jm_getWidth_0 (deref l_ownerLayer)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            l_y = (jm_keepOnMapY_3__hOII__xAllBinaryTiledLayer_int_int (deref l_tiledLayerUtil) (deref l_tiledLayer) (deref l_y) (jm_getHeight_0 (deref l_ownerLayer)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_setPosition_3__hIII (deref l_ownerLayer) (deref l_x) (deref l_y) (jm_getZP_0 (deref l_ownerLayer)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_getAllDXY_5__hOOIIO__xBasicGeographicMap_UnitLayer_int_int_BasicArrayList (CollidableUnitBehavior__uget_layerPartialCellPositionsUtil this) (deref l_basicGeographicMap) (deref l_unitLayer) (deref l_diff) 0:i64 (deref l_partialPositionList))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jnot (jm_anyCellPositionWithDrop_1__hO__xBasicArrayList (deref l_dropCellPositionHistory) (deref l_partialPositionList))))
            local l_x : i64 = (ji ((jm_getXP_0 (deref l_unitLayer)) + (deref l_diff)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_y : i64 = (jm_getYP_0 (deref l_unitLayer))
            if ((deref jexc) != 0:i64)
                return 0:i64
            l_x = (jm_keepOnMapX_3__hOII__xAllBinaryTiledLayer_int_int (deref l_tiledLayerUtil) (deref l_tiledLayer) (deref l_x) (jm_getWidth_0 (deref l_unitLayer)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            l_y = (jm_keepOnMapY_3__hOII__xAllBinaryTiledLayer_int_int (deref l_tiledLayerUtil) (deref l_tiledLayer) (deref l_y) (jm_getHeight_0 (deref l_unitLayer)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_setPosition_3__hIII (deref l_unitLayer) (deref l_x) (deref l_y) (jm_getZP_0 (deref l_unitLayer)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if (jt (jb ((jt (jb ((jm_getYP_0 (deref l_ownerLayer)) < (jm_getYP_0 (deref l_unitLayer))))) and (jt (jb ((jm_getY2_0 (deref l_ownerLayer)) > (jm_getYP_0 (deref l_unitLayer))))))))
        local l_diff : i64 = (ji ((jm_getHeight_0 (deref l_ownerLayer)) + 1:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_getAllDXY_5__hOOIIO__xBasicGeographicMap_CollidableCompositeLayer_int_int_BasicArrayList (CollidableUnitBehavior__uget_layerPartialCellPositionsUtil this) (deref l_basicGeographicMap) (deref l_ownerLayer) 0:i64 (ji (0:i64 - (deref l_diff))) (deref l_partialPositionList))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jnot (jm_anyCellPositionWithDrop_1__hO__xBasicArrayList (deref l_dropCellPositionHistory) (deref l_partialPositionList))))
            local l_x : i64 = (jm_getXP_0 (deref l_ownerLayer))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_y : i64 = (ji ((jm_getYP_0 (deref l_unitLayer)) - (deref l_diff)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            l_x = (jm_keepOnMapX_3__hOII__xAllBinaryTiledLayer_int_int (deref l_tiledLayerUtil) (deref l_tiledLayer) (deref l_x) (jm_getWidth_0 (deref l_ownerLayer)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            l_y = (jm_keepOnMapY_3__hOII__xAllBinaryTiledLayer_int_int (deref l_tiledLayerUtil) (deref l_tiledLayer) (deref l_y) (jm_getHeight_0 (deref l_ownerLayer)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_setPosition_3__hIII (deref l_ownerLayer) (deref l_x) (deref l_y) (jm_getZP_0 (deref l_ownerLayer)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_getAllDXY_5__hOOIIO__xBasicGeographicMap_UnitLayer_int_int_BasicArrayList (CollidableUnitBehavior__uget_layerPartialCellPositionsUtil this) (deref l_basicGeographicMap) (deref l_unitLayer) 0:i64 (deref l_diff) (deref l_partialPositionList))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jnot (jm_anyCellPositionWithDrop_1__hO__xBasicArrayList (deref l_dropCellPositionHistory) (deref l_partialPositionList))))
            local l_x : i64 = (jm_getXP_0 (deref l_unitLayer))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_y : i64 = (ji ((jm_getYP_0 (deref l_unitLayer)) + (deref l_diff)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            l_x = (jm_keepOnMapX_3__hOII__xAllBinaryTiledLayer_int_int (deref l_tiledLayerUtil) (deref l_tiledLayer) (deref l_x) (jm_getWidth_0 (deref l_unitLayer)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            l_y = (jm_keepOnMapY_3__hOII__xAllBinaryTiledLayer_int_int (deref l_tiledLayerUtil) (deref l_tiledLayer) (deref l_y) (jm_getHeight_0 (deref l_unitLayer)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_setPosition_3__hIII (deref l_unitLayer) (deref l_x) (deref l_y) (jm_getZP_0 (deref l_unitLayer)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jclass SimpleSteeringVisitor extends SteeringVisitor
# jfield SimpleSteeringVisitor jouter
# jouter SimpleSteeringVisitor CollidableUnitBehavior
global SimpleSteeringVisitor__sinit = 0:i64
# jsig SimpleSteeringVisitor__clinit -> i64
fn SimpleSteeringVisitor__clinit ()
    returning i64
    if ((deref SimpleSteeringVisitor__sinit) != 0:i64)
        return 0:i64
    SimpleSteeringVisitor__sinit = 1:i64
    (SteeringVisitor__clinit)
    return 0:i64
# jsig SimpleSteeringVisitor__initFields i64 -> i64
fn SimpleSteeringVisitor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SimpleSteeringVisitor__init_1 i64 i64 -> i64
fn SimpleSteeringVisitor__init_1 (this p_jouter)
    returning i64
    let this = (jI this)
    let p_jouter = (jI p_jouter)
    (SimpleSteeringVisitor__uset_jouter this p_jouter)
    (SteeringVisitor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SimpleSteeringVisitor__initFields this)
# jsig SimpleSteeringVisitor__new_1 i64 -> i64
fn SimpleSteeringVisitor__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    (SimpleSteeringVisitor__clinit)
    local this : i64 = (jnew (deref jcid_SimpleSteeringVisitor) (deref jsize_SimpleSteeringVisitor))
    (SimpleSteeringVisitor__init_1 (deref this) p_jouter)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SimpleSteeringVisitor__m_visit_1__pO__xAny i64 i64 -> i64
fn SimpleSteeringVisitor__m_visit_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_ownerLayer : i64 = (deref l_anyType)
        if (jt (jb ((jm_size_0 (jm_getList_0 this)) > 0:i64)))
            local l_allbinaryLayer : i64 = (jm_get_1__hI (jm_getList_0 this) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            local l_clear : i64 = (jm_steer_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer (SimpleSteeringVisitor__uget_jouter this) (deref l_ownerLayer) (deref l_allbinaryLayer))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (deref l_clear))
                (jm_clear_0 (jm_getList_0 this))
                if ((deref jexc) != 0:i64)
                    break;
                return (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
            return (jgetf_TRUE (BooleanFactory__s_getInstance_0))
        return (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "visit") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

