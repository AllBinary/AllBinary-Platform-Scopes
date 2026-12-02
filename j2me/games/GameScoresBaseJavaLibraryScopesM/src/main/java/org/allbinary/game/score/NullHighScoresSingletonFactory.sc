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
# jpackage org.allbinary.game.score
# jclass NullHighScoresSingletonFactory extends Object
global NullHighScoresSingletonFactory__sinit = 0:i64
global NullHighScoresSingletonFactory__sv_SINGLETON = 0:i64
# jsig NullHighScoresSingletonFactory__sget_SINGLETON -> i64
fn NullHighScoresSingletonFactory__sget_SINGLETON ()
    returning i64
    (NullHighScoresSingletonFactory__clinit)
    return (deref NullHighScoresSingletonFactory__sv_SINGLETON)
# jsig NullHighScoresSingletonFactory__sset_SINGLETON i64 -> i64
fn NullHighScoresSingletonFactory__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (NullHighScoresSingletonFactory__clinit)
    NullHighScoresSingletonFactory__sv_SINGLETON = v
    return v
# jsig NullHighScoresSingletonFactory__clinit -> i64
fn NullHighScoresSingletonFactory__clinit ()
    returning i64
    if ((deref NullHighScoresSingletonFactory__sinit) != 0:i64)
        return 0:i64
    NullHighScoresSingletonFactory__sinit = 1:i64
    (Object__clinit)
    NullHighScoresSingletonFactory__sv_SINGLETON = (HighScores__new_3 (jgetf_LOADING (CommonStrings__s_getInstance_0)) (jr_str "High Scores Not Loaded") (jgetf_PERIODS (CommonStrings__s_getInstance_0)))
    return 0:i64
# jsig NullHighScoresSingletonFactory__initFields i64 -> i64
fn NullHighScoresSingletonFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullHighScoresSingletonFactory__init_0 i64 -> i64
fn NullHighScoresSingletonFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullHighScoresSingletonFactory__initFields this)
# jsig NullHighScoresSingletonFactory__new_0 -> i64
fn NullHighScoresSingletonFactory__new_0 ()
    returning i64
    (NullHighScoresSingletonFactory__clinit)
    local this : i64 = (jnew (deref jcid_NullHighScoresSingletonFactory) (deref jsize_NullHighScoresSingletonFactory))
    (NullHighScoresSingletonFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullHighScoresSingletonFactory__s_getInstance_0 -> i64
fn NullHighScoresSingletonFactory__s_getInstance_0 ()
    returning i64
    (NullHighScoresSingletonFactory__clinit)
    return (NullHighScoresSingletonFactory__sget_SINGLETON)

