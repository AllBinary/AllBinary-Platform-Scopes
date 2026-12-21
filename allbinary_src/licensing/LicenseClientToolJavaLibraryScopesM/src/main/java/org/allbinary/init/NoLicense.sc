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
# jpackage org.allbinary.init
# jclass NoLicense extends Object
global NoLicense__sinit = 0:i64
# jsig NoLicense__clinit -> i64
fn NoLicense__clinit ()
    returning i64
    if ((deref NoLicense__sinit) != 0:i64)
        return 0:i64
    NoLicense__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig NoLicense__initFields i64 -> i64
fn NoLicense__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoLicense__init_0 i64 -> i64
fn NoLicense__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoLicense__initFields this)
    return 0:i64
# jsig NoLicense__new_0 -> i64
fn NoLicense__new_0 ()
    returning i64
    (NoLicense__clinit)
    local this : i64 = (jnew (deref jcid_NoLicense) (deref jsize_NoLicense))
    (NoLicense__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoLicense__s_init_2__pOS i64 i64 -> i64
fn NoLicense__s_init_2__pOS (p_classLoader p_pathString)
    returning i64
    let p_classLoader = (jI p_classLoader)
    let p_pathString = (jI p_pathString)
    (NoLicense__clinit)
    local l_classLoader : i64 = p_classLoader
    local l_pathString : i64 = p_pathString
    (Globals__s_init_2__hOS__xClassLoader_String (deref l_classLoader) (deref l_pathString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

