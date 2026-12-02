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
# jpackage org.allbinary.math
# jclass Angle extends Object
# jfield Angle value
global Angle__sinit = 0:i64
# jsig Angle__clinit -> i64
fn Angle__clinit ()
    returning i64
    if ((deref Angle__sinit) != 0:i64)
        return 0:i64
    Angle__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Angle__initFields i64 -> i64
fn Angle__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Angle__init_1 i64 i64 -> i64
fn Angle__init_1 (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Angle__initFields this)
    (Angle__uset_value this (deref l_angle))
    return 0:i64
# jsig Angle__new_1 i64 -> i64
fn Angle__new_1 (p_angle)
    returning i64
    let p_angle = (jI p_angle)
    (Angle__clinit)
    local this : i64 = (jnew (deref jcid_Angle) (deref jsize_Angle))
    (Angle__init_1 (deref this) p_angle)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Angle__m_getValue_0 i64 -> i64
fn Angle__m_getValue_0 (this)
    returning i64
    let this = (jI this)
    return (Angle__uget_value this)

