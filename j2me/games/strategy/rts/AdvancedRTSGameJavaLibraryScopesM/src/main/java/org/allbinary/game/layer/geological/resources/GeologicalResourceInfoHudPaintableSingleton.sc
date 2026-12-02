#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2006 AllBinary 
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
# jpackage org.allbinary.game.layer.geological.resources
# jclass GeologicalResourceInfoHudPaintableSingleton extends Object
global GeologicalResourceInfoHudPaintableSingleton__sinit = 0:i64
global GeologicalResourceInfoHudPaintableSingleton__sv_instance = 0:i64
# jsig GeologicalResourceInfoHudPaintableSingleton__sget_instance -> i64
fn GeologicalResourceInfoHudPaintableSingleton__sget_instance ()
    returning i64
    (GeologicalResourceInfoHudPaintableSingleton__clinit)
    return (deref GeologicalResourceInfoHudPaintableSingleton__sv_instance)
# jsig GeologicalResourceInfoHudPaintableSingleton__sset_instance i64 -> i64
fn GeologicalResourceInfoHudPaintableSingleton__sset_instance (v)
    returning i64
    let v = (jI v)
    (GeologicalResourceInfoHudPaintableSingleton__clinit)
    GeologicalResourceInfoHudPaintableSingleton__sv_instance = v
    return v
# jsig GeologicalResourceInfoHudPaintableSingleton__clinit -> i64
fn GeologicalResourceInfoHudPaintableSingleton__clinit ()
    returning i64
    if ((deref GeologicalResourceInfoHudPaintableSingleton__sinit) != 0:i64)
        return 0:i64
    GeologicalResourceInfoHudPaintableSingleton__sinit = 1:i64
    (Object__clinit)
    GeologicalResourceInfoHudPaintableSingleton__sv_instance = (GeologicalResourceInfoHudPaintable__new_0)
    return 0:i64
# jsig GeologicalResourceInfoHudPaintableSingleton__initFields i64 -> i64
fn GeologicalResourceInfoHudPaintableSingleton__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GeologicalResourceInfoHudPaintableSingleton__init_0 i64 -> i64
fn GeologicalResourceInfoHudPaintableSingleton__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GeologicalResourceInfoHudPaintableSingleton__initFields this)
# jsig GeologicalResourceInfoHudPaintableSingleton__new_0 -> i64
fn GeologicalResourceInfoHudPaintableSingleton__new_0 ()
    returning i64
    (GeologicalResourceInfoHudPaintableSingleton__clinit)
    local this : i64 = (jnew (deref jcid_GeologicalResourceInfoHudPaintableSingleton) (deref jsize_GeologicalResourceInfoHudPaintableSingleton))
    (GeologicalResourceInfoHudPaintableSingleton__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GeologicalResourceInfoHudPaintableSingleton__s_getInstance_0 -> i64
fn GeologicalResourceInfoHudPaintableSingleton__s_getInstance_0 ()
    returning i64
    (GeologicalResourceInfoHudPaintableSingleton__clinit)
    return (GeologicalResourceInfoHudPaintableSingleton__sget_instance)

