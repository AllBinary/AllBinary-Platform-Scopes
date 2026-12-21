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
# jclass HttpFilePermissions extends Object
# jfield HttpFilePermissions logUtil commonStrings file userRoles
global HttpFilePermissions__sinit = 0:i64
# jsig HttpFilePermissions__clinit -> i64
fn HttpFilePermissions__clinit ()
    returning i64
    if ((deref HttpFilePermissions__sinit) != 0:i64)
        return 0:i64
    HttpFilePermissions__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig HttpFilePermissions__initFields i64 -> i64
fn HttpFilePermissions__initFields (this)
    returning i64
    let this = (jI this)
    (HttpFilePermissions__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HttpFilePermissions__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HttpFilePermissions__uset_userRoles this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HttpFilePermissions__init_1 i64 i64 -> i64
fn HttpFilePermissions__init_1 (this p_fullPath)
    returning i64
    let this = (jI this)
    let p_fullPath = (jI p_fullPath)
    local l_fullPath : i64 = p_fullPath
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HttpFilePermissions__initFields this)
    (HttpFilePermissions__uset_file this (AbFile__s_createAbFileFromAbPath_1__hO__xAbPath (AbPath__new_2 (jm_toFileSystemString_0 (deref l_fullPath)) (jgetf_FILE (FileUploadData__s_getInstance_0)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (HttpFilePermissions__uget_logUtil this) (jr_concat (jr_str "Loading Privileges: ") (jm_toFileSystemString_0 (deref l_fullPath))) this (jgetf_CONSTRUCTOR (HttpFilePermissions__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jm_isFile_0 this))
        (jm_add_1__hU (HttpFilePermissions__uget_userRoles this) (jgetf_ADMINISTRATOR (BasicUserRoleFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (HttpFilePermissions__uget_logUtil this) (jr_concat (jr_str "User Roles: ") (jr_strOf (HttpFilePermissions__uget_userRoles this))) this (jgetf_CONSTRUCTOR (HttpFilePermissions__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig HttpFilePermissions__new_1 i64 -> i64
fn HttpFilePermissions__new_1 (p_fullPath)
    returning i64
    let p_fullPath = (jI p_fullPath)
    (HttpFilePermissions__clinit)
    local this : i64 = (jnew (deref jcid_HttpFilePermissions) (deref jsize_HttpFilePermissions))
    (HttpFilePermissions__init_1 (deref this) p_fullPath)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HttpFilePermissions__m_isFile_0 i64 -> i64
fn HttpFilePermissions__m_isFile_0 (this)
    returning i64
    let this = (jI this)
    return (jm_isFile_0 (HttpFilePermissions__uget_file this))
# jsig HttpFilePermissions__m_getUserRoles_0 i64 -> i64
fn HttpFilePermissions__m_getUserRoles_0 (this)
    returning i64
    let this = (jI this)
    return (HttpFilePermissions__uget_userRoles this)

