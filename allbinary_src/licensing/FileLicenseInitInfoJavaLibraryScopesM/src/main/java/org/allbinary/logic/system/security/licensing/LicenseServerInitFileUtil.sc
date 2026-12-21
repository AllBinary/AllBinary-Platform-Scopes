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
# jpackage org.allbinary.logic.system.security.licensing
# jclass LicenseServerInitFileUtil extends Object
# jfield LicenseServerInitFileUtil logUtil commonStrings NULL_OUTPUT_STREAM
global LicenseServerInitFileUtil__sinit = 0:i64
# jsig LicenseServerInitFileUtil__clinit -> i64
fn LicenseServerInitFileUtil__clinit ()
    returning i64
    if ((deref LicenseServerInitFileUtil__sinit) != 0:i64)
        return 0:i64
    LicenseServerInitFileUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LicenseServerInitFileUtil__initFields i64 -> i64
fn LicenseServerInitFileUtil__initFields (this)
    returning i64
    let this = (jI this)
    (LicenseServerInitFileUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseServerInitFileUtil__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LicenseServerInitFileUtil__uset_NULL_OUTPUT_STREAM this (SimpleFileUtil__s_nullOutputStream_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LicenseServerInitFileUtil__init_0 i64 -> i64
fn LicenseServerInitFileUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LicenseServerInitFileUtil__initFields this)
# jsig LicenseServerInitFileUtil__new_0 -> i64
fn LicenseServerInitFileUtil__new_0 ()
    returning i64
    (LicenseServerInitFileUtil__clinit)
    local this : i64 = (jnew (deref jcid_LicenseServerInitFileUtil) (deref jsize_LicenseServerInitFileUtil))
    (LicenseServerInitFileUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LicenseServerInitFileUtil__m_init_0 i64 -> i64
fn LicenseServerInitFileUtil__m_init_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_filePath : i64 = (jgetf_INITFILENAME (LicenseInitInfoUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setFilePath_1__hS (LicenseInitInfoUtil__s_getInstance_0) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isFile_1__hS (FileFactory__s_getInstance_0) (deref l_filePath)))
            (jm_putF_3__hSOS (LicenseServerInitFileUtil__uget_logUtil this) (jr_str "Using Existing License File") this (jgetf_INIT (LicenseServerInitFileUtil__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_write_0 this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (LicenseServerInitFileUtil__uget_logUtil this) (jgetf_EXCEPTION (LicenseServerInitFileUtil__uget_commonStrings this)) this (jgetf_INIT (LicenseServerInitFileUtil__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LicenseServerInitFileUtil__m_write_0 i64 -> i64
fn LicenseServerInitFileUtil__m_write_0 (this)
    returning i64
    let this = (jI this)
    local l_fileOutputStream : i64 = (LicenseServerInitFileUtil__uget_NULL_OUTPUT_STREAM this)
    loop ()
        local l_resourceUtil : i64 = (ResourceUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_filePath : i64 = (jgetf_INITFILENAME (LicenseInitInfoUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_inputStream : i64 = (jm_getResourceAsStream_1__hS (deref l_resourceUtil) (deref l_filePath))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (LicenseServerInitFileUtil__uget_logUtil this) (jr_str "Writing Default License File") this (jgetf_INIT (LicenseServerInitFileUtil__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_fileStreamFactory : i64 = (FileStreamFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        l_fileOutputStream = (jm_getFileOutputStreamInstance_2__hSS (deref l_fileStreamFactory) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (deref l_filePath))
        if ((deref jexc) != 0:i64)
            break;
        local l_b : i64 = 0:i64
        local l_index : i64 = 0:i64
        loop ()
            if (jt 1:i64)
                l_b = (jm_read_0 (deref l_inputStream))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_b) == -1:i64)))
                    break;
                (jm_write_1__hI (deref l_fileOutputStream) (deref l_b))
                if ((deref jexc) != 0:i64)
                    break;
                l_index = (ji ((deref l_index) + 1:i64))
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (LicenseServerInitFileUtil__uget_logUtil this) (jr_concat (jr_str "Wrote Bytes: ") (jr_strOfLong (deref l_index))) this (jgetf_INIT (LicenseServerInitFileUtil__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_flush_0 (deref l_fileOutputStream))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (LicenseServerInitFileUtil__uget_logUtil this) (jgetf_EXCEPTION (LicenseServerInitFileUtil__uget_commonStrings this)) this (jgetf_INIT (LicenseServerInitFileUtil__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local jsave_N72461 : i64 = (deref jexc)
    jexc = 0:i64
    (jm_close_1__hO__xOutputStream (StreamUtil__s_getInstance_0) (deref l_fileOutputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N72461)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

