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
# jpackage tags.generic.shipping
# jclass ShippingMethodsTag extends StoreValidationTransformTag
global ShippingMethodsTag__sinit = 0:i64
# jsig ShippingMethodsTag__clinit -> i64
fn ShippingMethodsTag__clinit ()
    returning i64
    if ((deref ShippingMethodsTag__sinit) != 0:i64)
        return 0:i64
    ShippingMethodsTag__sinit = 1:i64
    (StoreValidationTransformTag__clinit)
    return 0:i64
# jsig ShippingMethodsTag__initFields i64 -> i64
fn ShippingMethodsTag__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ShippingMethodsTag__init_0 i64 -> i64
fn ShippingMethodsTag__init_0 (this)
    returning i64
    let this = (jI this)
    (StoreValidationTransformTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShippingMethodsTag__initFields this)
    return 0:i64
# jsig ShippingMethodsTag__new_0 -> i64
fn ShippingMethodsTag__new_0 ()
    returning i64
    (ShippingMethodsTag__clinit)
    local this : i64 = (jnew (deref jcid_ShippingMethodsTag) (deref jsize_ShippingMethodsTag))
    (ShippingMethodsTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ShippingMethodsTag__m_doStartTag_0 i64 -> i64
fn ShippingMethodsTag__m_doStartTag_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((jm_getCommand_0 this) != 0:i64)))
            (jm_setName_1__hS this (jr_str "Basic Shipping View"))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setObjectFile_1__hS this (jr_str "views.generic.shipping.ValidationView"))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_compareTo_1__hS (jm_getCommand_0 this) (GLOBALS2__sget_VIEW)) == 0:i64)))
                _;
            else
                (jthrow (Exception__new_1 (jr_concat (jr_str "No Such View Command: ") (jr_strOf (jm_getCommand_0 this)))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return (StoreValidationTransformTag__m_doStartTag_0 this)
        (jthrow (Exception__new_1 (jr_str "Command Null")))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU (ShippingMethodsTag__uget_pageContext this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (ShippingMethodsTag__uget_SKIP_BODY this)
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (AbResponseHandler__s_sendJspTagRedirect_2__hUU (ShippingMethodsTag__uget_pageContext this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (ShippingMethodsTag__uget_SKIP_BODY this)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

