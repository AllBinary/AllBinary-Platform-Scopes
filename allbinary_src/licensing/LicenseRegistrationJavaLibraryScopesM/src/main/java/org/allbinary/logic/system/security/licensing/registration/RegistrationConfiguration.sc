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
# jpackage org.allbinary.logic.system.security.licensing.registration
# jclass RegistrationConfiguration extends Object
# jfield RegistrationConfiguration logUtil registrationCode NAME FILE
global RegistrationConfiguration__sinit = 0:i64
global RegistrationConfiguration__sv_SINGLETON = 0:i64
# jsig RegistrationConfiguration__sget_SINGLETON -> i64
fn RegistrationConfiguration__sget_SINGLETON ()
    returning i64
    (RegistrationConfiguration__clinit)
    return (deref RegistrationConfiguration__sv_SINGLETON)
# jsig RegistrationConfiguration__sset_SINGLETON i64 -> i64
fn RegistrationConfiguration__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (RegistrationConfiguration__clinit)
    RegistrationConfiguration__sv_SINGLETON = v
    return v
# jsig RegistrationConfiguration__clinit -> i64
fn RegistrationConfiguration__clinit ()
    returning i64
    if ((deref RegistrationConfiguration__sinit) != 0:i64)
        return 0:i64
    RegistrationConfiguration__sinit = 1:i64
    (Object__clinit)
    RegistrationConfiguration__sv_SINGLETON = (RegistrationConfiguration__new_0)
    return 0:i64
# jsig RegistrationConfiguration__initFields i64 -> i64
fn RegistrationConfiguration__initFields (this)
    returning i64
    let this = (jI this)
    (RegistrationConfiguration__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RegistrationConfiguration__uset_registrationCode this (jr_str "No Registration Code"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RegistrationConfiguration__uset_NAME this (jr_str "registrationid"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RegistrationConfiguration__uset_FILE this (jr_str "Registration.dat"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RegistrationConfiguration__init_0 i64 -> i64
fn RegistrationConfiguration__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RegistrationConfiguration__initFields this)
    loop ()
        if (jt (jm_isFile_1__hS (FileFactory__s_getInstance_0) (RegistrationConfiguration__uget_FILE this)))
            (jm_read_0 this)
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
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (RegistrationConfiguration__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_CONSTRUCTOR (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RegistrationConfiguration__new_0 -> i64
fn RegistrationConfiguration__new_0 ()
    returning i64
    (RegistrationConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_RegistrationConfiguration) (deref jsize_RegistrationConfiguration))
    (RegistrationConfiguration__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RegistrationConfiguration__s_getInstance_0 -> i64
fn RegistrationConfiguration__s_getInstance_0 ()
    returning i64
    (RegistrationConfiguration__clinit)
    return (RegistrationConfiguration__sget_SINGLETON)
# jsig RegistrationConfiguration__m_read_0 i64 -> i64
fn RegistrationConfiguration__m_read_0 (this)
    returning i64
    let this = (jI this)
    local l_fileInputStreamFactory : i64 = (FileStreamFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fileInputStream : i64 = (jm_getFileInputStreamInstance_2__hSS (deref l_fileInputStreamFactory) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (RegistrationConfiguration__uget_FILE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_dataInputStream : i64 = (DataInputStream__new_1 (deref l_fileInputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setRegistrationCode_1__hS this (jm_readUTF_0 (deref l_dataInputStream)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Read Configuration: ")) (jm_toString_0 this))) this (jr_str "read"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RegistrationConfiguration__m_write_0 i64 -> i64
fn RegistrationConfiguration__m_write_0 (this)
    returning i64
    let this = (jI this)
    local l_dataOutputStream : i64 = 0:i64
    loop ()
        (jm_putF_3__hSOS (RegistrationConfiguration__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Write Configuration: ")) (jm_toString_0 this))) this (jr_str "write"))
        if ((deref jexc) != 0:i64)
            break;
        local l_fileInputStreamFactory : i64 = (FileStreamFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_fileOutputStream : i64 = (jm_getFileOutputStreamInstance_2__hSS (deref l_fileInputStreamFactory) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (RegistrationConfiguration__uget_FILE this))
        if ((deref jexc) != 0:i64)
            break;
        l_dataOutputStream = (AbDataOutputStream__new_1 (deref l_fileOutputStream))
        if ((deref jexc) != 0:i64)
            break;
        (jm_writeUTF_1__hO (deref l_dataOutputStream) (jm_getRegistrationCode_0 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_flush_0 (deref l_dataOutputStream))
        if ((deref jexc) != 0:i64)
            break;
        break;
    local jsave_N71595 : i64 = (deref jexc)
    jexc = 0:i64
    (jm_close_1__hO__xAbDataOutputStream (StreamUtil__s_getInstance_0) (deref l_dataOutputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N71595)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RegistrationConfiguration__m_toString_0 i64 -> i64
fn RegistrationConfiguration__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_append_1 (jm_append_1__hS (StringMaker__new_0) (jr_str "Registration Code: ")) (jr_strOf (jm_getRegistrationCode_0 this))))
# jsig RegistrationConfiguration__m_setRegistrationCode_1__pS i64 i64 -> i64
fn RegistrationConfiguration__m_setRegistrationCode_1__pS (this p_registrationCode)
    returning i64
    let this = (jI this)
    let p_registrationCode = (jI p_registrationCode)
    local l_registrationCode : i64 = p_registrationCode
    (RegistrationConfiguration__uset_registrationCode this (deref l_registrationCode))
    return 0:i64
# jsig RegistrationConfiguration__m_getRegistrationCode_0 i64 -> i64
fn RegistrationConfiguration__m_getRegistrationCode_0 (this)
    returning i64
    let this = (jI this)
    return (RegistrationConfiguration__uget_registrationCode this)

