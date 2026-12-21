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
# jclass TaxValidationView extends ShippingAddressView implements ValidationComponentInterface
global TaxValidationView__sinit = 0:i64
# jsig TaxValidationView__clinit -> i64
fn TaxValidationView__clinit ()
    returning i64
    if ((deref TaxValidationView__sinit) != 0:i64)
        return 0:i64
    TaxValidationView__sinit = 1:i64
    (ShippingAddressView__clinit)
    return 0:i64
# jsig TaxValidationView__initFields i64 -> i64
fn TaxValidationView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TaxValidationView__init_1 i64 i64 -> i64
fn TaxValidationView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (ShippingAddressView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TaxValidationView__initFields this)
    return 0:i64
# jsig TaxValidationView__new_1 i64 -> i64
fn TaxValidationView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (TaxValidationView__clinit)
    local this : i64 = (jnew (deref jcid_TaxValidationView) (deref jsize_TaxValidationView))
    (TaxValidationView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TaxValidationView__m_isValid_0 i64 -> i64
fn TaxValidationView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    local l_billingAddressesEntity : i64 = (ShippingAddressesEntity__new_1 (jm_getUserName_0 (jm_getWeblisketSession_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_streetAddressList : i64 = (jm_get_0 (deref l_billingAddressesEntity))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_streetAddressList) == 0:i64)))
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_streetAddressList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N73707 : bool = true
    loop ()
        if (not (deref jfirst_N73707))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73707 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_aStreetAddress : i64 = (jm_get_1__hI (deref l_streetAddressList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (jm_getName_0 (deref l_aStreetAddress)) (ShippingAddressData__sget_TAX)) == 0:i64)))
            (TaxValidationView__uset_streetAddress this (deref l_aStreetAddress))
            return 1:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TaxValidationView__m_validationInfo_0 i64 -> i64
fn TaxValidationView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
# jsig TaxValidationView__m_toValidationInfoDoc_0 i64 -> i64
fn TaxValidationView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TaxValidationView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn TaxValidationView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig TaxValidationView__m_getTransformInfoInterface_0 i64 -> i64
fn TaxValidationView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (ShippingAddressView__m_getTransformInfoInterface_0 this)

