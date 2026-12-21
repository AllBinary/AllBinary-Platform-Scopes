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
# jpackage views.business.context.modules.storefront.customizer.includes.meta
# jclass MetaView extends HttpStoreComponentView implements DomNodeInterface
# jfield MetaView logUtil metasValidation
global MetaView__sinit = 0:i64
# jsig MetaView__clinit -> i64
fn MetaView__clinit ()
    returning i64
    if ((deref MetaView__sinit) != 0:i64)
        return 0:i64
    MetaView__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    return 0:i64
# jsig MetaView__initFields i64 -> i64
fn MetaView__initFields (this)
    returning i64
    let this = (jI this)
    (MetaView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MetaView__init_1 i64 i64 -> i64
fn MetaView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MetaView__initFields this)
    (MetaView__uset_metasValidation this (MetasValidation__new_1 (jm_getStoreName_0 (jm_getWeblisketSession_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MetaView__new_1 i64 -> i64
fn MetaView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (MetaView__clinit)
    local this : i64 = (jnew (deref jcid_MetaView) (deref jsize_MetaView))
    (MetaView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MetaView__m_addDomNodeInterfaces_0 i64 -> i64
fn MetaView__m_addDomNodeInterfaces_0 (this)
    returning i64
    let this = (jI this)
    (jm_addDomNodeInterface_1__hO__xDomNodeInterface this (MetaView__uget_metasValidation this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MetaView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn MetaView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    loop ()
        return (jm_toXmlNode_1__hO__xDocument (MetaView__uget_metasValidation this) (deref l_document))
# jsig MetaView__m_view_0 i64 -> i64
fn MetaView__m_view_0 (this)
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
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (MetaView__uget_logUtil this) (jgetf_EXCEPTION (MetaView__uget_commonStrings this)) this (jr_str "view()") (deref l_e))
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

