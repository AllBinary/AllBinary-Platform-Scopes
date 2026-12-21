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
# jclass HttpFilePermissionsUtil extends Object
global HttpFilePermissionsUtil__sinit = 0:i64
global HttpFilePermissionsUtil__sv_instance = 0:i64
# jsig HttpFilePermissionsUtil__sget_instance -> i64
fn HttpFilePermissionsUtil__sget_instance ()
    returning i64
    (HttpFilePermissionsUtil__clinit)
    return (deref HttpFilePermissionsUtil__sv_instance)
# jsig HttpFilePermissionsUtil__sset_instance i64 -> i64
fn HttpFilePermissionsUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (HttpFilePermissionsUtil__clinit)
    HttpFilePermissionsUtil__sv_instance = v
    return v
# jsig HttpFilePermissionsUtil__clinit -> i64
fn HttpFilePermissionsUtil__clinit ()
    returning i64
    if ((deref HttpFilePermissionsUtil__sinit) != 0:i64)
        return 0:i64
    HttpFilePermissionsUtil__sinit = 1:i64
    (Object__clinit)
    HttpFilePermissionsUtil__sv_instance = (HttpFilePermissionsUtil__new_0)
    return 0:i64
# jsig HttpFilePermissionsUtil__initFields i64 -> i64
fn HttpFilePermissionsUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HttpFilePermissionsUtil__init_0 i64 -> i64
fn HttpFilePermissionsUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (HttpFilePermissionsUtil__initFields this)
# jsig HttpFilePermissionsUtil__new_0 -> i64
fn HttpFilePermissionsUtil__new_0 ()
    returning i64
    (HttpFilePermissionsUtil__clinit)
    local this : i64 = (jnew (deref jcid_HttpFilePermissionsUtil) (deref jsize_HttpFilePermissionsUtil))
    (HttpFilePermissionsUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HttpFilePermissionsUtil__s_getInstance_0 -> i64
fn HttpFilePermissionsUtil__s_getInstance_0 ()
    returning i64
    (HttpFilePermissionsUtil__clinit)
    return (HttpFilePermissionsUtil__sget_instance)
# jsig HttpFilePermissionsUtil__m_create_1__pO__xAbPath i64 i64 -> i64
fn HttpFilePermissionsUtil__m_create_1__pO__xAbPath (this p_path)
    returning i64
    let this = (jI this)
    let p_path = (jI p_path)
    local l_path : i64 = p_path
    local l_file : i64 = (AbFile__s_createAbFileFromAbPath_1__hO__xAbPath (deref l_path))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isFile_0 (deref l_file))))
        (jm_createNewFile_0 (deref l_file))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

