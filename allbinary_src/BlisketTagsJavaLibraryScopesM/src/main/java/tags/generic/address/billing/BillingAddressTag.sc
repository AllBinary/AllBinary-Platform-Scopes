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
# jpackage tags.generic.address.billing
# jclass BillingAddressTag extends StoreValidationTransformTag
global BillingAddressTag__sinit = 0:i64
# jsig BillingAddressTag__clinit -> i64
fn BillingAddressTag__clinit ()
    returning i64
    if ((deref BillingAddressTag__sinit) != 0:i64)
        return 0:i64
    BillingAddressTag__sinit = 1:i64
    (StoreValidationTransformTag__clinit)
    return 0:i64
# jsig BillingAddressTag__initFields i64 -> i64
fn BillingAddressTag__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BillingAddressTag__init_0 i64 -> i64
fn BillingAddressTag__init_0 (this)
    returning i64
    let this = (jI this)
    (StoreValidationTransformTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BillingAddressTag__initFields this)
    return 0:i64
# jsig BillingAddressTag__new_0 -> i64
fn BillingAddressTag__new_0 ()
    returning i64
    (BillingAddressTag__clinit)
    local this : i64 = (jnew (deref jcid_BillingAddressTag) (deref jsize_BillingAddressTag))
    (BillingAddressTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BillingAddressTag__m_doStartTag_0 i64 -> i64
fn BillingAddressTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((jm_getCommand_0 this) != 0:i64)))
            if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_VIEW)) == 0:i64)))
                (jm_setName_1__hS this (jr_str "Basic Billing Address View"))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setObjectFile_1__hS this (jr_str "views.generic.address.billing.ValidationView"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_EDIT)) == 0:i64)))
                    (jm_setName_1__hS this (jr_str "Basic Billing Address View"))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_setObjectFile_1__hS this (jr_str "views.generic.address.billing.EditValidationView"))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_NEW)) == 0:i64)))
                        (jm_setName_1__hS this (jr_str "Basic Billing Address View"))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_setObjectFile_1__hS this (jr_str "views.generic.address.billing.NewValidationView"))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_INSERT (BillingAddressTag__uget_commonStrings this))) == 0:i64)))
                            (jm_setName_1__hS this (jr_str "Basic Billing Address View"))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_setObjectFile_1__hS this (jr_str "views.generic.address.billing.AddValidationView"))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        else
                            if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_DELETE (BillingAddressTag__uget_commonStrings this))) == 0:i64)))
                                (jm_setName_1__hS this (jr_str "Basic Billing Address View"))
                                if ((deref jexc) != 0:i64)
                                    break;
                                (jm_setObjectFile_1__hS this (jr_str "views.generic.address.billing.DeleteValidationView"))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            else
                                if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (BillingAddressData__sget_SELECT)) == 0:i64)))
                                    (jm_setName_1__hS this (jr_str "Basic Billing Address View"))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    (jm_setObjectFile_1__hS this (jr_str "views.generic.address.billing.SelectValidationView"))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    _;
                                else
                                    if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (BillingAddressData__sget_SETTOSHIPPINGADDRESS)) == 0:i64)))
                                        (jm_setName_1__hS this (jr_str "Basic Billing Address View"))
                                        if ((deref jexc) != 0:i64)
                                            break;
                                        (jm_setObjectFile_1__hS this (jr_str "views.generic.address.billing.SetValidationView"))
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
            return (StoreValidationTransformTag__m_doStartTag_0 this)
        (jthrow (Exception__new_1 (jr_str "Command Null")))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU (BillingAddressTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (BillingAddressTag__uget_SKIP_BODY this)
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (AbResponseHandler__s_sendJspTagRedirect_2__hUU (BillingAddressTag__uget_pageContext this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (BillingAddressTag__uget_SKIP_BODY this)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

