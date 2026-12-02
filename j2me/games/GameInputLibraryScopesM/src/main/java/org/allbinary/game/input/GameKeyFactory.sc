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
# jclass GameKeyFactory extends Object
# jfield GameKeyFactory NONE UP DOWN LEFT RIGHT KEY_POUND KEY_STAR KEY_NUM0 KEY_NUM1 KEY_NUM2 KEY_NUM3 KEY_NUM4 KEY_NUM5 KEY_NUM6 KEY_NUM7 KEY_NUM8 KEY_NUM9 GAME_A GAME_B GAME_C GAME_D FIRE LEVEL_DOWN LEVEL_UP
global GameKeyFactory__sinit = 0:i64
global GameKeyFactory__sv_instance = 0:i64
# jsig GameKeyFactory__sget_instance -> i64
fn GameKeyFactory__sget_instance ()
    returning i64
    (GameKeyFactory__clinit)
    return (deref GameKeyFactory__sv_instance)
# jsig GameKeyFactory__sset_instance i64 -> i64
fn GameKeyFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameKeyFactory__clinit)
    GameKeyFactory__sv_instance = v
    return v
# jsig GameKeyFactory__clinit -> i64
fn GameKeyFactory__clinit ()
    returning i64
    if ((deref GameKeyFactory__sinit) != 0:i64)
        return 0:i64
    GameKeyFactory__sinit = 1:i64
    (Object__clinit)
    GameKeyFactory__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig GameKeyFactory__initFields i64 -> i64
fn GameKeyFactory__initFields (this)
    returning i64
    let this = (jI this)
    (GameKeyFactory__uset_NONE this (GameKey__new_2 (ji ((jgetf_MAX (InputFactory__s_getInstance_0)) - 1:i64)) (jr_str "None")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyFactory__uset_UP this (GameKey__new_2 (Canvas__sget_UP) (jgetf_UP (CommonPhoneStrings__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyFactory__uset_DOWN this (GameKey__new_2 (Canvas__sget_DOWN) (jgetf_DOWN (CommonPhoneStrings__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyFactory__uset_LEFT this (GameKey__new_2 (Canvas__sget_LEFT) (jgetf_LEFT (CommonPhoneStrings__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyFactory__uset_RIGHT this (GameKey__new_2 (Canvas__sget_RIGHT) (jgetf_RIGHT (CommonPhoneStrings__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyFactory__uset_KEY_POUND this (GameKey__new_2 (Canvas__sget_KEY_POUND) (jr_str "POUND")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyFactory__uset_KEY_STAR this (GameKey__new_2 (Canvas__sget_KEY_STAR) (jr_str "STAR")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyFactory__uset_KEY_NUM0 this (GameKey__new_2 (Canvas__sget_KEY_NUM0) (jgetf_ZERO (CommonPhoneStrings__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyFactory__uset_KEY_NUM1 this (GameKey__new_2 (Canvas__sget_KEY_NUM1) (jgetf_ONE (CommonPhoneStrings__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyFactory__uset_KEY_NUM2 this (GameKey__new_2 (Canvas__sget_KEY_NUM2) (jgetf_TWO (CommonPhoneStrings__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyFactory__uset_KEY_NUM3 this (GameKey__new_2 (Canvas__sget_KEY_NUM3) (jgetf_THREE (CommonPhoneStrings__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyFactory__uset_KEY_NUM4 this (GameKey__new_2 (Canvas__sget_KEY_NUM4) (jgetf_FOUR (CommonPhoneStrings__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyFactory__uset_KEY_NUM5 this (GameKey__new_2 (Canvas__sget_KEY_NUM5) (jgetf_FIVE (CommonPhoneStrings__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyFactory__uset_KEY_NUM6 this (GameKey__new_2 (Canvas__sget_KEY_NUM6) (jgetf_SIX (CommonPhoneStrings__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyFactory__uset_KEY_NUM7 this (GameKey__new_2 (Canvas__sget_KEY_NUM7) (jgetf_SEVEN (CommonPhoneStrings__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyFactory__uset_KEY_NUM8 this (GameKey__new_2 (Canvas__sget_KEY_NUM8) (jgetf_EIGHT (CommonPhoneStrings__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyFactory__uset_KEY_NUM9 this (GameKey__new_2 (Canvas__sget_KEY_NUM9) (jgetf_NINE (CommonPhoneStrings__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyFactory__uset_GAME_A this (GameKey__new_2 (Canvas__sget_GAME_A) (jr_str "Game A")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyFactory__uset_GAME_B this (GameKey__new_2 (Canvas__sget_GAME_B) (jr_str "Game B")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyFactory__uset_GAME_C this (GameKey__new_2 (Canvas__sget_GAME_C) (jr_str "Game C")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyFactory__uset_GAME_D this (GameKey__new_2 (Canvas__sget_GAME_D) (jr_str "Game D")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyFactory__uset_FIRE this (GameKey__new_2 (Canvas__sget_FIRE) (jgetf_FIRE (CommonPhoneStrings__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyFactory__uset_LEVEL_DOWN this (GameKey__new_2 (ji ((Canvas__sget_KEY_NUM9) + 1:i64)) (jr_str "Cheat Level Up")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyFactory__uset_LEVEL_UP this (GameKey__new_2 (ji ((Canvas__sget_KEY_NUM9) + 2:i64)) (jr_str "Cheat Level Down")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameKeyFactory__init_0 i64 -> i64
fn GameKeyFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameKeyFactory__initFields this)
# jsig GameKeyFactory__new_0 -> i64
fn GameKeyFactory__new_0 ()
    returning i64
    (GameKeyFactory__clinit)
    local this : i64 = (jnew (deref jcid_GameKeyFactory) (deref jsize_GameKeyFactory))
    (GameKeyFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameKeyFactory__s_getInstance_0 -> i64
fn GameKeyFactory__s_getInstance_0 ()
    returning i64
    (GameKeyFactory__clinit)
    if (jt (jb ((GameKeyFactory__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (GameKeyFactory__sset_instance (GameKeyFactory__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (GameKeyFactory__sget_instance)

