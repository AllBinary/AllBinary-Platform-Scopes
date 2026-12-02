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
# jpackage org.allbinary.logic.io.file
# jclass FilePathData extends Object
# jfield FilePathData SEPARATORCHAR PATH_START
global FilePathData__sinit = 0:i64
global FilePathData__sv_instance = 0:i64
# jsig FilePathData__sget_instance -> i64
fn FilePathData__sget_instance ()
    returning i64
    (FilePathData__clinit)
    return (deref FilePathData__sv_instance)
# jsig FilePathData__sset_instance i64 -> i64
fn FilePathData__sset_instance (v)
    returning i64
    let v = (jI v)
    (FilePathData__clinit)
    FilePathData__sv_instance = v
    return v
# jsig FilePathData__clinit -> i64
fn FilePathData__clinit ()
    returning i64
    if ((deref FilePathData__sinit) != 0:i64)
        return 0:i64
    FilePathData__sinit = 1:i64
    (Object__clinit)
    FilePathData__sv_instance = (FilePathData__new_0)
    return 0:i64
# jsig FilePathData__initFields i64 -> i64
fn FilePathData__initFields (this)
    returning i64
    let this = (jI this)
    (FilePathData__uset_SEPARATORCHAR this (File__sget_separatorChar))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FilePathData__uset_PATH_START this (File__sget_separator))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FilePathData__s_getInstance_0 -> i64
fn FilePathData__s_getInstance_0 ()
    returning i64
    (FilePathData__clinit)
    return (FilePathData__sget_instance)
# jsig FilePathData__init_0 i64 -> i64
fn FilePathData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FilePathData__initFields this)
    if (jt (jb ((File__sget_separatorChar) == 92:i64)))
        (FilePathData__uset_PATH_START this (jr_concat (File__sget_separator) (File__sget_separator)))
        _;
    return 0:i64
# jsig FilePathData__new_0 -> i64
fn FilePathData__new_0 ()
    returning i64
    (FilePathData__clinit)
    local this : i64 = (jnew (deref jcid_FilePathData) (deref jsize_FilePathData))
    (FilePathData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

