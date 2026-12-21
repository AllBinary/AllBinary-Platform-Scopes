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
# jpackage views.admin.customizers
# jclass CustomizersView extends HttpStoreComponentView implements DomNodeInterface
# jfield CustomizersView logUtil commonStrings customizersVector
global CustomizersView__sinit = 0:i64
# jsig CustomizersView__clinit -> i64
fn CustomizersView__clinit ()
    returning i64
    if ((deref CustomizersView__sinit) != 0:i64)
        return 0:i64
    CustomizersView__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    return 0:i64
# jsig CustomizersView__initFields i64 -> i64
fn CustomizersView__initFields (this)
    returning i64
    let this = (jI this)
    (CustomizersView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomizersView__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomizersView__init_1 i64 i64 -> i64
fn CustomizersView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomizersView__initFields this)
    (CustomizersView__uset_customizersVector this (jm_getNames_1__hS (TransformInfoEntityBuilder__s_getInstance_0) (jm_getStoreName_0 (jm_getWeblisketSession_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomizersView__new_1 i64 -> i64
fn CustomizersView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (CustomizersView__clinit)
    local this : i64 = (jnew (deref jcid_CustomizersView) (deref jsize_CustomizersView))
    (CustomizersView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CustomizersView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn CustomizersView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    loop ()
        local l_node : i64 = (jm_createElement_1__hS (deref l_document) (TransformTemplateCustomizersData__sget_NAME))
        if ((deref jexc) != 0:i64)
            break;
        local l_unsortedCustomizerViewVector : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 (CustomizersView__uget_customizersVector this))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N74451 : bool = true
        loop ()
            if (not (deref jfirst_N74451))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N74451 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_viewName : i64 = (jm_get_1__hI (CustomizersView__uget_customizersVector this) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jm_indexOf_1__hS (deref l_viewName) (CustomizerTransformInfoData__sget_NAME)) > 0:i64))) and (jt (jb ((jm_indexOf_1__hS (deref l_viewName) (GLOBALS2__sget_EDIT)) > 0:i64)))))) and (jt (jb ((jm_indexOf_1__hS (deref l_viewName) (jgetf_VIEWNAMEKEY (BodyData__s_getInstance_0))) > 0:i64)))))) and (jt (jb ((jm_indexOf_1__hS (deref l_viewName) (jgetf_VIEWNAMEKEY (TitleData__s_getInstance_0))) > 0:i64))))))
                (jm_add_1__hS (deref l_unsortedCustomizerViewVector) (deref l_viewName))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        local l_objectArray : i64 = (jm_toArray_0 (deref l_unsortedCustomizerViewVector))
        if ((deref jexc) != 0:i64)
            break;
        (Arrays__s_sort_2__hAO__xAnyA_StringComparator (deref l_objectArray) (StringComparator__new_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N74973 : bool = true
        loop ()
            if (not (deref jfirst_N74973))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N74973 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_objectArray))))))
                break;
            local l_viewName : i64 = (jr_aget (deref l_objectArray) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_viewNameNode : i64 = (ModDomHelper__s_createNameValueNodes_4__hOSSS__xDocument_String_String_String (deref l_document) (TransformTemplateCustomizerData__sget_NAME) (deref l_viewName) (jm_getPageNameHack_2__hSS (TransformTemplateCustomizerUtil__s_getInstance_0) (deref l_viewName) (jm_getStoreName_0 (jm_getWeblisketSession_0 this))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendChild_1__hO__xNode (deref l_node) (deref l_viewNameNode))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_node)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_XSLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CustomizersView__uget_logUtil this) (jgetf_FAILURE (CustomizersView__uget_commonStrings this)) this (jr_str "toXmlNode") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomizersView__m_addDomNodeInterfaces_0 i64 -> i64
fn CustomizersView__m_addDomNodeInterfaces_0 (this)
    returning i64
    let this = (jI this)
    (jm_addDomNodeInterface_1__hO__xDomNodeInterface this this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomizersView__m_view_0 i64 -> i64
fn CustomizersView__m_view_0 (this)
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
            (jm_put_4__hSOSU (CustomizersView__uget_logUtil this) (jgetf_EXCEPTION (CustomizersView__uget_commonStrings this)) this (jr_str "view()") (deref l_e))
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

