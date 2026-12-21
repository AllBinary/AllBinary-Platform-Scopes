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
# jclass SpinnerAIFactory extends Object implements ArtificialIntelligenceInterfaceFactoryInterface
global SpinnerAIFactory__sinit = 0:i64
# jsig SpinnerAIFactory__clinit -> i64
fn SpinnerAIFactory__clinit ()
    returning i64
    if ((deref SpinnerAIFactory__sinit) != 0:i64)
        return 0:i64
    SpinnerAIFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig SpinnerAIFactory__initFields i64 -> i64
fn SpinnerAIFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpinnerAIFactory__init_0 i64 -> i64
fn SpinnerAIFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SpinnerAIFactory__initFields this)
# jsig SpinnerAIFactory__new_0 -> i64
fn SpinnerAIFactory__new_0 ()
    returning i64
    (SpinnerAIFactory__clinit)
    local this : i64 = (jnew (deref jcid_SpinnerAIFactory) (deref jsize_SpinnerAIFactory))
    (SpinnerAIFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SpinnerAIFactory__m_getInstance_3__pOOO__xABHashtable_AllBinaryLayer_GameInput i64 i64 i64 i64 -> i64
fn SpinnerAIFactory__m_getInstance_3__pOOO__xABHashtable_AllBinaryLayer_GameInput (this p_hashtable p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_hashtable : i64 = p_hashtable
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    local l_direction : i64 = (do (let ja1 = (jr_newArray 1:i64)) (jr_aput ja1 0:i64 (Canvas__sget_LEFT)) ja1)
    return (SpinnerAI__new_3 (deref l_direction) (deref l_ownerLayerInterface) (deref l_gameInput))

