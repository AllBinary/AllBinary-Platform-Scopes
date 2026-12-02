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
# jpackage org.allbinary.business.user.commerce.inventory.item
# jclass BasicItemData extends Object
# jfield BasicItemData ITEM TOTAL ID NUMBER INBASKETS WEIGHT NEWORUSED SUMMARY DISTRIBUTOR IDUSEDBYDISTRIBUTOR PRODUCEDBY PRODUCTIONDATE STARTPRODUCTIONDATE DESCRIPTION KEYWORDS CATEGORY TYPE IMAGE SMALLIMAGE MEDIUMIMAGE LARGEIMAGE PRICE COMMENT CUSTOMS DOWNLOADS GROUPS OPTIONS PERMISSIONS SPECIALS
global BasicItemData__sinit = 0:i64
global BasicItemData__sv_instance = 0:i64
# jsig BasicItemData__sget_instance -> i64
fn BasicItemData__sget_instance ()
    returning i64
    (BasicItemData__clinit)
    return (deref BasicItemData__sv_instance)
# jsig BasicItemData__sset_instance i64 -> i64
fn BasicItemData__sset_instance (v)
    returning i64
    let v = (jI v)
    (BasicItemData__clinit)
    BasicItemData__sv_instance = v
    return v
# jsig BasicItemData__clinit -> i64
fn BasicItemData__clinit ()
    returning i64
    if ((deref BasicItemData__sinit) != 0:i64)
        return 0:i64
    BasicItemData__sinit = 1:i64
    (Object__clinit)
    BasicItemData__sv_instance = (BasicItemData__new_0)
    return 0:i64
# jsig BasicItemData__initFields i64 -> i64
fn BasicItemData__initFields (this)
    returning i64
    let this = (jI this)
    (BasicItemData__uset_ITEM this (jr_str "BASICITEM"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_TOTAL this (jr_str "BASICITEM_TOTAL"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_ID this (jr_str "BASICITEM_ID"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_NUMBER this (jr_str "BASICITEM_NUMBER"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_INBASKETS this (jr_str "BASICITEM_IN_BASKETS"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_WEIGHT this (jr_str "BASICITEM_WEIGHT"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_NEWORUSED this (jr_str "BASICITEM_NEW_OR_USED"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_SUMMARY this (jr_str "BASICITEM_SUMMARY"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_DISTRIBUTOR this (jr_str "BASICITEM_DISTRIBUTOR"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_IDUSEDBYDISTRIBUTOR this (jr_str "BASICITEM_IDUSEDBYDISTRIBUTOR"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_PRODUCEDBY this (jr_str "BASICITEM_PRODUCEDBY"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_PRODUCTIONDATE this (jr_str "BASICITEM_PRODUCTIONDATE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_STARTPRODUCTIONDATE this (jr_str "BASICITEM_STARTPRODUCTIONDATE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_DESCRIPTION this (jr_str "BASICITEM_DESCRIPTION"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_KEYWORDS this (jr_str "BASICITEM_KEYWORDS"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_CATEGORY this (jr_str "BASICITEM_CATEGORY"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_TYPE this (jr_str "BASICITEM_TYPE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_IMAGE this (jr_str "BASICITEM_IMG"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_SMALLIMAGE this (jr_str "BASICITEM_SMALL_IMG"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_MEDIUMIMAGE this (jr_str "BASICITEM_MEDIUM_IMG"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_LARGEIMAGE this (jr_str "BASICITEM_LARGE_IMG"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_PRICE this (jr_str "BASICITEM_PRICE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_COMMENT this (jr_str "BASICITEM_COMMENT"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_CUSTOMS this (jr_str "BASICITEM_CUSTOMS"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_DOWNLOADS this (jr_str "BASICITEM_DOWNLOADS"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_GROUPS this (jr_str "BASICITEM_GROUPS"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_OPTIONS this (jr_str "BASICITEM_OPTIONS"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_PERMISSIONS this (jr_str "BASICITEM_PERMISSIONS"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemData__uset_SPECIALS this (jr_str "BASICITEM_SPECIALS"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicItemData__init_0 i64 -> i64
fn BasicItemData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BasicItemData__initFields this)
# jsig BasicItemData__new_0 -> i64
fn BasicItemData__new_0 ()
    returning i64
    (BasicItemData__clinit)
    local this : i64 = (jnew (deref jcid_BasicItemData) (deref jsize_BasicItemData))
    (BasicItemData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicItemData__s_getInstance_0 -> i64
fn BasicItemData__s_getInstance_0 ()
    returning i64
    (BasicItemData__clinit)
    return (BasicItemData__sget_instance)

