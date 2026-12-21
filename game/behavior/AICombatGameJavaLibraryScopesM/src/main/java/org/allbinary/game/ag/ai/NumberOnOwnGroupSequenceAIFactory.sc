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
# jclass NumberOnOwnGroupSequenceAIFactory extends Object
# jfield NumberOnOwnGroupSequenceAIFactory logUtil
global NumberOnOwnGroupSequenceAIFactory__sinit = 0:i64
# jsig NumberOnOwnGroupSequenceAIFactory__clinit -> i64
fn NumberOnOwnGroupSequenceAIFactory__clinit ()
    returning i64
    if ((deref NumberOnOwnGroupSequenceAIFactory__sinit) != 0:i64)
        return 0:i64
    NumberOnOwnGroupSequenceAIFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig NumberOnOwnGroupSequenceAIFactory__initFields i64 -> i64
fn NumberOnOwnGroupSequenceAIFactory__initFields (this)
    returning i64
    let this = (jI this)
    (NumberOnOwnGroupSequenceAIFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NumberOnOwnGroupSequenceAIFactory__init_0 i64 -> i64
fn NumberOnOwnGroupSequenceAIFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NumberOnOwnGroupSequenceAIFactory__initFields this)
# jsig NumberOnOwnGroupSequenceAIFactory__new_0 -> i64
fn NumberOnOwnGroupSequenceAIFactory__new_0 ()
    returning i64
    (NumberOnOwnGroupSequenceAIFactory__clinit)
    local this : i64 = (jnew (deref jcid_NumberOnOwnGroupSequenceAIFactory) (deref jsize_NumberOnOwnGroupSequenceAIFactory))
    (NumberOnOwnGroupSequenceAIFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NumberOnOwnGroupSequenceAIFactory__m_getInstance_4__pOAOO__xABHashtable_ArtificialIntelligenceInterfaceA_AllBinaryLayer_GameInput i64 i64 i64 i64 i64 -> i64
fn NumberOnOwnGroupSequenceAIFactory__m_getInstance_4__pOAOO__xABHashtable_ArtificialIntelligenceInterfaceA_AllBinaryLayer_GameInput (this p_hashtable p_artificialIntelligenceInterface p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    let p_artificialIntelligenceInterface = (jI p_artificialIntelligenceInterface)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_hashtable : i64 = p_hashtable
    local l_artificialIntelligenceInterface : i64 = p_artificialIntelligenceInterface
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    local l_integerArray : i64 = (jgetf_NUMBER_ON_SAME_TEAM_SEQUENCE (NumberInSameGroupSequence__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_list : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N71284 : bool = true
    loop ()
        if (not (deref jfirst_N71284))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71284 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_integerArray))))))
            break;
        local l_integerCanBeNull : i64 = (jm_get_1__hO__xAny (deref l_hashtable) (jr_aget (deref l_integerArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_integerCanBeNull) == 0:i64)))
            break;
        (jm_add_1__hO__xAny (deref l_list) (deref l_integerCanBeNull))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Total AI Properties: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (deref l_list)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " == Total AI: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jr_alen (deref l_artificialIntelligenceInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " + 1"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (NumberOnOwnGroupSequenceAIFactory__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_GET_INSTANCE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((ji ((jr_alen (deref l_artificialIntelligenceInterface)) - 1:i64)) > (jm_size_0 (deref l_list)))))
        (jthrow (Exception__new_1 (jr_str "Not enough AI properties.")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((ji ((jr_alen (deref l_artificialIntelligenceInterface)) - 1:i64)) < (jm_size_0 (deref l_list)))))
        (jthrow (Exception__new_1 (jr_str "Too Many AI properties.")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_numberOnSameTeam : i64 = (jr_newArray (jm_size_0 (deref l_list)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N72048 : bool = true
    loop ()
        if (not (deref jfirst_N72048))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72048 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_numberOnSameTeam))))))
            break;
        (jr_aset (deref l_numberOnSameTeam) (deref l_index) (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NumberOnOwnGroupSequenceAI__new_4 (deref l_numberOnSameTeam) (deref l_artificialIntelligenceInterface) (deref l_ownerLayerInterface) (deref l_gameInput))

