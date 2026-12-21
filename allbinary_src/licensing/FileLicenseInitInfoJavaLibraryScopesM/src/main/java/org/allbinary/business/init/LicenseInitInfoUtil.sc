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
# jclass LicenseInitInfoUtil extends Object
# jfield LicenseInitInfoUtil logUtil stringUtil INITFILENAME ABOUT PRIVACY_POLICY filePath
global LicenseInitInfoUtil__sinit = 0:i64
global LicenseInitInfoUtil__sv_instance = 0:i64
# jsig LicenseInitInfoUtil__sget_instance -> i64
fn LicenseInitInfoUtil__sget_instance ()
    returning i64
    (LicenseInitInfoUtil__clinit)
    return (deref LicenseInitInfoUtil__sv_instance)
# jsig LicenseInitInfoUtil__sset_instance i64 -> i64
fn LicenseInitInfoUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (LicenseInitInfoUtil__clinit)
    LicenseInitInfoUtil__sv_instance = v
    return v
# jsig LicenseInitInfoUtil__clinit -> i64
fn LicenseInitInfoUtil__clinit ()
    returning i64
    if ((deref LicenseInitInfoUtil__sinit) != 0:i64)
        return 0:i64
    LicenseInitInfoUtil__sinit = 1:i64
    (Object__clinit)
    LicenseInitInfoUtil__sv_instance = (LicenseInitInfoUtil__new_0)
    return 0:i64
