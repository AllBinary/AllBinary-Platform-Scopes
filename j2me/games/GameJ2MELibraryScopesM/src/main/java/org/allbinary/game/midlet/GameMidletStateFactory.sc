# Generated Code Do Not Modify
# jpackage org.allbinary.game.midlet
# jclass GameMidletStateFactory extends Object
# jfield GameMidletStateFactory logUtil currentGameState
global GameMidletStateFactory__sinit = 0:i64
global GameMidletStateFactory__sv_INSTANCE = 0:i64
# jsig GameMidletStateFactory__sget_INSTANCE -> i64
fn GameMidletStateFactory__sget_INSTANCE ()
    returning i64
    (GameMidletStateFactory__clinit)
    return (deref GameMidletStateFactory__sv_INSTANCE)
# jsig GameMidletStateFactory__sset_INSTANCE i64 -> i64
fn GameMidletStateFactory__sset_INSTANCE (v)
    returning i64
    let v = (jI v)
    (GameMidletStateFactory__clinit)
    GameMidletStateFactory__sv_INSTANCE = v
    return v
# jsig GameMidletStateFactory__clinit -> i64
fn GameMidletStateFactory__clinit ()
    returning i64
    if ((deref GameMidletStateFactory__sinit) != 0:i64)
        return 0:i64
    GameMidletStateFactory__sinit = 1:i64
    (Object__clinit)
    GameMidletStateFactory__sv_INSTANCE = (GameMidletStateFactory__new_0)
    return 0:i64
# jsig GameMidletStateFactory__initFields i64 -> i64
fn GameMidletStateFactory__initFields (this)
    returning i64
    let this = (jI this)
    (GameMidletStateFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidletStateFactory__uset_currentGameState this (jgetf_NO_GAME_STATE (GameStateFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMidletStateFactory__init_0 i64 -> i64
fn GameMidletStateFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidletStateFactory__initFields this)
    return 0:i64
# jsig GameMidletStateFactory__new_0 -> i64
fn GameMidletStateFactory__new_0 ()
    returning i64
    (GameMidletStateFactory__clinit)
    local this : i64 = (jnew (deref jcid_GameMidletStateFactory) (deref jsize_GameMidletStateFactory))
    (GameMidletStateFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameMidletStateFactory__s_getInstance_0 -> i64
fn GameMidletStateFactory__s_getInstance_0 ()
    returning i64
    (GameMidletStateFactory__clinit)
    return (GameMidletStateFactory__sget_INSTANCE)
# jsig GameMidletStateFactory__m_getCurrentGameState_0 i64 -> i64
fn GameMidletStateFactory__m_getCurrentGameState_0 (this)
    returning i64
    let this = (jI this)
    return (GameMidletStateFactory__uget_currentGameState this)
# jsig GameMidletStateFactory__m_setCurrentGameState_1__pO__xGameState i64 i64 -> i64
fn GameMidletStateFactory__m_setCurrentGameState_1__pO__xGameState (this p_currentGameState)
    returning i64
    let this = (jI this)
    let p_currentGameState = (jI p_currentGameState)
    local l_currentGameState : i64 = p_currentGameState
    (jm_putF_3__hSOS (GameMidletStateFactory__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_CURRENT (CommonLabels__s_getInstance_0))) (jr_str " GameState: ")) (jm_toString_1__hO__xGameState (StringUtil__s_getInstance_0) (deref l_currentGameState)))) this (jr_str "setCurrentGameState"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidletStateFactory__uset_currentGameState this (deref l_currentGameState))
    return 0:i64

