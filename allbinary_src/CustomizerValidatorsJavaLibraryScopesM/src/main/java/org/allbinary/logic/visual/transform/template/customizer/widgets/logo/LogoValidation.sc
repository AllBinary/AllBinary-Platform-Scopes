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
# jpackage org.allbinary.logic.visual.transform.template.customizer.widgets.logo
# jclass LogoValidation extends Validation implements DomNodeInterface
# jfield LogoValidation logUtil logoFileItem logoAbPath logoFile isFile
global LogoValidation__sinit = 0:i64
# jsig LogoValidation__clinit -> i64
fn LogoValidation__clinit ()
    returning i64
    if ((deref LogoValidation__sinit) != 0:i64)
        return 0:i64
    LogoValidation__sinit = 1:i64
    (Validation__clinit)
    return 0:i64
# jsig LogoValidation__initFields i64 -> i64
fn LogoValidation__initFields (this)
    returning i64
    let this = (jI this)
    (LogoValidation__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogoValidation__init_0 i64 -> i64
fn LogoValidation__init_0 (this)
    returning i64
    let this = (jI this)
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogoValidation__initFields this)
    (LogoValidation__uset_isFile this 0:i64)
    (LogoValidation__uset_logoAbPath this 0:i64)
    (LogoValidation__uset_logoFile this 0:i64)
    return 0:i64
