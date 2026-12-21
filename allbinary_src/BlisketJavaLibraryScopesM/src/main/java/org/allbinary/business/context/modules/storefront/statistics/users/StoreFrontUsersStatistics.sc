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
# jclass StoreFrontUsersStatistics extends Object implements StoreFrontUsersStatisticsInterface
# jfield StoreFrontUsersStatistics totalNumberOfUsers totalUsersByRoleHashMap
global StoreFrontUsersStatistics__sinit = 0:i64
# jsig StoreFrontUsersStatistics__clinit -> i64
fn StoreFrontUsersStatistics__clinit ()
    returning i64
    if ((deref StoreFrontUsersStatistics__sinit) != 0:i64)
        return 0:i64
    StoreFrontUsersStatistics__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig StoreFrontUsersStatistics__initFields i64 -> i64
fn StoreFrontUsersStatistics__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StoreFrontUsersStatistics__init_1 i64 i64 -> i64
fn StoreFrontUsersStatistics__init_1 (this p_storeFrontInterface)
    returning i64
    let this = (jI this)
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    local l_storeFrontInterface : i64 = p_storeFrontInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontUsersStatistics__initFields this)
    (StoreFrontUsersStatistics__uset_totalUsersByRoleHashMap this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_userEntityInterface : i64 = (UserEntityFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_userVector : i64 = (jm_getCustomers_0 (deref l_userEntityInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontUsersStatistics__uset_totalNumberOfUsers this (Long__new_1 (jm_size_0 (deref l_userVector))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_userVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70131 : bool = true
    loop ()
        if (not (deref jfirst_N70131))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70131 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_userInterface : i64 = (jm_get_1__hI (deref l_userVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_nextUserRole : i64 = (jm_getRole_0 (deref l_userInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_currentNumberOfUsersForRole : i64 = (jm_getNewTotal_1__hO__xUserRole this (deref l_nextUserRole))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hOO__xUserRole_Long (StoreFrontUsersStatistics__uget_totalUsersByRoleHashMap this) (deref l_nextUserRole) (deref l_currentNumberOfUsersForRole))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontUsersStatistics__new_1 i64 -> i64
fn StoreFrontUsersStatistics__new_1 (p_storeFrontInterface)
    returning i64
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    (StoreFrontUsersStatistics__clinit)
    local this : i64 = (jnew (deref jcid_StoreFrontUsersStatistics) (deref jsize_StoreFrontUsersStatistics))
    (StoreFrontUsersStatistics__init_1 (deref this) p_storeFrontInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreFrontUsersStatistics__m_getNewTotal_1__pO__xUserRole i64 i64 -> i64
fn StoreFrontUsersStatistics__m_getNewTotal_1__pO__xUserRole (this p_userRole)
    returning i64
    let this = (jI this)
    let p_userRole = (jI p_userRole)
    local l_userRole : i64 = p_userRole
    local l_numberOfUsersForRoleLong : i64 = (jm_get_1__hO__xUserRole (StoreFrontUsersStatistics__uget_totalUsersByRoleHashMap this) (deref l_userRole))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_numberOfUsersForRoleLong) == 0:i64)))
        l_numberOfUsersForRoleLong = (Long__new_1 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (Long__new_1 (jladd (jm_longValue_0 (deref l_numberOfUsersForRoleLong)) 1:i64))
# jsig StoreFrontUsersStatistics__m_getNumberOfUsers_0 i64 -> i64
fn StoreFrontUsersStatistics__m_getNumberOfUsers_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFrontUsersStatistics__uget_totalNumberOfUsers this)
# jsig StoreFrontUsersStatistics__m_getNumberOfUsersByRole_1__pS i64 i64 -> i64
fn StoreFrontUsersStatistics__m_getNumberOfUsersByRole_1__pS (this p_role)
    returning i64
    let this = (jI this)
    let p_role = (jI p_role)
    local l_role : i64 = p_role
    local l_totalForRole : i64 = (jm_get_1__hS (StoreFrontUsersStatistics__uget_totalUsersByRoleHashMap this) (deref l_role))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_totalForRole)
# jsig StoreFrontUsersStatistics__m_toHashMap_0 i64 -> i64
fn StoreFrontUsersStatistics__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_NUMBEROFUSERS (StoreFrontUsersStatisticsData__s_getInstance_0)) (jm_toString_0 (jm_getNumberOfUsers_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_setOfUserRoles : i64 = (jm_keySet_0 (StoreFrontUsersStatistics__uget_totalUsersByRoleHashMap this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nextUserRole : i64 = 0:i64
    local l_userRoleArray : i64 = (jm_toArray_0 (deref l_setOfUserRoles))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_userRoleArray))
    local l_index : i64 = 0:i64
    local jfirst_N71151 : bool = true
    loop ()
        if (not (deref jfirst_N71151))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71151 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_nextUserRole = (jr_aget (deref l_userRoleArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_totalForRole : i64 = (jm_get_1__hO__xUserRole (StoreFrontUsersStatistics__uget_totalUsersByRoleHashMap this) (deref l_nextUserRole))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_hashMap) (jm_toString_0 (deref l_nextUserRole)) (jm_toString_0 (deref l_totalForRole)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig StoreFrontUsersStatistics__m_toVector_0 i64 -> i64
fn StoreFrontUsersStatistics__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StoreFrontUsersStatistics__m_getKey_0 i64 -> i64
fn StoreFrontUsersStatistics__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

