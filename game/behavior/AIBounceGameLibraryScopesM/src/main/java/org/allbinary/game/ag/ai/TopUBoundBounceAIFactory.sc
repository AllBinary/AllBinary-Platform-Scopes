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
# jpackage org.allbinary.game.ag.ai
# jclass TopUBoundBounceAIFactory extends Object implements ArtificialIntelligenceInterfaceFactoryInterface
global TopUBoundBounceAIFactory__sinit = 0:i64
# jsig TopUBoundBounceAIFactory__clinit -> i64
fn TopUBoundBounceAIFactory__clinit ()
    returning i64
    if ((deref TopUBoundBounceAIFactory__sinit) != 0:i64)
        return 0:i64
    TopUBoundBounceAIFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TopUBoundBounceAIFactory__initFields i64 -> i64
fn TopUBoundBounceAIFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TopUBoundBounceAIFactory__init_0 i64 -> i64
fn TopUBoundBounceAIFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TopUBoundBounceAIFactory__initFields this)
# jsig TopUBoundBounceAIFactory__new_0 -> i64
fn TopUBoundBounceAIFactory__new_0 ()
    returning i64
    (TopUBoundBounceAIFactory__clinit)
    local this : i64 = (jnew (deref jcid_TopUBoundBounceAIFactory) (deref jsize_TopUBoundBounceAIFactory))
    (TopUBoundBounceAIFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TopUBoundBounceAIFactory__m_getInstance_3__pOOO__xABHashtable_AllBinaryLayer_GameInput i64 i64 i64 i64 -> i64
fn TopUBoundBounceAIFactory__m_getInstance_3__pOOO__xABHashtable_AllBinaryLayer_GameInput (this p_hashtable p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_hashtable : i64 = p_hashtable
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    local l_velocityInterfaceCompositeInterface : i64 = (deref l_ownerLayerInterface)
    local l_velocityInterface : i64 = (jm_getVelocityProperties_0 (deref l_velocityInterfaceCompositeInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_maxDistancePerTick : i64 = (jishr (jm_getMaxForwardVelocity_0 (deref l_velocityInterface)) (jm_getScaledFactor_0 (jm_getVelocityXBasicDecimalP_0 (deref l_velocityInterface))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_halfWidth : i64 = (ji ((ji ((ji ((jm_getWidth_0 (deref l_ownerLayerInterface)) * 2:i64)) + (deref l_maxDistancePerTick))) + 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_halfHeight : i64 = (ji ((ji ((ji ((jm_getHeight_0 (deref l_ownerLayerInterface)) * 2:i64)) + (deref l_maxDistancePerTick))) + 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_point : i64 = (jm_createXY_2__hII (PointFactory__s_getInstance_0) (deref l_halfWidth) (ji ((deref l_halfHeight) + 60:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_displayInfo : i64 = (DisplayInfoSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rectangle : i64 = (Rectangle__new_3 (deref l_point) (ji ((ji ((jm_getLastWidth_0 (deref l_displayInfo)) - (deref l_halfWidth))) - (jm_getX_0 (deref l_point)))) (ji ((ji ((jm_getLastHeight_0 (deref l_displayInfo)) - (deref l_halfHeight))) - (jm_getY_0 (deref l_point)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BoundBounceAI__new_4 (deref l_ownerLayerInterface) (deref l_gameInput) (TopULayerBounds__new_1 (deref l_rectangle)) (ReverseVelocityBoundsVisitor__new_1 (deref l_ownerLayerInterface)))

