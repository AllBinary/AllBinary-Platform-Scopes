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
# jpackage org.allbinary.business.advertisement.product
# jclass AdvertisementProduct extends Object implements AdvertisementProductInterface
# jfield AdvertisementProduct type link number constraint
global AdvertisementProduct__sinit = 0:i64
# jsig AdvertisementProduct__clinit -> i64
fn AdvertisementProduct__clinit ()
    returning i64
    if ((deref AdvertisementProduct__sinit) != 0:i64)
        return 0:i64
    AdvertisementProduct__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AdvertisementProduct__initFields i64 -> i64
fn AdvertisementProduct__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AdvertisementProduct__init_0 i64 -> i64
fn AdvertisementProduct__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvertisementProduct__initFields this)
    return 0:i64
# jsig AdvertisementProduct__new_0 -> i64
fn AdvertisementProduct__new_0 ()
    returning i64
    (AdvertisementProduct__clinit)
    local this : i64 = (jnew (deref jcid_AdvertisementProduct) (deref jsize_AdvertisementProduct))
    (AdvertisementProduct__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdvertisementProduct__m_getType_0 i64 -> i64
fn AdvertisementProduct__m_getType_0 (this)
    returning i64
    let this = (jI this)
    return (AdvertisementProduct__uget_type this)
# jsig AdvertisementProduct__m_getLink_0 i64 -> i64
fn AdvertisementProduct__m_getLink_0 (this)
    returning i64
    let this = (jI this)
    return (AdvertisementProduct__uget_link this)
# jsig AdvertisementProduct__m_getNumber_0 i64 -> i64
fn AdvertisementProduct__m_getNumber_0 (this)
    returning i64
    let this = (jI this)
    return (AdvertisementProduct__uget_number this)
# jsig AdvertisementProduct__m_getTwoDimensionalConstraint_0 i64 -> i64
fn AdvertisementProduct__m_getTwoDimensionalConstraint_0 (this)
    returning i64
    let this = (jI this)
    return (AdvertisementProduct__uget_constraint this)