# jsig LogoValidation__new_0 -> i64
fn LogoValidation__new_0 ()
    returning i64
    (LogoValidation__clinit)
    local this : i64 = (jnew (deref jcid_LogoValidation) (deref jsize_LogoValidation))
    (LogoValidation__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LogoValidation__init_1 i64 i64 -> i64
fn LogoValidation__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogoValidation__initFields this)
    (LogoValidation__uset_isFile this 0:i64)
    (LogoValidation__uset_logoAbPath this (AbPath__new_2 (jm_getNodeValue_0 (DomSearchHelper__s_getNode_2__hSU (jgetf_IMAGEPATH (LogoData__s_getInstance_0)) (jm_getChildNodes_0 (deref l_node)))) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogoValidation__uset_logoFile this (jm_getNodeValue_0 (DomSearchHelper__s_getNode_2__hSU (jgetf_IMAGEFILENAME (LogoData__s_getInstance_0)) (jm_getChildNodes_0 (deref l_node)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogoValidation__new_1 i64 -> i64
fn LogoValidation__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (LogoValidation__clinit)
    local this : i64 = (jnew (deref jcid_LogoValidation) (deref jsize_LogoValidation))
    (LogoValidation__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LogoValidation__init_b_1 i64 i64 -> i64
fn LogoValidation__init_b_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogoValidation__initFields this)
    (LogoValidation__uset_isFile this 1:i64)
    (jm_getFormData_1__hO__xHashMap this (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogoValidation__new_b_1 i64 -> i64
fn LogoValidation__new_b_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (LogoValidation__clinit)
    local this : i64 = (jnew (deref jcid_LogoValidation) (deref jsize_LogoValidation))
    (LogoValidation__init_b_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LogoValidation__m_getFormData_1__pO__xHashMap i64 i64 -> i64
fn LogoValidation__m_getFormData_1__pO__xHashMap (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (LogoValidation__uset_logoFileItem this (jm_get_1__hS (deref l_hashMap) (jgetf_IMAGE (LogoData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogoValidation__uset_logoAbPath this (AbPath__new_2 (jm_get_1__hS (deref l_hashMap) (jgetf_IMAGEPATH (LogoData__s_getInstance_0))) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((LogoValidation__uget_logoFileItem this) != 0:i64)))
        (LogoValidation__uset_logoFile this (jm_generateFileName_1__hS (HttpRequestUtil__s_getInstance_0) (jm_getName_0 (LogoValidation__uget_logoFileItem this))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "HashMap: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_hashMap)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0ALogoFileName: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (LogoValidation__uget_logoFile this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (LogoValidation__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "getFormData()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig LogoValidation__m_isValid_0 i64 -> i64
fn LogoValidation__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_valid : i64 = 1:i64
        local l_fileData : i64 = (FileData__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (LogoValidation__uget_logUtil this) (jr_str "LogoValidation") this (jgetf_IS_VALID (LogoValidation__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidRequired_3__hSII (StringValidationUtil__s_getInstance_0) (jm_toString_0 (LogoValidation__uget_logoAbPath this)) 0:i64 512:i64)))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (LogoValidation__uget_logUtil this) (jr_concat (jr_str "logoPath is invalid: ") (jm_toString_0 (LogoValidation__uget_logoAbPath this))) this (jgetf_IS_VALID (LogoValidation__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return 0:i64
        if (jt (jnot (jm_isValidRequired_3__hSII (StringValidationUtil__s_getInstance_0) (LogoValidation__uget_logoFile this) (jgetf_MINLEN (deref l_fileData)) (jgetf_MAXLEN (deref l_fileData)))))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (LogoValidation__uget_logUtil this) (jr_concat (jr_str "logoFile is invalid: ") (LogoValidation__uget_logoFile this)) this (jgetf_IS_VALID (LogoValidation__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return 0:i64
        if (jt (LogoValidation__uget_isFile this))
            if (jt (jb ((LogoValidation__uget_logoFileItem this) == 0:i64)))
                return 0:i64
            if (jt (jb ((jt (jb ((jm_getSize_0 (LogoValidation__uget_logoFileItem this)) > (jgetf_MAXIMAGEFILESIZE (deref l_fileData))))) or (jt (jb ((jm_getSize_0 (LogoValidation__uget_logoFileItem this)) < (jgetf_MINIMAGEFILESIZE (deref l_fileData))))))))
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (LogoValidation__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_str "Image File Is Not The Right Size. ") (jr_strOfLong (jgetf_MINIMAGEFILESIZE (deref l_fileData)))) (jr_str "< > ")) (jr_strOfLong (jgetf_MAXIMAGEFILESIZE (deref l_fileData)))) this (jgetf_IS_VALID (LogoValidation__uget_commonStrings this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                return 0:i64
            _;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (LogoValidation__uget_logUtil this) (jr_concat (jr_str "Logo Validation: ") (jr_strOf (deref l_valid))) this (jgetf_IS_VALID (LogoValidation__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_valid)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (LogoValidation__uget_logUtil this) (jr_str "Failed to validate form") this (jgetf_IS_VALID (LogoValidation__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogoValidation__m_validationInfo_0 i64 -> i64
fn LogoValidation__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Logo is not valid."))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (LogoValidation__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Validating Form")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogoValidation__m_toValidationInfoDoc_0 i64 -> i64
fn LogoValidation__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LogoValidation__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn LogoValidation__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig LogoValidation__m_toHashMap_0 i64 -> i64
fn LogoValidation__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_IMAGE (LogoData__s_getInstance_0)) (jgetf_EMPTY_STRING (deref l_stringUtil)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((LogoValidation__uget_logoFile this) != 0:i64)))
        (jm_put_2__hSS (deref l_hashMap) (jgetf_IMAGEPATH (LogoData__s_getInstance_0)) (jm_toString_0 (LogoValidation__uget_logoAbPath this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_2__hSS (deref l_hashMap) (jgetf_IMAGEFILENAME (LogoData__s_getInstance_0)) (LogoValidation__uget_logoFile this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_put_2__hSN (deref l_hashMap) (jgetf_IMAGEPATH (LogoData__s_getInstance_0)) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_2__hSS (deref l_hashMap) (jgetf_IMAGEFILENAME (LogoData__s_getInstance_0)) (LogoValidation__uget_logoFile this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_hashMap)
# jsig LogoValidation__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn LogoValidation__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_hashMap : i64 = (jm_toHashMap_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ModDomHelper__s_createNameValueNodes_3__hOSO__xDocument_String_HashMap (deref l_document) (jgetf_NAME (LogoData__s_getInstance_0)) (deref l_hashMap))
# jsig LogoValidation__m_processLogoFile_0 i64 -> i64
fn LogoValidation__m_processLogoFile_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Processing logoFile: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (LogoValidation__uget_logoAbPath this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (LogoValidation__uget_logoFile this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (LogoValidation__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "processLogoFile()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_saveFiles_1__hO (LogoImageFileUtil__new_2 (LogoValidation__uget_logoAbPath this) (LogoValidation__uget_logoFile this)) (LogoValidation__uget_logoFileItem this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

