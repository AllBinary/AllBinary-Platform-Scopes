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
# jpackage org.allbinary.business.advertisement.image
# jclass AdvertisementImage extends Object implements AdvertisementImageInterface
# jfield AdvertisementImage imageFileName imageUrl constraint
global AdvertisementImage__sinit = 0:i64
# jsig AdvertisementImage__clinit -> i64
fn AdvertisementImage__clinit ()
    returning i64
    if ((deref AdvertisementImage__sinit) != 0:i64)
        return 0:i64
    AdvertisementImage__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AdvertisementImage__initFields i64 -> i64
fn AdvertisementImage__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AdvertisementImage__init_0 i64 -> i64
fn AdvertisementImage__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementImage__initFields this)
    return 0:i64
# jsig AdvertisementImage__new_0 -> i64
fn AdvertisementImage__new_0 ()
    returning i64
    (AdvertisementImage__clinit)
    local this : i64 = (jnew (deref jcid_AdvertisementImage) (deref jsize_AdvertisementImage))
    (AdvertisementImage__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdvertisementImage__m_getFileName_0 i64 -> i64
fn AdvertisementImage__m_getFileName_0 (this)
    returning i64
    let this = (jI this)
    return (AdvertisementImage__uget_imageFileName this)
# jsig AdvertisementImage__m_getUrl_0 i64 -> i64
fn AdvertisementImage__m_getUrl_0 (this)
    returning i64
    let this = (jI this)
    return (AdvertisementImage__uget_imageUrl this)
# jsig AdvertisementImage__m_getTwoDimensionalConstraint_0 i64 -> i64
fn AdvertisementImage__m_getTwoDimensionalConstraint_0 (this)
    returning i64
    let this = (jI this)
    return (AdvertisementImage__uget_constraint this)

