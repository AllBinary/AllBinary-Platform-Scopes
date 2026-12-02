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
# jclass HighScoreCommands extends Object
# jfield HighScoreCommands DISPLAY PERSONAL WORLD
global HighScoreCommands__sinit = 0:i64
global HighScoreCommands__sv_instance = 0:i64
# jsig HighScoreCommands__sget_instance -> i64
fn HighScoreCommands__sget_instance ()
    returning i64
    (HighScoreCommands__clinit)
    return (deref HighScoreCommands__sv_instance)
# jsig HighScoreCommands__sset_instance i64 -> i64
fn HighScoreCommands__sset_instance (v)
    returning i64
    let v = (jI v)
    (HighScoreCommands__clinit)
    HighScoreCommands__sv_instance = v
    return v
# jsig HighScoreCommands__clinit -> i64
fn HighScoreCommands__clinit ()
    returning i64
    if ((deref HighScoreCommands__sinit) != 0:i64)
        return 0:i64
    HighScoreCommands__sinit = 1:i64
    (Object__clinit)
    HighScoreCommands__sv_instance = (HighScoreCommands__new_0)
    return 0:i64
# jsig HighScoreCommands__initFields i64 -> i64
fn HighScoreCommands__initFields (this)
    returning i64
    let this = (jI this)
    (HighScoreCommands__uset_DISPLAY this (Command__new_4 (jr_str "Scores") (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (Command__sget_SCREEN) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoreCommands__uset_PERSONAL this (Command__new_4 (jr_str "Personal") (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (Command__sget_SCREEN) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoreCommands__uset_WORLD this (Command__new_4 (jr_str "World") (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (Command__sget_SCREEN) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoreCommands__init_0 i64 -> i64
fn HighScoreCommands__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (HighScoreCommands__initFields this)
# jsig HighScoreCommands__new_0 -> i64
fn HighScoreCommands__new_0 ()
    returning i64
    (HighScoreCommands__clinit)
    local this : i64 = (jnew (deref jcid_HighScoreCommands) (deref jsize_HighScoreCommands))
    (HighScoreCommands__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HighScoreCommands__s_getInstance_0 -> i64
fn HighScoreCommands__s_getInstance_0 ()
    returning i64
    (HighScoreCommands__clinit)
    return (HighScoreCommands__sget_instance)

