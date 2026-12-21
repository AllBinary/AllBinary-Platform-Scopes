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
# jclass AbFileUploadFactory extends Object
# jfield AbFileUploadFactory logUtil
global AbFileUploadFactory__sinit = 0:i64
global AbFileUploadFactory__sv_instance = 0:i64
# jsig AbFileUploadFactory__sget_instance -> i64
fn AbFileUploadFactory__sget_instance ()
    returning i64
    (AbFileUploadFactory__clinit)
    return (deref AbFileUploadFactory__sv_instance)
# jsig AbFileUploadFactory__sset_instance i64 -> i64
fn AbFileUploadFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (AbFileUploadFactory__clinit)
    AbFileUploadFactory__sv_instance = v
    return v
# jsig AbFileUploadFactory__clinit -> i64
fn AbFileUploadFactory__clinit ()
    returning i64
    if ((deref AbFileUploadFactory__sinit) != 0:i64)
        return 0:i64
    AbFileUploadFactory__sinit = 1:i64
    (Object__clinit)
    AbFileUploadFactory__sv_instance = (AbFileUploadFactory__new_0)
    return 0:i64
# jsig AbFileUploadFactory__initFields i64 -> i64
fn AbFileUploadFactory__initFields (this)
    returning i64
    let this = (jI this)
    (AbFileUploadFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbFileUploadFactory__s_getInstance_0 -> i64
fn AbFileUploadFactory__s_getInstance_0 ()
    returning i64
    (AbFileUploadFactory__clinit)
    return (AbFileUploadFactory__sget_instance)
# jsig AbFileUploadFactory__init_0 i64 -> i64
fn AbFileUploadFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbFileUploadFactory__initFields this)
    return 0:i64
# jsig AbFileUploadFactory__new_0 -> i64
fn AbFileUploadFactory__new_0 ()
    returning i64
    (AbFileUploadFactory__clinit)
    local this : i64 = (jnew (deref jcid_AbFileUploadFactory) (deref jsize_AbFileUploadFactory))
    (AbFileUploadFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbFileUploadFactory__m_getFileItemStreamList_1__pO__xHttpServletRequest i64 i64 -> i64
fn AbFileUploadFactory__m_getFileItemStreamList_1__pO__xHttpServletRequest (this p_httpServletRequest)
    returning i64
    let this = (jI this)
    let p_httpServletRequest = (jI p_httpServletRequest)
    local l_httpServletRequest : i64 = p_httpServletRequest
    loop ()
        local l_fileUpload : i64 = (AbFileUpload__new_1 (AbFileItemFactory__new_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_iterator : i64 = (jm_getItemIterator_1__hO__xHttpServletRequest (deref l_fileUpload) (deref l_httpServletRequest))
        if ((deref jexc) != 0:i64)
            break;
        local l_items : i64 = (ArrayList__new_0)
        if ((deref jexc) != 0:i64)
            break;
        loop ()
            if (jt (jm_hasNext_0 (deref l_iterator)))
                local l_fileItemStream : i64 = (jm_next_0 (deref l_iterator))
                if ((deref jexc) != 0:i64)
                    break;
                (HttpFileUploadUtil__s_log_1__hO__xFileItemStream (deref l_fileItemStream))
                if ((deref jexc) != 0:i64)
                    break;
                local l_fileItem : i64 = (AbFileItem__new_3 (jm_getName_0 (deref l_fileItemStream)) (jm_getFieldName_0 (deref l_fileItemStream)) (jm_getBytes_1__hO__xFileItemStream (FileItemUtil__s_getInstance_0) (deref l_fileItemStream)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_add_1__hO__xAbFileItem (deref l_items) (deref l_fileItem))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_items)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPERROR (LogConfigTypeFactory__s_getInstance_0))))
            local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (AbFileUploadFactory__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "get()") (deref l_e))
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
# jsig AbFileUploadFactory__m_getFileItemList_1__pO__xHttpServletRequest i64 i64 -> i64
fn AbFileUploadFactory__m_getFileItemList_1__pO__xHttpServletRequest (this p_httpServletRequest)
    returning i64
    let this = (jI this)
    let p_httpServletRequest = (jI p_httpServletRequest)
    local l_httpServletRequest : i64 = p_httpServletRequest
    loop ()
        local l_abFileUpload : i64 = (AbFileUpload__new_1 (AbFileItemFactory__new_0))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_parseRequest_1__hO__xHttpServletRequest (deref l_abFileUpload) (deref l_httpServletRequest))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AbFileUploadFactory__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "get()") (deref l_e))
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

