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
# jclass GameInfo extends Object
# jfield GameInfo logUtil gameInfoData gameType gameMode playerType highestLevel currentLevel NEW_LEVEL SET_CURRENT_LEVEL NEXT_GAME_LEVEL
global GameInfo__sinit = 0:i64
global GameInfo__sv_NONE = 0:i64
# jsig GameInfo__sget_NONE -> i64
fn GameInfo__sget_NONE ()
    returning i64
    (GameInfo__clinit)
    return (deref GameInfo__sv_NONE)
# jsig GameInfo__sset_NONE i64 -> i64
fn GameInfo__sset_NONE (v)
    returning i64
    let v = (jI v)
    (GameInfo__clinit)
    GameInfo__sv_NONE = v
    return v
global GameInfo__sv_LEVEL_NAME = 0:i64
# jsig GameInfo__sget_LEVEL_NAME -> i64
fn GameInfo__sget_LEVEL_NAME ()
    returning i64
    (GameInfo__clinit)
    return (deref GameInfo__sv_LEVEL_NAME)
# jsig GameInfo__sset_LEVEL_NAME i64 -> i64
fn GameInfo__sset_LEVEL_NAME (v)
    returning i64
    let v = (jI v)
    (GameInfo__clinit)
    GameInfo__sv_LEVEL_NAME = v
    return v
# jsig GameInfo__clinit -> i64
fn GameInfo__clinit ()
    returning i64
    if ((deref GameInfo__sinit) != 0:i64)
        return 0:i64
    GameInfo__sinit = 1:i64
    (Object__clinit)
    GameInfo__sv_NONE = (GameInfo__new_5 (jgetf_NONE (GameTypeFactory__s_getInstance_0)) (GameMode__sget_NONE) (jgetf_PLAYER_TYPE_ONE (PlayerTypesFactory__s_getInstance_0)) -1:i64 -1:i64)
    GameInfo__sv_LEVEL_NAME = (jr_str "LEVEL")
    return 0:i64
# jsig GameInfo__initFields i64 -> i64
fn GameInfo__initFields (this)
    returning i64
    let this = (jI this)
    (GameInfo__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInfo__uset_gameInfoData this (GameInfoData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInfo__uset_NEW_LEVEL this (jr_str "New Level: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInfo__uset_SET_CURRENT_LEVEL this (jr_str "setCurrentLevel"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInfo__uset_NEXT_GAME_LEVEL this (jr_str "nextGameLevel"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInfo__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn GameInfo__init_5 (this p_gameType p_gameMode p_playerType p_highestLevel p_currentLevel)
    returning i64
    let this = (jI this)
    let p_gameType = (jI p_gameType)
    let p_gameMode = (jI p_gameMode)
    let p_playerType = (jI p_playerType)
    let p_highestLevel = (jI p_highestLevel)
    let p_currentLevel = (jI p_currentLevel)
    local l_gameType : i64 = p_gameType
    local l_gameMode : i64 = p_gameMode
    local l_playerType : i64 = p_playerType
    local l_highestLevel : i64 = p_highestLevel
    local l_currentLevel : i64 = p_currentLevel
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInfo__initFields this)
    (GameInfo__uset_gameType this (deref l_gameType))
    (GameInfo__uset_gameMode this (deref l_gameMode))
    (jm_setHighestLevel_1__hI this (deref l_highestLevel))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInfo__uset_currentLevel this (deref l_currentLevel))
    (GameInfo__uset_playerType this (deref l_playerType))
    return 0:i64
# jsig GameInfo__new_5 i64 i64 i64 i64 i64 -> i64
fn GameInfo__new_5 (p_gameType p_gameMode p_playerType p_highestLevel p_currentLevel)
    returning i64
    let p_gameType = (jI p_gameType)
    let p_gameMode = (jI p_gameMode)
    let p_playerType = (jI p_playerType)
    let p_highestLevel = (jI p_highestLevel)
    let p_currentLevel = (jI p_currentLevel)
    (GameInfo__clinit)
    local this : i64 = (jnew (deref jcid_GameInfo) (deref jsize_GameInfo))
    (GameInfo__init_5 (deref this) p_gameType p_gameMode p_playerType p_highestLevel p_currentLevel)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameInfo__m_getGameType_0 i64 -> i64
fn GameInfo__m_getGameType_0 (this)
    returning i64
    let this = (jI this)
    return (GameInfo__uget_gameType this)
# jsig GameInfo__m_getGameMode_0 i64 -> i64
fn GameInfo__m_getGameMode_0 (this)
    returning i64
    let this = (jI this)
    return (GameInfo__uget_gameMode this)
# jsig GameInfo__m_getPlayerType_0 i64 -> i64
fn GameInfo__m_getPlayerType_0 (this)
    returning i64
    let this = (jI this)
    return (GameInfo__uget_playerType this)
# jsig GameInfo__m_getHighestLevel_0 i64 -> i64
fn GameInfo__m_getHighestLevel_0 (this)
    returning i64
    let this = (jI this)
    return (GameInfo__uget_highestLevel this)
# jsig GameInfo__m_setHighestLevel_1__pI i64 i64 -> i64
fn GameInfo__m_setHighestLevel_1__pI (this p_highestLevel)
    returning i64
    let this = (jI this)
    let p_highestLevel = (jI p_highestLevel)
    local l_highestLevel : i64 = p_highestLevel
    (GameInfo__uset_highestLevel this (deref l_highestLevel))
    return 0:i64
# jsig GameInfo__m_getCurrentLevel_0 i64 -> i64
fn GameInfo__m_getCurrentLevel_0 (this)
    returning i64
    let this = (jI this)
    return (GameInfo__uget_currentLevel this)
# jsig GameInfo__m_setCurrentLevel_1__pI i64 i64 -> i64
fn GameInfo__m_setCurrentLevel_1__pI (this p_currentLevel)
    returning i64
    let this = (jI this)
    let p_currentLevel = (jI p_currentLevel)
    local l_currentLevel : i64 = p_currentLevel
    (GameInfo__uset_currentLevel this (deref l_currentLevel))
    (jm_putF_3__hSOS (GameInfo__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (GameInfo__uget_NEW_LEVEL this)) (jm_getCurrentLevel_0 this))) this (GameInfo__uget_SET_CURRENT_LEVEL this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInfo__m_nextGameLevel_0 i64 -> i64
fn GameInfo__m_nextGameLevel_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_getCurrentLevel_0 this) < (jm_getHighestLevel_0 this))))
        (GameInfo__uset_currentLevel this (ji ((GameInfo__uget_currentLevel this) + 1:i64)))
        _;
    (jm_putF_3__hSOS (GameInfo__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_NEXT (CommonLabels__s_getInstance_0))) (jgetf_SPACE (CommonSeps__s_getInstance_0))) (GameInfo__uget_NEW_LEVEL this)) (jm_getCurrentLevel_0 this))) this (GameInfo__uget_NEXT_GAME_LEVEL this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInfo__m_previousGameLevel_0 i64 -> i64
fn GameInfo__m_previousGameLevel_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_getCurrentLevel_0 this) > 1:i64)))
        (GameInfo__uset_currentLevel this (ji ((GameInfo__uget_currentLevel this) - 1:i64)))
        _;
    return 0:i64
