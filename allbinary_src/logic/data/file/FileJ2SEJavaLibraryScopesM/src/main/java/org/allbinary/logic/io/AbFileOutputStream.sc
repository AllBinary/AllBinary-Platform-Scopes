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
# jclass AbFileOutputStream extends FileOutputStream
global AbFileOutputStream__sinit = 0:i64
# jsig AbFileOutputStream__clinit -> i64
fn AbFileOutputStream__clinit ()
    returning i64
    if ((deref AbFileOutputStream__sinit) != 0:i64)
        return 0:i64
    AbFileOutputStream__sinit = 1:i64
    (FileOutputStream__clinit)
    return 0:i64
# jsig AbFileOutputStream__initFields i64 -> i64
fn AbFileOutputStream__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AbFileOutputStream__s_createFromAbFile_1__pO i64 -> i64
fn AbFileOutputStream__s_createFromAbFile_1__pO (p_file)
    returning i64
    let p_file = (jI p_file)
    (AbFileOutputStream__clinit)
    local l_file : i64 = p_file
    return (AbFileOutputStream__new_2 (jm_getPath_0 (deref l_file)) 0:i64)
# jsig AbFileOutputStream__s_createFromAbFileAppend_2__pOZ i64 i64 -> i64
fn AbFileOutputStream__s_createFromAbFileAppend_2__pOZ (p_file p_append)
    returning i64
    let p_file = (jI p_file)
    let p_append = (jI p_append)
    (AbFileOutputStream__clinit)
    local l_file : i64 = p_file
    local l_append : i64 = p_append
    return (AbFileOutputStream__new_2 (jm_getPath_0 (deref l_file)) (deref l_append))
# jsig AbFileOutputStream__s_createFromFilePath_1__pS i64 -> i64
fn AbFileOutputStream__s_createFromFilePath_1__pS (p_name)
    returning i64
    let p_name = (jI p_name)
    (AbFileOutputStream__clinit)
    local l_name : i64 = p_name
    return (AbFileOutputStream__new_2 (deref l_name) 0:i64)
# jsig AbFileOutputStream__s_createFromFilePathAppend_2__pSZ i64 i64 -> i64
fn AbFileOutputStream__s_createFromFilePathAppend_2__pSZ (p_name p_append)
    returning i64
    let p_name = (jI p_name)
    let p_append = (jI p_append)
    (AbFileOutputStream__clinit)
    local l_name : i64 = p_name
    local l_append : i64 = p_append
    return (AbFileOutputStream__new_2 (deref l_name) (deref l_append))
# jsig AbFileOutputStream__init_2 i64 i64 i64 -> i64
fn AbFileOutputStream__init_2 (this p_name p_append)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_append = (jI p_append)
    local l_name : i64 = p_name
    local l_append : i64 = p_append
    (FileOutputStream__init_2 this (deref l_name) (deref l_append))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbFileOutputStream__initFields this)
    return 0:i64
# jsig AbFileOutputStream__new_2 i64 i64 -> i64
fn AbFileOutputStream__new_2 (p_name p_append)
    returning i64
    let p_name = (jI p_name)
    let p_append = (jI p_append)
    (AbFileOutputStream__clinit)
    local this : i64 = (jnew (deref jcid_AbFileOutputStream) (deref jsize_AbFileOutputStream))
    (AbFileOutputStream__init_2 (deref this) p_name p_append)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

