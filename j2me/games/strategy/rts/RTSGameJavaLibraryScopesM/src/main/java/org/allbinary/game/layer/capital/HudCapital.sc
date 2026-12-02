#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2002 AllBinary 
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
# jpackage org.allbinary.game.layer.capital
# jclass HudCapital extends Capital
# jfield HudCapital capitalGraphic
global HudCapital__sinit = 0:i64
# jsig HudCapital__clinit -> i64
fn HudCapital__clinit ()
    returning i64
    if ((deref HudCapital__sinit) != 0:i64)
        return 0:i64
    HudCapital__sinit = 1:i64
    (Capital__clinit)
    return 0:i64
# jsig HudCapital__initFields i64 -> i64
fn HudCapital__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HudCapital__init_1 i64 i64 -> i64
fn HudCapital__init_1 (this p_moneyGraphic)
    returning i64
    let this = (jI this)
    let p_moneyGraphic = (jI p_moneyGraphic)
    local l_moneyGraphic : i64 = p_moneyGraphic
    (Capital__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HudCapital__initFields this)
    (HudCapital__uset_capitalGraphic this (deref l_moneyGraphic))
    return 0:i64
# jsig HudCapital__new_1 i64 -> i64
fn HudCapital__new_1 (p_moneyGraphic)
    returning i64
    let p_moneyGraphic = (jI p_moneyGraphic)
    (HudCapital__clinit)
    local this : i64 = (jnew (deref jcid_HudCapital) (deref jsize_HudCapital))
    (HudCapital__init_1 (deref this) p_moneyGraphic)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HudCapital__m_removeMoney_1__pI i64 i64 -> i64
fn HudCapital__m_removeMoney_1__pI (this p_points)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    local l_points : i64 = p_points
    (Capital__m_removeMoney_1__hI this (deref l_points))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_reduce_1__hI (HudCapital__uget_capitalGraphic this) (deref l_points))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HudCapital__m_getTotalMoney_0 i64 -> i64
fn HudCapital__m_getTotalMoney_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_0 (HudCapital__uget_capitalGraphic this))
# jsig HudCapital__m_addMoney_1__pI i64 i64 -> i64
fn HudCapital__m_addMoney_1__pI (this p_points)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    local l_points : i64 = p_points
    (Capital__m_addMoney_1__hI this (deref l_points))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hI (HudCapital__uget_capitalGraphic this) (deref l_points))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

