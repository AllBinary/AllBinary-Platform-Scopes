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
# jpackage org.allbinary.game.state
# jclass GameState extends Object
# jfield GameState name
global GameState__sinit = 0:i64
# jsig GameState__clinit -> i64
fn GameState__clinit ()
    returning i64
    if ((deref GameState__sinit) != 0:i64)
        return 0:i64
    GameState__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GameState__initFields i64 -> i64
fn GameState__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameState__init_2 i64 i64 i64 -> i64
fn GameState__init_2 (this p_name p_state)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_state = (jI p_state)
    local l_name : i64 = p_name
    local l_state : i64 = p_state
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameState__initFields this)
    (GameState__uset_name this (deref l_name))
    return 0:i64
# jsig GameState__new_2 i64 i64 -> i64
fn GameState__new_2 (p_name p_state)
    returning i64
    let p_name = (jI p_name)
    let p_state = (jI p_state)
    (GameState__clinit)
    local this : i64 = (jnew (deref jcid_GameState) (deref jsize_GameState))
    (GameState__init_2 (deref this) p_name p_state)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameState__m_toString_0 i64 -> i64
fn GameState__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (GameState__uget_name this)

