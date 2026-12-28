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
# jpackage org.allbinary.logic.system.loader
# jclass WebappClassLoaderInfo extends Object
global WebappClassLoaderInfo__sinit = 0:i64
global WebappClassLoaderInfo__sv_CLASS_LOCK_OBJECT = 0:i64
# jsig WebappClassLoaderInfo__sget_CLASS_LOCK_OBJECT -> i64
fn WebappClassLoaderInfo__sget_CLASS_LOCK_OBJECT ()
    returning i64
    (WebappClassLoaderInfo__clinit)
    return (deref WebappClassLoaderInfo__sv_CLASS_LOCK_OBJECT)
# jsig WebappClassLoaderInfo__sset_CLASS_LOCK_OBJECT i64 -> i64
fn WebappClassLoaderInfo__sset_CLASS_LOCK_OBJECT (v)
    returning i64
    let v = (jI v)
    (WebappClassLoaderInfo__clinit)
    WebappClassLoaderInfo__sv_CLASS_LOCK_OBJECT = v
    return v
global WebappClassLoaderInfo__sv_classLoader = 0:i64
# jsig WebappClassLoaderInfo__sget_classLoader -> i64
fn WebappClassLoaderInfo__sget_classLoader ()
    returning i64
    (WebappClassLoaderInfo__clinit)
    return (deref WebappClassLoaderInfo__sv_classLoader)
# jsig WebappClassLoaderInfo__sset_classLoader i64 -> i64
fn WebappClassLoaderInfo__sset_classLoader (v)
    returning i64
    let v = (jI v)
    (WebappClassLoaderInfo__clinit)
    WebappClassLoaderInfo__sv_classLoader = v
    return v
# jsig WebappClassLoaderInfo__clinit -> i64
fn WebappClassLoaderInfo__clinit ()
    returning i64
    if ((deref WebappClassLoaderInfo__sinit) != 0:i64)
        return 0:i64
    WebappClassLoaderInfo__sinit = 1:i64
    (Object__clinit)
    WebappClassLoaderInfo__sv_CLASS_LOCK_OBJECT = (SynchObject__new_0)
    WebappClassLoaderInfo__sv_classLoader = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig WebappClassLoaderInfo__initFields i64 -> i64
fn WebappClassLoaderInfo__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig WebappClassLoaderInfo__init_0 i64 -> i64
fn WebappClassLoaderInfo__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WebappClassLoaderInfo__initFields this)
    return 0:i64
# jsig WebappClassLoaderInfo__new_0 -> i64
fn WebappClassLoaderInfo__new_0 ()
    returning i64
    (WebappClassLoaderInfo__clinit)
    local this : i64 = (jnew (deref jcid_WebappClassLoaderInfo) (deref jsize_WebappClassLoaderInfo))
    (WebappClassLoaderInfo__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WebappClassLoaderInfo__s_setLoader_1__pO i64 -> i64
fn WebappClassLoaderInfo__s_setLoader_1__pO (p_classLoader)
    returning i64
    let p_classLoader = (jI p_classLoader)
    (WebappClassLoaderInfo__clinit)
    local l_classLoader : i64 = p_classLoader
    (WebappClassLoaderInfo__sset_classLoader (deref l_classLoader))
    return 0:i64
# jsig WebappClassLoaderInfo__s_getLoader_0 -> i64
fn WebappClassLoaderInfo__s_getLoader_0 ()
    returning i64
    (WebappClassLoaderInfo__clinit)
    return (WebappClassLoaderInfo__sget_classLoader)

