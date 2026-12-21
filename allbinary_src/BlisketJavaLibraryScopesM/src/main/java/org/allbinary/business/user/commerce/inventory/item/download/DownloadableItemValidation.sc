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
# jpackage org.allbinary.business.user.commerce.inventory.item.download
# jclass DownloadableItemValidation extends Validation
# jfield DownloadableItemValidation logUtil downloadableItem
global DownloadableItemValidation__sinit = 0:i64
# jsig DownloadableItemValidation__clinit -> i64
fn DownloadableItemValidation__clinit ()
    returning i64
    if ((deref DownloadableItemValidation__sinit) != 0:i64)
        return 0:i64
    DownloadableItemValidation__sinit = 1:i64
    (Validation__clinit)
    return 0:i64
# jsig DownloadableItemValidation__initFields i64 -> i64
fn DownloadableItemValidation__initFields (this)
    returning i64
    let this = (jI this)
    (DownloadableItemValidation__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownloadableItemValidation__init_1 i64 i64 -> i64
fn DownloadableItemValidation__init_1 (this p_downloadableItem)
    returning i64
    let this = (jI this)
    let p_downloadableItem = (jI p_downloadableItem)
    local l_downloadableItem : i64 = p_downloadableItem
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadableItemValidation__initFields this)
    (DownloadableItemValidation__uset_downloadableItem this (deref l_downloadableItem))
    return 0:i64
# jsig DownloadableItemValidation__new_1 i64 -> i64
fn DownloadableItemValidation__new_1 (p_downloadableItem)
    returning i64
    let p_downloadableItem = (jI p_downloadableItem)
    (DownloadableItemValidation__clinit)
    local this : i64 = (jnew (deref jcid_DownloadableItemValidation) (deref jsize_DownloadableItemValidation))
    (DownloadableItemValidation__init_1 (deref this) p_downloadableItem)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DownloadableItemValidation__m_isValid_0 i64 -> i64
