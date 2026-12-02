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
# jpackage org.allbinary.logic.java
# jclass FileExtensionData extends Object
# jfield FileExtensionData DOT_JAVA_SOURCE JAVA_SOURCE
global FileExtensionData__sinit = 0:i64
global FileExtensionData__sv_instance = 0:i64
# jsig FileExtensionData__sget_instance -> i64
fn FileExtensionData__sget_instance ()
    returning i64
    (FileExtensionData__clinit)
    return (deref FileExtensionData__sv_instance)
# jsig FileExtensionData__sset_instance i64 -> i64
fn FileExtensionData__sset_instance (v)
    returning i64
    let v = (jI v)
    (FileExtensionData__clinit)
    FileExtensionData__sv_instance = v
    return v
# jsig FileExtensionData__clinit -> i64
fn FileExtensionData__clinit ()
    returning i64
    if ((deref FileExtensionData__sinit) != 0:i64)
        return 0:i64
    FileExtensionData__sinit = 1:i64
    (Object__clinit)
    FileExtensionData__sv_instance = (FileExtensionData__new_0)
    return 0:i64
# jsig FileExtensionData__initFields i64 -> i64
fn FileExtensionData__initFields (this)
    returning i64
    let this = (jI this)
    (FileExtensionData__uset_DOT_JAVA_SOURCE this (jr_str ".java"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileExtensionData__uset_JAVA_SOURCE this (jr_str "java"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileExtensionData__s_getInstance_0 -> i64
fn FileExtensionData__s_getInstance_0 ()
    returning i64
    (FileExtensionData__clinit)
    return (FileExtensionData__sget_instance)
# jsig FileExtensionData__init_0 i64 -> i64
fn FileExtensionData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileExtensionData__initFields this)
    return 0:i64
# jsig FileExtensionData__new_0 -> i64
fn FileExtensionData__new_0 ()
    returning i64
    (FileExtensionData__clinit)
    local this : i64 = (jnew (deref jcid_FileExtensionData) (deref jsize_FileExtensionData))
    (FileExtensionData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

