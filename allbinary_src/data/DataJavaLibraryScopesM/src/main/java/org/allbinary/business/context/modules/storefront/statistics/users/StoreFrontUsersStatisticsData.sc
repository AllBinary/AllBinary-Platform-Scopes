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
# jpackage org.allbinary.business.context.modules.storefront.statistics.users
# jclass StoreFrontUsersStatisticsData extends Object
# jfield StoreFrontUsersStatisticsData NAME NUMBEROFUSERS
global StoreFrontUsersStatisticsData__sinit = 0:i64
global StoreFrontUsersStatisticsData__sv_instance = 0:i64
# jsig StoreFrontUsersStatisticsData__sget_instance -> i64
fn StoreFrontUsersStatisticsData__sget_instance ()
    returning i64
    (StoreFrontUsersStatisticsData__clinit)
    return (deref StoreFrontUsersStatisticsData__sv_instance)
# jsig StoreFrontUsersStatisticsData__sset_instance i64 -> i64
fn StoreFrontUsersStatisticsData__sset_instance (v)
    returning i64
    let v = (jI v)
    (StoreFrontUsersStatisticsData__clinit)
    StoreFrontUsersStatisticsData__sv_instance = v
    return v
# jsig StoreFrontUsersStatisticsData__clinit -> i64
fn StoreFrontUsersStatisticsData__clinit ()
    returning i64
    if ((deref StoreFrontUsersStatisticsData__sinit) != 0:i64)
        return 0:i64
    StoreFrontUsersStatisticsData__sinit = 1:i64
    (Object__clinit)
    StoreFrontUsersStatisticsData__sv_instance = (StoreFrontUsersStatisticsData__new_0)
    return 0:i64
# jsig StoreFrontUsersStatisticsData__initFields i64 -> i64
fn StoreFrontUsersStatisticsData__initFields (this)
    returning i64
    let this = (jI this)
    (StoreFrontUsersStatisticsData__uset_NAME this (jr_str "STOREFRONT_USERS_STATISTICS_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontUsersStatisticsData__uset_NUMBEROFUSERS this (jr_str "STOREFRONT_USERS_STATISTICS_NUMBER_OF_USERS"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontUsersStatisticsData__init_0 i64 -> i64
fn StoreFrontUsersStatisticsData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontUsersStatisticsData__initFields this)
    return 0:i64
# jsig StoreFrontUsersStatisticsData__new_0 -> i64
fn StoreFrontUsersStatisticsData__new_0 ()
    returning i64
    (StoreFrontUsersStatisticsData__clinit)
    local this : i64 = (jnew (deref jcid_StoreFrontUsersStatisticsData) (deref jsize_StoreFrontUsersStatisticsData))
    (StoreFrontUsersStatisticsData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreFrontUsersStatisticsData__s_getInstance_0 -> i64
fn StoreFrontUsersStatisticsData__s_getInstance_0 ()
    returning i64
    (StoreFrontUsersStatisticsData__clinit)
    return (StoreFrontUsersStatisticsData__sget_instance)

