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
# jpackage views.admin.storefront
# jclass StoreFrontComponent extends HttpStoreComponentView
# jfield StoreFrontComponent logUtil newStoreFrontInterface
global StoreFrontComponent__sinit = 0:i64
# jsig StoreFrontComponent__clinit -> i64
fn StoreFrontComponent__clinit ()
    returning i64
    if ((deref StoreFrontComponent__sinit) != 0:i64)
        return 0:i64
    StoreFrontComponent__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    return 0:i64
# jsig StoreFrontComponent__initFields i64 -> i64
fn StoreFrontComponent__initFields (this)
    returning i64
    let this = (jI this)
    (StoreFrontComponent__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontComponent__init_1 i64 i64 -> i64
fn StoreFrontComponent__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontComponent__initFields this)
    (StoreFrontComponent__uset_newStoreFrontInterface this (StoreFront__new_1 (jm_getRequest_0 (jm_getPageContext_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getName_0 (StoreFrontComponent__uget_newStoreFrontInterface this)) == 0:i64)))
        (jm_setName_1__hS (StoreFrontComponent__uget_newStoreFrontInterface this) (jm_getStoreName_0 (jm_getWeblisketSession_0 this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig StoreFrontComponent__new_1 i64 -> i64
fn StoreFrontComponent__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (StoreFrontComponent__clinit)
    local this : i64 = (jnew (deref jcid_StoreFrontComponent) (deref jsize_StoreFrontComponent))
    (StoreFrontComponent__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreFrontComponent__m_view_0 i64 -> i64
fn StoreFrontComponent__m_view_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (HttpStoreComponentView__m_view_0 this)

