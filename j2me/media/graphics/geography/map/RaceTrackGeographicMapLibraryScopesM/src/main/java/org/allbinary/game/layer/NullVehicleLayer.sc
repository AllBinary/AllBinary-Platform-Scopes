#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jclass NullVehicleLayer extends Object implements VehicleLayerInterface
global NullVehicleLayer__sinit = 0:i64
global NullVehicleLayer__sv_NULL_VEHICLE_LAYER = 0:i64
# jsig NullVehicleLayer__sget_NULL_VEHICLE_LAYER -> i64
fn NullVehicleLayer__sget_NULL_VEHICLE_LAYER ()
    returning i64
    (NullVehicleLayer__clinit)
    return (deref NullVehicleLayer__sv_NULL_VEHICLE_LAYER)
# jsig NullVehicleLayer__sset_NULL_VEHICLE_LAYER i64 -> i64
fn NullVehicleLayer__sset_NULL_VEHICLE_LAYER (v)
    returning i64
    let v = (jI v)
    (NullVehicleLayer__clinit)
    NullVehicleLayer__sv_NULL_VEHICLE_LAYER = v
    return v
# jsig NullVehicleLayer__clinit -> i64
fn NullVehicleLayer__clinit ()
    returning i64
    if ((deref NullVehicleLayer__sinit) != 0:i64)
        return 0:i64
    NullVehicleLayer__sinit = 1:i64
    (Object__clinit)
    NullVehicleLayer__sv_NULL_VEHICLE_LAYER = (NullVehicleLayer__new_0)
    return 0:i64
# jsig NullVehicleLayer__initFields i64 -> i64
fn NullVehicleLayer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullVehicleLayer__init_0 i64 -> i64
fn NullVehicleLayer__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullVehicleLayer__initFields this)
# jsig NullVehicleLayer__new_0 -> i64
fn NullVehicleLayer__new_0 ()
    returning i64
    (NullVehicleLayer__clinit)
    local this : i64 = (jnew (deref jcid_NullVehicleLayer) (deref jsize_NullVehicleLayer))
    (NullVehicleLayer__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullVehicleLayer__m_getName_0 i64 -> i64
fn NullVehicleLayer__m_getName_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_getGroupInterface_0 i64 -> i64
fn NullVehicleLayer__m_getGroupInterface_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_setPosition_3__pIII i64 i64 i64 i64 -> i64
fn NullVehicleLayer__m_setPosition_3__pIII (this p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_getHeight_0 i64 -> i64
fn NullVehicleLayer__m_getHeight_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_getWidth_0 i64 -> i64
fn NullVehicleLayer__m_getWidth_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_getHalfHeight_0 i64 -> i64
fn NullVehicleLayer__m_getHalfHeight_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_getHalfWidth_0 i64 -> i64
fn NullVehicleLayer__m_getHalfWidth_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_getXP_0 i64 -> i64
fn NullVehicleLayer__m_getXP_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_getYP_0 i64 -> i64
fn NullVehicleLayer__m_getYP_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_getZP_0 i64 -> i64
fn NullVehicleLayer__m_getZP_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_getX2_0 i64 -> i64
fn NullVehicleLayer__m_getX2_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_getY2_0 i64 -> i64
fn NullVehicleLayer__m_getY2_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_getZ2_0 i64 -> i64
fn NullVehicleLayer__m_getZ2_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_isVisible_0 i64 -> i64
fn NullVehicleLayer__m_isVisible_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_moveDXYZ_3__pIII i64 i64 i64 i64 -> i64
fn NullVehicleLayer__m_moveDXYZ_3__pIII (this p_dx p_dy p_dz)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_dz = (jI p_dz)
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_dz : i64 = p_dz
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_setVisible_1__pZ i64 i64 -> i64
fn NullVehicleLayer__m_setVisible_1__pZ (this p_visible)
    returning i64
    let this = (jI this)
    let p_visible = (jI p_visible)
    local l_visible : i64 = p_visible
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_implmentsTickableInterface_0 i64 -> i64
fn NullVehicleLayer__m_implmentsTickableInterface_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_implmentsCollidableInterface_0 i64 -> i64
fn NullVehicleLayer__m_implmentsCollidableInterface_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_implmentsGameInputInterface_0 i64 -> i64
fn NullVehicleLayer__m_implmentsGameInputInterface_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_implmentsArtificialIntelligenceCompositeInterface_0 i64 -> i64
fn NullVehicleLayer__m_implmentsArtificialIntelligenceCompositeInterface_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_getType_0 i64 -> i64
fn NullVehicleLayer__m_getType_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_getVehicleProperties_0 i64 -> i64
fn NullVehicleLayer__m_getVehicleProperties_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_getGameKeyEventList_0 i64 -> i64
fn NullVehicleLayer__m_getGameKeyEventList_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_getSpeedBasicDecimal_0 i64 -> i64
fn NullVehicleLayer__m_getSpeedBasicDecimal_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_isReadyForExplosion_0 i64 -> i64
fn NullVehicleLayer__m_isReadyForExplosion_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_getRotationAnimationInterface_0 i64 -> i64
fn NullVehicleLayer__m_getRotationAnimationInterface_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_setRotationAnimationInterface_1__pO__xRotationAnimation i64 i64 -> i64
fn NullVehicleLayer__m_setRotationAnimationInterface_1__pO__xRotationAnimation (this p_animationInterface)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    local l_animationInterface : i64 = p_animationInterface
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_isDestroyed_0 i64 -> i64
fn NullVehicleLayer__m_isDestroyed_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_isFinish_0 i64 -> i64
fn NullVehicleLayer__m_isFinish_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_getFinalPosition_0 i64 -> i64
fn NullVehicleLayer__m_getFinalPosition_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_handleFinish_0 i64 -> i64
fn NullVehicleLayer__m_handleFinish_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_getGeographicMapCellPositionTracking_0 i64 -> i64
fn NullVehicleLayer__m_getGeographicMapCellPositionTracking_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_getGeographicMapCellHistoryArray_0 i64 -> i64
fn NullVehicleLayer__m_getGeographicMapCellHistoryArray_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_setGeographicMapCellHistoryArray_1__pA__xGeographicMapCellHistoryA i64 i64 -> i64
fn NullVehicleLayer__m_setGeographicMapCellHistoryArray_1__pA__xGeographicMapCellHistoryA (this p_geographicMapCellHistory)
    returning i64
    let this = (jI this)
    let p_geographicMapCellHistory = (jI p_geographicMapCellHistory)
    local l_geographicMapCellHistory : i64 = p_geographicMapCellHistory
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullVehicleLayer__m_paint_1__pO__xGraphics i64 i64 -> i64
fn NullVehicleLayer__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64
# jsig NullVehicleLayer__m_paintThreed_1__pO__xGraphics i64 i64 -> i64
fn NullVehicleLayer__m_paintThreed_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64