# jsig GameInfo__m_isLastLevel_0 i64 -> i64
fn GameInfo__m_isLastLevel_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_getCurrentLevel_0 this) >= (jm_getHighestLevel_0 this))))
        return 1:i64
    else
        return 0:i64
# jsig GameInfo__m_toHashtable_0 i64 -> i64
fn GameInfo__m_toHashtable_0 (this)
    returning i64
    let this = (jI this)
    local l_hashtable : i64 = (jm_createHashtable_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashtable) (jgetf_GAME_TYPE (GameInfo__uget_gameInfoData this)) (jm_toString_0 (jm_getGameType_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashtable) (jgetf_GAME_MODE (GameInfo__uget_gameInfoData this)) (jm_toString_0 (GameInfo__uget_gameMode this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashtable) (jgetf_PLAYER_TYPE (GameInfo__uget_gameInfoData this)) (jm_toString_0 (GameInfo__uget_playerType this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashtable) (jgetf_HIGHEST_LEVEL (GameInfo__uget_gameInfoData this)) (jr_strOfLong (jm_getHighestLevel_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashtable) (jgetf_CURRENT_LEVEL (GameInfo__uget_gameInfoData this)) (jr_strOfLong (GameInfo__uget_currentLevel this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashtable)
# jsig GameInfo__m_toString_0 i64 -> i64
fn GameInfo__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_GAME_TYPE (GameInfo__uget_gameInfoData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUALS (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jm_getGameType_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA_SEP (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_GAME_MODE (GameInfo__uget_gameInfoData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUALS (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (GameInfo__uget_gameMode this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA_SEP (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_PLAYER_TYPE (GameInfo__uget_gameInfoData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUALS (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (StringUtil__s_getInstance_0) (GameInfo__uget_playerType this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA_SEP (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_HIGHEST_LEVEL (GameInfo__uget_gameInfoData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUALS (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getHighestLevel_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA_SEP (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_CURRENT_LEVEL (GameInfo__uget_gameInfoData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUALS (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (GameInfo__uget_currentLevel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

