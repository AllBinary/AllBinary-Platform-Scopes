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
# jclass HorizontalRotationManeuverAIFactory extends Object implements ArtificialIntelligenceInterfaceFactoryInterface
global HorizontalRotationManeuverAIFactory__sinit = 0:i64
# jsig HorizontalRotationManeuverAIFactory__clinit -> i64
fn HorizontalRotationManeuverAIFactory__clinit ()
    returning i64
    if ((deref HorizontalRotationManeuverAIFactory__sinit) != 0:i64)
        return 0:i64
    HorizontalRotationManeuverAIFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig HorizontalRotationManeuverAIFactory__initFields i64 -> i64
fn HorizontalRotationManeuverAIFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HorizontalRotationManeuverAIFactory__init_0 i64 -> i64
fn HorizontalRotationManeuverAIFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (HorizontalRotationManeuverAIFactory__initFields this)
# jsig HorizontalRotationManeuverAIFactory__new_0 -> i64
fn HorizontalRotationManeuverAIFactory__new_0 ()
    returning i64
    (HorizontalRotationManeuverAIFactory__clinit)
    local this : i64 = (jnew (deref jcid_HorizontalRotationManeuverAIFactory) (deref jsize_HorizontalRotationManeuverAIFactory))
    (HorizontalRotationManeuverAIFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HorizontalRotationManeuverAIFactory__m_getInstance_3__pOOO__xABHashtable_AllBinaryLayer_GameInput i64 i64 i64 i64 -> i64
fn HorizontalRotationManeuverAIFactory__m_getInstance_3__pOOO__xABHashtable_AllBinaryLayer_GameInput (this p_hashtable p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_hashtable : i64 = p_hashtable
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    return (HorizontaRotationManeuverAI__new_2 (deref l_ownerLayerInterface) (deref l_gameInput))

