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
# jclass MotionLaptopDefaultGameInputMapping extends PersistentInputMapping
global MotionLaptopDefaultGameInputMapping__sinit = 0:i64
# jsig MotionLaptopDefaultGameInputMapping__clinit -> i64
fn MotionLaptopDefaultGameInputMapping__clinit ()
    returning i64
    if ((deref MotionLaptopDefaultGameInputMapping__sinit) != 0:i64)
        return 0:i64
    MotionLaptopDefaultGameInputMapping__sinit = 1:i64
    (PersistentInputMapping__clinit)
    return 0:i64
# jsig MotionLaptopDefaultGameInputMapping__initFields i64 -> i64
fn MotionLaptopDefaultGameInputMapping__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MotionLaptopDefaultGameInputMapping__init_0 i64 -> i64
fn MotionLaptopDefaultGameInputMapping__init_0 (this)
    returning i64
    let this = (jI this)
    (PersistentInputMapping__init_1 this (jgetf_DEFAULT_INPUT_MAPPING_RECORD_ID (GamePersistanceStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionLaptopDefaultGameInputMapping__initFields this)
    local l_pcKeyFactory : i64 = (PCKeyFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputToGameKeyMapping : i64 = (jm_getInputMapping_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameKeyFactory : i64 = (GameKeyFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchMotionGestureFactory : i64 = (TouchMotionGestureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_basicTouchInputFactory : i64 = (BasicTouchInputFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_FIRE (deref l_gameKeyFactory)) (jgetf_ENTER (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM1 (deref l_gameKeyFactory)) (jgetf_FOUR (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM1 (deref l_gameKeyFactory)) (jgetf__P (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM1 (deref l_gameKeyFactory)) (jgetf_p (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_UP (deref l_gameKeyFactory)) (jgetf_DPAD_UP (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_DOWN (deref l_gameKeyFactory)) (jgetf_DPAD_DOWN (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_LEFT (deref l_gameKeyFactory)) (jgetf_DPAD_LEFT (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_RIGHT (deref l_gameKeyFactory)) (jgetf_DPAD_RIGHT (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM7 (deref l_gameKeyFactory)) (jgetf__Y (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM9 (deref l_gameKeyFactory)) (jgetf__I (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_UP (deref l_gameKeyFactory)) (jgetf__U (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_LEFT (deref l_gameKeyFactory)) (jgetf__H (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_RIGHT (deref l_gameKeyFactory)) (jgetf__J (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_DOWN (deref l_gameKeyFactory)) (jgetf__N (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM5 (deref l_gameKeyFactory)) (jgetf__M (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM7 (deref l_gameKeyFactory)) (jgetf_y (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM9 (deref l_gameKeyFactory)) (jgetf_i (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_UP (deref l_gameKeyFactory)) (jgetf_u (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_LEFT (deref l_gameKeyFactory)) (jgetf_h (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_RIGHT (deref l_gameKeyFactory)) (jgetf_j (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_DOWN (deref l_gameKeyFactory)) (jgetf_n (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM5 (deref l_gameKeyFactory)) (jgetf_m (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM7 (deref l_gameKeyFactory)) (jgetf__Q (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM9 (deref l_gameKeyFactory)) (jgetf__E (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_UP (deref l_gameKeyFactory)) (jgetf__W (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_LEFT (deref l_gameKeyFactory)) (jgetf__A (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_RIGHT (deref l_gameKeyFactory)) (jgetf__D (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_DOWN (deref l_gameKeyFactory)) (jgetf__S (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM5 (deref l_gameKeyFactory)) (jgetf__X (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM7 (deref l_gameKeyFactory)) (jgetf_q (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM9 (deref l_gameKeyFactory)) (jgetf_e (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_UP (deref l_gameKeyFactory)) (jgetf_w (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_LEFT (deref l_gameKeyFactory)) (jgetf_a (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_RIGHT (deref l_gameKeyFactory)) (jgetf_d (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_DOWN (deref l_gameKeyFactory)) (jgetf_s (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM5 (deref l_gameKeyFactory)) (jgetf_x (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_UP (deref l_gameKeyFactory)) (jgetf_UP (deref l_touchMotionGestureFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_DOWN (deref l_gameKeyFactory)) (jgetf_DOWN (deref l_touchMotionGestureFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_LEFT (deref l_gameKeyFactory)) (jgetf_LEFT (deref l_touchMotionGestureFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_RIGHT (deref l_gameKeyFactory)) (jgetf_RIGHT (deref l_touchMotionGestureFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_UP (deref l_gameKeyFactory)) (jgetf_UP (deref l_basicTouchInputFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_LEFT (deref l_gameKeyFactory)) (jgetf_LEFT (deref l_basicTouchInputFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_RIGHT (deref l_gameKeyFactory)) (jgetf_RIGHT (deref l_basicTouchInputFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_DOWN (deref l_gameKeyFactory)) (jgetf_DOWN (deref l_basicTouchInputFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM0 (deref l_gameKeyFactory)) (jgetf_SPECIAL_BUTTON_FIVE (deref l_basicTouchInputFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM7 (deref l_gameKeyFactory)) (jgetf_SPECIAL_BUTTON_FOUR (deref l_basicTouchInputFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM9 (deref l_gameKeyFactory)) (jgetf_SPECIAL_BUTTON_THREE (deref l_basicTouchInputFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM1 (deref l_gameKeyFactory)) (jgetf_SPECIAL_BUTTON_TWO (deref l_basicTouchInputFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM3 (deref l_gameKeyFactory)) (jgetf_SPECIAL_BUTTON_ONE (deref l_basicTouchInputFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM2 (deref l_gameKeyFactory)) (jgetf_SPECIAL_BUTTON_SIX (deref l_basicTouchInputFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM3 (deref l_gameKeyFactory)) (jgetf_THREE (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM0 (deref l_gameKeyFactory)) (jgetf_ZERO (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM0 (deref l_gameKeyFactory)) (jgetf_ONE (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_NUM0 (deref l_gameKeyFactory)) (jgetf_SPACE (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_POUND (deref l_gameKeyFactory)) (jgetf_DEL (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_POUND (deref l_gameKeyFactory)) (jgetf_TWO (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_STAR (deref l_gameKeyFactory)) (jgetf_ESCAPE (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_KEY_STAR (deref l_gameKeyFactory)) (jgetf_STAR (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_LEVEL_DOWN (deref l_gameKeyFactory)) (jgetf_COMMA (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_2__hUU (deref l_inputToGameKeyMapping) (jgetf_LEVEL_UP (deref l_gameKeyFactory)) (jgetf_PERIOD (deref l_pcKeyFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MotionLaptopDefaultGameInputMapping__new_0 -> i64
fn MotionLaptopDefaultGameInputMapping__new_0 ()
    returning i64
    (MotionLaptopDefaultGameInputMapping__clinit)
    local this : i64 = (jnew (deref jcid_MotionLaptopDefaultGameInputMapping) (deref jsize_MotionLaptopDefaultGameInputMapping))
    (MotionLaptopDefaultGameInputMapping__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

