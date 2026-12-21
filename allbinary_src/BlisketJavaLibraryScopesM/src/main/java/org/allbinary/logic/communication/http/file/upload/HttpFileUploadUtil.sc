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
# jclass HttpFileUploadUtil extends Object
# jfield HttpFileUploadUtil logUtil
global HttpFileUploadUtil__sinit = 0:i64
global HttpFileUploadUtil__sv_instance = 0:i64
# jsig HttpFileUploadUtil__sget_instance -> i64
fn HttpFileUploadUtil__sget_instance ()
    returning i64
    (HttpFileUploadUtil__clinit)
    return (deref HttpFileUploadUtil__sv_instance)
# jsig HttpFileUploadUtil__sset_instance i64 -> i64
fn HttpFileUploadUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (HttpFileUploadUtil__clinit)
    HttpFileUploadUtil__sv_instance = v
    return v
# jsig HttpFileUploadUtil__clinit -> i64
fn HttpFileUploadUtil__clinit ()
    returning i64
    if ((deref HttpFileUploadUtil__sinit) != 0:i64)
        return 0:i64
    HttpFileUploadUtil__sinit = 1:i64
    (Object__clinit)
    HttpFileUploadUtil__sv_instance = (HttpFileUploadUtil__new_0)
    return 0:i64
# jsig HttpFileUploadUtil__initFields i64 -> i64
fn HttpFileUploadUtil__initFields (this)
    returning i64
    let this = (jI this)
    (HttpFileUploadUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HttpFileUploadUtil__s_getInstance_0 -> i64
fn HttpFileUploadUtil__s_getInstance_0 ()
    returning i64
    (HttpFileUploadUtil__clinit)
    return (HttpFileUploadUtil__sget_instance)
# jsig HttpFileUploadUtil__init_0 i64 -> i64
fn HttpFileUploadUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HttpFileUploadUtil__initFields this)
    return 0:i64
# jsig HttpFileUploadUtil__new_0 -> i64
fn HttpFileUploadUtil__new_0 ()
    returning i64
    (HttpFileUploadUtil__clinit)
    local this : i64 = (jnew (deref jcid_HttpFileUploadUtil) (deref jsize_HttpFileUploadUtil))
    (HttpFileUploadUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HttpFileUploadUtil__m_isValid_1__pO__xAny i64 i64 -> i64
fn HttpFileUploadUtil__m_isValid_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    if (jt (jb ((jt (jb ((deref l_anyType) != 0:i64))) and (jt (jnot (jb (jisa (jclass (deref l_anyType)) (deref jcid_String))))))))
        if (jt (jb (jisa (jclass (deref l_anyType)) (deref jcid_FileItem))))
            return 1:i64
        else
            (jthrow (Exception__new_1 (jr_concat (jr_str "Object Not Instance Of FileItem but is: ") (ClassUtil__s_viewAll_2__hOS__xAny_String (deref l_anyType) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0))))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig HttpFileUploadUtil__s_log_1__pO__xFileItemStream i64 -> i64
fn HttpFileUploadUtil__s_log_1__pO__xFileItemStream (p_fileItem)
    returning i64
    let p_fileItem = (jI p_fileItem)
    (HttpFileUploadUtil__clinit)
    local l_fileItem : i64 = p_fileItem
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "FileItem Log:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Content Type:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (jm_getContentType_0 (deref l_fileItem)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Field Name:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (jm_getFieldName_0 (deref l_fileItem)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Name:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_fileItem)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Size:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Not Calculated Yet"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTP (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (deref l_logUtil) (jm_toString_0 (deref l_stringBuffer)) (HttpFileUploadUtil__s_getInstance_0) (jr_str "log()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig HttpFileUploadUtil__s_log_1__pO__xFileItem i64 -> i64
fn HttpFileUploadUtil__s_log_1__pO__xFileItem (p_fileItem)
    returning i64
    let p_fileItem = (jI p_fileItem)
    (HttpFileUploadUtil__clinit)
    local l_fileItem : i64 = p_fileItem
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "FileItem Log:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Content Type:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (jm_getContentType_0 (deref l_fileItem)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Field Name:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (jm_getFieldName_0 (deref l_fileItem)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Name:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_fileItem)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Size:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendlong_1__hU (deref l_stringBuffer) (jm_getSize_0 (deref l_fileItem)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (deref l_logUtil) (jm_toString_0 (deref l_stringBuffer)) (HttpFileUploadUtil__s_getInstance_0) (jr_str "log()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

