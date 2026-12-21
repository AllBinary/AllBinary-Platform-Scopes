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
# jpackage org.allbinary.business.init
# jclass InstallerInfo extends Object
# jfield InstallerInfo logUtil
global InstallerInfo__sinit = 0:i64
global InstallerInfo__sv_instance = 0:i64
# jsig InstallerInfo__sget_instance -> i64
fn InstallerInfo__sget_instance ()
    returning i64
    (InstallerInfo__clinit)
    return (deref InstallerInfo__sv_instance)
# jsig InstallerInfo__sset_instance i64 -> i64
fn InstallerInfo__sset_instance (v)
    returning i64
    let v = (jI v)
    (InstallerInfo__clinit)
    InstallerInfo__sv_instance = v
    return v
global InstallerInfo__sv_INITFILENAME = 0:i64
# jsig InstallerInfo__sget_INITFILENAME -> i64
fn InstallerInfo__sget_INITFILENAME ()
    returning i64
    (InstallerInfo__clinit)
    return (deref InstallerInfo__sv_INITFILENAME)
# jsig InstallerInfo__sset_INITFILENAME i64 -> i64
fn InstallerInfo__sset_INITFILENAME (v)
    returning i64
    let v = (jI v)
    (InstallerInfo__clinit)
    InstallerInfo__sv_INITFILENAME = v
    return v
global InstallerInfo__sv_PACKAGE = 0:i64
# jsig InstallerInfo__sget_PACKAGE -> i64
fn InstallerInfo__sget_PACKAGE ()
    returning i64
    (InstallerInfo__clinit)
    return (deref InstallerInfo__sv_PACKAGE)
# jsig InstallerInfo__sset_PACKAGE i64 -> i64
fn InstallerInfo__sset_PACKAGE (v)
    returning i64
    let v = (jI v)
    (InstallerInfo__clinit)
    InstallerInfo__sv_PACKAGE = v
    return v
global InstallerInfo__sv_userName = 0:i64
# jsig InstallerInfo__sget_userName -> i64
fn InstallerInfo__sget_userName ()
    returning i64
    (InstallerInfo__clinit)
    return (deref InstallerInfo__sv_userName)
# jsig InstallerInfo__sset_userName i64 -> i64
fn InstallerInfo__sset_userName (v)
    returning i64
    let v = (jI v)
    (InstallerInfo__clinit)
    InstallerInfo__sv_userName = v
    return v
global InstallerInfo__sv_password = 0:i64
# jsig InstallerInfo__sget_password -> i64
fn InstallerInfo__sget_password ()
    returning i64
    (InstallerInfo__clinit)
    return (deref InstallerInfo__sv_password)
# jsig InstallerInfo__sset_password i64 -> i64
fn InstallerInfo__sset_password (v)
    returning i64
    let v = (jI v)
    (InstallerInfo__clinit)
    InstallerInfo__sv_password = v
    return v
global InstallerInfo__sv_hasRead = 0:i64
# jsig InstallerInfo__sget_hasRead -> i64
fn InstallerInfo__sget_hasRead ()
    returning i64
    (InstallerInfo__clinit)
    return (deref InstallerInfo__sv_hasRead)
# jsig InstallerInfo__sset_hasRead i64 -> i64
fn InstallerInfo__sset_hasRead (v)
    returning i64
    let v = (jI v)
    (InstallerInfo__clinit)
    InstallerInfo__sv_hasRead = v
    return v
# jsig InstallerInfo__clinit -> i64
fn InstallerInfo__clinit ()
    returning i64
    if ((deref InstallerInfo__sinit) != 0:i64)
        return 0:i64
    InstallerInfo__sinit = 1:i64
    (Object__clinit)
    InstallerInfo__sv_instance = (InstallerInfo__new_0)
    InstallerInfo__sv_INITFILENAME = (jr_str "installerdata.dat")
    InstallerInfo__sv_PACKAGE = (jgetf_INIT_PATH (PATH_GLOBALS__s_getInstance_0))
    InstallerInfo__sv_userName = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
    InstallerInfo__sv_password = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
    InstallerInfo__sv_hasRead = 0:i64
    return 0:i64
# jsig InstallerInfo__initFields i64 -> i64
fn InstallerInfo__initFields (this)
    returning i64
    let this = (jI this)
    (InstallerInfo__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InstallerInfo__init_0 i64 -> i64
fn InstallerInfo__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InstallerInfo__initFields this)
    return 0:i64
