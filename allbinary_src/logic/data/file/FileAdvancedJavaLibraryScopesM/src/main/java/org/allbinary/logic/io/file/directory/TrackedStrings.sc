#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2026 AllBinary 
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
# jpackage org.allbinary.logic.io.file.directory
# jclass TrackedStrings extends Object
# jfield TrackedStrings TARGET_PATH_WINDOWS TARGET_PATH_UNIX HTML_TEMP APPLICATION APP GIT_COMMAND CHANGE_DIRECTORY_OPTION LIST_FILES_COMMAND ERROR_UNMATCH_OPTION PATHSPEC_SEPARATOR SEP_BY_NULL_CHAR_INSTEAD_OF_NEW_LINE
global TrackedStrings__sinit = 0:i64
global TrackedStrings__sv_instance = 0:i64
# jsig TrackedStrings__sget_instance -> i64
fn TrackedStrings__sget_instance ()
    returning i64
    (TrackedStrings__clinit)
    return (deref TrackedStrings__sv_instance)
# jsig TrackedStrings__sset_instance i64 -> i64
fn TrackedStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (TrackedStrings__clinit)
    TrackedStrings__sv_instance = v
    return v
# jsig TrackedStrings__clinit -> i64
fn TrackedStrings__clinit ()
    returning i64
    if ((deref TrackedStrings__sinit) != 0:i64)
        return 0:i64
    TrackedStrings__sinit = 1:i64
    (Object__clinit)
    TrackedStrings__sv_instance = (TrackedStrings__new_0)
    return 0:i64
# jsig TrackedStrings__initFields i64 -> i64
fn TrackedStrings__initFields (this)
    returning i64
    let this = (jI this)
    (TrackedStrings__uset_TARGET_PATH_WINDOWS this (jr_str "\\target\\"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrackedStrings__uset_TARGET_PATH_UNIX this (jr_str "/target/"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrackedStrings__uset_HTML_TEMP this (jr_str "HTMLTemp"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrackedStrings__uset_APPLICATION this (jr_str "Application"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrackedStrings__uset_APP this (jr_str "\\app"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrackedStrings__uset_GIT_COMMAND this (jr_str "git"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrackedStrings__uset_CHANGE_DIRECTORY_OPTION this (jr_str "-C"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrackedStrings__uset_LIST_FILES_COMMAND this (jr_str "ls-files"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrackedStrings__uset_ERROR_UNMATCH_OPTION this (jr_str "--error-unmatch"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrackedStrings__uset_PATHSPEC_SEPARATOR this (jr_str "--"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrackedStrings__uset_SEP_BY_NULL_CHAR_INSTEAD_OF_NEW_LINE this (jr_str "-z"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TrackedStrings__init_0 i64 -> i64
fn TrackedStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TrackedStrings__initFields this)
# jsig TrackedStrings__new_0 -> i64
fn TrackedStrings__new_0 ()
    returning i64
    (TrackedStrings__clinit)
    local this : i64 = (jnew (deref jcid_TrackedStrings) (deref jsize_TrackedStrings))
    (TrackedStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TrackedStrings__s_getInstance_0 -> i64
fn TrackedStrings__s_getInstance_0 ()
    returning i64
    (TrackedStrings__clinit)
    return (TrackedStrings__sget_instance)

