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
# jpackage views.admin.inventory.listings
# jclass ProductListingFactory extends Object
global ProductListingFactory__sinit = 0:i64
# jsig ProductListingFactory__clinit -> i64
fn ProductListingFactory__clinit ()
    returning i64
    if ((deref ProductListingFactory__sinit) != 0:i64)
        return 0:i64
    ProductListingFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ProductListingFactory__initFields i64 -> i64
fn ProductListingFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ProductListingFactory__init_0 i64 -> i64
fn ProductListingFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProductListingFactory__initFields this)
    return 0:i64
# jsig ProductListingFactory__new_0 -> i64
fn ProductListingFactory__new_0 ()
    returning i64
    (ProductListingFactory__clinit)
    local this : i64 = (jnew (deref jcid_ProductListingFactory) (deref jsize_ProductListingFactory))
    (ProductListingFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ProductListingFactory__s_getInstance_1__pO i64 -> i64
fn ProductListingFactory__s_getInstance_1__pO (p_searchRequest)
    returning i64
    let p_searchRequest = (jI p_searchRequest)
    (ProductListingFactory__clinit)
    local l_searchRequest : i64 = p_searchRequest
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        return (ProductListing__new_1 (deref l_searchRequest))

