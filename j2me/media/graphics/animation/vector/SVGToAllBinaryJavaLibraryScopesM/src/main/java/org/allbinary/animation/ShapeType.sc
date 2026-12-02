#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2026 AllBinary 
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
# jpackage org.allbinary.animation
# jclass ShapeType extends Object
# jfield ShapeType name
global ShapeType__sinit = 0:i64
# jsig ShapeType__clinit -> i64
fn ShapeType__clinit ()
    returning i64
    if ((deref ShapeType__sinit) != 0:i64)
        return 0:i64
    ShapeType__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ShapeType__initFields i64 -> i64
fn ShapeType__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ShapeType__init_1 i64 i64 -> i64
fn ShapeType__init_1 (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShapeType__initFields this)
    (ShapeType__uset_name this (deref l_name))
    return 0:i64
# jsig ShapeType__new_1 i64 -> i64
fn ShapeType__new_1 (p_name)
    returning i64
    let p_name = (jI p_name)
    (ShapeType__clinit)
    local this : i64 = (jnew (deref jcid_ShapeType) (deref jsize_ShapeType))
    (ShapeType__init_1 (deref this) p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ShapeType__m_getName_0 i64 -> i64
fn ShapeType__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (ShapeType__uget_name this)

