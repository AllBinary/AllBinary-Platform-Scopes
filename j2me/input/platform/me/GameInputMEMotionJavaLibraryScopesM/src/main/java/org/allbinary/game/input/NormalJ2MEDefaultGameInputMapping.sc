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
# jclass NormalJ2MEDefaultGameInputMapping extends PersistentInputMapping
global NormalJ2MEDefaultGameInputMapping__sinit = 0:i64
# jsig NormalJ2MEDefaultGameInputMapping__clinit -> i64
fn NormalJ2MEDefaultGameInputMapping__clinit ()
    returning i64
    if ((deref NormalJ2MEDefaultGameInputMapping__sinit) != 0:i64)
        return 0:i64
    NormalJ2MEDefaultGameInputMapping__sinit = 1:i64
    (PersistentInputMapping__clinit)
    return 0:i64
# jsig NormalJ2MEDefaultGameInputMapping__initFields i64 -> i64
fn NormalJ2MEDefaultGameInputMapping__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NormalJ2MEDefaultGameInputMapping__init_0 i64 -> i64
fn NormalJ2MEDefaultGameInputMapping__init_0 (this)
    returning i64
    let this = (jI this)
    (PersistentInputMapping__init_1 this (jgetf_DEFAULT_INPUT_MAPPING_RECORD_ID (GamePersistanceStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NormalJ2MEDefaultGameInputMapping__initFields this)
    local l_inputToGameKeyMapping : i64 = (jm_getInputMapping_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameKeyFactory : i64 = (GameKeyFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_UP (deref l_gameKeyFactory)) (jgetf_KEY_NUM2 (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_LEFT (deref l_gameKeyFactory)) (jgetf_KEY_NUM4 (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_RIGHT (deref l_gameKeyFactory)) (jgetf_KEY_NUM6 (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_DOWN (deref l_gameKeyFactory)) (jgetf_KEY_NUM8 (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM1 (deref l_gameKeyFactory)) (jgetf_GAME_A (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM3 (deref l_gameKeyFactory)) (jgetf_GAME_B (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM7 (deref l_gameKeyFactory)) (jgetf_GAME_C (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM9 (deref l_gameKeyFactory)) (jgetf_GAME_D (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_LEVEL_DOWN (deref l_gameKeyFactory)) (jgetf_LEVEL_DOWN (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_LEVEL_UP (deref l_gameKeyFactory)) (jgetf_LEVEL_UP (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_UP (deref l_gameKeyFactory)) (jgetf_UP (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_DOWN (deref l_gameKeyFactory)) (jgetf_DOWN (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_LEFT (deref l_gameKeyFactory)) (jgetf_LEFT (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_RIGHT (deref l_gameKeyFactory)) (jgetf_RIGHT (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_POUND (deref l_gameKeyFactory)) (jgetf_KEY_POUND (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_STAR (deref l_gameKeyFactory)) (jgetf_KEY_STAR (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM1 (deref l_gameKeyFactory)) (jgetf_KEY_NUM1 (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM3 (deref l_gameKeyFactory)) (jgetf_KEY_NUM3 (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM5 (deref l_gameKeyFactory)) (jgetf_KEY_NUM5 (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM7 (deref l_gameKeyFactory)) (jgetf_KEY_NUM7 (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM9 (deref l_gameKeyFactory)) (jgetf_KEY_NUM9 (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM0 (deref l_gameKeyFactory)) (jgetf_KEY_NUM0 (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM1 (deref l_gameKeyFactory)) (jgetf_FIRE (deref l_gameKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NormalJ2MEDefaultGameInputMapping__new_0 -> i64
fn NormalJ2MEDefaultGameInputMapping__new_0 ()
    returning i64
    (NormalJ2MEDefaultGameInputMapping__clinit)
    local this : i64 = (jnew (deref jcid_NormalJ2MEDefaultGameInputMapping) (deref jsize_NormalJ2MEDefaultGameInputMapping))
    (NormalJ2MEDefaultGameInputMapping__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

