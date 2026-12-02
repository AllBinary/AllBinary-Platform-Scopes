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
# jpackage views.business.context.modules.storefront.customizer.generic.page
# jclass PageView extends HttpStoreComponentView
# jfield PageView logUtil
global PageView__sinit = 0:i64
# jsig PageView__clinit -> i64
fn PageView__clinit ()
    returning i64
    if ((deref PageView__sinit) != 0:i64)
        return 0:i64
    PageView__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    return 0:i64
# jsig PageView__initFields i64 -> i64
fn PageView__initFields (this)
    returning i64
    let this = (jI this)
    (PageView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PageView__init_1 i64 i64 -> i64
fn PageView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PageView__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (PageView__uget_logUtil this) (jr_concat (jr_str "View Name: ") (jm_getName_0 (deref l_transformInfoInterface))) this (jgetf_CONSTRUCTOR (PageView__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig PageView__new_1 i64 -> i64
fn PageView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (PageView__clinit)
    local this : i64 = (jnew (deref jcid_PageView) (deref jsize_PageView))
    (PageView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PageView__m_view_0 i64 -> i64
fn PageView__m_view_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (HttpStoreComponentView__m_view_0 this)

