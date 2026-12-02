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
# jpackage tags.generic.address.shipping
# jclass ShippingAddressTag extends StoreValidationTransformTag
# jfield ShippingAddressTag value
global ShippingAddressTag__sinit = 0:i64
# jsig ShippingAddressTag__clinit -> i64
fn ShippingAddressTag__clinit ()
    returning i64
    if ((deref ShippingAddressTag__sinit) != 0:i64)
        return 0:i64
    ShippingAddressTag__sinit = 1:i64
    (StoreValidationTransformTag__clinit)
    return 0:i64
# jsig ShippingAddressTag__initFields i64 -> i64
fn ShippingAddressTag__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ShippingAddressTag__init_0 i64 -> i64
fn ShippingAddressTag__init_0 (this)
    returning i64
    let this = (jI this)
    (StoreValidationTransformTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShippingAddressTag__initFields this)
    return 0:i64
# jsig ShippingAddressTag__new_0 -> i64
fn ShippingAddressTag__new_0 ()
    returning i64
    (ShippingAddressTag__clinit)
    local this : i64 = (jnew (deref jcid_ShippingAddressTag) (deref jsize_ShippingAddressTag))
    (ShippingAddressTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ShippingAddressTag__m_doStartTag_0 i64 -> i64
fn ShippingAddressTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((jm_getCommand_0 this) != 0:i64)))
            if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_VIEW)) == 0:i64)))
                (jm_setName_1__hS this (jr_str "Basic Shipping Address View"))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setObjectFile_1__hS this (jr_str "views.generic.address.shipping.ViewShippingAddressesView"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_EDIT)) == 0:i64)))
                    (jm_setName_1__hS this (jr_str "Basic Shipping Address View"))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_setObjectFile_1__hS this (jr_str "views.generic.address.shipping.EditShippingAddressesView"))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_NEW)) == 0:i64)))
                        (jm_setName_1__hS this (jr_str "Basic Shipping Address View"))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_setObjectFile_1__hS this (jr_str "views.generic.address.shipping.NewShippingAddressesView"))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_INSERT (ShippingAddressTag__uget_commonStrings this))) == 0:i64)))
                            (jm_setName_1__hS this (jr_str "Basic Shipping Address View"))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_setObjectFile_1__hS this (jr_str "views.generic.address.shipping.AddShippingAddressesView"))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        else
                            if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (jgetf_DELETE (ShippingAddressTag__uget_commonStrings this))) == 0:i64)))
                                (jm_setName_1__hS this (jr_str "Basic Shipping Address View"))
                                if ((deref jexc) != 0:i64)
                                    break;
                                (jm_setObjectFile_1__hS this (jr_str "views.generic.address.shipping.DeleteShippingAddressesView"))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            else
                                if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (ShippingAddressData__sget_SELECT)) == 0:i64)))
                                    (jm_setName_1__hS this (jr_str "Basic Shipping Address View"))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    (jm_setObjectFile_1__hS this (jr_str "views.generic.address.shipping.SelectShippingAddressesView"))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    _;
                                else
                                    if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (ShippingAddressData__sget_SETTOBILLINGADDRESS)) == 0:i64)))
                                        (jm_setName_1__hS this (jr_str "Basic Shipping Address View"))
                                        if ((deref jexc) != 0:i64)
                                            break;
                                        (jm_setObjectFile_1__hS this (jr_str "views.generic.address.shipping.SetShippingAddressesView"))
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
        (AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU (ShippingAddressTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (ShippingAddressTag__uget_SKIP_BODY this)
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (AbResponseHandler__s_sendJspTagRedirect_2__hUU (ShippingAddressTag__uget_pageContext this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (ShippingAddressTag__uget_SKIP_BODY this)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

