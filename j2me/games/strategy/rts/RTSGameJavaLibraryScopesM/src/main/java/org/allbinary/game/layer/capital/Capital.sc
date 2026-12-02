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
# jclass Capital extends Object
# jfield Capital value
global Capital__sinit = 0:i64
# jsig Capital__clinit -> i64
fn Capital__clinit ()
    returning i64
    if ((deref Capital__sinit) != 0:i64)
        return 0:i64
    Capital__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Capital__initFields i64 -> i64
fn Capital__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Capital__init_0 i64 -> i64
fn Capital__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Capital__initFields this)
    return 0:i64
# jsig Capital__new_0 -> i64
fn Capital__new_0 ()
    returning i64
    (Capital__clinit)
    local this : i64 = (jnew (deref jcid_Capital) (deref jsize_Capital))
    (Capital__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Capital__m_getTotalMoney_0 i64 -> i64
fn Capital__m_getTotalMoney_0 (this)
    returning i64
    let this = (jI this)
    return (Capital__uget_value this)
# jsig Capital__m_removeMoney_1__pI i64 i64 -> i64
fn Capital__m_removeMoney_1__pI (this p_points)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    local l_points : i64 = p_points
    (Capital__uset_value this (ji ((Capital__uget_value this) - (deref l_points))))
    return 0:i64
# jsig Capital__m_addMoney_1__pI i64 i64 -> i64
fn Capital__m_addMoney_1__pI (this p_points)
    returning i64
    let this = (jI this)
    let p_points = (jI p_points)
    local l_points : i64 = p_points
    (Capital__uset_value this (ji ((Capital__uget_value this) + (deref l_points))))
    return 0:i64