# jsig InstallerInfo__new_0 -> i64
fn InstallerInfo__new_0 ()
    returning i64
    (InstallerInfo__clinit)
    local this : i64 = (jnew (deref jcid_InstallerInfo) (deref jsize_InstallerInfo))
    (InstallerInfo__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InstallerInfo__m_write_0 i64 -> i64
fn InstallerInfo__m_write_0 (this)
    returning i64
    let this = (jI this)
    local l_FILEABPATH : i64 = (AbPath__new_2 (jr_concat (URLGLOBALS__s_getMainPath_0) (InstallerInfo__sget_PACKAGE)) (InstallerInfo__sget_INITFILENAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_newFile : i64 = (AbFile__s_createAbFileFromAbPath_1__hO__xAbPath (deref l_FILEABPATH))
        if ((deref jexc) != 0:i64)
            break;
        (jm_createNewFile_0 (deref l_newFile))
        if ((deref jexc) != 0:i64)
            break;
        local l_dataOutputStream : i64 = (jm_getInstanceForAbFile_1__hO__xAbFile (DataOutputStreamFactory__s_getInstance_0) (deref l_newFile))
        if ((deref jexc) != 0:i64)
            break;
        local l_cryptedUserName : i64 = (jm_getBytes_0 (jm_encrypt_1__hO (WeakCrypt__new_1 1:i64) (jm_getUserName_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_cryptedPassword : i64 = (jm_getBytes_0 (jm_encrypt_1__hO (WeakCrypt__new_1 2:i64) (jm_getPassword_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_writeUTF_1__hS (deref l_dataOutputStream) (DatabaseEncoder__s_encode_1__hA__xbyteA (deref l_cryptedUserName)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_writeUTF_1__hS (deref l_dataOutputStream) (DatabaseEncoder__s_encode_1__hA__xbyteA (deref l_cryptedPassword)))
        if ((deref jexc) != 0:i64)
            break;
        (InstallerInfo__sset_hasRead 0:i64)
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRELOADERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (InstallerInfo__uget_logUtil this) (jr_str "Failed") this (jr_str "write"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InstallerInfo__m_read_0 i64 -> i64
fn InstallerInfo__m_read_0 (this)
    returning i64
    let this = (jI this)
    local l_FILEABPATH : i64 = (AbPath__new_2 (jr_concat (URLGLOBALS__s_getMainPath_0) (InstallerInfo__sget_PACKAGE)) (InstallerInfo__sget_INITFILENAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_file : i64 = (AbFile__s_createAbFileFromAbPath_1__hO__xAbPath (deref l_FILEABPATH))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isFile_0 (deref l_file)))
            local l_iFile : i64 = (AbFileLocalInputStream__new_1 (deref l_file))
            if ((deref jexc) != 0:i64)
                break;
            local l_iData : i64 = (AbDataInputStream__new_1 (deref l_iFile))
            if ((deref jexc) != 0:i64)
                break;
            local l_decryptedUserName : i64 = (jr_newString1 (DatabaseEncoder__s_decode_1__hS (jm_readUTF_0 (deref l_iData))))
            if ((deref jexc) != 0:i64)
                break;
            local l_decryptedPassword : i64 = (jr_newString1 (DatabaseEncoder__s_decode_1__hS (jm_readUTF_0 (deref l_iData))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setUserName_1__hU this (jm_decrypt_1__hS (WeakCrypt__new_1 1:i64) (deref l_decryptedUserName)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setPassword_1__hU this (jm_decrypt_1__hS (WeakCrypt__new_1 2:i64) (deref l_decryptedPassword)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRELOADER (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (InstallerInfo__uget_logUtil this) (jr_concat (jr_str "Not a File - Failed Loading: ") (jm_toString_0 (deref l_FILEABPATH))) this (jr_str "read"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRELOADERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (InstallerInfo__uget_logUtil this) (jr_str "Failed") this (jr_str "read"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InstallerInfo__s_setHasRead_1__pZ i64 -> i64
fn InstallerInfo__s_setHasRead_1__pZ (p_value)
    returning i64
    let p_value = (jI p_value)
    (InstallerInfo__clinit)
    local l_value : i64 = p_value
    (InstallerInfo__sset_hasRead (deref l_value))
    return 0:i64
# jsig InstallerInfo__m_setUserName_1__pS i64 i64 -> i64
fn InstallerInfo__m_setUserName_1__pS (this p_userName)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    local l_userName : i64 = p_userName
    (InstallerInfo__sset_userName (deref l_userName))
    return 0:i64
# jsig InstallerInfo__m_setPassword_1__pS i64 i64 -> i64
fn InstallerInfo__m_setPassword_1__pS (this p_password)
    returning i64
    let this = (jI this)
    let p_password = (jI p_password)
    local l_password : i64 = p_password
    (InstallerInfo__sset_password (deref l_password))
    return 0:i64
# jsig InstallerInfo__m_updateIfNeeded_0 i64 -> i64
fn InstallerInfo__m_updateIfNeeded_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jnot (InstallerInfo__sget_hasRead)))
        (InstallerInfo__sset_hasRead 1:i64)
        (jm_read_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jt (jb ((InstallerInfo__sget_userName) == 0:i64))) or (jt (jb ((InstallerInfo__sget_password) == 0:i64))))))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PRELOADER (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (InstallerInfo__uget_logUtil this) (jr_str "Failed") this (jr_str "updateIfNeeded"))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return 0:i64
# jsig InstallerInfo__m_getUserName_0 i64 -> i64
fn InstallerInfo__m_getUserName_0 (this)
    returning i64
    let this = (jI this)
    (jm_updateIfNeeded_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (InstallerInfo__sget_userName)
# jsig InstallerInfo__m_getPassword_0 i64 -> i64
fn InstallerInfo__m_getPassword_0 (this)
    returning i64
    let this = (jI this)
    (jm_updateIfNeeded_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (InstallerInfo__sget_password)
# jsig InstallerInfo__m_isValid_2__pSS i64 i64 i64 -> i64
fn InstallerInfo__m_isValid_2__pSS (this p_userName p_password)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    let p_password = (jI p_password)
    local l_userName : i64 = p_userName
    local l_password : i64 = p_password
    (jm_updateIfNeeded_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((InstallerInfo__uget_userName this) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (InstallerInfo__uget_userName this) (deref l_userName)) == 0:i64)))))) and (jt (jb ((InstallerInfo__uget_password this) != 0:i64)))))) and (jt (jb ((jm_compareTo_1__hS (InstallerInfo__uget_password this) (deref l_password)) == 0:i64))))))
        return 1:i64
    return 0:i64

