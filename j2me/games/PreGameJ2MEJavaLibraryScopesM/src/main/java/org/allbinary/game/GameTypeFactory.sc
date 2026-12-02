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
# jclass GameTypeFactory extends Object
# jfield GameTypeFactory NULL_GAME_TYPE_ARRAY NONE SINGLE_PLAYER MULTI_PLAYER BOT
global GameTypeFactory__sinit = 0:i64
global GameTypeFactory__sv_instance = 0:i64
# jsig GameTypeFactory__sget_instance -> i64
fn GameTypeFactory__sget_instance ()
    returning i64
    (GameTypeFactory__clinit)
    return (deref GameTypeFactory__sv_instance)
# jsig GameTypeFactory__sset_instance i64 -> i64
fn GameTypeFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameTypeFactory__clinit)
    GameTypeFactory__sv_instance = v
    return v
# jsig GameTypeFactory__clinit -> i64
fn GameTypeFactory__clinit ()
    returning i64
    if ((deref GameTypeFactory__sinit) != 0:i64)
        return 0:i64
    GameTypeFactory__sinit = 1:i64
    (Object__clinit)
    GameTypeFactory__sv_instance = (GameTypeFactory__new_0)
    return 0:i64
# jsig GameTypeFactory__initFields i64 -> i64
fn GameTypeFactory__initFields (this)
    returning i64
    let this = (jI this)
    (GameTypeFactory__uset_NULL_GAME_TYPE_ARRAY this (jr_newArray 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameTypeFactory__uset_NONE this (GameType__new_1 (jgetf_NULL_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameTypeFactory__uset_SINGLE_PLAYER this (GameType__new_1 (jr_str "Single Player")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameTypeFactory__uset_MULTI_PLAYER this (GameType__new_1 (jr_str "Multi Player")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameTypeFactory__uset_BOT this (GameType__new_1 (jr_str "Artificial Player")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameTypeFactory__init_0 i64 -> i64
fn GameTypeFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameTypeFactory__initFields this)
# jsig GameTypeFactory__new_0 -> i64
fn GameTypeFactory__new_0 ()
    returning i64
    (GameTypeFactory__clinit)
    local this : i64 = (jnew (deref jcid_GameTypeFactory) (deref jsize_GameTypeFactory))
    (GameTypeFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameTypeFactory__s_getInstance_0 -> i64
fn GameTypeFactory__s_getInstance_0 ()
    returning i64
    (GameTypeFactory__clinit)
    return (GameTypeFactory__sget_instance)

