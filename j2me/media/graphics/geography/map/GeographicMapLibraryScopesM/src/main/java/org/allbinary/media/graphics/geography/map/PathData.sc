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
# jpackage org.allbinary.media.graphics.geography.map
# jclass PathData extends Object
# jfield PathData OFFSET
global PathData__sinit = 0:i64
global PathData__sv_instance = 0:i64
# jsig PathData__sget_instance -> i64
fn PathData__sget_instance ()
    returning i64
    (PathData__clinit)
    return (deref PathData__sv_instance)
# jsig PathData__sset_instance i64 -> i64
fn PathData__sset_instance (v)
    returning i64
    let v = (jI v)
    (PathData__clinit)
    PathData__sv_instance = v
    return v
# jsig PathData__clinit -> i64
fn PathData__clinit ()
    returning i64
    if ((deref PathData__sinit) != 0:i64)
        return 0:i64
    PathData__sinit = 1:i64
    (Object__clinit)
    PathData__sv_instance = (PathData__new_0)
    return 0:i64
# jsig PathData__initFields i64 -> i64
fn PathData__initFields (this)
    returning i64
    let this = (jI this)
    (PathData__uset_OFFSET this 400:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathData__init_0 i64 -> i64
fn PathData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PathData__initFields this)
# jsig PathData__new_0 -> i64
fn PathData__new_0 ()
    returning i64
    (PathData__clinit)
    local this : i64 = (jnew (deref jcid_PathData) (deref jsize_PathData))
    (PathData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PathData__s_getInstance_0 -> i64
fn PathData__s_getInstance_0 ()
    returning i64
    (PathData__clinit)
    return (PathData__sget_instance)

