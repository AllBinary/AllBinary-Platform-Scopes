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
# jclass SpecialStrafeRightGameInputProcessor extends SpecialGameInputProcessor
global SpecialStrafeRightGameInputProcessor__sinit = 0:i64
# jsig SpecialStrafeRightGameInputProcessor__clinit -> i64
fn SpecialStrafeRightGameInputProcessor__clinit ()
    returning i64
    if ((deref SpecialStrafeRightGameInputProcessor__sinit) != 0:i64)
        return 0:i64
    SpecialStrafeRightGameInputProcessor__sinit = 1:i64
    (SpecialGameInputProcessor__clinit)
    return 0:i64
# jsig SpecialStrafeRightGameInputProcessor__initFields i64 -> i64
fn SpecialStrafeRightGameInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpecialStrafeRightGameInputProcessor__init_1 i64 i64 -> i64
fn SpecialStrafeRightGameInputProcessor__init_1 (this p_collidableDestroyableDamageableLayer)
    returning i64
    let this = (jI this)
    let p_collidableDestroyableDamageableLayer = (jI p_collidableDestroyableDamageableLayer)
    local l_collidableDestroyableDamageableLayer : i64 = p_collidableDestroyableDamageableLayer
    (SpecialGameInputProcessor__init_1 this (deref l_collidableDestroyableDamageableLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpecialStrafeRightGameInputProcessor__initFields this)
    return 0:i64
# jsig SpecialStrafeRightGameInputProcessor__new_1 i64 -> i64
fn SpecialStrafeRightGameInputProcessor__new_1 (p_collidableDestroyableDamageableLayer)
    returning i64
    let p_collidableDestroyableDamageableLayer = (jI p_collidableDestroyableDamageableLayer)
    (SpecialStrafeRightGameInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_SpecialStrafeRightGameInputProcessor) (deref jsize_SpecialStrafeRightGameInputProcessor))
    (SpecialStrafeRightGameInputProcessor__init_1 (deref this) p_collidableDestroyableDamageableLayer)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SpecialStrafeRightGameInputProcessor__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent i64 i64 i64 -> i64
fn SpecialStrafeRightGameInputProcessor__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent (this p_allbinaryLayerManager p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    (jm_strafeRight_0 (SpecialStrafeRightGameInputProcessor__uget_collidableDestroyableDamageableLayer this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

