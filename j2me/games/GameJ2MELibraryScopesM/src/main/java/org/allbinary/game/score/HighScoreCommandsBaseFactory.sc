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
# jclass HighScoreCommandsBaseFactory extends Object
# jfield HighScoreCommandsBaseFactory logUtil HIGH_SCORE_COMMANDS
global HighScoreCommandsBaseFactory__sinit = 0:i64
# jsig HighScoreCommandsBaseFactory__clinit -> i64
fn HighScoreCommandsBaseFactory__clinit ()
    returning i64
    if ((deref HighScoreCommandsBaseFactory__sinit) != 0:i64)
        return 0:i64
    HighScoreCommandsBaseFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig HighScoreCommandsBaseFactory__initFields i64 -> i64
fn HighScoreCommandsBaseFactory__initFields (this)
    returning i64
    let this = (jI this)
    (HighScoreCommandsBaseFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoreCommandsBaseFactory__init_1 i64 i64 -> i64
fn HighScoreCommandsBaseFactory__init_1 (this p_HIGH_SCORE_COMMANDS)
    returning i64
    let this = (jI this)
    let p_HIGH_SCORE_COMMANDS = (jI p_HIGH_SCORE_COMMANDS)
    local l_HIGH_SCORE_COMMANDS : i64 = p_HIGH_SCORE_COMMANDS
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoreCommandsBaseFactory__initFields this)
    (HighScoreCommandsBaseFactory__uset_HIGH_SCORE_COMMANDS this (deref l_HIGH_SCORE_COMMANDS))
    return 0:i64
# jsig HighScoreCommandsBaseFactory__new_1 i64 -> i64
fn HighScoreCommandsBaseFactory__new_1 (p_HIGH_SCORE_COMMANDS)
    returning i64
    let p_HIGH_SCORE_COMMANDS = (jI p_HIGH_SCORE_COMMANDS)
    (HighScoreCommandsBaseFactory__clinit)
    local this : i64 = (jnew (deref jcid_HighScoreCommandsBaseFactory) (deref jsize_HighScoreCommandsBaseFactory))
    (HighScoreCommandsBaseFactory__init_1 (deref this) p_HIGH_SCORE_COMMANDS)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HighScoreCommandsBaseFactory__m_isHighScoreCommand_1__pO__xCommand i64 i64 -> i64
fn HighScoreCommandsBaseFactory__m_isHighScoreCommand_1__pO__xCommand (this p_command)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    local l_command : i64 = p_command
    local l_index : i64 = (ji ((jr_alen (HighScoreCommandsBaseFactory__uget_HIGH_SCORE_COMMANDS this)) - 1:i64))
    local jfirst_N69178 : bool = true
    loop ()
        if (not (deref jfirst_N69178))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N69178 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        if (jt (jb ((deref l_command) == (jr_aget (HighScoreCommandsBaseFactory__uget_HIGH_SCORE_COMMANDS this) (deref l_index)))))
            return 1:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoreCommandsBaseFactory__m_getIndex_1__pO__xCommand i64 i64 -> i64
fn HighScoreCommandsBaseFactory__m_getIndex_1__pO__xCommand (this p_command)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    local l_command : i64 = p_command
    local l_index : i64 = (ji ((jr_alen (HighScoreCommandsBaseFactory__uget_HIGH_SCORE_COMMANDS this)) - 1:i64))
    local jfirst_N69381 : bool = true
    loop ()
        if (not (deref jfirst_N69381))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N69381 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        if (jt (jb ((deref l_command) == (jr_aget (HighScoreCommandsBaseFactory__uget_HIGH_SCORE_COMMANDS this) (deref l_index)))))
            return (deref l_index)
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jthrow (Exception__new_1 (jr_str "No Such Command")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

