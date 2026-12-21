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
# jpackage views.admin.storefront.statistics
# jclass StoreFrontStatisticsComponent extends HttpStoreComponentView
# jfield StoreFrontStatisticsComponent logUtil newStoreFrontInterface domNodeInterface
global StoreFrontStatisticsComponent__sinit = 0:i64
# jsig StoreFrontStatisticsComponent__clinit -> i64
fn StoreFrontStatisticsComponent__clinit ()
    returning i64
    if ((deref StoreFrontStatisticsComponent__sinit) != 0:i64)
        return 0:i64
    StoreFrontStatisticsComponent__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    return 0:i64
# jsig StoreFrontStatisticsComponent__initFields i64 -> i64
fn StoreFrontStatisticsComponent__initFields (this)
    returning i64
    let this = (jI this)
    (StoreFrontStatisticsComponent__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontStatisticsComponent__init_1 i64 i64 -> i64
fn StoreFrontStatisticsComponent__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontStatisticsComponent__initFields this)
    (StoreFrontStatisticsComponent__uset_newStoreFrontInterface this (StoreFrontFactory__s_getInstance_1__hS (jm_getStoreName_0 (deref l_transformInfoInterface))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontStatisticsComponent__uset_domNodeInterface this (RealTimeStoreFrontStatisticsView__new_2 (RealTimeStoreFrontStatistics__new_1 (StoreFrontStatisticsComponent__uget_newStoreFrontInterface this)) (jm_getRole_0 (jm_getWeblisketSession_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontStatisticsComponent__new_1 i64 -> i64
fn StoreFrontStatisticsComponent__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (StoreFrontStatisticsComponent__clinit)
    local this : i64 = (jnew (deref jcid_StoreFrontStatisticsComponent) (deref jsize_StoreFrontStatisticsComponent))
    (StoreFrontStatisticsComponent__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreFrontStatisticsComponent__m_addDomNodeInterfaces_0 i64 -> i64
fn StoreFrontStatisticsComponent__m_addDomNodeInterfaces_0 (this)
    returning i64
    let this = (jI this)
    (jm_addDomNodeInterface_1__hO__xDomNodeInterface this (StoreFrontStatisticsComponent__uget_domNodeInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontStatisticsComponent__m_view_0 i64 -> i64
fn StoreFrontStatisticsComponent__m_view_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_addDomNodeInterfaces_0 this)
        if ((deref jexc) != 0:i64)
            break;
        return (HttpStoreComponentView__m_view_0 this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StoreFrontStatisticsComponent__uget_logUtil this) (jgetf_EXCEPTION (StoreFrontStatisticsComponent__uget_commonStrings this)) this (jr_str "view()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

