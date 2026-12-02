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
# jclass J2MEGameKey extends Input
global J2MEGameKey__sinit = 0:i64
# jsig J2MEGameKey__clinit -> i64
fn J2MEGameKey__clinit ()
    returning i64
    if ((deref J2MEGameKey__sinit) != 0:i64)
        return 0:i64
    J2MEGameKey__sinit = 1:i64
    (Input__clinit)
    return 0:i64
# jsig J2MEGameKey__initFields i64 -> i64
fn J2MEGameKey__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig J2MEGameKey__init_2 i64 i64 i64 -> i64
fn J2MEGameKey__init_2 (this p_key p_keyName)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    let p_keyName = (jI p_keyName)
    local l_key : i64 = p_key
    local l_keyName : i64 = p_keyName
    (Input__init_2 this (deref l_key) (deref l_keyName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (J2MEGameKey__initFields this)
    local l_id : i64 = (jm_getId_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_id) >= 0:i64)))
        local l_inputFactory : i64 = (InputFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_2__hIO (deref l_inputFactory) (deref l_id) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig J2MEGameKey__new_2 i64 i64 -> i64
fn J2MEGameKey__new_2 (p_key p_keyName)
    returning i64
    let p_key = (jI p_key)
    let p_keyName = (jI p_keyName)
    (J2MEGameKey__clinit)
    local this : i64 = (jnew (deref jcid_J2MEGameKey) (deref jsize_J2MEGameKey))
    (J2MEGameKey__init_2 (deref this) p_key p_keyName)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig J2MEGameKey__m_toString_0 i64 -> i64
fn J2MEGameKey__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "J2MEGameKey: ")) (Input__m_toString_0 this)))
# jsig J2MEGameKey__s_getString_1__pI i64 -> i64
fn J2MEGameKey__s_getString_1__pI (p_keyCode)
    returning i64
    let p_keyCode = (jI p_keyCode)
    (J2MEGameKey__clinit)
    local l_keyCode : i64 = p_keyCode
    local l_input : i64 = (jm_getInstanceById_1__hI (InputFactory__s_getInstance_0) (deref l_keyCode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_input) != 0:i64)))
        return (jm_getName_0 (deref l_input))
    else
        return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))

