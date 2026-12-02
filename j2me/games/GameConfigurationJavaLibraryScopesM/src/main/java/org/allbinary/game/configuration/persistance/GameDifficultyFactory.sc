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
# jpackage org.allbinary.game.configuration.persistance
# jclass GameDifficultyFactory extends Object
# jfield GameDifficultyFactory level
global GameDifficultyFactory__sinit = 0:i64
global GameDifficultyFactory__sv_instance = 0:i64
# jsig GameDifficultyFactory__sget_instance -> i64
fn GameDifficultyFactory__sget_instance ()
    returning i64
    (GameDifficultyFactory__clinit)
    return (deref GameDifficultyFactory__sv_instance)
# jsig GameDifficultyFactory__sset_instance i64 -> i64
fn GameDifficultyFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameDifficultyFactory__clinit)
    GameDifficultyFactory__sv_instance = v
    return v
# jsig GameDifficultyFactory__clinit -> i64
fn GameDifficultyFactory__clinit ()
    returning i64
    if ((deref GameDifficultyFactory__sinit) != 0:i64)
        return 0:i64
    GameDifficultyFactory__sinit = 1:i64
    (Object__clinit)
    GameDifficultyFactory__sv_instance = (GameDifficultyFactory__new_0)
    return 0:i64
# jsig GameDifficultyFactory__initFields i64 -> i64
fn GameDifficultyFactory__initFields (this)
    returning i64
    let this = (jI this)
    (GameDifficultyFactory__uset_level this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameDifficultyFactory__init_0 i64 -> i64
fn GameDifficultyFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameDifficultyFactory__initFields this)
# jsig GameDifficultyFactory__new_0 -> i64
fn GameDifficultyFactory__new_0 ()
    returning i64
    (GameDifficultyFactory__clinit)
    local this : i64 = (jnew (deref jcid_GameDifficultyFactory) (deref jsize_GameDifficultyFactory))
    (GameDifficultyFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameDifficultyFactory__s_getInstance_0 -> i64
fn GameDifficultyFactory__s_getInstance_0 ()
    returning i64
    (GameDifficultyFactory__clinit)
    return (GameDifficultyFactory__sget_instance)
# jsig GameDifficultyFactory__m_setLevel_1__pI i64 i64 -> i64
fn GameDifficultyFactory__m_setLevel_1__pI (this p_level)
    returning i64
    let this = (jI this)
    let p_level = (jI p_level)
    local l_level : i64 = p_level
    (GameDifficultyFactory__uset_level this (deref l_level))
    return 0:i64
# jsig GameDifficultyFactory__m_getLevel_0 i64 -> i64
fn GameDifficultyFactory__m_getLevel_0 (this)
    returning i64
    let this = (jI this)
    return (GameDifficultyFactory__uget_level this)

