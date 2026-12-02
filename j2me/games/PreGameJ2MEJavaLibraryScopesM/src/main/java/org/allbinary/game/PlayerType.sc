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
# jpackage org.allbinary.game
# jclass PlayerType extends Object
# jfield PlayerType id name
global PlayerType__sinit = 0:i64
# jsig PlayerType__clinit -> i64
fn PlayerType__clinit ()
    returning i64
    if ((deref PlayerType__sinit) != 0:i64)
        return 0:i64
    PlayerType__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PlayerType__initFields i64 -> i64
fn PlayerType__initFields (this)
    returning i64
    let this = (jI this)
    (PlayerType__uset_name this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerType__init_2 i64 i64 i64 -> i64
fn PlayerType__init_2 (this p_name p_value)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_value = (jI p_value)
    local l_name : i64 = p_name
    local l_value : i64 = p_value
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerType__initFields this)
    (PlayerType__uset_name this (deref l_name))
    (PlayerType__uset_id this (deref l_value))
    return 0:i64
# jsig PlayerType__new_2 i64 i64 -> i64
fn PlayerType__new_2 (p_name p_value)
    returning i64
    let p_name = (jI p_name)
    let p_value = (jI p_value)
    (PlayerType__clinit)
    local this : i64 = (jnew (deref jcid_PlayerType) (deref jsize_PlayerType))
    (PlayerType__init_2 (deref this) p_name p_value)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PlayerType__m_getId_0 i64 -> i64
fn PlayerType__m_getId_0 (this)
    returning i64
    let this = (jI this)
    return (PlayerType__uget_id this)
# jsig PlayerType__m_getName_0 i64 -> i64
fn PlayerType__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (PlayerType__uget_name this)
# jsig PlayerType__m_toString_0 i64 -> i64
fn PlayerType__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getName_0 this)

