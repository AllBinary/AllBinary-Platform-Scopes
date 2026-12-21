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
# jclass Special4GameInputProcessor extends SpecialGameInputProcessor
global Special4GameInputProcessor__sinit = 0:i64
# jsig Special4GameInputProcessor__clinit -> i64
fn Special4GameInputProcessor__clinit ()
    returning i64
    if ((deref Special4GameInputProcessor__sinit) != 0:i64)
        return 0:i64
    Special4GameInputProcessor__sinit = 1:i64
    (SpecialGameInputProcessor__clinit)
    return 0:i64
# jsig Special4GameInputProcessor__initFields i64 -> i64
fn Special4GameInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Special4GameInputProcessor__init_1 i64 i64 -> i64
fn Special4GameInputProcessor__init_1 (this p_collidableDestroyableDamageableLayer)
    returning i64
    let this = (jI this)
    let p_collidableDestroyableDamageableLayer = (jI p_collidableDestroyableDamageableLayer)
    local l_collidableDestroyableDamageableLayer : i64 = p_collidableDestroyableDamageableLayer
    (SpecialGameInputProcessor__init_1 this (deref l_collidableDestroyableDamageableLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Special4GameInputProcessor__initFields this)
    return 0:i64
# jsig Special4GameInputProcessor__new_1 i64 -> i64
fn Special4GameInputProcessor__new_1 (p_collidableDestroyableDamageableLayer)
    returning i64
    let p_collidableDestroyableDamageableLayer = (jI p_collidableDestroyableDamageableLayer)
    (Special4GameInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_Special4GameInputProcessor) (deref jsize_Special4GameInputProcessor))
    (Special4GameInputProcessor__init_1 (deref this) p_collidableDestroyableDamageableLayer)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Special4GameInputProcessor__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent i64 i64 i64 -> i64
fn Special4GameInputProcessor__m_processEvent_2__pOO__xAllBinaryLayerManager_GameKeyEvent (this p_allbinaryLayerManager p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    (jm_special4_2__hOO__xAllBinaryLayerManager_GameKeyEvent (Special4GameInputProcessor__uget_collidableDestroyableDamageableLayer this) (deref l_allbinaryLayerManager) (deref l_gameKeyEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

