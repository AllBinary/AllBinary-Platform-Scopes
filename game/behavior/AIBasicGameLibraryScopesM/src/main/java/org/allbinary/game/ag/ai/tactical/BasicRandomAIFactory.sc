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
# jpackage org.allbinary.game.ag.ai.tactical
# jclass BasicRandomAIFactory extends Object implements ArtificialIntelligenceInterfaceFactoryInterface
global BasicRandomAIFactory__sinit = 0:i64
# jsig BasicRandomAIFactory__clinit -> i64
fn BasicRandomAIFactory__clinit ()
    returning i64
    if ((deref BasicRandomAIFactory__sinit) != 0:i64)
        return 0:i64
    BasicRandomAIFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicRandomAIFactory__initFields i64 -> i64
fn BasicRandomAIFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicRandomAIFactory__init_0 i64 -> i64
fn BasicRandomAIFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BasicRandomAIFactory__initFields this)
# jsig BasicRandomAIFactory__new_0 -> i64
fn BasicRandomAIFactory__new_0 ()
    returning i64
    (BasicRandomAIFactory__clinit)
    local this : i64 = (jnew (deref jcid_BasicRandomAIFactory) (deref jsize_BasicRandomAIFactory))
    (BasicRandomAIFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicRandomAIFactory__m_getInstance_3__pOOO__xABHashtable_AllBinaryLayer_GameInput i64 i64 i64 i64 -> i64
fn BasicRandomAIFactory__m_getInstance_3__pOOO__xABHashtable_AllBinaryLayer_GameInput (this p_hashtable p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_hashtable : i64 = p_hashtable
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    local l_visitor : i64 = (jm_get_1__hO__xAny (deref l_hashtable) (BasicAI__sget_AI_VISITOR))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_visitor) == 0:i64)))
        (jthrow (Exception__new_1 (jr_str "No Visitor Provided")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_inputProbability : i64 = (jm_get_1__hO__xAny (deref l_hashtable) (InputProbability__sget_INPUT_PROBABILITY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BasicRandomAI__new_4 (deref l_ownerLayerInterface) (deref l_gameInput) (deref l_inputProbability) (deref l_visitor))

