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
# jclass FileData extends Object
# jfield FileData NAME ISFILE ISDIRECTORY ISHIDDEN ISABSOLUTE ROOT_NAME PATH ABSOLUTE_PATH CANONICAL_PATH PARENT MINLEN MAXLEN MAXIMAGEFILESIZE MINIMAGEFILESIZE MAXDOWNLOADABLEFILESIZE MINDOWNLOADABLEFILESIZE
global FileData__sinit = 0:i64
global FileData__sv_instance = 0:i64
# jsig FileData__sget_instance -> i64
fn FileData__sget_instance ()
    returning i64
    (FileData__clinit)
    return (deref FileData__sv_instance)
# jsig FileData__sset_instance i64 -> i64
fn FileData__sset_instance (v)
    returning i64
    let v = (jI v)
    (FileData__clinit)
    FileData__sv_instance = v
    return v
# jsig FileData__clinit -> i64
fn FileData__clinit ()
    returning i64
    if ((deref FileData__sinit) != 0:i64)
        return 0:i64
    FileData__sinit = 1:i64
    (Object__clinit)
    FileData__sv_instance = (FileData__new_0)
    return 0:i64
# jsig FileData__initFields i64 -> i64
fn FileData__initFields (this)
    returning i64
    let this = (jI this)
    (FileData__uset_NAME this (jr_str "FILE_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileData__uset_ISFILE this (jr_str "FILE_ISFILE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileData__uset_ISDIRECTORY this (jr_str "FILE_ISDIRECTORY"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileData__uset_ISHIDDEN this (jr_str "FILE_ISHIDDEN"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileData__uset_ISABSOLUTE this (jr_str "FILE_ISABSOLUTE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileData__uset_ROOT_NAME this (jr_str "FILE_ROOT_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileData__uset_PATH this (jr_str "FILE_PATH"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileData__uset_ABSOLUTE_PATH this (jr_str "FILE_ABSOLUTE_PATH"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileData__uset_CANONICAL_PATH this (jr_str "FILE_CANONICAL_PATH"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileData__uset_PARENT this (jr_str "FILE_PARENT"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileData__uset_MINLEN this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileData__uset_MAXLEN this 120:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileData__uset_MAXIMAGEFILESIZE this 1048576:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileData__uset_MINIMAGEFILESIZE this 32:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileData__uset_MAXDOWNLOADABLEFILESIZE this (ji (1048576:i64 * 20:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileData__uset_MINDOWNLOADABLEFILESIZE this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FileData__s_getInstance_0 -> i64
fn FileData__s_getInstance_0 ()
    returning i64
    (FileData__clinit)
    return (FileData__sget_instance)
# jsig FileData__init_0 i64 -> i64
fn FileData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileData__initFields this)
    return 0:i64
# jsig FileData__new_0 -> i64
fn FileData__new_0 ()
    returning i64
    (FileData__clinit)
    local this : i64 = (jnew (deref jcid_FileData) (deref jsize_FileData))
    (FileData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

