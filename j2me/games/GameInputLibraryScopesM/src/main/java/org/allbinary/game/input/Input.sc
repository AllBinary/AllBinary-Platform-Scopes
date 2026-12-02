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
# jclass Input extends Object
# jfield Input id name
global Input__sinit = 0:i64
# jsig Input__clinit -> i64
fn Input__clinit ()
    returning i64
    if ((deref Input__sinit) != 0:i64)
        return 0:i64
    Input__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Input__initFields i64 -> i64
fn Input__initFields (this)
    returning i64
    let this = (jI this)
    (Input__uset_name this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Input__init_2 i64 i64 i64 -> i64
fn Input__init_2 (this p_id p_name)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    let p_name = (jI p_name)
    local l_id : i64 = p_id
    local l_name : i64 = p_name
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Input__initFields this)
    (jm_setId_1__hI this (deref l_id))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setName_1__hS this (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Input__new_2 i64 i64 -> i64
fn Input__new_2 (p_id p_name)
    returning i64
    let p_id = (jI p_id)
    let p_name = (jI p_name)
    (Input__clinit)
    local this : i64 = (jnew (deref jcid_Input) (deref jsize_Input))
    (Input__init_2 (deref this) p_id p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Input__m_getId_0 i64 -> i64
fn Input__m_getId_0 (this)
    returning i64
    let this = (jI this)
    return (Input__uget_id this)
# jsig Input__m_setId_1__pI i64 i64 -> i64
fn Input__m_setId_1__pI (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    (Input__uset_id this (deref l_key))
    return 0:i64
# jsig Input__m_getName_0 i64 -> i64
fn Input__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (Input__uget_name this)
# jsig Input__m_setName_1__pS i64 i64 -> i64
fn Input__m_setName_1__pS (this p_keyName)
    returning i64
    let this = (jI this)
    let p_keyName = (jI p_keyName)
    local l_keyName : i64 = p_keyName
    (Input__uset_name this (deref l_keyName))
    return 0:i64
# jsig Input__m_toString_0 i64 -> i64
fn Input__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Name: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Id: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getId_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

