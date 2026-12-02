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
# jpackage org.allbinary.business.advertisement.search.category
# jclass BasicAdvertisementCategory extends Object implements AdvertisementCategoryInterface
# jfield BasicAdvertisementCategory categoryId
global BasicAdvertisementCategory__sinit = 0:i64
# jsig BasicAdvertisementCategory__clinit -> i64
fn BasicAdvertisementCategory__clinit ()
    returning i64
    if ((deref BasicAdvertisementCategory__sinit) != 0:i64)
        return 0:i64
    BasicAdvertisementCategory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicAdvertisementCategory__initFields i64 -> i64
fn BasicAdvertisementCategory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicAdvertisementCategory__init_1 i64 i64 -> i64
fn BasicAdvertisementCategory__init_1 (this p_categoryId)
    returning i64
    let this = (jI this)
    let p_categoryId = (jI p_categoryId)
    local l_categoryId : i64 = p_categoryId
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicAdvertisementCategory__initFields this)
    (BasicAdvertisementCategory__uset_categoryId this (deref l_categoryId))
    return 0:i64
# jsig BasicAdvertisementCategory__new_1 i64 -> i64
fn BasicAdvertisementCategory__new_1 (p_categoryId)
    returning i64
    let p_categoryId = (jI p_categoryId)
    (BasicAdvertisementCategory__clinit)
    local this : i64 = (jnew (deref jcid_BasicAdvertisementCategory) (deref jsize_BasicAdvertisementCategory))
    (BasicAdvertisementCategory__init_1 (deref this) p_categoryId)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicAdvertisementCategory__m_toString_0 i64 -> i64
fn BasicAdvertisementCategory__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (BasicAdvertisementCategory__uget_categoryId this)

