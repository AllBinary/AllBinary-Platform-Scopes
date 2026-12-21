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
# jpackage org.allbinary.logic.io
# jclass AbFileInputStream extends FileInputStream
global AbFileInputStream__sinit = 0:i64
# jsig AbFileInputStream__clinit -> i64
fn AbFileInputStream__clinit ()
    returning i64
    if ((deref AbFileInputStream__sinit) != 0:i64)
        return 0:i64
    AbFileInputStream__sinit = 1:i64
    (FileInputStream__clinit)
    return 0:i64
# jsig AbFileInputStream__initFields i64 -> i64
fn AbFileInputStream__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AbFileInputStream__init_1 i64 i64 -> i64
fn AbFileInputStream__init_1 (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (FileInputStream__init_1 this (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbFileInputStream__initFields this)
    return 0:i64
# jsig AbFileInputStream__new_1 i64 -> i64
fn AbFileInputStream__new_1 (p_name)
    returning i64
    let p_name = (jI p_name)
    (AbFileInputStream__clinit)
    local this : i64 = (jnew (deref jcid_AbFileInputStream) (deref jsize_AbFileInputStream))
    (AbFileInputStream__init_1 (deref this) p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbFileInputStream__s_createFromAbFile_1__pO i64 -> i64
fn AbFileInputStream__s_createFromAbFile_1__pO (p_file)
    returning i64
    let p_file = (jI p_file)
    (AbFileInputStream__clinit)
    local l_file : i64 = p_file
    return (AbFileInputStream__new_1 (jm_getPath_0 (AbFileNativeUtil__s_get_1__hO__xAbFile (deref l_file))))
# jsig AbFileInputStream__s_createFromFile_1__pO i64 -> i64
fn AbFileInputStream__s_createFromFile_1__pO (p_file)
    returning i64
    let p_file = (jI p_file)
    (AbFileInputStream__clinit)
    local l_file : i64 = p_file
    return (AbFileInputStream__new_1 (jm_getPath_0 (deref l_file)))

