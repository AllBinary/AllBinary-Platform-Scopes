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
# jpackage org.allbinary.business.advertisement.area
# jclass AdvertisementAreaConstraints extends Object implements AdvertisementAreaConstraintsInterface
# jfield AdvertisementAreaConstraints displayInBrowserContraintsInterface twoDimensionConstraintsInterface
global AdvertisementAreaConstraints__sinit = 0:i64
# jsig AdvertisementAreaConstraints__clinit -> i64
fn AdvertisementAreaConstraints__clinit ()
    returning i64
    if ((deref AdvertisementAreaConstraints__sinit) != 0:i64)
        return 0:i64
    AdvertisementAreaConstraints__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AdvertisementAreaConstraints__initFields i64 -> i64
fn AdvertisementAreaConstraints__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AdvertisementAreaConstraints__init_1 i64 i64 -> i64
fn AdvertisementAreaConstraints__init_1 (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementAreaConstraints__initFields this)
    local l_node : i64 = (DomSearchHelper__s_getNode_2__hSU (jgetf_NAME (AdvertisementAreaData__s_getInstance_0)) (jm_getChildNodes_0 (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementAreaConstraints__uset_displayInBrowserContraintsInterface this (DisplayInBrowserContraints__new_1 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementAreaConstraints__uset_twoDimensionConstraintsInterface this (TwoDimensionalConstraint__new_1 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvertisementAreaConstraints__new_1 i64 -> i64
fn AdvertisementAreaConstraints__new_1 (p_document)
    returning i64
    let p_document = (jI p_document)
    (AdvertisementAreaConstraints__clinit)
    local this : i64 = (jnew (deref jcid_AdvertisementAreaConstraints) (deref jsize_AdvertisementAreaConstraints))
    (AdvertisementAreaConstraints__init_1 (deref this) p_document)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdvertisementAreaConstraints__m_setDisplayInBrowserContraints_1__pO__xDisplayInBrowserContraintsInterface i64 i64 -> i64
fn AdvertisementAreaConstraints__m_setDisplayInBrowserContraints_1__pO__xDisplayInBrowserContraintsInterface (this p_displayInBrowserContraintsInterface)
    returning i64
    let this = (jI this)
    let p_displayInBrowserContraintsInterface = (jI p_displayInBrowserContraintsInterface)
    local l_displayInBrowserContraintsInterface : i64 = p_displayInBrowserContraintsInterface
    (AdvertisementAreaConstraints__uset_displayInBrowserContraintsInterface this (deref l_displayInBrowserContraintsInterface))
    return 0:i64
# jsig AdvertisementAreaConstraints__m_getTwoDimensionContraints_1__pO__xTwoDimensionalConstraintInterface i64 i64 -> i64
fn AdvertisementAreaConstraints__m_getTwoDimensionContraints_1__pO__xTwoDimensionalConstraintInterface (this p_twoDimensionConstraintsInterface)
    returning i64
    let this = (jI this)
    let p_twoDimensionConstraintsInterface = (jI p_twoDimensionConstraintsInterface)
    local l_twoDimensionConstraintsInterface : i64 = p_twoDimensionConstraintsInterface
    (AdvertisementAreaConstraints__uset_twoDimensionConstraintsInterface this (deref l_twoDimensionConstraintsInterface))
    return 0:i64
# jsig AdvertisementAreaConstraints__m_getDisplayInBrowserContraints_0 i64 -> i64
fn AdvertisementAreaConstraints__m_getDisplayInBrowserContraints_0 (this)
    returning i64
    let this = (jI this)
    return (AdvertisementAreaConstraints__uget_displayInBrowserContraintsInterface this)
# jsig AdvertisementAreaConstraints__m_getTwoDimensionContraints_0 i64 -> i64
fn AdvertisementAreaConstraints__m_getTwoDimensionContraints_0 (this)
    returning i64
    let this = (jI this)
    return (AdvertisementAreaConstraints__uget_twoDimensionConstraintsInterface this)

