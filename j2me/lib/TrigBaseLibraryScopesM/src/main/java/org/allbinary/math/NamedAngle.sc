#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.math
# jclass NamedAngle extends Angle
# jfield NamedAngle name
global NamedAngle__sinit = 0:i64
# jsig NamedAngle__clinit -> i64
fn NamedAngle__clinit ()
    returning i64
    if ((deref NamedAngle__sinit) != 0:i64)
        return 0:i64
    NamedAngle__sinit = 1:i64
    (Angle__clinit)
    return 0:i64
# jsig NamedAngle__initFields i64 -> i64
fn NamedAngle__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NamedAngle__init_2 i64 i64 i64 -> i64
fn NamedAngle__init_2 (this p_angle p_name)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    let p_name = (jI p_name)
    local l_angle : i64 = p_angle
    local l_name : i64 = p_name
    (Angle__init_1 this (deref l_angle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NamedAngle__initFields this)
    (NamedAngle__uset_name this (deref l_name))
    return 0:i64
# jsig NamedAngle__new_2 i64 i64 -> i64
fn NamedAngle__new_2 (p_angle p_name)
    returning i64
    let p_angle = (jI p_angle)
    let p_name = (jI p_name)
    (NamedAngle__clinit)
    local this : i64 = (jnew (deref jcid_NamedAngle) (deref jsize_NamedAngle))
    (NamedAngle__init_2 (deref this) p_angle p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

