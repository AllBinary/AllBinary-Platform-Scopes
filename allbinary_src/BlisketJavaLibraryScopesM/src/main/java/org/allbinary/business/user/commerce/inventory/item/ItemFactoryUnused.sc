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
# jclass ItemFactoryUnused extends Object
global ItemFactoryUnused__sinit = 0:i64
# jsig ItemFactoryUnused__clinit -> i64
fn ItemFactoryUnused__clinit ()
    returning i64
    if ((deref ItemFactoryUnused__sinit) != 0:i64)
        return 0:i64
    ItemFactoryUnused__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ItemFactoryUnused__initFields i64 -> i64
fn ItemFactoryUnused__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ItemFactoryUnused__init_0 i64 -> i64
fn ItemFactoryUnused__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ItemFactoryUnused__initFields this)
    return 0:i64
# jsig ItemFactoryUnused__new_0 -> i64
fn ItemFactoryUnused__new_0 ()
    returning i64
    (ItemFactoryUnused__clinit)
    local this : i64 = (jnew (deref jcid_ItemFactoryUnused) (deref jsize_ItemFactoryUnused))
    (ItemFactoryUnused__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ItemFactoryUnused__s_getInstance_1__pO__xHashMap i64 -> i64
fn ItemFactoryUnused__s_getInstance_1__pO__xHashMap (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (ItemFactoryUnused__clinit)
    local l_hashMap : i64 = p_hashMap
    return (Item__new_1 (deref l_hashMap))
# jsig ItemFactoryUnused__s_getInstance_1__pO__xHttpServletRequest i64 -> i64
fn ItemFactoryUnused__s_getInstance_1__pO__xHttpServletRequest (p_request)
    returning i64
    let p_request = (jI p_request)
    (ItemFactoryUnused__clinit)
    local l_request : i64 = p_request
    return (Item__new_1 (jm_toHashMap_0 (RequestParams__new_1 (deref l_request))))

