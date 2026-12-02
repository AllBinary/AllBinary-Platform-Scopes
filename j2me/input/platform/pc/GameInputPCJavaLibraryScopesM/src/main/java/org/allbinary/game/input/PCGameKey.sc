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
# jclass PCGameKey extends Input
global PCGameKey__sinit = 0:i64
# jsig PCGameKey__clinit -> i64
fn PCGameKey__clinit ()
    returning i64
    if ((deref PCGameKey__sinit) != 0:i64)
        return 0:i64
    PCGameKey__sinit = 1:i64
    (Input__clinit)
    return 0:i64
# jsig PCGameKey__initFields i64 -> i64
fn PCGameKey__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PCGameKey__init_2 i64 i64 i64 -> i64
fn PCGameKey__init_2 (this p_keyCode p_name)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_name = (jI p_name)
    local l_keyCode : i64 = p_keyCode
    local l_name : i64 = p_name
    (Input__init_2 this (deref l_keyCode) (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PCGameKey__initFields this)
    local l_id : i64 = (jm_getId_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_id) >= 0:i64)))
        (jm_add_2__hIO (InputFactory__s_getInstance_0) (deref l_id) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig PCGameKey__new_2 i64 i64 -> i64
fn PCGameKey__new_2 (p_keyCode p_name)
    returning i64
    let p_keyCode = (jI p_keyCode)
    let p_name = (jI p_name)
    (PCGameKey__clinit)
    local this : i64 = (jnew (deref jcid_PCGameKey) (deref jsize_PCGameKey))
    (PCGameKey__init_2 (deref this) p_keyCode p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PCGameKey__m_toString_0 i64 -> i64
fn PCGameKey__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jr_concat (jr_str "PCGameKey: ") (Input__m_toString_0 this))
# jsig PCGameKey__s_getString_1__pI i64 -> i64
fn PCGameKey__s_getString_1__pI (p_keyCode)
    returning i64
    let p_keyCode = (jI p_keyCode)
    (PCGameKey__clinit)
    local l_keyCode : i64 = p_keyCode
    local l_input : i64 = (jm_getInstanceById_1__hI (InputFactory__s_getInstance_0) (deref l_keyCode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_input) != 0:i64)))
        return (jm_getName_0 (deref l_input))
    else
        return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))

