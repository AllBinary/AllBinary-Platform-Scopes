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
# jpackage views.business.context
# jclass OverrideObjectConfigRootContextView extends HttpStoreComponentView
# jfield OverrideObjectConfigRootContextView logUtil
global OverrideObjectConfigRootContextView__sinit = 0:i64
# jsig OverrideObjectConfigRootContextView__clinit -> i64
fn OverrideObjectConfigRootContextView__clinit ()
    returning i64
    if ((deref OverrideObjectConfigRootContextView__sinit) != 0:i64)
        return 0:i64
    OverrideObjectConfigRootContextView__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    return 0:i64
# jsig OverrideObjectConfigRootContextView__initFields i64 -> i64
fn OverrideObjectConfigRootContextView__initFields (this)
    returning i64
    let this = (jI this)
    (OverrideObjectConfigRootContextView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OverrideObjectConfigRootContextView__init_1 i64 i64 -> i64
fn OverrideObjectConfigRootContextView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OverrideObjectConfigRootContextView__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (OverrideObjectConfigRootContextView__uget_logUtil this) (jr_concat (jr_str "View Name: ") (jm_getName_0 (deref l_transformInfoInterface))) this (jr_str "OverrideObjectRootContextView()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig OverrideObjectConfigRootContextView__new_1 i64 -> i64
fn OverrideObjectConfigRootContextView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (OverrideObjectConfigRootContextView__clinit)
    local this : i64 = (jnew (deref jcid_OverrideObjectConfigRootContextView) (deref jsize_OverrideObjectConfigRootContextView))
    (OverrideObjectConfigRootContextView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OverrideObjectConfigRootContextView__m_view_0 i64 -> i64
fn OverrideObjectConfigRootContextView__m_view_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (OverrideObjectConfigRootContextView__uget_logUtil this) (jr_concat (jr_str "View Name: ") (jm_getName_0 (jm_getTransformInfoInterface_0 this))) this (jr_str "view()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_rootTransformInfoInterface : i64 = (TransformInfoHttp__new_1 (jm_getTransformInfoInterface_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_getStoreName_0 (jm_getTransformInfoInterface_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_nameStart : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_indexOf_1__hS (jm_getName_0 (jm_getTransformInfoInterface_0 this)) (GeneratorTransformInfoData__sget_NAME)) > 0:i64)))
            (jm_setName_1__hS (deref l_rootTransformInfoInterface) (jr_concat (deref l_nameStart) (GeneratorTransformInfoData__sget_NAME)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb ((jm_indexOf_1__hS (jm_getName_0 (jm_getTransformInfoInterface_0 this)) (RootTransformInfoData__sget_NAME)) > 0:i64)))
                (jm_setName_1__hS (deref l_rootTransformInfoInterface) (jr_concat (deref l_nameStart) (RootTransformInfoData__sget_NAME)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                (jthrow (Exception__new_1 (jr_str "Override Currently Not Supported")))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        local l_overrideObjectConfigDocument : i64 = (jm_toXmlDoc_0 (jm_getObjectConfigInterface_0 (jm_getTransformInfoInterface_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (OverrideObjectConfigRootContextView__uget_logUtil this) (jr_concat (jr_str "Retrieved OverrideObjectConfig: ") (XmlDocumentHelper__s_toString_1__hO__xDocument (deref l_overrideObjectConfigDocument))) this (jr_str "view()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_transformFactory : i64 = (TransformFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_rootComponentInterface : i64 = (jm_getInstance_3__hUSO (deref l_transformFactory) (OverrideObjectConfigRootContextView__uget_abeClientInformation this) (jm_getName_0 (deref l_rootTransformInfoInterface)) (deref l_rootTransformInfoInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_transformTemplateInterface : i64 = (deref l_rootComponentInterface)
        local l_componentInterface : i64 = (jm_getInstance_3__hUSU (deref l_transformFactory) (OverrideObjectConfigRootContextView__uget_abeClientInformation this) (jm_getName_0 (deref l_transformTemplateInterface)) (jm_getTransformInfoInterface_0 (deref l_rootComponentInterface)))
        if ((deref jexc) != 0:i64)
            break;
        local l_transformInfoObjectConfigInterface : i64 = (jm_getInstance_3__hUUO (TransformInfoObjectConfigAndManipulatorFactory__s_getInstance_0) (OverrideObjectConfigRootContextView__uget_abeClientInformation this) (jm_getTransformInfoInterface_0 (deref l_componentInterface)) (deref l_overrideObjectConfigDocument))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setObjectConfigInterface_1__hO__xTransformInfoObjectConfigInterface (jm_getTransformInfoInterface_0 (deref l_componentInterface)) (deref l_transformInfoObjectConfigInterface))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (OverrideObjectConfigRootContextView__uget_logUtil this) (jr_concat (jr_str "Set OverrideObjectConfig: ") (jm_toString_0 (jm_getObjectConfigInterface_0 (jm_getTransformInfoInterface_0 (deref l_componentInterface))))) this (jr_str "view()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (jm_view_0 (deref l_componentInterface))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (OverrideObjectConfigRootContextView__uget_logUtil this) (jgetf_EXCEPTION (OverrideObjectConfigRootContextView__uget_commonStrings this)) this (jr_str "view()") (deref l_e))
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

