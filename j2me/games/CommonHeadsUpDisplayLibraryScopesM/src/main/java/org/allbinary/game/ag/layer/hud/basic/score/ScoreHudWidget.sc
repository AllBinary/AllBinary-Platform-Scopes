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
# jpackage org.allbinary.game.ag.layer.hud.basic.score
# jclass ScoreHudWidget extends NumberStringHud
global ScoreHudWidget__sinit = 0:i64
# jsig ScoreHudWidget__clinit -> i64
fn ScoreHudWidget__clinit ()
    returning i64
    if ((deref ScoreHudWidget__sinit) != 0:i64)
        return 0:i64
    ScoreHudWidget__sinit = 1:i64
    (NumberStringHud__clinit)
    return 0:i64
# jsig ScoreHudWidget__initFields i64 -> i64
fn ScoreHudWidget__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ScoreHudWidget__s_getInstance_3__pIII i64 i64 i64 -> i64
fn ScoreHudWidget__s_getInstance_3__pIII (p_maxscore p_location p_direction)
    returning i64
    let p_maxscore = (jI p_maxscore)
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    (ScoreHudWidget__clinit)
    local l_maxscore : i64 = p_maxscore
    local l_location : i64 = p_location
    local l_direction : i64 = p_direction
    return (ScoreHudWidget__new_5 (deref l_maxscore) (deref l_location) (deref l_direction) 2:i64 (jgetf_GREY (BasicColorFactory__s_getInstance_0)))
# jsig ScoreHudWidget__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn ScoreHudWidget__init_5 (this p_maxscore p_location p_direction p_bufferZone p_basicColor)
    returning i64
    let this = (jI this)
    let p_maxscore = (jI p_maxscore)
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    let p_bufferZone = (jI p_bufferZone)
    let p_basicColor = (jI p_basicColor)
    local l_maxscore : i64 = p_maxscore
    local l_location : i64 = p_location
    local l_direction : i64 = p_direction
    local l_bufferZone : i64 = p_bufferZone
    local l_basicColor : i64 = p_basicColor
    (NumberStringHud__init_6 this (jr_str "Pts ") (deref l_maxscore) (deref l_location) (deref l_direction) (deref l_bufferZone) (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScoreHudWidget__initFields this)
    (ScoreHudWidget__uset_updateMaxHeight this 14:i64)
    return 0:i64
# jsig ScoreHudWidget__new_5 i64 i64 i64 i64 i64 -> i64
fn ScoreHudWidget__new_5 (p_maxscore p_location p_direction p_bufferZone p_basicColor)
    returning i64
    let p_maxscore = (jI p_maxscore)
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    let p_bufferZone = (jI p_bufferZone)
    let p_basicColor = (jI p_basicColor)
    (ScoreHudWidget__clinit)
    local this : i64 = (jnew (deref jcid_ScoreHudWidget) (deref jsize_ScoreHudWidget))
    (ScoreHudWidget__init_5 (deref this) p_maxscore p_location p_direction p_bufferZone p_basicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ScoreHudWidget__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn ScoreHudWidget__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScoreHudWidget__uset_updateMaxWidth this (ji ((jm_getSize_0 (deref l_font)) * 5:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NumberStringHud__m_updateMeasurement_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

