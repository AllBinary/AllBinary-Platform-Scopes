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
# jpackage org.allbinary.logic.visual.transform
# jclass BasicTransformer extends AbTransformer
# jfield BasicTransformer logUtil streamUtil abeClientInformation
global BasicTransformer__sinit = 0:i64
# jsig BasicTransformer__clinit -> i64
fn BasicTransformer__clinit ()
    returning i64
    if ((deref BasicTransformer__sinit) != 0:i64)
        return 0:i64
    BasicTransformer__sinit = 1:i64
    (AbTransformer__clinit)
    return 0:i64
# jsig BasicTransformer__initFields i64 -> i64
fn BasicTransformer__initFields (this)
    returning i64
    let this = (jI this)
    (BasicTransformer__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTransformer__uset_streamUtil this (StreamUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicTransformer__init_2 i64 i64 i64 -> i64
fn BasicTransformer__init_2 (this p_abeClientInformation p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (AbTransformer__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTransformer__initFields this)
    (BasicTransformer__uset_abeClientInformation this (deref l_abeClientInformation))
    (jm_setTemplateAsInputStream_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicTransformer__new_2 i64 i64 -> i64
fn BasicTransformer__new_2 (p_abeClientInformation p_transformInfoInterface)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (BasicTransformer__clinit)
    local this : i64 = (jnew (deref jcid_BasicTransformer) (deref jsize_BasicTransformer))
    (BasicTransformer__init_2 (deref this) p_abeClientInformation p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicTransformer__m_setEncryptedTemplateFileAsInputStream_1__pO__xAbFile i64 i64 -> i64
fn BasicTransformer__m_setEncryptedTemplateFileAsInputStream_1__pO__xAbFile (this p_file)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    local l_file : i64 = p_file
    local l_outputStream : i64 = 0:i64
    local l_inputStream : i64 = 0:i64
    loop ()
        l_outputStream = (ByteArrayOutputStream__new_0)
        if ((deref jexc) != 0:i64)
            break;
        l_inputStream = (AbFileInputStream__s_createFromAbFile_1__hO__xAbFile (deref l_file))
        if ((deref jexc) != 0:i64)
            break;
        l_outputStream = (jm_get_3__hOOA__xAbFileInputStream_ByteArrayOutputStream_byteA (BasicTransformer__uget_streamUtil this) (deref l_inputStream) (deref l_outputStream) (jr_newArray 16384:i64))
        if ((deref jexc) != 0:i64)
            break;
        local l_abCrypt : i64 = (AbCrypt__new_2 (KeySpecFactory__sget_DESEDE) (jm_getKey_2__hOS (AbKeys__s_getInstance_0) (BasicTransformer__uget_abeClientInformation this) (jm_getAbsolutePath_0 (deref l_file))))
        if ((deref jexc) != 0:i64)
            break;
        local l_decrypted : i64 = (jm_decrypt_1__hU (deref l_abCrypt) (jm_toByteArray_0 (deref l_outputStream)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORY (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (BasicTransformer__uget_logUtil this) (jr_concat (jr_str "Decrypted Template: \x0A") (jr_strOf (jr_newString1 (deref l_decrypted)))) this (jr_str "setEncryptedTemplateFileAsInputStream(file)"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_setInputStream_1__hO__xInputStream this (ByteArrayInputStream__new_1 (deref l_decrypted)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setURIResolver_1__hO__xURIResolver this (BasicUriResolver__new_1 (jgetf_ENCRYPTED_EXTENSION (TransformInfoTemplateData__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Failed to get Encrypted File: "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jm_getPath_0 (deref l_file)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " \x0AName:"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_file)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (BasicTransformer__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "setEncryptedTemplateFileAsInputStream()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local jsave_N73565 : i64 = (deref jexc)
    jexc = 0:i64
    (jm_close_1__hO__xByteArrayOutputStream (BasicTransformer__uget_streamUtil this) (deref l_outputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_close_1__hO__xAbFileInputStream (BasicTransformer__uget_streamUtil this) (deref l_inputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N73565)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicTransformer__m_setEncryptedTemplateAsInputStream_0 i64 -> i64
fn BasicTransformer__m_setEncryptedTemplateAsInputStream_0 (this)
    returning i64
    let this = (jI this)
    local l_outputStream : i64 = 0:i64
    local l_inputStream : i64 = 0:i64
    loop ()
        l_outputStream = (ByteArrayOutputStream__new_0)
        if ((deref jexc) != 0:i64)
            break;
        l_inputStream = (ByteArrayInputStream__new_1 (jm_getBytes_0 (jm_getTemplate_0 (jm_getTransformInfoInterface_0 this))))
        if ((deref jexc) != 0:i64)
            break;
        l_outputStream = (jm_get_3__hOOA__xByteArrayInputStream_ByteArrayOutputStream_byteA (BasicTransformer__uget_streamUtil this) (deref l_inputStream) (deref l_outputStream) (jr_newArray 16384:i64))
        if ((deref jexc) != 0:i64)
            break;
        local l_abCrypt : i64 = (AbCrypt__new_2 (KeySpecFactory__sget_DESEDE) (jm_getKey_2__hOS (AbKeys__s_getInstance_0) (BasicTransformer__uget_abeClientInformation this) (jm_getName_0 (jm_getTransformInfoInterface_0 this))))
        if ((deref jexc) != 0:i64)
            break;
        local l_decrypted : i64 = (jm_decrypt_1__hU (deref l_abCrypt) (jm_toByteArray_0 (deref l_outputStream)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORY (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (BasicTransformer__uget_logUtil this) (jr_concat (jr_str "Decrypted Template: \x0A") (jm_toString_0 (deref l_decrypted))) this (jr_str "setEncryptedTemplateAsInputStream()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_setInputStream_1__hO__xInputStream this (ByteArrayInputStream__new_1 (deref l_decrypted)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setURIResolver_1__hO__xURIResolver this (BasicUriResolver__new_1 (jgetf_ENCRYPTED_EXTENSION (TransformInfoTemplateData__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BasicTransformer__uget_logUtil this) (jr_concat (jr_str "Failed to set with template: ") (jr_strOf (jm_getTemplateFilePath_0 (jm_getTransformInfoInterface_0 this)))) this (jr_str "setEncryptedTemplateFileAsInputStream()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local jsave_N74708 : i64 = (deref jexc)
    jexc = 0:i64
    (jm_close_1__hO__xByteArrayOutputStream (BasicTransformer__uget_streamUtil this) (deref l_outputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_close_1__hO__xByteArrayInputStream (BasicTransformer__uget_streamUtil this) (deref l_inputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N74708)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicTransformer__m_setTemplateAsInputStream_0 i64 -> i64
fn BasicTransformer__m_setTemplateAsInputStream_0 (this)
    returning i64
    let this = (jI this)
    local l_inputStream : i64 = 0:i64
    local l_outputStream : i64 = 0:i64
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORY (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (BasicTransformer__uget_logUtil this) (jm_log_0 (jm_getTransformInfoInterface_0 this)) this (jr_str "setTemplateAsInputStream()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_transformInfoTemplateData : i64 = (TransformInfoTemplateData__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_pathUtil : i64 = (PathUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getTemplateFilePath_0 (jm_getTransformInfoInterface_0 this)) != 0:i64)))
            local l_extension : i64 = (jm_getExtensionWithAbPath_1__hU (deref l_pathUtil) (jm_getTemplateFilePath_0 (jm_getTransformInfoInterface_0 this)))
            if ((deref jexc) != 0:i64)
                break;
            local l_filePath : i64 = (jm_getWithoutExtensionWithAbPath_1__hU (deref l_pathUtil) (jm_getTemplateFilePath_0 (jm_getTransformInfoInterface_0 this)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORY (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (BasicTransformer__uget_logUtil this) (jm_log_0 (jm_getTransformInfoInterface_0 this)) this (jr_str "setTemplateAsInputStream()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if (jt (jb ((jm_compareTo_1__hS (deref l_extension) (jgetf_UNCRYPTED_EXTENSION (deref l_transformInfoTemplateData))) == 0:i64)))
                local l_stringBuffer : i64 = (StringMaker__new_0)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (deref l_filePath))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jgetf_EXTENSION_SEP (AbPathData__s_getInstance_0)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jgetf_ENCRYPTED_EXTENSION (deref l_transformInfoTemplateData)))
                if ((deref jexc) != 0:i64)
                    break;
                local l_encFile : i64 = (AbFile__s_createAbFile_1__hS (jm_toString_0 (deref l_stringBuffer)))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORY (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (BasicTransformer__uget_logUtil this) (jm_log_0 (jm_getTransformInfoInterface_0 this)) this (jr_str "setTemplateAsInputStream()"))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORY (LogConfigTypeFactory__s_getInstance_0))))
                    l_stringBuffer = (StringMaker__new_0)
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Encrypted Template File isFile="))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isFile_0 (deref l_encFile)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0AEncTemplateFilePath: "))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jm_getPath_0 (deref l_encFile)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_putF_3__hSOS (BasicTransformer__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "setTemplateAsInputStream()"))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                if (jt (jm_isFile_0 (deref l_encFile)))
                    (jm_setEncryptedTemplateFileAsInputStream_1__hO__xAbFile this (deref l_encFile))
                    if ((deref jexc) != 0:i64)
                        break;
                    return 0:i64
                else
                    local l_file : i64 = (AbFile__s_createAbFileFromAbPath_1__hU (jm_getTemplateFilePath_0 (jm_getTransformInfoInterface_0 this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORY (LogConfigTypeFactory__s_getInstance_0))))
                        (jm_putF_3__hSOS (BasicTransformer__uget_logUtil this) (jm_log_0 (jm_getTransformInfoInterface_0 this)) this (jr_str "setTemplateAsInputStream()"))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORY (LogConfigTypeFactory__s_getInstance_0))))
                        (jm_putF_3__hSOS (BasicTransformer__uget_logUtil this) (jr_concat (jr_str "Template File isFile=") (jr_strOfBool (jm_isFile_0 (deref l_file)))) this (jr_str "setTemplateAsInputStream()"))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    if (jt (jm_isFile_0 (deref l_file)))
                        l_inputStream = (AbFileInputStream__s_createFromAbFile_1__hO__xAbFile (deref l_file))
                        if ((deref jexc) != 0:i64)
                            break;
                        l_outputStream = (ByteArrayOutputStream__new_0)
                        if ((deref jexc) != 0:i64)
                            break;
                        l_outputStream = (jm_get_3__hOOA__xAbFileInputStream_ByteArrayOutputStream_byteA (BasicTransformer__uget_streamUtil this) (deref l_inputStream) (deref l_outputStream) (jr_newArray 16384:i64))
                        if ((deref jexc) != 0:i64)
                            break;
                        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORY (LogConfigTypeFactory__s_getInstance_0))))
                            (jm_putF_3__hSOS (BasicTransformer__uget_logUtil this) (jr_concat (jr_str "Template: ") (jm_toString_0 (deref l_outputStream))) this (jr_str "getTemplateAsInputStream()"))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        (jm_setInputStream_1__hO__xInputStream this (ByteArrayInputStream__new_1 (jm_toByteArray_0 (deref l_outputStream))))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_setURIResolver_1__hO__xURIResolver this (BasicUriResolver__new_1 (jgetf_UNCRYPTED_EXTENSION (deref l_transformInfoTemplateData))))
                        if ((deref jexc) != 0:i64)
                            break;
                        return 0:i64
                    _;
                _;
            else
                if (jt (jb ((jm_compareTo_1__hS (deref l_extension) (jgetf_ENCRYPTED_EXTENSION (deref l_transformInfoTemplateData))) == 0:i64)))
                    local l_stringBuffer : i64 = (StringMaker__new_0)
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (deref l_filePath))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jgetf_EXTENSION_SEP (AbPathData__s_getInstance_0)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_append_1__hS (deref l_stringBuffer) (jgetf_ENCRYPTED_EXTENSION (deref l_transformInfoTemplateData)))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_file : i64 = (AbFile__s_createAbFile_1__hS (jm_toString_0 (deref l_stringBuffer)))
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jm_isFile_0 (deref l_file)))
                        (jm_setEncryptedTemplateFileAsInputStream_1__hO__xAbFile this (deref l_file))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    _;
                else
                    (jthrow (Exception__new_1 (jr_concat (jr_str "View Template File Type Is Not Recognized: ") (jr_strOf (jm_getTemplateFilePath_0 (jm_getTransformInfoInterface_0 this))))))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            _;
        else
            (jm_setEncryptedTemplateAsInputStream_0 this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BasicTransformer__uget_logUtil this) (jr_str "Failed to get Template Data") this (jr_str "setTemplateAsInputStream()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local jsave_N75672 : i64 = (deref jexc)
    jexc = 0:i64
    (jm_close_1__hO__xByteArrayOutputStream (BasicTransformer__uget_streamUtil this) (deref l_outputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_close_1__hO__xAbFileInputStream (BasicTransformer__uget_streamUtil this) (deref l_inputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N75672)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jthrow (Exception__new_1 (jr_str "Error setTemplateAsInputStream()")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

