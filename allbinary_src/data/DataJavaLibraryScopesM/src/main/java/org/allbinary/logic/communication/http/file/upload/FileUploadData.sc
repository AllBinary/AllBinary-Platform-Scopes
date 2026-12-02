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
# jpackage org.allbinary.logic.communication.http.file.upload
# jclass FileUploadData extends Object
# jfield FileUploadData FILE UPLOAD_TO_FILE_PATH FILE_DATA
global FileUploadData__sinit = 0:i64
global FileUploadData__sv_instance = 0:i64
# jsig FileUploadData__sget_instance -> i64
fn FileUploadData__sget_instance ()
    returning i64
    (FileUploadData__clinit)
    return (deref FileUploadData__sv_instance)
# jsig FileUploadData__sset_instance i64 -> i64
fn FileUploadData__sset_instance (v)
    returning i64
    let v = (jI v)
    (FileUploadData__clinit)
    FileUploadData__sv_instance = v
    return v
# jsig FileUploadData__clinit -> i64
fn FileUploadData__clinit ()
    returning i64
    if ((deref FileUploadData__sinit) != 0:i64)
        return 0:i64
    FileUploadData__sinit = 1:i64
    (Object__clinit)
    FileUploadData__sv_instance = (FileUploadData__new_0)
    return 0:i64
# jsig FileUploadData__initFields i64 -> i64
fn FileUploadData__initFields (this)
    returning i64
    let this = (jI this)
    (FileUploadData__uset_FILE this (jr_str "download_file_permissions.xml"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileUploadData__uset_UPLOAD_TO_FILE_PATH this (jr_str "FILE_UPLOAD_UPLOAD_TO_FILE_PATH"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileUploadData__uset_FILE_DATA this (jr_str "FILE_UPLOAD_FILE_DATA"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileUploadData__init_0 i64 -> i64
fn FileUploadData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (FileUploadData__initFields this)
# jsig FileUploadData__new_0 -> i64
fn FileUploadData__new_0 ()
    returning i64
    (FileUploadData__clinit)
    local this : i64 = (jnew (deref jcid_FileUploadData) (deref jsize_FileUploadData))
    (FileUploadData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FileUploadData__s_getInstance_0 -> i64
fn FileUploadData__s_getInstance_0 ()
    returning i64
    (FileUploadData__clinit)
    return (FileUploadData__sget_instance)

