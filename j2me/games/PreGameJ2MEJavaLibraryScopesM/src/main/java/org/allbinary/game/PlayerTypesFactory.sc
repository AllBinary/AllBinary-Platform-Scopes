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
# jclass PlayerTypesFactory extends Object
# jfield PlayerTypesFactory PLAYER_TYPE_ONE PLAYER_TYPE_TWO PLAYER_TYPE_THREE
global PlayerTypesFactory__sinit = 0:i64
global PlayerTypesFactory__sv_SINGLETON = 0:i64
# jsig PlayerTypesFactory__sget_SINGLETON -> i64
fn PlayerTypesFactory__sget_SINGLETON ()
    returning i64
    (PlayerTypesFactory__clinit)
    return (deref PlayerTypesFactory__sv_SINGLETON)
# jsig PlayerTypesFactory__sset_SINGLETON i64 -> i64
fn PlayerTypesFactory__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (PlayerTypesFactory__clinit)
    PlayerTypesFactory__sv_SINGLETON = v
    return v
# jsig PlayerTypesFactory__clinit -> i64
fn PlayerTypesFactory__clinit ()
    returning i64
    if ((deref PlayerTypesFactory__sinit) != 0:i64)
        return 0:i64
    PlayerTypesFactory__sinit = 1:i64
    (Object__clinit)
    PlayerTypesFactory__sv_SINGLETON = (PlayerTypesFactory__new_0)
    return 0:i64
# jsig PlayerTypesFactory__initFields i64 -> i64
fn PlayerTypesFactory__initFields (this)
    returning i64
    let this = (jI this)
    (PlayerTypesFactory__uset_PLAYER_TYPE_ONE this (PlayerType__new_2 (jr_str "Player Type One") 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerTypesFactory__uset_PLAYER_TYPE_TWO this (PlayerType__new_2 (jr_str "Player Type Two") 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerTypesFactory__uset_PLAYER_TYPE_THREE this (PlayerType__new_2 (jr_str "Player Type Three") 2:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerTypesFactory__init_0 i64 -> i64
fn PlayerTypesFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PlayerTypesFactory__initFields this)
# jsig PlayerTypesFactory__new_0 -> i64
fn PlayerTypesFactory__new_0 ()
    returning i64
    (PlayerTypesFactory__clinit)
    local this : i64 = (jnew (deref jcid_PlayerTypesFactory) (deref jsize_PlayerTypesFactory))
    (PlayerTypesFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PlayerTypesFactory__s_getInstance_0 -> i64
fn PlayerTypesFactory__s_getInstance_0 ()
    returning i64
    (PlayerTypesFactory__clinit)
    return (PlayerTypesFactory__sget_SINGLETON)

