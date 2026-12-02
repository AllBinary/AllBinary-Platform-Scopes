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
# jpackage tags.admin.storefront
# jclass StoreFrontTag extends StoreValidationTransformTag
global StoreFrontTag__sinit = 0:i64
# jsig StoreFrontTag__clinit -> i64
fn StoreFrontTag__clinit ()
    returning i64
    if ((deref StoreFrontTag__sinit) != 0:i64)
        return 0:i64
    StoreFrontTag__sinit = 1:i64
    (StoreValidationTransformTag__clinit)
    return 0:i64
# jsig StoreFrontTag__initFields i64 -> i64
fn StoreFrontTag__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StoreFrontTag__init_0 i64 -> i64
fn StoreFrontTag__init_0 (this)
    returning i64
    let this = (jI this)
    (StoreValidationTransformTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontTag__initFields this)
    return 0:i64
# jsig StoreFrontTag__new_0 -> i64
fn StoreFrontTag__new_0 ()
    returning i64
    (StoreFrontTag__clinit)
    local this : i64 = (jnew (deref jcid_StoreFrontTag) (deref jsize_StoreFrontTag))
    (StoreFrontTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreFrontTag__m_doStartTag_0 i64 -> i64
fn StoreFrontTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((jm_getCommand_0 this) != 0:i64)))
            if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_INSERT (StoreFrontTag__uget_commonStrings this))) == 0:i64)))
                (jm_setName_1__hS this (jr_str "Add Validation StoreFront View"))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setObjectFile_1__hS this (jr_str "views.admin.storefront.AddValidationStoreFrontView"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_VIEW)) == 0:i64)))
                    (jthrow (Exception__new_1 (jr_str "View not implemented")))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_EDIT)) == 0:i64)))
                        (jm_setName_1__hS this (jr_str "Edit Validation StoreFront View"))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_setObjectFile_1__hS this (jr_str "views.admin.storefront.EditValidationStoreFrontView"))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_UPDATE (StoreFrontTag__uget_commonStrings this))) == 0:i64)))
                            (jm_setName_1__hS this (jr_str "Update Validation StoreFront View"))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_setObjectFile_1__hS this (jr_str "views.admin.storefront.UpdateValidationStoreFrontView"))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        else
                            if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_DELETE (StoreFrontTag__uget_commonStrings this))) == 0:i64)))
                                (jm_setName_1__hS this (jr_str "Delete Validation StoreFront View"))
                                if ((deref jexc) != 0:i64)
                                    break;
                                (jm_setObjectFile_1__hS this (jr_str "views.admin.storefront.DeleteValidationStoreFrontView"))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            else
                                if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_BACKUP)) == 0:i64)))
                                    (jthrow (Exception__new_1 (jr_str "View not implemented")))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    _;
                                else
                                    if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_RESTORE)) == 0:i64)))
                                        (jthrow (Exception__new_1 (jr_str "View not implemented")))
                                        if ((deref jexc) != 0:i64)
                                            break;
                                        _;
                                    else
                                        if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_DROP (StoreFrontTag__uget_commonStrings this))) == 0:i64)))
                                            (jthrow (Exception__new_1 (jr_str "View not implemented")))
                                            if ((deref jexc) != 0:i64)
                                                break;
                                            _;
                                        else
                                            if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_CREATE (StoreFrontTag__uget_commonStrings this))) == 0:i64)))
                                                (jthrow (Exception__new_1 (jr_str "View not implemented")))
                                                if ((deref jexc) != 0:i64)
                                                    break;
                                                _;
                                            else
                                                (jthrow (Exception__new_1 (jr_concat (jr_str "No Such View Command: ") (jr_strOf (jm_getCommand_0 this)))))
                                                if ((deref jexc) != 0:i64)
                                                    break;
                                                _;
                                            _;
                                        _;
                                    _;
                                _;
                            _;
                        _;
                    _;
                _;
            return (StoreValidationTransformTag__m_doStartTag_0 this)
        (jthrow (Exception__new_1 (jr_str "Command Null")))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU (StoreFrontTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (StoreFrontTag__uget_SKIP_BODY this)
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (AbResponseHandler__s_sendJspTagRedirect_2__hUU (StoreFrontTag__uget_pageContext this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (StoreFrontTag__uget_SKIP_BODY this)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

