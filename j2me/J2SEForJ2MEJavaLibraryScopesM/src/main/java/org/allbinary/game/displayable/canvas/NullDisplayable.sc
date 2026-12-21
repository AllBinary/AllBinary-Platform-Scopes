# Generated Code Do Not Modify
# jpackage org.allbinary.game.displayable.canvas
# jclass NullDisplayable extends Canvas
# jfield NullDisplayable baseGameStatistics
global NullDisplayable__sinit = 0:i64
global NullDisplayable__sv_SINGLETON = 0:i64
# jsig NullDisplayable__sget_SINGLETON -> i64
fn NullDisplayable__sget_SINGLETON ()
    returning i64
    (NullDisplayable__clinit)
    return (deref NullDisplayable__sv_SINGLETON)
# jsig NullDisplayable__sset_SINGLETON i64 -> i64
fn NullDisplayable__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (NullDisplayable__clinit)
    NullDisplayable__sv_SINGLETON = v
    return v
# jsig NullDisplayable__clinit -> i64
fn NullDisplayable__clinit ()
    returning i64
    if ((deref NullDisplayable__sinit) != 0:i64)
        return 0:i64
    NullDisplayable__sinit = 1:i64
    (Canvas__clinit)
    NullDisplayable__sv_SINGLETON = (NullDisplayable__new_0)
    return 0:i64
# jsig NullDisplayable__initFields i64 -> i64
fn NullDisplayable__initFields (this)
    returning i64
    let this = (jI this)
    (NullDisplayable__uset_baseGameStatistics this (GameStatisticsFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullDisplayable__s_getInstance_0 -> i64
fn NullDisplayable__s_getInstance_0 ()
    returning i64
    (NullDisplayable__clinit)
    return (NullDisplayable__sget_SINGLETON)
# jsig NullDisplayable__init_0 i64 -> i64
fn NullDisplayable__init_0 (this)
    returning i64
    let this = (jI this)
    (Canvas__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullDisplayable__initFields this)
    return 0:i64
# jsig NullDisplayable__new_0 -> i64
fn NullDisplayable__new_0 ()
    returning i64
    (NullDisplayable__clinit)
    local this : i64 = (jnew (deref jcid_NullDisplayable) (deref jsize_NullDisplayable))
    (NullDisplayable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullDisplayable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn NullDisplayable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_nextRefresh_0 (NullDisplayable__uget_baseGameStatistics this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

