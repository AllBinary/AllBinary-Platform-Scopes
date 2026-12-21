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
# jpackage org.allbinary.game.ai
# jclass BasicAI extends ArtificialIntelligence implements GameKeyEventSourceInterface
# jfield BasicAI logUtil commonStrings gameKeyEventFactory ownerLayerInterface gameInput lastKey
global BasicAI__sinit = 0:i64
global BasicAI__sv_AI_VISITOR = 0:i64
# jsig BasicAI__sget_AI_VISITOR -> i64
fn BasicAI__sget_AI_VISITOR ()
    returning i64
    (BasicAI__clinit)
    return (deref BasicAI__sv_AI_VISITOR)
# jsig BasicAI__sset_AI_VISITOR i64 -> i64
fn BasicAI__sset_AI_VISITOR (v)
    returning i64
    let v = (jI v)
    (BasicAI__clinit)
    BasicAI__sv_AI_VISITOR = v
    return v
global BasicAI__sv_ID = 0:i64
# jsig BasicAI__sget_ID -> i64
fn BasicAI__sget_ID ()
    returning i64
    (BasicAI__clinit)
    return (deref BasicAI__sv_ID)
# jsig BasicAI__sset_ID i64 -> i64
fn BasicAI__sset_ID (v)
    returning i64
    let v = (jI v)
    (BasicAI__clinit)
    BasicAI__sv_ID = v
    return v
# jsig BasicAI__clinit -> i64
fn BasicAI__clinit ()
    returning i64
    if ((deref BasicAI__sinit) != 0:i64)
        return 0:i64
    BasicAI__sinit = 1:i64
    (ArtificialIntelligence__clinit)
    BasicAI__sv_AI_VISITOR = (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 2:i64)
    BasicAI__sv_ID = (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 1:i64)
    return 0:i64
# jsig BasicAI__initFields i64 -> i64
fn BasicAI__initFields (this)
    returning i64
    let this = (jI this)
    (BasicAI__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicAI__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicAI__uset_gameKeyEventFactory this (GameKeyEventFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicAI__uset_lastKey this -1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicAI__init_2 i64 i64 i64 -> i64
fn BasicAI__init_2 (this p_ownerLayerInterface p_gameInput)
    returning i64
    let this = (jI this)
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    local l_ownerLayerInterface : i64 = p_ownerLayerInterface
    local l_gameInput : i64 = p_gameInput
    (ArtificialIntelligence__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicAI__initFields this)
    (BasicAI__uset_ownerLayerInterface this (deref l_ownerLayerInterface))
    (BasicAI__uset_gameInput this (deref l_gameInput))
    return 0:i64
# jsig BasicAI__new_2 i64 i64 -> i64
fn BasicAI__new_2 (p_ownerLayerInterface p_gameInput)
    returning i64
    let p_ownerLayerInterface = (jI p_ownerLayerInterface)
    let p_gameInput = (jI p_gameInput)
    (BasicAI__clinit)
    local this : i64 = (jnew (deref jcid_BasicAI) (deref jsize_BasicAI))
    (BasicAI__init_2 (deref this) p_ownerLayerInterface p_gameInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicAI__m_processAI_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn BasicAI__m_processAI_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (BasicAI__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicAI__m_processKeyAI_1__pI i64 i64 -> i64
fn BasicAI__m_processKeyAI_1__pI (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    if (jt (jb ((deref l_key) != -1:i64)))
        (jm_add_1__hU (BasicAI__uget_gameInput this) (jm_getInstanceForKey_2__hOI (BasicAI__uget_gameKeyEventFactory this) this (deref l_key)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig BasicAI__m_setLastKey_1__pI i64 i64 -> i64
fn BasicAI__m_setLastKey_1__pI (this p_lastKey)
    returning i64
    let this = (jI this)
    let p_lastKey = (jI p_lastKey)
    local l_lastKey : i64 = p_lastKey
    (BasicAI__uset_lastKey this (deref l_lastKey))
    return 0:i64
# jsig BasicAI__m_getLastKey_0 i64 -> i64
fn BasicAI__m_getLastKey_0 (this)
    returning i64
    let this = (jI this)
    return (BasicAI__uget_lastKey this)
# jsig BasicAI__m_getOwnerLayerInterface_0 i64 -> i64
fn BasicAI__m_getOwnerLayerInterface_0 (this)
    returning i64
    let this = (jI this)
    return (BasicAI__uget_ownerLayerInterface this)
# jsig BasicAI__m_getGameInput_0 i64 -> i64
fn BasicAI__m_getGameInput_0 (this)
    returning i64
    let this = (jI this)
    return (BasicAI__uget_gameInput this)
# jsig BasicAI__m_getName_0 i64 -> i64
fn BasicAI__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (jr_classNameOf this)
# jsig BasicAI__m_toString_0 i64 -> i64
fn BasicAI__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " LastKey: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (CanvasUtil__s_getKeyName_1__hI (jm_getLastKey_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig BasicAI__m_getSourceId_0 i64 -> i64
fn BasicAI__m_getSourceId_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64

