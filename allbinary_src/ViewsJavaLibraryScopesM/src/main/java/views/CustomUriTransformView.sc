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
# jclass CustomUriTransformView extends Object implements TransformInterface
# jfield CustomUriTransformView logUtil commonStrings abeClientInformation transformInfoInterface transformDocumentInterface NO_TYPE
global CustomUriTransformView__sinit = 0:i64
# jsig CustomUriTransformView__clinit -> i64
fn CustomUriTransformView__clinit ()
    returning i64
    if ((deref CustomUriTransformView__sinit) != 0:i64)
        return 0:i64
    CustomUriTransformView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CustomUriTransformView__initFields i64 -> i64
fn CustomUriTransformView__initFields (this)
    returning i64
    let this = (jI this)
    (CustomUriTransformView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomUriTransformView__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomUriTransformView__uset_abeClientInformation this (ServiceClientInformationInterfaceFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomUriTransformView__uset_NO_TYPE this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomUriTransformView__init_1 i64 i64 -> i64
fn CustomUriTransformView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomUriTransformView__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (CustomUriTransformView__uget_logUtil this) (jr_concat (jr_str "View Name: ") (jm_getName_0 (deref l_transformInfoInterface))) this (jgetf_CONSTRUCTOR (CustomUriTransformView__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setTransformInfoInterface_1__hO__xTransformInfoInterface this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTransformDocumentInterface_1__hU this (TransformDocumentFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomUriTransformView__new_1 i64 -> i64
fn CustomUriTransformView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (CustomUriTransformView__clinit)
    local this : i64 = (jnew (deref jcid_CustomUriTransformView) (deref jsize_CustomUriTransformView))
    (CustomUriTransformView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CustomUriTransformView__m_getTypeId_0 i64 -> i64
fn CustomUriTransformView__m_getTypeId_0 (this)
    returning i64
    let this = (jI this)
    return (CustomUriTransformView__uget_NO_TYPE this)
# jsig CustomUriTransformView__m_getTransformInfoInterface_0 i64 -> i64
fn CustomUriTransformView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (CustomUriTransformView__uget_transformInfoInterface this)
# jsig CustomUriTransformView__m_setTransformInfoInterface_1__pO__xTransformInfoInterface i64 i64 -> i64
fn CustomUriTransformView__m_setTransformInfoInterface_1__pO__xTransformInfoInterface (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (CustomUriTransformView__uset_transformInfoInterface this (deref l_transformInfoInterface))
    return 0:i64
# jsig CustomUriTransformView__m_getTransformDocumentInterface_0 i64 -> i64
fn CustomUriTransformView__m_getTransformDocumentInterface_0 (this)
    returning i64
    let this = (jI this)
    return (CustomUriTransformView__uget_transformDocumentInterface this)
# jsig CustomUriTransformView__m_setTransformDocumentInterface_1__pO__xTransformDocumentInterface i64 i64 -> i64
fn CustomUriTransformView__m_setTransformDocumentInterface_1__pO__xTransformDocumentInterface (this p_transformDocumentInterface)
    returning i64
    let this = (jI this)
    let p_transformDocumentInterface = (jI p_transformDocumentInterface)
    local l_transformDocumentInterface : i64 = p_transformDocumentInterface
    (CustomUriTransformView__uset_transformDocumentInterface this (deref l_transformDocumentInterface))
    return 0:i64
# jsig CustomUriTransformView__m_toXmlDoc_0 i64 -> i64
fn CustomUriTransformView__m_toXmlDoc_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getDoc_0 (CustomUriTransformView__uget_transformDocumentInterface this))
# jsig CustomUriTransformView__m_getDoc_0 i64 -> i64
fn CustomUriTransformView__m_getDoc_0 (this)
    returning i64
    let this = (jI this)
    local l_document : i64 = (jm_getDataDocument_0 (jm_getTransformInfoInterface_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_dataNode : i64 = (jm_importNode_2__hUZ (jm_getDoc_0 (jm_getTransformDocumentInterface_0 this)) (jm_getFirstChild_0 (deref l_document)) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_dataNode) != 0:i64)))
        (jm_appendChild_1__hO__xNode (jm_getBaseNode_0 (jm_getTransformDocumentInterface_0 this)) (deref l_dataNode))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (jm_getDoc_0 (jm_getTransformDocumentInterface_0 this))
# jsig CustomUriTransformView__m_view_0 i64 -> i64
fn CustomUriTransformView__m_view_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (XmlDocumentHelper__s_toString_1__hO (jm_getDoc_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_translate_1__hS (TransformInfoCustomUriTransformer__new_2 (CustomUriTransformView__uget_abeClientInformation this) (jm_getTransformInfoInterface_0 this)) (deref l_success))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CustomUriTransformView__uget_logUtil this) (jgetf_EXCEPTION (CustomUriTransformView__uget_commonStrings this)) this (jr_str "view()") (deref l_e))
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

