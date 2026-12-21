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
# jclass KeyPressesAIFactory extends Object implements ArtificialIntelligenceInterfaceFactoryInterface
global KeyPressesAIFactory__sinit = 0:i64
# jsig KeyPressesAIFactory__clinit -> i64
fn KeyPressesAIFactory__clinit ()
    returning i64
    if ((deref KeyPressesAIFactory__sinit) != 0:i64)
        return 0:i64
    KeyPressesAIFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig KeyPressesAIFactory__initFields i64 -> i64
fn KeyPressesAIFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig KeyPressesAIFactory__init_0 i64 -> i64
fn KeyPressesAIFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (KeyPressesAIFactory__initFields this)
# jsig KeyPressesAIFactory__new_0 -> i64
fn KeyPressesAIFactory__new_0 ()
    returning i64
    (KeyPressesAIFactory__clinit)
    local this : i64 = (jnew (deref jcid_KeyPressesAIFactory) (deref jsize_KeyPressesAIFactory))
    (KeyPressesAIFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig KeyPressesAIFactory__m_getInstance_3__pOOO__xABHashtable_AllBinaryLayer_GameInput i64 i64 i64 i64 -> i64
fn KeyPressesAIFactory__m_getInstance_3__pOOO__xABHashtable_AllBinaryLayer_GameInput (this p_hashtable p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_hashtable : i64 = p_hashtable
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    local l_isSingleKeyProcessing : i64 = (jm_isSingleKeyProcessing_0 (InputFeatureFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_isSingleKeyProcessing))
        return (KeyPressesAI__new_3 (deref l_hashtable) (deref l_ownerLayerInterface) (deref l_gameInput))
    else
        return (MultiKeyPressesAI__new_3 (deref l_hashtable) (deref l_ownerLayerInterface) (deref l_gameInput))

