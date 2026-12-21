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
# jclass NullAIFactory extends Object implements ArtificialIntelligenceInterfaceFactoryInterface
global NullAIFactory__sinit = 0:i64
global NullAIFactory__sv_NULL_AI = 0:i64
# jsig NullAIFactory__sget_NULL_AI -> i64
fn NullAIFactory__sget_NULL_AI ()
    returning i64
    (NullAIFactory__clinit)
    return (deref NullAIFactory__sv_NULL_AI)
# jsig NullAIFactory__sset_NULL_AI i64 -> i64
fn NullAIFactory__sset_NULL_AI (v)
    returning i64
    let v = (jI v)
    (NullAIFactory__clinit)
    NullAIFactory__sv_NULL_AI = v
    return v
# jsig NullAIFactory__clinit -> i64
fn NullAIFactory__clinit ()
    returning i64
    if ((deref NullAIFactory__sinit) != 0:i64)
        return 0:i64
    NullAIFactory__sinit = 1:i64
    (Object__clinit)
    NullAIFactory__sv_NULL_AI = (NullAI__new_0)
    return 0:i64
# jsig NullAIFactory__initFields i64 -> i64
fn NullAIFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullAIFactory__init_0 i64 -> i64
fn NullAIFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullAIFactory__initFields this)
# jsig NullAIFactory__new_0 -> i64
fn NullAIFactory__new_0 ()
    returning i64
    (NullAIFactory__clinit)
    local this : i64 = (jnew (deref jcid_NullAIFactory) (deref jsize_NullAIFactory))
    (NullAIFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullAIFactory__m_getInstance_3__pOOO__xABHashtable_AllBinaryLayer_GameInput i64 i64 i64 i64 -> i64
fn NullAIFactory__m_getInstance_3__pOOO__xABHashtable_AllBinaryLayer_GameInput (this p_hashtable p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_hashtable : i64 = p_hashtable
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    return (NullAIFactory__sget_NULL_AI)
# jsig NullAIFactory__s_getInstance_0 -> i64
fn NullAIFactory__s_getInstance_0 ()
    returning i64
    (NullAIFactory__clinit)
    return (NullAIFactory__sget_NULL_AI)

