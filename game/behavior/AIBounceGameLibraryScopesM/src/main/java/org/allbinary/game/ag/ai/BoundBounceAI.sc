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
# jclass BoundBounceAI extends BasicAI
# jfield BoundBounceAI currentRelativeAngle layerBounds boundsVisitorInterface
global BoundBounceAI__sinit = 0:i64
# jsig BoundBounceAI__clinit -> i64
fn BoundBounceAI__clinit ()
    returning i64
    if ((deref BoundBounceAI__sinit) != 0:i64)
        return 0:i64
    BoundBounceAI__sinit = 1:i64
    (BasicAI__clinit)
    return 0:i64
# jsig BoundBounceAI__initFields i64 -> i64
fn BoundBounceAI__initFields (this)
    returning i64
    let this = (jI this)
    (BoundBounceAI__uset_currentRelativeAngle this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BoundBounceAI__init_4 i64 i64 i64 i64 i64 -> i64
fn BoundBounceAI__init_4 (this p_ownerLayerInterface p_gameInput p_layerBounds p_boundsVisitorInterface)
    returning i64
    let this = (jI this)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    let p_layerBounds = (jI p_layerBounds)
    let p_boundsVisitorInterface = (jI p_boundsVisitorInterface)
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    local l_layerBounds : i64 = p_layerBounds
    local l_boundsVisitorInterface : i64 = p_boundsVisitorInterface
    (BasicAI__init_2 this (deref l_ownerLayerInterface) (deref l_gameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BoundBounceAI__initFields this)
    (BoundBounceAI__uset_layerBounds this (deref l_layerBounds))
    (BoundBounceAI__uset_boundsVisitorInterface this (deref l_boundsVisitorInterface))
    return 0:i64
# jsig BoundBounceAI__new_4 i64 i64 i64 i64 -> i64
fn BoundBounceAI__new_4 (p_ownerLayerInterface p_gameInput p_layerBounds p_boundsVisitorInterface)
    returning i64
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    let p_layerBounds = (jI p_layerBounds)
    let p_boundsVisitorInterface = (jI p_boundsVisitorInterface)
    (BoundBounceAI__clinit)
    local this : i64 = (jnew (deref jcid_BoundBounceAI) (deref jsize_BoundBounceAI))
    (BoundBounceAI__init_4 (deref this) p_ownerLayerInterface p_gameInput p_layerBounds p_boundsVisitorInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BoundBounceAI__m_paint_1__pO__xGraphics i64 i64 -> i64
fn BoundBounceAI__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_rectange : i64 = (jm_getRectangleP_0 (BoundBounceAI__uget_layerBounds this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawRect_4__hIIII (deref l_graphics) (jm_getX_0 (jm_getPoint_0 (deref l_rectange))) (jm_getY_0 (jm_getPoint_0 (deref l_rectange))) (jm_getWidth_0 (deref l_rectange)) (jm_getHeight_0 (deref l_rectange)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BoundBounceAI__m_processAI_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn BoundBounceAI__m_processAI_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    (jm_visit_1__hO (BoundBounceAI__uget_layerBounds this) (BoundBounceAI__uget_boundsVisitorInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

