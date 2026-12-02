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
# jclass BasicHighScoresGameInfoFactory extends Object
# jfield BasicHighScoresGameInfoFactory MULTI_PLAYER_SERVER SINGLE_PLAYER_SERVER
global BasicHighScoresGameInfoFactory__sinit = 0:i64
global BasicHighScoresGameInfoFactory__sv_SINGLETON = 0:i64
# jsig BasicHighScoresGameInfoFactory__sget_SINGLETON -> i64
fn BasicHighScoresGameInfoFactory__sget_SINGLETON ()
    returning i64
    (BasicHighScoresGameInfoFactory__clinit)
    return (deref BasicHighScoresGameInfoFactory__sv_SINGLETON)
# jsig BasicHighScoresGameInfoFactory__sset_SINGLETON i64 -> i64
fn BasicHighScoresGameInfoFactory__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (BasicHighScoresGameInfoFactory__clinit)
    BasicHighScoresGameInfoFactory__sv_SINGLETON = v
    return v
# jsig BasicHighScoresGameInfoFactory__clinit -> i64
fn BasicHighScoresGameInfoFactory__clinit ()
    returning i64
    if ((deref BasicHighScoresGameInfoFactory__sinit) != 0:i64)
        return 0:i64
    BasicHighScoresGameInfoFactory__sinit = 1:i64
    (Object__clinit)
    BasicHighScoresGameInfoFactory__sv_SINGLETON = (BasicHighScoresGameInfoFactory__new_0)
    return 0:i64
# jsig BasicHighScoresGameInfoFactory__initFields i64 -> i64
fn BasicHighScoresGameInfoFactory__initFields (this)
    returning i64
    let this = (jI this)
    (BasicHighScoresGameInfoFactory__uset_MULTI_PLAYER_SERVER this (GameInfo__new_5 (jgetf_MULTI_PLAYER (GameTypeFactory__s_getInstance_0)) (GameMode__sget_SERVER) (jgetf_PLAYER_TYPE_ONE (PlayerTypesFactory__s_getInstance_0)) 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHighScoresGameInfoFactory__uset_SINGLE_PLAYER_SERVER this (GameInfo__new_5 (jgetf_SINGLE_PLAYER (GameTypeFactory__s_getInstance_0)) (GameMode__sget_SERVER) (jgetf_PLAYER_TYPE_ONE (PlayerTypesFactory__s_getInstance_0)) 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicHighScoresGameInfoFactory__init_0 i64 -> i64
fn BasicHighScoresGameInfoFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BasicHighScoresGameInfoFactory__initFields this)
# jsig BasicHighScoresGameInfoFactory__new_0 -> i64
fn BasicHighScoresGameInfoFactory__new_0 ()
    returning i64
    (BasicHighScoresGameInfoFactory__clinit)
    local this : i64 = (jnew (deref jcid_BasicHighScoresGameInfoFactory) (deref jsize_BasicHighScoresGameInfoFactory))
    (BasicHighScoresGameInfoFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicHighScoresGameInfoFactory__s_getInstance_0 -> i64
fn BasicHighScoresGameInfoFactory__s_getInstance_0 ()
    returning i64
    (BasicHighScoresGameInfoFactory__clinit)
    return (BasicHighScoresGameInfoFactory__sget_SINGLETON)