fn DownloadableItemValidation__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((jt (jb ((jt (jb ((jm_getId_0 (DownloadableItemValidation__uget_downloadableItem this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getId_0 (DownloadableItemValidation__uget_downloadableItem this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getId_0 (DownloadableItemValidation__uget_downloadableItem this))) > (AbSqlData__sget_MAXNUM)))))))
            return 0:i64
        if (jt (jb ((jt (jb ((jm_getId_0 (DownloadableItemValidation__uget_downloadableItem this)) != 0:i64))) and (jt (jnot (jm_isNumber_1__hS (StringValidationUtil__s_getInstance_0) (jm_getId_0 (DownloadableItemValidation__uget_downloadableItem this))))))))
            return 0:i64
        if (jt (jb ((jt (jb ((jt (jb ((jm_getSystem_0 (DownloadableItemValidation__uget_downloadableItem this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getSystem_0 (DownloadableItemValidation__uget_downloadableItem this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getSystem_0 (DownloadableItemValidation__uget_downloadableItem this))) > (AbSqlData__sget_MAXSTRING)))))))
            return 0:i64
        if (jt (jb ((jt (jb ((jt (jb ((jm_getPlatform_0 (DownloadableItemValidation__uget_downloadableItem this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getPlatform_0 (DownloadableItemValidation__uget_downloadableItem this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getPlatform_0 (DownloadableItemValidation__uget_downloadableItem this))) > (AbSqlData__sget_MAXSTRING)))))))
            return 0:i64
        if (jt (jb ((jt (jb ((jt (jb ((jm_getSpecialName_0 (DownloadableItemValidation__uget_downloadableItem this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getSpecialName_0 (DownloadableItemValidation__uget_downloadableItem this))) < 0:i64)))))) or (jt (jb ((jm_length_0 (jm_getSpecialName_0 (DownloadableItemValidation__uget_downloadableItem this))) > (AbSqlData__sget_MAXSTRING)))))))
            return 0:i64
        if (jt (jb ((jt (jb ((jt (jb ((jm_getVersion_0 (DownloadableItemValidation__uget_downloadableItem this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getVersion_0 (DownloadableItemValidation__uget_downloadableItem this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getVersion_0 (DownloadableItemValidation__uget_downloadableItem this))) > (AbSqlData__sget_MAXSTRING)))))))
            return 0:i64
        if (jt (jb ((jt (jb ((jt (jb ((jm_getChanges_0 (DownloadableItemValidation__uget_downloadableItem this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getChanges_0 (DownloadableItemValidation__uget_downloadableItem this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getChanges_0 (DownloadableItemValidation__uget_downloadableItem this))) > (AbSqlData__sget_MAXBLOB)))))))
            return 0:i64
        if (jt (jb ((jm_getSize_0 (DownloadableItemValidation__uget_downloadableItem this)) == 0:i64)))
            return 0:i64
        else
            local l_size : i64 = (jm_toString_0 (jm_getSize_0 (DownloadableItemValidation__uget_downloadableItem this)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jt (jb ((jm_length_0 (deref l_size)) < 1:i64))) or (jt (jb ((jm_length_0 (deref l_size)) > (AbSqlData__sget_MAXNUM)))))))
                return 0:i64
            _;
        if (jt (jb ((jm_getValidTime_0 (DownloadableItemValidation__uget_downloadableItem this)) == 0:i64)))
            return 0:i64
        else
            local l_size : i64 = (jm_toString_0 (jm_getValidTime_0 (DownloadableItemValidation__uget_downloadableItem this)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jt (jb ((jm_length_0 (deref l_size)) < 1:i64))) or (jt (jb ((jm_length_0 (deref l_size)) > (AbSqlData__sget_MAXNUM)))))))
                return 0:i64
            _;
        if (jt (jb ((jm_getRetries_0 (DownloadableItemValidation__uget_downloadableItem this)) == 0:i64)))
            return 0:i64
        else
            local l_size : i64 = (jm_toString_0 (jm_getRetries_0 (DownloadableItemValidation__uget_downloadableItem this)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jt (jb ((jm_length_0 (deref l_size)) < 1:i64))) or (jt (jb ((jm_length_0 (deref l_size)) > (AbSqlData__sget_MAXNUM)))))))
                return 0:i64
            _;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (DownloadableItemValidation__uget_logUtil this) (jr_str "Failed to validate form") this (jgetf_IS_VALID (DownloadableItemValidation__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownloadableItemValidation__m_validationInfo_0 i64 -> i64
fn DownloadableItemValidation__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((jt (jb ((jm_getId_0 (DownloadableItemValidation__uget_downloadableItem this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getId_0 (DownloadableItemValidation__uget_downloadableItem this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getId_0 (DownloadableItemValidation__uget_downloadableItem this))) > (AbSqlData__sget_MAXNUM)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Id is invalid. Must be number < "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendint_1__hI (deref l_stringBuffer) (AbSqlData__sget_MAXNUM))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " and > 0 digits.<br/>"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jm_getId_0 (DownloadableItemValidation__uget_downloadableItem this)) != 0:i64))) and (jt (jnot (jm_isNumber_1__hS (StringValidationUtil__s_getInstance_0) (jm_getId_0 (DownloadableItemValidation__uget_downloadableItem this))))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Id is invalid. Must be > 0.<br/>"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((jm_getSystem_0 (DownloadableItemValidation__uget_downloadableItem this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getSystem_0 (DownloadableItemValidation__uget_downloadableItem this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getSystem_0 (DownloadableItemValidation__uget_downloadableItem this))) > (AbSqlData__sget_MAXSTRING)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "System value is invalid. Must be < "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendint_1__hI (deref l_stringBuffer) (AbSqlData__sget_MAXSTRING))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " and > 0 characters long.<br/>"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((jm_getPlatform_0 (DownloadableItemValidation__uget_downloadableItem this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getPlatform_0 (DownloadableItemValidation__uget_downloadableItem this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getPlatform_0 (DownloadableItemValidation__uget_downloadableItem this))) > (AbSqlData__sget_MAXSTRING)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Platform value is invalid. Must be < "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendint_1__hI (deref l_stringBuffer) (AbSqlData__sget_MAXSTRING))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " and > 0 characters long.<br/>"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((jm_getSpecialName_0 (DownloadableItemValidation__uget_downloadableItem this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getSpecialName_0 (DownloadableItemValidation__uget_downloadableItem this))) < 0:i64)))))) or (jt (jb ((jm_length_0 (jm_getSpecialName_0 (DownloadableItemValidation__uget_downloadableItem this))) > (AbSqlData__sget_MAXSTRING)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Special Name value is invalid. Must be < "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendint_1__hI (deref l_stringBuffer) (AbSqlData__sget_MAXSTRING))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " and > 0 characters long.<br/>"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((jm_getVersion_0 (DownloadableItemValidation__uget_downloadableItem this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getVersion_0 (DownloadableItemValidation__uget_downloadableItem this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getVersion_0 (DownloadableItemValidation__uget_downloadableItem this))) > (AbSqlData__sget_MAXSTRING)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Version value is invalid. Must be < "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendint_1__hI (deref l_stringBuffer) (AbSqlData__sget_MAXSTRING))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " and > 0 characters long.<br/>"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((jm_getChanges_0 (DownloadableItemValidation__uget_downloadableItem this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getChanges_0 (DownloadableItemValidation__uget_downloadableItem this))) < 0:i64)))))) or (jt (jb ((jm_length_0 (jm_getChanges_0 (DownloadableItemValidation__uget_downloadableItem this))) > (AbSqlData__sget_MAXBLOB)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Changes value is invalid. Must be < "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendint_1__hI (deref l_stringBuffer) (AbSqlData__sget_MAXBLOB))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " and >= 0 characters long.<br/>"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jm_getSize_0 (DownloadableItemValidation__uget_downloadableItem this)) == 0:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "File Size is null"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            local l_size : i64 = (jm_toString_0 (jm_getSize_0 (DownloadableItemValidation__uget_downloadableItem this)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jt (jb ((jm_length_0 (deref l_size)) < 1:i64))) or (jt (jb ((jm_length_0 (deref l_size)) > (AbSqlData__sget_MAXNUM)))))))
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "File Size is invalid. Must be number < "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_appendint_1__hI (deref l_stringBuffer) (AbSqlData__sget_MAXNUM))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " and > 0 digits.<br/>"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        if (jt (jb ((jm_getValidTime_0 (DownloadableItemValidation__uget_downloadableItem this)) == 0:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Valid Time is null"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            local l_size : i64 = (jm_toString_0 (jm_getValidTime_0 (DownloadableItemValidation__uget_downloadableItem this)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jt (jb ((jm_length_0 (deref l_size)) < 1:i64))) or (jt (jb ((jm_length_0 (deref l_size)) > (AbSqlData__sget_MAXNUM)))))))
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "Valid Time is invalid. Must be number < "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_appendint_1__hI (deref l_stringBuffer) (AbSqlData__sget_MAXNUM))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " and > 0 digits.<br/>"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        if (jt (jb ((jm_getRetries_0 (DownloadableItemValidation__uget_downloadableItem this)) == 0:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Retries is null"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            local l_size : i64 = (jm_toString_0 (jm_getRetries_0 (DownloadableItemValidation__uget_downloadableItem this)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jt (jb ((jm_length_0 (deref l_size)) < 1:i64))) or (jt (jb ((jm_length_0 (deref l_size)) > (AbSqlData__sget_MAXNUM)))))))
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "Retries is invalid. Must be number < "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_appendint_1__hI (deref l_stringBuffer) (AbSqlData__sget_MAXNUM))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " and > 0 digits.<br/>"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (DownloadableItemValidation__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Validating Form")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownloadableItemValidation__m_toValidationInfoDoc_0 i64 -> i64
fn DownloadableItemValidation__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DownloadableItemValidation__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn DownloadableItemValidation__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64

