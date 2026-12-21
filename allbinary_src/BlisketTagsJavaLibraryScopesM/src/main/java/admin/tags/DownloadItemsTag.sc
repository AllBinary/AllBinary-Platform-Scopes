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
# jpackage admin.tags
# jclass DownloadItemsTag extends TableTag
global DownloadItemsTag__sinit = 0:i64
# jsig DownloadItemsTag__clinit -> i64
fn DownloadItemsTag__clinit ()
    returning i64
    if ((deref DownloadItemsTag__sinit) != 0:i64)
        return 0:i64
    DownloadItemsTag__sinit = 1:i64
    (TableTag__clinit)
    return 0:i64
# jsig DownloadItemsTag__initFields i64 -> i64
fn DownloadItemsTag__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DownloadItemsTag__init_0 i64 -> i64
fn DownloadItemsTag__init_0 (this)
    returning i64
    let this = (jI this)
    (TableTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadItemsTag__initFields this)
    (jm_setTagHelperFactory_1__hO__xDownloadItemsHelperFactory this (DownloadItemsHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTagRequestHelperFactory_1__hO__xDownloadItemsRequestHelperFactory this (DownloadItemsRequestHelperFactory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownloadItemsTag__new_0 -> i64
fn DownloadItemsTag__new_0 ()
    returning i64
    (DownloadItemsTag__clinit)
    local this : i64 = (jnew (deref jcid_DownloadItemsTag) (deref jsize_DownloadItemsTag))
    (DownloadItemsTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DownloadItemsTag__m_doStartTag_0 i64 -> i64
fn DownloadItemsTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_isEnabled_0 this))
            if (jt (jb ((jm_getCommand_0 this) != 0:i64)))
                if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_BACKUP)) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_RESTORE)) != 0:i64)))))) and (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_CREATE (DownloadItemsTag__uget_commonStrings this))) != 0:i64)))))) and (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_DROP (DownloadItemsTag__uget_commonStrings this))) != 0:i64))))))
                    local l_parentTag : i64 = (jm_getParent_0 this)
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_isValid_2__hOO (ParentInventoryTagHelper__s_getInstance_0) this (deref l_parentTag))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_put_2__hSO__xString_Tag (jm_getPropertiesHashMap_0 this) (AbTagData__sget_PARENT) (deref l_parentTag))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                return (TableTag__m_doStartTag_0 this)
            _;
        return (DownloadItemsTag__uget_SKIP_BODY this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagRedirect_2__hUU (DownloadItemsTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (DownloadItemsTag__uget_SKIP_BODY this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

