#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.graphics.displayable.screen
# jclass FullScreenPaintableFactory extends Object
# jfield FullScreenPaintableFactory paintable
global FullScreenPaintableFactory__sinit = 0:i64
global FullScreenPaintableFactory__sv_instance = 0:i64
# jsig FullScreenPaintableFactory__sget_instance -> i64
fn FullScreenPaintableFactory__sget_instance ()
    returning i64
    (FullScreenPaintableFactory__clinit)
    return (deref FullScreenPaintableFactory__sv_instance)
# jsig FullScreenPaintableFactory__sset_instance i64 -> i64
fn FullScreenPaintableFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (FullScreenPaintableFactory__clinit)
    FullScreenPaintableFactory__sv_instance = v
    return v
# jsig FullScreenPaintableFactory__clinit -> i64
fn FullScreenPaintableFactory__clinit ()
    returning i64
    if ((deref FullScreenPaintableFactory__sinit) != 0:i64)
        return 0:i64
    FullScreenPaintableFactory__sinit = 1:i64
    (Object__clinit)
    FullScreenPaintableFactory__sv_instance = (FullScreenPaintableFactory__new_0)
    return 0:i64
# jsig FullScreenPaintableFactory__initFields i64 -> i64
fn FullScreenPaintableFactory__initFields (this)
    returning i64
    let this = (jI this)
    (FullScreenPaintableFactory__uset_paintable this (FullScreenPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FullScreenPaintableFactory__init_0 i64 -> i64
fn FullScreenPaintableFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (FullScreenPaintableFactory__initFields this)
# jsig FullScreenPaintableFactory__new_0 -> i64
fn FullScreenPaintableFactory__new_0 ()
    returning i64
    (FullScreenPaintableFactory__clinit)
    local this : i64 = (jnew (deref jcid_FullScreenPaintableFactory) (deref jsize_FullScreenPaintableFactory))
    (FullScreenPaintableFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FullScreenPaintableFactory__s_getInstance_0 -> i64
fn FullScreenPaintableFactory__s_getInstance_0 ()
    returning i64
    (FullScreenPaintableFactory__clinit)
    return (FullScreenPaintableFactory__sget_instance)

