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
# jpackage views
# jclass HttpComponentView extends TransformInfoHttpComposite implements TransformInterface
# jfield HttpComponentView logUtil abeClientInformation domNodeInterfaceVector transformDocumentInterface NO_TYPE
global HttpComponentView__sinit = 0:i64
# jsig HttpComponentView__clinit -> i64
fn HttpComponentView__clinit ()
    returning i64
    if ((deref HttpComponentView__sinit) != 0:i64)
        return 0:i64
    HttpComponentView__sinit = 1:i64
    (TransformInfoHttpComposite__clinit)
    return 0:i64
# jsig HttpComponentView__initFields i64 -> i64
fn HttpComponentView__initFields (this)
    returning i64
    let this = (jI this)
    (HttpComponentView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HttpComponentView__uset_abeClientInformation this (ServiceClientInformationInterfaceFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HttpComponentView__uset_NO_TYPE this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HttpComponentView__init_1 i64 i64 -> i64
fn HttpComponentView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (TransformInfoHttpComposite__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HttpComponentView__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (HttpComponentView__uget_logUtil this) (jr_concat (jr_str "View Name: ") (jm_getName_0 (deref l_transformInfoInterface))) this (jgetf_CONSTRUCTOR (HttpComponentView__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (HttpComponentView__uset_domNodeInterfaceVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTransformDocumentInterface_1__hU this (TransformHttpRequestDocumentFactory__s_getInstance_2__hUU (jm_getPageContext_0 this) (jm_getWeblisketSession_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HttpComponentView__new_1 i64 -> i64
fn HttpComponentView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (HttpComponentView__clinit)
    local this : i64 = (jnew (deref jcid_HttpComponentView) (deref jsize_HttpComponentView))
    (HttpComponentView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HttpComponentView__m_getTypeId_0 i64 -> i64
fn HttpComponentView__m_getTypeId_0 (this)
    returning i64
    let this = (jI this)
    return (HttpComponentView__uget_NO_TYPE this)
# jsig HttpComponentView__m_getTransformDocumentInterface_0 i64 -> i64
fn HttpComponentView__m_getTransformDocumentInterface_0 (this)
    returning i64
    let this = (jI this)
    return (HttpComponentView__uget_transformDocumentInterface this)
# jsig HttpComponentView__m_setTransformDocumentInterface_1__pO__xTransformDocumentInterface i64 i64 -> i64
fn HttpComponentView__m_setTransformDocumentInterface_1__pO__xTransformDocumentInterface (this p_transformDocumentInterface)
    returning i64
    let this = (jI this)
    let p_transformDocumentInterface = (jI p_transformDocumentInterface)
    local l_transformDocumentInterface : i64 = p_transformDocumentInterface
    (HttpComponentView__uset_transformDocumentInterface this (deref l_transformDocumentInterface))
    return 0:i64
# jsig HttpComponentView__m_addDomNodeInterface_1__pO__xDomNodeInterface i64 i64 -> i64
fn HttpComponentView__m_addDomNodeInterface_1__pO__xDomNodeInterface (this p_domNodeInterface)
    returning i64
    let this = (jI this)
    let p_domNodeInterface = (jI p_domNodeInterface)
    local l_domNodeInterface : i64 = p_domNodeInterface
    (jm_add_1__hO__xDomNodeInterface (HttpComponentView__uget_domNodeInterfaceVector this) (deref l_domNodeInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HttpComponentView__m_toXmlDoc_0 i64 -> i64
fn HttpComponentView__m_toXmlDoc_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_size : i64 = (jm_size_0 (HttpComponentView__uget_domNodeInterfaceVector this))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N73569 : bool = true
        loop ()
            if (not (deref jfirst_N73569))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N73569 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_domNodeInterface : i64 = (jm_get_1__hI (HttpComponentView__uget_domNodeInterfaceVector this) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendChild_1__hU (jm_getBaseNode_0 (HttpComponentView__uget_transformDocumentInterface this)) (jm_toXmlNode_1__hU (deref l_domNodeInterface) (jm_getDoc_0 (HttpComponentView__uget_transformDocumentInterface this))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        return (jm_getDoc_0 (jm_getTransformDocumentInterface_0 this))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (HttpComponentView__uget_logUtil this) (jgetf_EXCEPTION (HttpComponentView__uget_commonStrings this)) this (jr_str "toXmlDoc()") (deref l_e))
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
# jsig HttpComponentView__m_getDoc_0 i64 -> i64
fn HttpComponentView__m_getDoc_0 (this)
    returning i64
    let this = (jI this)
    local l_document : i64 = (jm_getDataDocument_0 (jm_getTransformInfoInterface_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_node : i64 = (DomNodeHelper__s_getFirstChildElement_1__hO__xDocument (deref l_document))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_node) != 0:i64)))
        local l_dataNode : i64 = (jm_importNode_2__hOZ__xNode_boolean (jm_getDoc_0 (jm_getTransformDocumentInterface_0 this)) (deref l_node) 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_dataNode) != 0:i64)))
            (jm_appendChild_1__hO__xNode (jm_getBaseNode_0 (jm_getTransformDocumentInterface_0 this)) (deref l_dataNode))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return (jm_getDoc_0 (jm_getTransformDocumentInterface_0 this))
# jsig HttpComponentView__m_view_0 i64 -> i64
fn HttpComponentView__m_view_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_toXmlDoc_0 this)
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (XmlDocumentHelper__s_toString_1__hO (jm_getDoc_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_translate_1__hS (BasicTransformer__new_2 (HttpComponentView__uget_abeClientInformation this) (jm_getTransformInfoInterface_0 this)) (deref l_success))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (HttpComponentView__uget_logUtil this) (jgetf_EXCEPTION (HttpComponentView__uget_commonStrings this)) this (jr_str "view()") (deref l_e))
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
# jsig HttpComponentView__m_getTransformInfoInterface_0 i64 -> i64
fn HttpComponentView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (TransformInfoHttpComposite__m_getTransformInfoInterface_0 this)

