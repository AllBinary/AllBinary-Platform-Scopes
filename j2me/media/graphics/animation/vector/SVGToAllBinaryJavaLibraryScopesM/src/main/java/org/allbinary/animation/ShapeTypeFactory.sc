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
# jclass ShapeTypeFactory extends Object
# jfield ShapeTypeFactory KEY_LINE KEY_CIRCLE KEY_RECTANGLE KEY_RECT LINE CIRCLE RECTANGLE
global ShapeTypeFactory__sinit = 0:i64
global ShapeTypeFactory__sv_instance = 0:i64
# jsig ShapeTypeFactory__sget_instance -> i64
fn ShapeTypeFactory__sget_instance ()
    returning i64
    (ShapeTypeFactory__clinit)
    return (deref ShapeTypeFactory__sv_instance)
# jsig ShapeTypeFactory__sset_instance i64 -> i64
fn ShapeTypeFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (ShapeTypeFactory__clinit)
    ShapeTypeFactory__sv_instance = v
    return v
# jsig ShapeTypeFactory__clinit -> i64
fn ShapeTypeFactory__clinit ()
    returning i64
    if ((deref ShapeTypeFactory__sinit) != 0:i64)
        return 0:i64
    ShapeTypeFactory__sinit = 1:i64
    (Object__clinit)
    ShapeTypeFactory__sv_instance = (ShapeTypeFactory__new_0)
    return 0:i64
# jsig ShapeTypeFactory__initFields i64 -> i64
fn ShapeTypeFactory__initFields (this)
    returning i64
    let this = (jI this)
    (ShapeTypeFactory__uset_KEY_LINE this (jr_str "line"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShapeTypeFactory__uset_KEY_CIRCLE this (jr_str "circle"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShapeTypeFactory__uset_KEY_RECTANGLE this (jr_str "rectangle"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShapeTypeFactory__uset_KEY_RECT this (jr_str "rect"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ShapeTypeFactory__s_getInstance_0 -> i64
fn ShapeTypeFactory__s_getInstance_0 ()
    returning i64
    (ShapeTypeFactory__clinit)
    return (ShapeTypeFactory__sget_instance)
# jsig ShapeTypeFactory__init_0 i64 -> i64
fn ShapeTypeFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShapeTypeFactory__initFields this)
    (ShapeTypeFactory__uset_LINE this (ShapeType__new_1 (ShapeTypeFactory__uget_KEY_LINE this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShapeTypeFactory__uset_CIRCLE this (ShapeType__new_1 (ShapeTypeFactory__uget_KEY_CIRCLE this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShapeTypeFactory__uset_RECTANGLE this (ShapeType__new_1 (ShapeTypeFactory__uget_KEY_RECTANGLE this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ShapeTypeFactory__new_0 -> i64
fn ShapeTypeFactory__new_0 ()
    returning i64
    (ShapeTypeFactory__clinit)
    local this : i64 = (jnew (deref jcid_ShapeTypeFactory) (deref jsize_ShapeTypeFactory))
    (ShapeTypeFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

