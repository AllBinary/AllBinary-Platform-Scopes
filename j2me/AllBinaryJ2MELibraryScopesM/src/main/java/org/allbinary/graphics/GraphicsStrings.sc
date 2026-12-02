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
# jpackage org.allbinary.graphics
# jclass GraphicsStrings extends Object
# jfield GraphicsStrings ANIMATION ANGLE MOVEMENT_ANGLE ROTATION OPACITY HTML WIDTH HEIGHT
global GraphicsStrings__sinit = 0:i64
global GraphicsStrings__sv_instance = 0:i64
# jsig GraphicsStrings__sget_instance -> i64
fn GraphicsStrings__sget_instance ()
    returning i64
    (GraphicsStrings__clinit)
    return (deref GraphicsStrings__sv_instance)
# jsig GraphicsStrings__sset_instance i64 -> i64
fn GraphicsStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (GraphicsStrings__clinit)
    GraphicsStrings__sv_instance = v
    return v
# jsig GraphicsStrings__clinit -> i64
fn GraphicsStrings__clinit ()
    returning i64
    if ((deref GraphicsStrings__sinit) != 0:i64)
        return 0:i64
    GraphicsStrings__sinit = 1:i64
    (Object__clinit)
    GraphicsStrings__sv_instance = (GraphicsStrings__new_0)
    return 0:i64
# jsig GraphicsStrings__initFields i64 -> i64
fn GraphicsStrings__initFields (this)
    returning i64
    let this = (jI this)
    (GraphicsStrings__uset_ANIMATION this (jr_str "animation"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GraphicsStrings__uset_ANGLE this (jr_str "angle"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GraphicsStrings__uset_MOVEMENT_ANGLE this (jr_str "movement_angle"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GraphicsStrings__uset_ROTATION this (jr_str "rotation"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GraphicsStrings__uset_OPACITY this (jr_str "opacity"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GraphicsStrings__uset_HTML this (jr_str "HTML"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GraphicsStrings__uset_WIDTH this (jr_str "width"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GraphicsStrings__uset_HEIGHT this (jr_str "height"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GraphicsStrings__init_0 i64 -> i64
fn GraphicsStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GraphicsStrings__initFields this)
# jsig GraphicsStrings__new_0 -> i64
fn GraphicsStrings__new_0 ()
    returning i64
    (GraphicsStrings__clinit)
    local this : i64 = (jnew (deref jcid_GraphicsStrings) (deref jsize_GraphicsStrings))
    (GraphicsStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GraphicsStrings__s_getInstance_0 -> i64
fn GraphicsStrings__s_getInstance_0 ()
    returning i64
    (GraphicsStrings__clinit)
    return (GraphicsStrings__sget_instance)

