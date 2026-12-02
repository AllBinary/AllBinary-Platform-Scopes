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
# jpackage org.allbinary.game.multiplayer.layer
# jclass MultiPlayerGameLayer extends CollidableDestroyableDamageableLayer implements MultiPlayerGameLayerInterface
global MultiPlayerGameLayer__sinit = 0:i64
# jsig MultiPlayerGameLayer__clinit -> i64
fn MultiPlayerGameLayer__clinit ()
    returning i64
    if ((deref MultiPlayerGameLayer__sinit) != 0:i64)
        return 0:i64
    MultiPlayerGameLayer__sinit = 1:i64
    (CollidableDestroyableDamageableLayer__clinit)
    return 0:i64
# jsig MultiPlayerGameLayer__initFields i64 -> i64
fn MultiPlayerGameLayer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MultiPlayerGameLayer__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn MultiPlayerGameLayer__init_5 (this p_remoteInfo p_groupInterface p_name p_layerInfo p_viewPosition)
    returning i64
    let this = (jI this)
    let p_remoteInfo = (jI p_remoteInfo)
    let p_groupInterface = (jI p_groupInterface)
    let p_name = (jI p_name)
    let p_layerInfo = (jI p_layerInfo)
    let p_viewPosition = (jI p_viewPosition)
    local l_remoteInfo : i64 = p_remoteInfo
    local l_groupInterface : i64 = p_groupInterface
    local l_name : i64 = p_name
    local l_layerInfo : i64 = p_layerInfo
    local l_viewPosition : i64 = p_viewPosition
    (CollidableDestroyableDamageableLayer__init_4 this (deref l_groupInterface) (deref l_name) (deref l_layerInfo) (deref l_viewPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultiPlayerGameLayer__initFields this)
    return 0:i64
# jsig MultiPlayerGameLayer__new_5 i64 i64 i64 i64 i64 -> i64
fn MultiPlayerGameLayer__new_5 (p_remoteInfo p_groupInterface p_name p_layerInfo p_viewPosition)
    returning i64
    let p_remoteInfo = (jI p_remoteInfo)
    let p_groupInterface = (jI p_groupInterface)
    let p_name = (jI p_name)
    let p_layerInfo = (jI p_layerInfo)
    let p_viewPosition = (jI p_viewPosition)
    (MultiPlayerGameLayer__clinit)
    local this : i64 = (jnew (deref jcid_MultiPlayerGameLayer) (deref jsize_MultiPlayerGameLayer))
    (MultiPlayerGameLayer__init_5 (deref this) p_remoteInfo p_groupInterface p_name p_layerInfo p_viewPosition)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MultiPlayerGameLayer__m_getMultiplayerBehavior_0 i64 -> i64
fn MultiPlayerGameLayer__m_getMultiplayerBehavior_0 (this)
    returning i64
    let this = (jI this)
    return (MultiplayerBehavior__sget_NULL_MULTIPLAYER_BEHAVIOR)
# jsig MultiPlayerGameLayer__m_setPingInfo_1__pZ i64 i64 -> i64
fn MultiPlayerGameLayer__m_setPingInfo_1__pZ (this p_show)
    returning i64
    let this = (jI this)
    let p_show = (jI p_show)
    local l_show : i64 = p_show
    return 0:i64
# jsig MultiPlayerGameLayer__m_setFiring_1__pI i64 i64 -> i64
fn MultiPlayerGameLayer__m_setFiring_1__pI (this p_firing)
    returning i64
    let this = (jI this)
    let p_firing = (jI p_firing)
    local l_firing : i64 = p_firing
    return 0:i64
# jsig MultiPlayerGameLayer__m_getFiring_0 i64 -> i64
fn MultiPlayerGameLayer__m_getFiring_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

