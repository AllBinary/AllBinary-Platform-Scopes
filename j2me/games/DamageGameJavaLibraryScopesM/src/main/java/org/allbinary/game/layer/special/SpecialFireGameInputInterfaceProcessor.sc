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
# jpackage org.allbinary.game.layer.special
# jclass SpecialFireGameInputInterfaceProcessor extends SpecialGameInputInterfaceProcessor
global SpecialFireGameInputInterfaceProcessor__sinit = 0:i64
# jsig SpecialFireGameInputInterfaceProcessor__clinit -> i64
fn SpecialFireGameInputInterfaceProcessor__clinit ()
    returning i64
    if ((deref SpecialFireGameInputInterfaceProcessor__sinit) != 0:i64)
        return 0:i64
    SpecialFireGameInputInterfaceProcessor__sinit = 1:i64
    (SpecialGameInputInterfaceProcessor__clinit)
    return 0:i64
# jsig SpecialFireGameInputInterfaceProcessor__initFields i64 -> i64
fn SpecialFireGameInputInterfaceProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpecialFireGameInputInterfaceProcessor__init_1 i64 i64 -> i64
fn SpecialFireGameInputInterfaceProcessor__init_1 (this p_collidableDestroyableDamageableLayer)
    returning i64
    let this = (jI this)
    let p_collidableDestroyableDamageableLayer = (jI p_collidableDestroyableDamageableLayer)
    local l_collidableDestroyableDamageableLayer : i64 = p_collidableDestroyableDamageableLayer
    (SpecialGameInputInterfaceProcessor__init_1 this (deref l_collidableDestroyableDamageableLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpecialFireGameInputInterfaceProcessor__initFields this)
    return 0:i64
# jsig SpecialFireGameInputInterfaceProcessor__new_1 i64 -> i64
fn SpecialFireGameInputInterfaceProcessor__new_1 (p_collidableDestroyableDamageableLayer)
    returning i64
    let p_collidableDestroyableDamageableLayer = (jI p_collidableDestroyableDamageableLayer)
    (SpecialFireGameInputInterfaceProcessor__clinit)
    local this : i64 = (jnew (deref jcid_SpecialFireGameInputInterfaceProcessor) (deref jsize_SpecialFireGameInputInterfaceProcessor))
    (SpecialFireGameInputInterfaceProcessor__init_1 (deref this) p_collidableDestroyableDamageableLayer)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SpecialFireGameInputInterfaceProcessor__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent i64 i64 i64 -> i64
fn SpecialFireGameInputInterfaceProcessor__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent (this p_allbinaryLayerManager p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    (jm_fire_2__hOO__xAllBinaryLayerManager_GameKeyEvent (SpecialFireGameInputInterfaceProcessor__uget_specialGameInputInterface this) (deref l_allbinaryLayerManager) (deref l_gameKeyEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

