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
# jclass SpecialAnalogLeftTriggerGameInputProcessor extends SpecialGameInputProcessor
global SpecialAnalogLeftTriggerGameInputProcessor__sinit = 0:i64
# jsig SpecialAnalogLeftTriggerGameInputProcessor__clinit -> i64
fn SpecialAnalogLeftTriggerGameInputProcessor__clinit ()
    returning i64
    if ((deref SpecialAnalogLeftTriggerGameInputProcessor__sinit) != 0:i64)
        return 0:i64
    SpecialAnalogLeftTriggerGameInputProcessor__sinit = 1:i64
    (SpecialGameInputProcessor__clinit)
    return 0:i64
# jsig SpecialAnalogLeftTriggerGameInputProcessor__initFields i64 -> i64
fn SpecialAnalogLeftTriggerGameInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpecialAnalogLeftTriggerGameInputProcessor__init_1 i64 i64 -> i64
fn SpecialAnalogLeftTriggerGameInputProcessor__init_1 (this p_collidableDestroyableDamageableLayer)
    returning i64
    let this = (jI this)
    let p_collidableDestroyableDamageableLayer = (jI p_collidableDestroyableDamageableLayer)
    local l_collidableDestroyableDamageableLayer : i64 = p_collidableDestroyableDamageableLayer
    (SpecialGameInputProcessor__init_1 this (deref l_collidableDestroyableDamageableLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpecialAnalogLeftTriggerGameInputProcessor__initFields this)
    return 0:i64
# jsig SpecialAnalogLeftTriggerGameInputProcessor__new_1 i64 -> i64
fn SpecialAnalogLeftTriggerGameInputProcessor__new_1 (p_collidableDestroyableDamageableLayer)
    returning i64
    let p_collidableDestroyableDamageableLayer = (jI p_collidableDestroyableDamageableLayer)
    (SpecialAnalogLeftTriggerGameInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_SpecialAnalogLeftTriggerGameInputProcessor) (deref jsize_SpecialAnalogLeftTriggerGameInputProcessor))
    (SpecialAnalogLeftTriggerGameInputProcessor__init_1 (deref this) p_collidableDestroyableDamageableLayer)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SpecialAnalogLeftTriggerGameInputProcessor__m_processAnalog_3__pOOI__xAllBinaryLayerManager_GameKeyEvent_int i64 i64 i64 i64 -> i64
fn SpecialAnalogLeftTriggerGameInputProcessor__m_processAnalog_3__pOOI__xAllBinaryLayerManager_GameKeyEvent_int (this p_allbinaryLayerManager p_gameKeyEvent p_yAnalogValue)
    returning i64
    let this = (jI this)
    let p_allbinaryLayerManager = (jI p_allbinaryLayerManager)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    let p_yAnalogValue = (jI p_yAnalogValue)
    local l_allbinaryLayerManager : i64 = p_allbinaryLayerManager
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    local l_yAnalogValue : i64 = p_yAnalogValue
    (jm_leftTrigger_3__hOOI__xAllBinaryLayerManager_GameKeyEvent_int (SpecialAnalogLeftTriggerGameInputProcessor__uget_collidableDestroyableDamageableLayer this) (deref l_allbinaryLayerManager) (deref l_gameKeyEvent) (deref l_yAnalogValue))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

