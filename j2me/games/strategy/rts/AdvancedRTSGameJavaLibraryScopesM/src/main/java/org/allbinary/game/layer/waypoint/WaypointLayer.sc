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
# jpackage org.allbinary.game.layer.waypoint
# jclass WaypointLayer extends AdvancedRTSGameLayer
global WaypointLayer__sinit = 0:i64
# jsig WaypointLayer__clinit -> i64
fn WaypointLayer__clinit ()
    returning i64
    if ((deref WaypointLayer__sinit) != 0:i64)
        return 0:i64
    WaypointLayer__sinit = 1:i64
    (AdvancedRTSGameLayer__clinit)
    return 0:i64
# jsig WaypointLayer__initFields i64 -> i64
fn WaypointLayer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig WaypointLayer__init_10 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn WaypointLayer__init_10 (this p_remoteInfo p_parentLayer p_groupInterface p_rootName p_name p_animationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y)
    returning i64
    let this = (jI this)
    let p_remoteInfo = (jI p_remoteInfo)
    let p_parentLayer = (jI p_parentLayer)
    let p_groupInterface = (jI p_groupInterface)
    let p_rootName = (jI p_rootName)
    let p_name = (jI p_name)
    let p_animationInterfaceFactoryInterface = (jI p_animationInterfaceFactoryInterface)
    let p_proceduralAnimationInterfaceFactoryInterface = (jI p_proceduralAnimationInterfaceFactoryInterface)
    let p_rectangle = (jI p_rectangle)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_remoteInfo : i64 = p_remoteInfo
    local l_parentLayer : i64 = p_parentLayer
    local l_groupInterface : i64 = p_groupInterface
    local l_rootName : i64 = p_rootName
    local l_name : i64 = p_name
    local l_animationInterfaceFactoryInterface : i64 = p_animationInterfaceFactoryInterface
    local l_proceduralAnimationInterfaceFactoryInterface : i64 = p_proceduralAnimationInterfaceFactoryInterface
    local l_rectangle : i64 = p_rectangle
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (AdvancedRTSGameLayer__init_18 this (deref l_remoteInfo) (deref l_parentLayer) (AdvancedRTSProperties__s_createProperties_0) (deref l_groupInterface) (deref l_rootName) (deref l_name) (Health__new_1 1000:i64) (NullRTSFormInputFactory__s_getInstance_0) (deref l_animationInterfaceFactoryInterface) (deref l_animationInterfaceFactoryInterface) (deref l_animationInterfaceFactoryInterface) (deref l_animationInterfaceFactoryInterface) (deref l_animationInterfaceFactoryInterface) (deref l_proceduralAnimationInterfaceFactoryInterface) (deref l_rectangle) (deref l_x) (deref l_y) (TileLayerPositionIntoViewPosition__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WaypointLayer__initFields this)
    (jm_setCollidableInferface_1__hO__xCollidableWaypointBehavior this (CollidableWaypointBehavior__new_1 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setWaypoint_1__hO__xWaypoint (jm_getWaypointBehavior_0 this) (Waypoint__new_2 this (AttackSound__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setAnimationInterface_1__hU this (WaypointLayer__uget_indexedButShouldBeRotationAnimationInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointLayer__new_10 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn WaypointLayer__new_10 (p_remoteInfo p_parentLayer p_groupInterface p_rootName p_name p_animationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y)
    returning i64
    let p_remoteInfo = (jI p_remoteInfo)
    let p_parentLayer = (jI p_parentLayer)
    let p_groupInterface = (jI p_groupInterface)
    let p_rootName = (jI p_rootName)
    let p_name = (jI p_name)
    let p_animationInterfaceFactoryInterface = (jI p_animationInterfaceFactoryInterface)
    let p_proceduralAnimationInterfaceFactoryInterface = (jI p_proceduralAnimationInterfaceFactoryInterface)
    let p_rectangle = (jI p_rectangle)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    (WaypointLayer__clinit)
    local this : i64 = (jnew (deref jcid_WaypointLayer) (deref jsize_WaypointLayer))
    (WaypointLayer__init_10 (deref this) p_remoteInfo p_parentLayer p_groupInterface p_rootName p_name p_animationInterfaceFactoryInterface p_proceduralAnimationInterfaceFactoryInterface p_rectangle p_x p_y)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WaypointLayer__m_construct_1__pO__xRTSPlayerLayerInterface i64 i64 -> i64
fn WaypointLayer__m_construct_1__pO__xRTSPlayerLayerInterface (this p_rtsPlayerLayerInterface)
    returning i64
    let this = (jI this)
    let p_rtsPlayerLayerInterface = (jI p_rtsPlayerLayerInterface)
    local l_rtsPlayerLayerInterface : i64 = p_rtsPlayerLayerInterface
    (WaypointLayer__uset_percentCompleteP this 100:i64)
    (jm_initVisibility_1__hO__xRTSPlayerLayerInterface this (deref l_rtsPlayerLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointLayer__m_paint_1__pO__xGraphics i64 i64 -> i64
fn WaypointLayer__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    if (jt (jm_isVisible_0 this))
        (AdvancedRTSGameLayer__m_paint_1__hO__xGraphics this (deref l_graphics))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig WaypointLayer__m_processTick_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn WaypointLayer__m_processTick_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    loop ()
        (jm_nextFrame_0 (WaypointLayer__uget_indexedButShouldBeRotationAnimationInterface this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (WaypointLayer__uget_logUtil this) (jgetf_EXCEPTION (WaypointLayer__uget_commonStrings this)) this (jr_str "processTick") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointLayer__m_damage_2__pII i64 i64 i64 -> i64
fn WaypointLayer__m_damage_2__pII (this p_damage p_damageType)
    returning i64
    let this = (jI this)
    let p_damage = (jI p_damage)
    let p_damageType = (jI p_damageType)
    local l_damage : i64 = p_damage
    local l_damageType : i64 = p_damageType
    return 0:i64
# jsig WaypointLayer__m_getDamage_1__pI i64 i64 -> i64
fn WaypointLayer__m_getDamage_1__pI (this p_damageType)
    returning i64
    let this = (jI this)
    let p_damageType = (jI p_damageType)
    local l_damageType : i64 = p_damageType
    return 0:i64
# jsig WaypointLayer__m_setDestroyed_1__pZ i64 i64 -> i64
fn WaypointLayer__m_setDestroyed_1__pZ (this p_destroyed)
    returning i64
    let this = (jI this)
    let p_destroyed = (jI p_destroyed)
    local l_destroyed : i64 = p_destroyed
    (AdvancedRTSGameLayer__m_setDestroyed_1__hZ this (deref l_destroyed))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isDestroyed_0 this))
        (jm_removeLayer_1__hO (WaypointCellPositionHistory__s_getInstance_0) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig WaypointLayer__m_getType_0 i64 -> i64
fn WaypointLayer__m_getType_0 (this)
    returning i64
    let this = (jI this)
    return (WaypointLayer__s_getStaticType_0)
# jsig WaypointLayer__s_getStaticType_0 -> i64
fn WaypointLayer__s_getStaticType_0 ()
    returning i64
    (WaypointLayer__clinit)
    return 4:i64
# jsig WaypointLayer__m_isSelfUpgradeable_0 i64 -> i64
fn WaypointLayer__m_isSelfUpgradeable_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

