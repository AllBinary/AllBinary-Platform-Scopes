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
# jpackage org.allbinary.business.advertisement.thumbnail
# jclass AdvertisementThumbnail extends Object implements AdvertisementThumbnailInterface
# jfield AdvertisementThumbnail imageFileName imageUrl constraint
global AdvertisementThumbnail__sinit = 0:i64
# jsig AdvertisementThumbnail__clinit -> i64
fn AdvertisementThumbnail__clinit ()
    returning i64
    if ((deref AdvertisementThumbnail__sinit) != 0:i64)
        return 0:i64
    AdvertisementThumbnail__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AdvertisementThumbnail__initFields i64 -> i64
fn AdvertisementThumbnail__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AdvertisementThumbnail__init_0 i64 -> i64
fn AdvertisementThumbnail__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementThumbnail__initFields this)
    return 0:i64
# jsig AdvertisementThumbnail__new_0 -> i64
fn AdvertisementThumbnail__new_0 ()
    returning i64
    (AdvertisementThumbnail__clinit)
    local this : i64 = (jnew (deref jcid_AdvertisementThumbnail) (deref jsize_AdvertisementThumbnail))
    (AdvertisementThumbnail__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdvertisementThumbnail__m_getFileName_0 i64 -> i64
fn AdvertisementThumbnail__m_getFileName_0 (this)
    returning i64
    let this = (jI this)
    return (AdvertisementThumbnail__uget_imageFileName this)
# jsig AdvertisementThumbnail__m_getUrl_0 i64 -> i64
fn AdvertisementThumbnail__m_getUrl_0 (this)
    returning i64
    let this = (jI this)
    return (AdvertisementThumbnail__uget_imageUrl this)
# jsig AdvertisementThumbnail__m_getTwoDimensionalConstraint_0 i64 -> i64
fn AdvertisementThumbnail__m_getTwoDimensionalConstraint_0 (this)
    returning i64
    let this = (jI this)
    return (AdvertisementThumbnail__uget_constraint this)

