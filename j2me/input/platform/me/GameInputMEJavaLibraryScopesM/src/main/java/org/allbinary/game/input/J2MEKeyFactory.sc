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
# jclass J2MEKeyFactory extends Object
# jfield J2MEKeyFactory gameKeyFactory
global J2MEKeyFactory__sinit = 0:i64
global J2MEKeyFactory__sv_instance = 0:i64
# jsig J2MEKeyFactory__sget_instance -> i64
fn J2MEKeyFactory__sget_instance ()
    returning i64
    (J2MEKeyFactory__clinit)
    return (deref J2MEKeyFactory__sv_instance)
# jsig J2MEKeyFactory__sset_instance i64 -> i64
fn J2MEKeyFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (J2MEKeyFactory__clinit)
    J2MEKeyFactory__sv_instance = v
    return v
# jsig J2MEKeyFactory__clinit -> i64
fn J2MEKeyFactory__clinit ()
    returning i64
    if ((deref J2MEKeyFactory__sinit) != 0:i64)
        return 0:i64
    J2MEKeyFactory__sinit = 1:i64
    (Object__clinit)
    J2MEKeyFactory__sv_instance = (J2MEKeyFactory__new_0)
    return 0:i64
# jsig J2MEKeyFactory__initFields i64 -> i64
fn J2MEKeyFactory__initFields (this)
    returning i64
    let this = (jI this)
    (J2MEKeyFactory__uset_gameKeyFactory this (GameKeyFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig J2MEKeyFactory__s_getInstance_0 -> i64
fn J2MEKeyFactory__s_getInstance_0 ()
    returning i64
    (J2MEKeyFactory__clinit)
    return (J2MEKeyFactory__sget_instance)
# jsig J2MEKeyFactory__init_0 i64 -> i64
fn J2MEKeyFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (J2MEKeyFactory__initFields this)
    return 0:i64
# jsig J2MEKeyFactory__new_0 -> i64
fn J2MEKeyFactory__new_0 ()
    returning i64
    (J2MEKeyFactory__clinit)
    local this : i64 = (jnew (deref jcid_J2MEKeyFactory) (deref jsize_J2MEKeyFactory))
    (J2MEKeyFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig J2MEKeyFactory__m_init_0 i64 -> i64
fn J2MEKeyFactory__m_init_0 (this)
    returning i64
    let this = (jI this)
    local l_gameKeyArray : i64 = (do (let ja1 = (jr_newArray 24:i64)) (jr_aput ja1 0:i64 (jgetf_DOWN (J2MEKeyFactory__uget_gameKeyFactory this))) (jr_aput ja1 1:i64 (jgetf_FIRE (J2MEKeyFactory__uget_gameKeyFactory this))) (jr_aput ja1 2:i64 (jgetf_GAME_A (J2MEKeyFactory__uget_gameKeyFactory this))) (jr_aput ja1 3:i64 (jgetf_GAME_B (J2MEKeyFactory__uget_gameKeyFactory this))) (jr_aput ja1 4:i64 (jgetf_GAME_C (J2MEKeyFactory__uget_gameKeyFactory this))) (jr_aput ja1 5:i64 (jgetf_GAME_D (J2MEKeyFactory__uget_gameKeyFactory this))) (jr_aput ja1 6:i64 (jgetf_KEY_NUM0 (J2MEKeyFactory__uget_gameKeyFactory this))) (jr_aput ja1 7:i64 (jgetf_KEY_NUM1 (J2MEKeyFactory__uget_gameKeyFactory this))) (jr_aput ja1 8:i64 (jgetf_KEY_NUM2 (J2MEKeyFactory__uget_gameKeyFactory this))) (jr_aput ja1 9:i64 (jgetf_KEY_NUM3 (J2MEKeyFactory__uget_gameKeyFactory this))) (jr_aput ja1 10:i64 (jgetf_KEY_NUM4 (J2MEKeyFactory__uget_gameKeyFactory this))) (jr_aput ja1 11:i64 (jgetf_KEY_NUM5 (J2MEKeyFactory__uget_gameKeyFactory this))) (jr_aput ja1 12:i64 (jgetf_KEY_NUM6 (J2MEKeyFactory__uget_gameKeyFactory this))) (jr_aput ja1 13:i64 (jgetf_KEY_NUM7 (J2MEKeyFactory__uget_gameKeyFactory this))) (jr_aput ja1 14:i64 (jgetf_KEY_NUM8 (J2MEKeyFactory__uget_gameKeyFactory this))) (jr_aput ja1 15:i64 (jgetf_KEY_NUM9 (J2MEKeyFactory__uget_gameKeyFactory this))) (jr_aput ja1 16:i64 (jgetf_KEY_POUND (J2MEKeyFactory__uget_gameKeyFactory this))) (jr_aput ja1 17:i64 (jgetf_KEY_STAR (J2MEKeyFactory__uget_gameKeyFactory this))) (jr_aput ja1 18:i64 (jgetf_LEFT (J2MEKeyFactory__uget_gameKeyFactory this))) (jr_aput ja1 19:i64 (jgetf_LEVEL_DOWN (J2MEKeyFactory__uget_gameKeyFactory this))) (jr_aput ja1 20:i64 (jgetf_LEVEL_UP (J2MEKeyFactory__uget_gameKeyFactory this))) (jr_aput ja1 21:i64 (jgetf_NONE (J2MEKeyFactory__uget_gameKeyFactory this))) (jr_aput ja1 22:i64 (jgetf_RIGHT (J2MEKeyFactory__uget_gameKeyFactory this))) (jr_aput ja1 23:i64 (jgetf_UP (J2MEKeyFactory__uget_gameKeyFactory this))) ja1)
    local l_inputFactory : i64 = (InputFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (jr_alen (deref l_gameKeyArray))
    local jfirst_N67387 : bool = true
    loop ()
        jfirst_N67387 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        (jm_add_2__hIO (deref l_inputFactory) (jm_getId_0 (jr_aget (deref l_gameKeyArray) (deref l_index))) (jr_aget (deref l_gameKeyArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig J2MEKeyFactory__m_isSubmission_1__pO__xInput i64 i64 -> i64
fn J2MEKeyFactory__m_isSubmission_1__pO__xInput (this p_input)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    local l_input : i64 = p_input
    if (jt (jb ((deref l_input) == (jgetf_FIRE (J2MEKeyFactory__uget_gameKeyFactory this)))))
        return 1:i64
    return 0:i64
# jsig J2MEKeyFactory__m_isDelete_1__pO__xInput i64 i64 -> i64
fn J2MEKeyFactory__m_isDelete_1__pO__xInput (this p_input)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    local l_input : i64 = p_input
    if (jt (jb ((deref l_input) == (jgetf_GAME_D (J2MEKeyFactory__uget_gameKeyFactory this)))))
        return 1:i64
    return 0:i64
# jsig J2MEKeyFactory__m_isBackSpace_1__pO__xInput i64 i64 -> i64
fn J2MEKeyFactory__m_isBackSpace_1__pO__xInput (this p_input)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    local l_input : i64 = p_input
    return 0:i64
# jsig J2MEKeyFactory__m_isUp_1__pO__xInput i64 i64 -> i64
fn J2MEKeyFactory__m_isUp_1__pO__xInput (this p_input)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    local l_input : i64 = p_input
    if (jt (jb ((deref l_input) == (jgetf_UP (J2MEKeyFactory__uget_gameKeyFactory this)))))
        return 1:i64
    return 0:i64
# jsig J2MEKeyFactory__m_isDown_1__pO__xInput i64 i64 -> i64
fn J2MEKeyFactory__m_isDown_1__pO__xInput (this p_input)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    local l_input : i64 = p_input
    if (jt (jb ((deref l_input) == (jgetf_DOWN (J2MEKeyFactory__uget_gameKeyFactory this)))))
        return 1:i64
    return 0:i64
# jsig J2MEKeyFactory__m_isLeft_1__pO__xInput i64 i64 -> i64
fn J2MEKeyFactory__m_isLeft_1__pO__xInput (this p_input)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    local l_input : i64 = p_input
    if (jt (jb ((deref l_input) == (jgetf_LEFT (J2MEKeyFactory__uget_gameKeyFactory this)))))
        return 1:i64
    return 0:i64
# jsig J2MEKeyFactory__m_isRight_1__pO__xInput i64 i64 -> i64
fn J2MEKeyFactory__m_isRight_1__pO__xInput (this p_input)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    local l_input : i64 = p_input
    if (jt (jb ((deref l_input) == (jgetf_RIGHT (J2MEKeyFactory__uget_gameKeyFactory this)))))
        return 1:i64
    return 0:i64
# jsig J2MEKeyFactory__m_isEnter_1__pO__xInput i64 i64 -> i64
fn J2MEKeyFactory__m_isEnter_1__pO__xInput (this p_input)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    local l_input : i64 = p_input
    if (jt (jb ((deref l_input) == (jgetf_FIRE (J2MEKeyFactory__uget_gameKeyFactory this)))))
        return 1:i64
    return 0:i64

