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
# jclass NativeLibraryClassLoader extends ClassLoader
# jfield NativeLibraryClassLoader message
global NativeLibraryClassLoader__sinit = 0:i64
# jsig NativeLibraryClassLoader__clinit -> i64
fn NativeLibraryClassLoader__clinit ()
    returning i64
    if ((deref NativeLibraryClassLoader__sinit) != 0:i64)
        return 0:i64
    NativeLibraryClassLoader__sinit = 1:i64
    (ClassLoader__clinit)
    return 0:i64
# jsig NativeLibraryClassLoader__initFields i64 -> i64
fn NativeLibraryClassLoader__initFields (this)
    returning i64
    let this = (jI this)
    (NativeLibraryClassLoader__uset_message this (jr_str "This Class Loader Does Not Load Classes - Only For Loading and Unloading of Native Libraries"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NativeLibraryClassLoader__init_1 i64 i64 -> i64
fn NativeLibraryClassLoader__init_1 (this p_parent)
    returning i64
    let this = (jI this)
    let p_parent = (jI p_parent)
    local l_parent : i64 = p_parent
    (ClassLoader__init_1 this (deref l_parent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NativeLibraryClassLoader__initFields this)
    return 0:i64
# jsig NativeLibraryClassLoader__new_1 i64 -> i64
fn NativeLibraryClassLoader__new_1 (p_parent)
    returning i64
    let p_parent = (jI p_parent)
    (NativeLibraryClassLoader__clinit)
    local this : i64 = (jnew (deref jcid_NativeLibraryClassLoader) (deref jsize_NativeLibraryClassLoader))
    (NativeLibraryClassLoader__init_1 (deref this) p_parent)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

