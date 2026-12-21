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
# jpackage org.allbinary.bundle.logic.system.loader
# jclass CryptService extends Object
# jfield CryptService logUtil commonStrings abCryptUtil
global CryptService__sinit = 0:i64
# jsig CryptService__clinit -> i64
fn CryptService__clinit ()
    returning i64
    if ((deref CryptService__sinit) != 0:i64)
        return 0:i64
    CryptService__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CryptService__initFields i64 -> i64
fn CryptService__initFields (this)
    returning i64
    let this = (jI this)
    (CryptService__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CryptService__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CryptService__uset_abCryptUtil this (AbCryptUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CryptService__init_0 i64 -> i64
fn CryptService__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CryptService__initFields this)
    (jm_init_2__hUS (Globals__s_getInstance_0) (jm_getClassLoader_0 (jr_classNameOf this)) (jr_str "./"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (CryptService__uget_logUtil this) (jr_concat (jr_str "Set Globals: ") (URLGLOBALS__s_getWebappPath_0)) this (jgetf_CONSTRUCTOR (CryptService__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CryptService__new_0 -> i64
fn CryptService__new_0 ()
    returning i64
    (CryptService__clinit)
    local this : i64 = (jnew (deref jcid_CryptService) (deref jsize_CryptService))
    (CryptService__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CryptService__m_getDecryptedInputStream_3__pOSO__xAbeClientInformationInterface_String_InputStream i64 i64 i64 i64 -> i64
fn CryptService__m_getDecryptedInputStream_3__pOSO__xAbeClientInformationInterface_String_InputStream (this p_abeClientInformation p_name p_inputStream)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_name = (jI p_name)
    let p_inputStream = (jI p_inputStream)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_name : i64 = p_name
    local l_inputStream : i64 = p_inputStream
    loop ()
        local l_key : i64 = (jm_getKey_2__hOS__xAbeClientInformationInterface_String (AbKeys__s_getInstance_0) (deref l_abeClientInformation) (deref l_name))
        if ((deref jexc) != 0:i64)
            break;
        local l_decrypted : i64 = (jm_decrypt_2__hOS__xInputStream_String (CryptService__uget_abCryptUtil this) (deref l_inputStream) (deref l_key))
        if ((deref jexc) != 0:i64)
            break;
        return (ByteArrayInputStream__new_1 (deref l_decrypted))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_showLicenseDialog_2__hOU__xAbeClientInformationInterface_Exception this (deref l_abeClientInformation) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_showLicenseDialog_2__hOU__xAbeClientInformationInterface_Exception this (deref l_abeClientInformation) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CryptService__m_showLicenseDialog_2__pOO__xAbeClientInformationInterface_Exception i64 i64 i64 -> i64
fn CryptService__m_showLicenseDialog_2__pOO__xAbeClientInformationInterface_Exception (this p_abeClientInformation p_e)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_e = (jI p_e)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_e : i64 = p_e
    loop ()
        (jm_put_4__hSOSO (CryptService__uget_logUtil this) (jgetf_EXCEPTION (CryptService__uget_commonStrings this)) this (jgetf_INIT (CryptService__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            break;
        local l_basicTextJDialog : i64 = (BasicTextJDialog__new_1 (jm_getMessage_0 (deref l_e)))
        if ((deref jexc) != 0:i64)
            break;
        loop ()
            local l_abeLicenseInterface : i64 = (jm_getLicenseInstance_1__hO__xAbeClientInformationInterface (AbeLicenseInterfaceFactory__s_getInstance_0) (deref l_abeClientInformation))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_abeLicenseInterface) != (AbeNoLicense__s_getInstance_0))))
                if (jt (jm_isValid_0 (deref l_abeLicenseInterface)))
                    (jm_setText_1__hS (deref l_basicTextJDialog) (jr_str "Subscription Invalid"))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
            local l_e2 : i64 = (deref jexc)
            jexc = 0:i64
            (jm_put_4__hSOSU (CryptService__uget_logUtil this) (jgetf_EXCEPTION (CryptService__uget_commonStrings this)) this (jgetf_INIT (CryptService__uget_commonStrings this)) (deref l_e2))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if ((deref jexc) != 0:i64)
            break;
        (jm_addCloseListener_1__hO__xExitCloseListener (deref l_basicTextJDialog) (ExitCloseListener__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setVisible_1__hZ (deref l_basicTextJDialog) 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e3 : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (CryptService__uget_logUtil this) (jgetf_EXCEPTION (CryptService__uget_commonStrings this)) this (jgetf_INIT (CryptService__uget_commonStrings this)) (deref l_e3))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

