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
# jpackage views.generic.address.shipping
# jclass AddTaxValidationView extends ShippingAddressView implements ValidationComponentInterface
# jfield AddTaxValidationView logUtil
global AddTaxValidationView__sinit = 0:i64
# jsig AddTaxValidationView__clinit -> i64
fn AddTaxValidationView__clinit ()
    returning i64
    if ((deref AddTaxValidationView__sinit) != 0:i64)
        return 0:i64
    AddTaxValidationView__sinit = 1:i64
    (ShippingAddressView__clinit)
    return 0:i64
# jsig AddTaxValidationView__initFields i64 -> i64
fn AddTaxValidationView__initFields (this)
    returning i64
    let this = (jI this)
    (AddTaxValidationView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AddTaxValidationView__init_1 i64 i64 -> i64
fn AddTaxValidationView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (ShippingAddressView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AddTaxValidationView__initFields this)
    return 0:i64
# jsig AddTaxValidationView__new_1 i64 -> i64
fn AddTaxValidationView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (AddTaxValidationView__clinit)
    local this : i64 = (jnew (deref jcid_AddTaxValidationView) (deref jsize_AddTaxValidationView))
    (AddTaxValidationView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AddTaxValidationView__m_isValid_0 i64 -> i64
fn AddTaxValidationView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (AddTaxValidationView__uset_streetAddress this (StreetAddress__new_1 (jm_getRequest_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_storeFrontInterface : i64 = (StoreFrontFactory__s_getInstance_1__hS (jm_getStoreName_0 (jm_getTransformInfoInterface_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_taxInterface : i64 = (jm_getInstance_2__hUO (TaxFactory__s_getInstance_0) (AddTaxValidationView__uget_abeClientInformation this) (deref l_storeFrontInterface))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_taxInterface) == 0:i64)))
            return 0:i64
        if (jt (jb ((jm_isValid_2__hUO (deref l_taxInterface) (AddTaxValidationView__uget_streetAddress this) (deref l_storeFrontInterface)) == 0:i64)))
            return 0:i64
        local l_billingAddressesEntity : i64 = (ShippingAddressesEntity__new_1 (jm_getUserName_0 (jm_getWeblisketSession_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_streetAddressList : i64 = (jm_get_0 (deref l_billingAddressesEntity))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_streetAddressList) == 0:i64)))
            return 0:i64
        local l_size : i64 = (jm_size_0 (deref l_streetAddressList))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N76809 : bool = true
        loop ()
            if (not (deref jfirst_N76809))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N76809 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_aStreetAddress : i64 = (jm_get_1__hI (deref l_streetAddressList) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_compareTo_1__hU (jm_getName_0 (deref l_aStreetAddress)) (ShippingAddressData__sget_TAX)) == 0:i64)))
                return 0:i64
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AddTaxValidationView__uget_logUtil this) (jr_str "Failed to validate") this (jgetf_IS_VALID (AddTaxValidationView__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AddTaxValidationView__m_validationInfo_0 i64 -> i64
fn AddTaxValidationView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_storeFrontInterface : i64 = (StoreFrontFactory__s_getInstance_1__hS (jm_getStoreName_0 (jm_getTransformInfoInterface_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_taxInterface : i64 = (jm_getInstance_2__hUO (TaxFactory__s_getInstance_0) (AddTaxValidationView__uget_abeClientInformation this) (deref l_storeFrontInterface))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_taxInterface) == 0:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Unable to Load Tax Component<br/>"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb ((jm_isValid_2__hUO (deref l_taxInterface) (AddTaxValidationView__uget_streetAddress this) (deref l_storeFrontInterface)) == 0:i64)))
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "Unable to validate address with Tax Component<br/>"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        local l_billingAddressesEntity : i64 = (ShippingAddressesEntity__new_1 (jm_getUserName_0 (jm_getWeblisketSession_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_streetAddressList : i64 = (jm_get_0 (deref l_billingAddressesEntity))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 (deref l_streetAddressList))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N77766 : bool = true
        loop ()
            if (not (deref jfirst_N77766))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N77766 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_aStreetAddress : i64 = (jm_get_1__hI (deref l_streetAddressList) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_compareTo_1__hU (jm_getName_0 (deref l_aStreetAddress)) (ShippingAddressData__sget_TAX)) == 0:i64)))
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "Not a valid tax location<br/>"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AddTaxValidationView__uget_logUtil this) (jr_str "Failed to create validateInfo") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Creating ValidationInfo")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AddTaxValidationView__m_toValidationInfoDoc_0 i64 -> i64
fn AddTaxValidationView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AddTaxValidationView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn AddTaxValidationView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig AddTaxValidationView__m_getTransformInfoInterface_0 i64 -> i64
fn AddTaxValidationView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (ShippingAddressView__m_getTransformInfoInterface_0 this)

