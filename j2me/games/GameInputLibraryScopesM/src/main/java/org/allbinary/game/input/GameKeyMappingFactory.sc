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
# jpackage org.allbinary.game.input
# jclass GameKeyMappingFactory extends Object
# jfield GameKeyMappingFactory intKeyToGameKey
global GameKeyMappingFactory__sinit = 0:i64
global GameKeyMappingFactory__sv_instance = 0:i64
# jsig GameKeyMappingFactory__sget_instance -> i64
fn GameKeyMappingFactory__sget_instance ()
    returning i64
    (GameKeyMappingFactory__clinit)
    return (deref GameKeyMappingFactory__sv_instance)
# jsig GameKeyMappingFactory__sset_instance i64 -> i64
fn GameKeyMappingFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameKeyMappingFactory__clinit)
    GameKeyMappingFactory__sv_instance = v
    return v
# jsig GameKeyMappingFactory__clinit -> i64
fn GameKeyMappingFactory__clinit ()
    returning i64
    if ((deref GameKeyMappingFactory__sinit) != 0:i64)
        return 0:i64
    GameKeyMappingFactory__sinit = 1:i64
    (Object__clinit)
    GameKeyMappingFactory__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig GameKeyMappingFactory__initFields i64 -> i64
fn GameKeyMappingFactory__initFields (this)
    returning i64
    let this = (jI this)
    (GameKeyMappingFactory__uset_intKeyToGameKey this (jr_newArray (jgetf_MAX (InputFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameKeyMappingFactory__s_getInstance_0 -> i64
fn GameKeyMappingFactory__s_getInstance_0 ()
    returning i64
    (GameKeyMappingFactory__clinit)
    if (jt (jb ((GameKeyMappingFactory__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (GameKeyMappingFactory__sset_instance (GameKeyMappingFactory__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (GameKeyMappingFactory__sget_instance)
# jsig GameKeyMappingFactory__init_0 i64 -> i64
fn GameKeyMappingFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyMappingFactory__initFields this)
    local l_gameKeyFactory : i64 = (GameKeyFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameKey_1__hU this (jgetf_NONE (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameKey_1__hU this (jgetf_UP (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameKey_1__hU this (jgetf_DOWN (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameKey_1__hU this (jgetf_LEFT (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameKey_1__hU this (jgetf_RIGHT (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameKey_1__hU this (jgetf_KEY_POUND (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameKey_1__hU this (jgetf_KEY_STAR (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameKey_1__hU this (jgetf_KEY_NUM0 (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameKey_1__hU this (jgetf_KEY_NUM1 (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameKey_1__hU this (jgetf_KEY_NUM2 (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameKey_1__hU this (jgetf_KEY_NUM3 (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameKey_1__hU this (jgetf_KEY_NUM4 (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameKey_1__hU this (jgetf_KEY_NUM5 (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameKey_1__hU this (jgetf_KEY_NUM6 (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameKey_1__hU this (jgetf_KEY_NUM7 (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameKey_1__hU this (jgetf_KEY_NUM8 (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameKey_1__hU this (jgetf_KEY_NUM9 (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameKey_1__hU this (jgetf_GAME_A (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameKey_1__hU this (jgetf_GAME_B (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameKey_1__hU this (jgetf_GAME_C (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameKey_1__hU this (jgetf_GAME_D (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameKey_1__hU this (jgetf_FIRE (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameKey_1__hU this (jgetf_LEVEL_DOWN (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setGameKey_1__hU this (jgetf_LEVEL_UP (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameKeyMappingFactory__new_0 -> i64
fn GameKeyMappingFactory__new_0 ()
    returning i64
    (GameKeyMappingFactory__clinit)
    local this : i64 = (jnew (deref jcid_GameKeyMappingFactory) (deref jsize_GameKeyMappingFactory))
    (GameKeyMappingFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameKeyMappingFactory__m_getGameKey_1__pI i64 i64 -> i64
fn GameKeyMappingFactory__m_getGameKey_1__pI (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    return (jr_aget (GameKeyMappingFactory__uget_intKeyToGameKey this) (deref l_key))
# jsig GameKeyMappingFactory__m_setGameKey_1__pO__xGameKey i64 i64 -> i64
fn GameKeyMappingFactory__m_setGameKey_1__pO__xGameKey (this p_gameKey)
    returning i64
    let this = (jI this)
    let p_gameKey = (jI p_gameKey)
    local l_gameKey : i64 = p_gameKey
    (jr_aset (GameKeyMappingFactory__uget_intKeyToGameKey this) (jm_getId_0 (deref l_gameKey)) (deref l_gameKey))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

