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
# jpackage org.allbinary.game.input.event
# jclass GameKeyEvent extends AllBinaryEventObject
# jfield GameKeyEvent sourceId repeated key gameActionKey originalKey
global GameKeyEvent__sinit = 0:i64
global GameKeyEvent__sv_NONE = 0:i64
# jsig GameKeyEvent__sget_NONE -> i64
fn GameKeyEvent__sget_NONE ()
    returning i64
    (GameKeyEvent__clinit)
    return (deref GameKeyEvent__sv_NONE)
# jsig GameKeyEvent__sset_NONE i64 -> i64
fn GameKeyEvent__sset_NONE (v)
    returning i64
    let v = (jI v)
    (GameKeyEvent__clinit)
    GameKeyEvent__sv_NONE = v
    return v
# jsig GameKeyEvent__clinit -> i64
fn GameKeyEvent__clinit ()
    returning i64
    if ((deref GameKeyEvent__sinit) != 0:i64)
        return 0:i64
    GameKeyEvent__sinit = 1:i64
    (AllBinaryEventObject__clinit)
    GameKeyEvent__sv_NONE = (GameKeyEvent__new_6 (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)) -1:i64 -1:i64 -1:i64 -1:i64 0:i64)
    return 0:i64
# jsig GameKeyEvent__initFields i64 -> i64
fn GameKeyEvent__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameKeyEvent__s_createEvent_3__pOII i64 i64 i64 -> i64
fn GameKeyEvent__s_createEvent_3__pOII (p_anyType p_sourceId p_key)
    returning i64
    let p_anyType = (jI p_anyType)
    let p_sourceId = (jI p_sourceId)
    let p_key = (jI p_key)
    (GameKeyEvent__clinit)
    local l_anyType : i64 = p_anyType
    local l_sourceId : i64 = p_sourceId
    local l_key : i64 = p_key
    return (GameKeyEvent__new_6 (deref l_anyType) (deref l_sourceId) 0:i64 0:i64 (deref l_key) 0:i64)
# jsig GameKeyEvent__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn GameKeyEvent__init_6 (this p_anyType p_sourceId p_originalKey p_gameActionKey p_key p_repeated)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    let p_sourceId = (jI p_sourceId)
    let p_originalKey = (jI p_originalKey)
    let p_gameActionKey = (jI p_gameActionKey)
    let p_key = (jI p_key)
    let p_repeated = (jI p_repeated)
    local l_anyType : i64 = p_anyType
    local l_sourceId : i64 = p_sourceId
    local l_originalKey : i64 = p_originalKey
    local l_gameActionKey : i64 = p_gameActionKey
    local l_key : i64 = p_key
    local l_repeated : i64 = p_repeated
    (AllBinaryEventObject__init_1 this (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyEvent__initFields this)
    (GameKeyEvent__uset_sourceId this (deref l_sourceId))
    (jm_setOriginalKey_1__hI this (deref l_originalKey))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyEvent__uset_key this (deref l_key))
    (jm_setGameActionKey_1__hI this (deref l_gameActionKey))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setRepeatEvents_1__hZ this (deref l_repeated))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameKeyEvent__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn GameKeyEvent__new_6 (p_anyType p_sourceId p_originalKey p_gameActionKey p_key p_repeated)
    returning i64
    let p_anyType = (jI p_anyType)
    let p_sourceId = (jI p_sourceId)
    let p_originalKey = (jI p_originalKey)
    let p_gameActionKey = (jI p_gameActionKey)
    let p_key = (jI p_key)
    let p_repeated = (jI p_repeated)
    (GameKeyEvent__clinit)
    local this : i64 = (jnew (deref jcid_GameKeyEvent) (deref jsize_GameKeyEvent))
    (GameKeyEvent__init_6 (deref this) p_anyType p_sourceId p_originalKey p_gameActionKey p_key p_repeated)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameKeyEvent__m_init_1__pO__xAny i64 i64 -> i64
fn GameKeyEvent__m_init_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (jm_setSource_1__hO__xAny this (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameKeyEvent__m_setRepeatEvents_1__pZ i64 i64 -> i64
fn GameKeyEvent__m_setRepeatEvents_1__pZ (this p_repeated)
    returning i64
    let this = (jI this)
    let p_repeated = (jI p_repeated)
    local l_repeated : i64 = p_repeated
    (GameKeyEvent__uset_repeated this (deref l_repeated))
    return 0:i64
# jsig GameKeyEvent__m_hasRepeatEvents_0 i64 -> i64
fn GameKeyEvent__m_hasRepeatEvents_0 (this)
    returning i64
    let this = (jI this)
    return (GameKeyEvent__uget_repeated this)
# jsig GameKeyEvent__m_getKey_0 i64 -> i64
fn GameKeyEvent__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (GameKeyEvent__uget_key this)
# jsig GameKeyEvent__m_toString_0 i64 -> i64
fn GameKeyEvent__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0AKey: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getKey_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig GameKeyEvent__m_getOriginalKey_0 i64 -> i64
fn GameKeyEvent__m_getOriginalKey_0 (this)
    returning i64
    let this = (jI this)
    return (GameKeyEvent__uget_originalKey this)
# jsig GameKeyEvent__m_setOriginalKey_1__pI i64 i64 -> i64
fn GameKeyEvent__m_setOriginalKey_1__pI (this p_originalKey)
    returning i64
    let this = (jI this)
    let p_originalKey = (jI p_originalKey)
    local l_originalKey : i64 = p_originalKey
    (GameKeyEvent__uset_originalKey this (deref l_originalKey))
    return 0:i64
# jsig GameKeyEvent__m_getGameActionKey_0 i64 -> i64
fn GameKeyEvent__m_getGameActionKey_0 (this)
    returning i64
    let this = (jI this)
    return (GameKeyEvent__uget_gameActionKey this)
# jsig GameKeyEvent__m_setGameActionKey_1__pI i64 i64 -> i64
fn GameKeyEvent__m_setGameActionKey_1__pI (this p_gameActionKey)
    returning i64
    let this = (jI this)
    let p_gameActionKey = (jI p_gameActionKey)
    local l_gameActionKey : i64 = p_gameActionKey
    (GameKeyEvent__uset_gameActionKey this (deref l_gameActionKey))
    return 0:i64
# jsig GameKeyEvent__m_getSourceId_0 i64 -> i64
fn GameKeyEvent__m_getSourceId_0 (this)
    returning i64
    let this = (jI this)
    return (GameKeyEvent__uget_sourceId this)

