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
# jclass ValidationView extends ShippingAddressesView implements ValidationComponentInterface
global ValidationView__sinit = 0:i64
# jsig ValidationView__clinit -> i64
fn ValidationView__clinit ()
    returning i64
    if ((deref ValidationView__sinit) != 0:i64)
        return 0:i64
    ValidationView__sinit = 1:i64
    (ShippingAddressesView__clinit)
    return 0:i64
# jsig ValidationView__initFields i64 -> i64
fn ValidationView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ValidationView__init_1 i64 i64 -> i64
fn ValidationView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (ShippingAddressesView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ValidationView__initFields this)
    return 0:i64
# jsig ValidationView__new_1 i64 -> i64
fn ValidationView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (ValidationView__clinit)
    local this : i64 = (jnew (deref jcid_ValidationView) (deref jsize_ValidationView))
    (ValidationView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ValidationView__m_isValid_0 i64 -> i64
fn ValidationView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    local l_billingAddressesEntity : i64 = (ShippingAddressesEntity__new_1 (jm_getUserName_0 (jm_getWeblisketSession_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ValidationView__uset_streetAddressList this (jm_get_0 (deref l_billingAddressesEntity)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((ValidationView__uget_streetAddressList this) == 0:i64)))
        return 0:i64
    local l_size : i64 = (jm_size_0 (ValidationView__uget_streetAddressList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N73401 : bool = true
    loop ()
        if (not (deref jfirst_N73401))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73401 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_streetAddress : i64 = (jm_get_1__hI (ValidationView__uget_streetAddressList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_isValid_0 (deref l_streetAddress)) == 0:i64)))
            (jm_remove_1__hO__xStreetAddress (ValidationView__uget_streetAddressList this) (deref l_streetAddress))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_size_0 (ValidationView__uget_streetAddressList this)) < 1:i64)))
        return 0:i64
    return 1:i64
# jsig ValidationView__m_validationInfo_0 i64 -> i64
fn ValidationView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    return (jr_str "No Shipping Addresses to display.<br />")
# jsig ValidationView__m_toValidationInfoDoc_0 i64 -> i64
fn ValidationView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ValidationView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn ValidationView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig ValidationView__m_getTransformInfoInterface_0 i64 -> i64
fn ValidationView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (ShippingAddressesView__m_getTransformInfoInterface_0 this)

