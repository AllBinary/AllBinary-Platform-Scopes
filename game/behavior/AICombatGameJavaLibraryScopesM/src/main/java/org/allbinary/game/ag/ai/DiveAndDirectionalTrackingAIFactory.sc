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
# jclass DiveAndDirectionalTrackingAIFactory extends Object implements ArtificialIntelligenceInterfaceFactoryInterface
global DiveAndDirectionalTrackingAIFactory__sinit = 0:i64
# jsig DiveAndDirectionalTrackingAIFactory__clinit -> i64
fn DiveAndDirectionalTrackingAIFactory__clinit ()
    returning i64
    if ((deref DiveAndDirectionalTrackingAIFactory__sinit) != 0:i64)
        return 0:i64
    DiveAndDirectionalTrackingAIFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig DiveAndDirectionalTrackingAIFactory__initFields i64 -> i64
fn DiveAndDirectionalTrackingAIFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DiveAndDirectionalTrackingAIFactory__init_0 i64 -> i64
fn DiveAndDirectionalTrackingAIFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DiveAndDirectionalTrackingAIFactory__initFields this)
# jsig DiveAndDirectionalTrackingAIFactory__new_0 -> i64
fn DiveAndDirectionalTrackingAIFactory__new_0 ()
    returning i64
    (DiveAndDirectionalTrackingAIFactory__clinit)
    local this : i64 = (jnew (deref jcid_DiveAndDirectionalTrackingAIFactory) (deref jsize_DiveAndDirectionalTrackingAIFactory))
    (DiveAndDirectionalTrackingAIFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DiveAndDirectionalTrackingAIFactory__m_getInstance_3__pOOO__xABHashtable_AllBinaryLayer_GameInput i64 i64 i64 i64 -> i64
fn DiveAndDirectionalTrackingAIFactory__m_getInstance_3__pOOO__xABHashtable_AllBinaryLayer_GameInput (this p_hashtable p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_hashtable : i64 = p_hashtable
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    local l_visitorCanBeNull : i64 = (jm_get_1__hO__xAny (deref l_hashtable) (BasicAI__sget_AI_VISITOR))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_visitorCanBeNull) == 0:i64)))
        l_visitorCanBeNull = (ThrustAIVisitorFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_hashtable2 : i64 = (jm_getInstance_0 (BasicProbabilityAIDataFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hUU (deref l_hashtable2) (BasicAI__sget_AI_VISITOR) (LastKeyAIVisitorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_artificialIntelligenceInterface : i64 = (jm_getInstance_3__hOOO__xABHashtable_AllBinaryLayer_GameInput (BasicRandomAIFactory__new_0) (deref l_hashtable2) (deref l_ownerLayerInterface) (deref l_gameInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DiveAndDirectionalTrackingAI__new_4 (deref l_ownerLayerInterface) (deref l_artificialIntelligenceInterface) (deref l_gameInput) (deref l_visitorCanBeNull))

