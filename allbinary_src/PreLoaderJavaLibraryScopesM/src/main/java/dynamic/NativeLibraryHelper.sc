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
# jpackage dynamic
# jclass NativeLibraryHelper extends Object
# jfield NativeLibraryHelper library
global NativeLibraryHelper__sinit = 0:i64
# jsig NativeLibraryHelper__clinit -> i64
fn NativeLibraryHelper__clinit ()
    returning i64
    if ((deref NativeLibraryHelper__sinit) != 0:i64)
        return 0:i64
    NativeLibraryHelper__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig NativeLibraryHelper__initFields i64 -> i64
fn NativeLibraryHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NativeLibraryHelper__init_1 i64 i64 -> i64
fn NativeLibraryHelper__init_1 (this p_library)
    returning i64
    let this = (jI this)
    let p_library = (jI p_library)
    local l_library : i64 = p_library
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NativeLibraryHelper__initFields this)
    (NativeLibraryHelper__uset_library this (deref l_library))
    return 0:i64
# jsig NativeLibraryHelper__new_1 i64 -> i64
fn NativeLibraryHelper__new_1 (p_library)
    returning i64
    let p_library = (jI p_library)
    (NativeLibraryHelper__clinit)
    local this : i64 = (jnew (deref jcid_NativeLibraryHelper) (deref jsize_NativeLibraryHelper))
    (NativeLibraryHelper__init_1 (deref this) p_library)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NativeLibraryHelper__m_load_0 i64 -> i64
fn NativeLibraryHelper__m_load_0 (this)
    returning i64
    let this = (jI this)
    (System__s_loadLibrary_1__hS (NativeLibraryHelper__uget_library this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

