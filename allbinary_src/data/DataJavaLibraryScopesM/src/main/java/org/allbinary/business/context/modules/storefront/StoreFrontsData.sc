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
# jpackage org.allbinary.business.context.modules.storefront
# jclass StoreFrontsData extends Object
# jfield StoreFrontsData TYPE RETAIL SUBSCRIPTION AUCTION NEWS BLOG FORUM
global StoreFrontsData__sinit = 0:i64
global StoreFrontsData__sv_instance = 0:i64
# jsig StoreFrontsData__sget_instance -> i64
fn StoreFrontsData__sget_instance ()
    returning i64
    (StoreFrontsData__clinit)
    return (deref StoreFrontsData__sv_instance)
# jsig StoreFrontsData__sset_instance i64 -> i64
fn StoreFrontsData__sset_instance (v)
    returning i64
    let v = (jI v)
    (StoreFrontsData__clinit)
    StoreFrontsData__sv_instance = v
    return v
# jsig StoreFrontsData__clinit -> i64
fn StoreFrontsData__clinit ()
    returning i64
    if ((deref StoreFrontsData__sinit) != 0:i64)
        return 0:i64
    StoreFrontsData__sinit = 1:i64
    (Object__clinit)
    StoreFrontsData__sv_instance = (StoreFrontsData__new_0)
    return 0:i64
# jsig StoreFrontsData__initFields i64 -> i64
fn StoreFrontsData__initFields (this)
    returning i64
    let this = (jI this)
    (StoreFrontsData__uset_TYPE this (jr_str "STOREFRONTS_TYPE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontsData__uset_RETAIL this (jr_str "STOREFRONTS_RETAIL"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontsData__uset_SUBSCRIPTION this (jr_str "STOREFRONTS_SUBSCRIPTION"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontsData__uset_AUCTION this (jr_str "STOREFRONTS_AUCTION"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontsData__uset_NEWS this (jr_str "STOREFRONTS_NEWS"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontsData__uset_BLOG this (jr_str "STOREFRONTS_BLOG"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontsData__uset_FORUM this (jr_str "STOREFRONTS_FORUM"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontsData__init_0 i64 -> i64
fn StoreFrontsData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (StoreFrontsData__initFields this)
# jsig StoreFrontsData__new_0 -> i64
fn StoreFrontsData__new_0 ()
    returning i64
    (StoreFrontsData__clinit)
    local this : i64 = (jnew (deref jcid_StoreFrontsData) (deref jsize_StoreFrontsData))
    (StoreFrontsData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreFrontsData__s_getInstance_0 -> i64
fn StoreFrontsData__s_getInstance_0 ()
    returning i64
    (StoreFrontsData__clinit)
    return (StoreFrontsData__sget_instance)

