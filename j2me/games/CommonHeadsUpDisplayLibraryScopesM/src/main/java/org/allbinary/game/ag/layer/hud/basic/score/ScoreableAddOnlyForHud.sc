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
# jclass ScoreableAddOnlyForHud extends Scoreable
# jfield ScoreableAddOnlyForHud scoreHudWidget
global ScoreableAddOnlyForHud__sinit = 0:i64
# jsig ScoreableAddOnlyForHud__clinit -> i64
fn ScoreableAddOnlyForHud__clinit ()
    returning i64
    if ((deref ScoreableAddOnlyForHud__sinit) != 0:i64)
        return 0:i64
    ScoreableAddOnlyForHud__sinit = 1:i64
    (Scoreable__clinit)
    return 0:i64
# jsig ScoreableAddOnlyForHud__initFields i64 -> i64
fn ScoreableAddOnlyForHud__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ScoreableAddOnlyForHud__init_1 i64 i64 -> i64
fn ScoreableAddOnlyForHud__init_1 (this p_scoreVectorGraphic)
    returning i64
    let this = (jI this)
    let p_scoreVectorGraphic = (jI p_scoreVectorGraphic)
    local l_scoreVectorGraphic : i64 = p_scoreVectorGraphic
    (Scoreable__init_1 this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScoreableAddOnlyForHud__initFields this)
    (ScoreableAddOnlyForHud__uset_scoreHudWidget this (deref l_scoreVectorGraphic))
    (jm_set_1__hI (jm_getScoreHudWidget_0 this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ScoreableAddOnlyForHud__new_1 i64 -> i64
fn ScoreableAddOnlyForHud__new_1 (p_scoreVectorGraphic)
    returning i64
    let p_scoreVectorGraphic = (jI p_scoreVectorGraphic)
    (ScoreableAddOnlyForHud__clinit)
    local this : i64 = (jnew (deref jcid_ScoreableAddOnlyForHud) (deref jsize_ScoreableAddOnlyForHud))
    (ScoreableAddOnlyForHud__init_1 (deref this) p_scoreVectorGraphic)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ScoreableAddOnlyForHud__m_removePoints_1__pI i64 i64 -> i64
fn ScoreableAddOnlyForHud__m_removePoints_1__pI (this p_points)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    local l_points : i64 = p_points
    return 0:i64
# jsig ScoreableAddOnlyForHud__m_addPoints_1__pI i64 i64 -> i64
fn ScoreableAddOnlyForHud__m_addPoints_1__pI (this p_points)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    local l_points : i64 = p_points
    (Scoreable__m_addPoints_1__hI this (deref l_points))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hI (jm_getScoreHudWidget_0 this) (deref l_points))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ScoreableAddOnlyForHud__m_getScoreHudWidget_0 i64 -> i64
fn ScoreableAddOnlyForHud__m_getScoreHudWidget_0 (this)
    returning i64
    let this = (jI this)
    return (ScoreableAddOnlyForHud__uget_scoreHudWidget this)