# jsig LicenseInitInfoUtil__initFields i64 -> i64
fn LicenseInitInfoUtil__initFields (this)
    returning i64
    let this = (jI this)
    (LicenseInitInfoUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseInitInfoUtil__uset_stringUtil this (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseInitInfoUtil__uset_INITFILENAME this (jr_str "licenseinitdata.dat"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseInitInfoUtil__uset_ABOUT this (jr_str "about"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseInitInfoUtil__uset_PRIVACY_POLICY this (jr_str "privacy_policy"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseInitInfoUtil__uset_filePath this (jgetf_EMPTY_STRING (LicenseInitInfoUtil__uget_stringUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LicenseInitInfoUtil__init_0 i64 -> i64
fn LicenseInitInfoUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LicenseInitInfoUtil__initFields this)
# jsig LicenseInitInfoUtil__new_0 -> i64
fn LicenseInitInfoUtil__new_0 ()
    returning i64
    (LicenseInitInfoUtil__clinit)
    local this : i64 = (jnew (deref jcid_LicenseInitInfoUtil) (deref jsize_LicenseInitInfoUtil))
    (LicenseInitInfoUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LicenseInitInfoUtil__s_getInstance_0 -> i64
fn LicenseInitInfoUtil__s_getInstance_0 ()
    returning i64
    (LicenseInitInfoUtil__clinit)
    return (LicenseInitInfoUtil__sget_instance)
# jsig LicenseInitInfoUtil__m_setFilePath_1__pS i64 i64 -> i64
fn LicenseInitInfoUtil__m_setFilePath_1__pS (this p_filePath)
    returning i64
    let this = (jI this)
    let p_filePath = (jI p_filePath)
    local l_filePath : i64 = p_filePath
    (LicenseInitInfoUtil__uset_filePath this (deref l_filePath))
    return 0:i64
# jsig LicenseInitInfoUtil__m_write_1__pO__xLicenseInitInfo i64 i64 -> i64
fn LicenseInitInfoUtil__m_write_1__pO__xLicenseInitInfo (this p_initData)
    returning i64
    let this = (jI this)
    let p_initData = (jI p_initData)
    local l_initData : i64 = p_initData
    if (jt (jb ((LicenseInitInfoUtil__uget_filePath this) == (jgetf_EMPTY_STRING (LicenseInitInfoUtil__uget_stringUtil this)))))
        (LicenseInitInfoUtil__uset_filePath this (jr_concat (URLGLOBALS__s_getMainPath_0) (jgetf_INIT_PATH (PATH_GLOBALS__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    loop ()
        local l_tsUtil : i64 = (TsUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_dataOutputStream : i64 = (jm_getInstance_2__hSS (DataOutputStreamFactory__s_getInstance_0) (LicenseInitInfoUtil__uget_filePath this) (LicenseInitInfoUtil__uget_INITFILENAME this))
        if ((deref jexc) != 0:i64)
            break;
        local l_licenseIdCrypted : i64 = (jm_getByteArray_1__hU (deref l_tsUtil) (jm_encrypt_1__hS (WeakCrypt__new_1 1:i64) (jm_getLicenseId_0 (deref l_initData))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_writeUTF_1__hS (deref l_dataOutputStream) (DatabaseEncoder__s_encode_1__hA__xbyteA (deref l_licenseIdCrypted)))
        if ((deref jexc) != 0:i64)
            break;
        local l_numberOfLicenseServers : i64 = (jm_getNumberOfServers_0 (deref l_initData))
        if ((deref jexc) != 0:i64)
            break;
        (jm_writeInt_1__hI (deref l_dataOutputStream) (deref l_numberOfLicenseServers))
        if ((deref jexc) != 0:i64)
            break;
        local l_licenseServerCrypted : i64 = 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N71648 : bool = true
        loop ()
            if (not (deref jfirst_N71648))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N71648 = false
            if (not (jt (jb ((deref l_index) < (deref l_numberOfLicenseServers)))))
                break;
            l_licenseServerCrypted = (jm_getByteArray_1__hU (deref l_tsUtil) (jm_encrypt_1__hS (WeakCrypt__new_1 3:i64) (jm_getServer_1__hI (deref l_initData) (deref l_index))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_writeUTF_1__hS (deref l_dataOutputStream) (DatabaseEncoder__s_encode_1__hA__xbyteA (deref l_licenseServerCrypted)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (LicenseInitInfoUtil__uget_logUtil this) (jr_concat (jr_str "Command Failed: ") (LicenseInitInfoUtil__uget_INITFILENAME this)) this (jr_str "write") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_delete_2__hSS (FileStreamFactory__s_getInstance_0) (LicenseInitInfoUtil__uget_filePath this) (LicenseInitInfoUtil__uget_INITFILENAME this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LicenseInitInfoUtil__m_read_0 i64 -> i64
fn LicenseInitInfoUtil__m_read_0 (this)
    returning i64
    let this = (jI this)
    return (jm_readAgain_1__hI this 0:i64)
# jsig LicenseInitInfoUtil__m_readAgain_1__pI i64 i64 -> i64
fn LicenseInitInfoUtil__m_readAgain_1__pI (this p_initializeCounter)
    returning i64
    let this = (jI this)
    let p_initializeCounter = (jI p_initializeCounter)
    local l_initializeCounter : i64 = p_initializeCounter
    local l_METHOD_NAME : i64 = (jr_str "readAgain")
    if (jt (jb ((LicenseInitInfoUtil__uget_filePath this) == (jgetf_EMPTY_STRING (LicenseInitInfoUtil__uget_stringUtil this)))))
        (LicenseInitInfoUtil__uset_filePath this (jr_concat (URLGLOBALS__s_getMainPath_0) (jgetf_INIT_PATH (PATH_GLOBALS__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    loop ()
        (jm_putF_3__hSOS (LicenseInitInfoUtil__uget_logUtil this) (jr_concat (jr_str "LicenseInitInfo File: ") (LicenseInitInfoUtil__uget_INITFILENAME this)) this (deref l_METHOD_NAME))
        if ((deref jexc) != 0:i64)
            break;
        local l_fileStreamFactory : i64 = (FileStreamFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_iFile : i64 = (jm_getFileInputStreamInstance_2__hSS (deref l_fileStreamFactory) (LicenseInitInfoUtil__uget_filePath this) (LicenseInitInfoUtil__uget_INITFILENAME this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_iFile) != 0:i64)))
            local l_iData : i64 = (AbDataInputStream__new_1 (deref l_iFile))
            if ((deref jexc) != 0:i64)
                break;
            local l_initInfo : i64 = (LicenseInitInfo__new_0)
            if ((deref jexc) != 0:i64)
                break;
            local l_decodedByteArray : i64 = (DatabaseEncoder__s_decode_1__hS (jm_readUTF_0 (deref l_iData)))
            if ((deref jexc) != 0:i64)
                break;
            local l_licenseIdDecoded : i64 = (jr_newString1 (deref l_decodedByteArray))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setLicenseId_1__hU (deref l_initInfo) (jm_decrypt_1__hS (WeakCrypt__new_1 1:i64) (deref l_licenseIdDecoded)))
            if ((deref jexc) != 0:i64)
                break;
            local l_numberOfLicenseServers : i64 = (jm_readInt_0 (deref l_iData))
            if ((deref jexc) != 0:i64)
                break;
            local l_NEXT_FILE : i64 = (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_NEXT (CommonLabels__s_getInstance_0))) (jr_str " License Server From File: ")))
            if ((deref jexc) != 0:i64)
                break;
            local l_licenseServerDecoded : i64 = 0:i64
            local l_index : i64 = 0:i64
            local jfirst_N73031 : bool = true
            loop ()
                if (not (deref jfirst_N73031))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N73031 = false
                if (not (jt (jb ((deref l_index) < (deref l_numberOfLicenseServers)))))
                    break;
                l_decodedByteArray = (DatabaseEncoder__s_decode_1__hS (jm_readUTF_0 (deref l_iData)))
                if ((deref jexc) != 0:i64)
                    break;
                l_licenseServerDecoded = (jr_newString1 (deref l_decodedByteArray))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setServer_2__hUI (deref l_initInfo) (jm_decrypt_1__hS (WeakCrypt__new_1 3:i64) (deref l_licenseServerDecoded)) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (LicenseInitInfoUtil__uget_logUtil this) (jr_concat (deref l_NEXT_FILE) (jm_getServer_1__hI (deref l_initInfo) (deref l_index))) this (deref l_METHOD_NAME))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            return (deref l_initInfo)
        else
            (jthrow (Exception__new_1 (jr_concat (jr_str "Could Not Load License InitInfo: ") (LicenseInitInfoUtil__uget_INITFILENAME this))))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        loop ()
            (jm_put_4__hSOSU (LicenseInitInfoUtil__uget_logUtil this) (jr_concat (jr_str "Command Failed: ") (LicenseInitInfoUtil__uget_INITFILENAME this)) this (deref l_METHOD_NAME) (deref l_e))
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e2 : i64 = (deref jexc)
            jexc = 0:i64
            (jm_put_4__hSOSU (LicenseInitInfoUtil__uget_logUtil this) (jr_concat (jr_str "LicenseInitInfo Read Retry: ") (LicenseInitInfoUtil__uget_INITFILENAME this)) this (jr_str "readAgain()") (deref l_e2))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (Exception__new_1 (jr_concat (jr_str "LicenseInitInfo Read Error: ") (LicenseInitInfoUtil__uget_INITFILENAME this))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LicenseInitInfoUtil__m_getFilePath_0 i64 -> i64
fn LicenseInitInfoUtil__m_getFilePath_0 (this)
    returning i64
    let this = (jI this)
    return (LicenseInitInfoUtil__uget_filePath this)

