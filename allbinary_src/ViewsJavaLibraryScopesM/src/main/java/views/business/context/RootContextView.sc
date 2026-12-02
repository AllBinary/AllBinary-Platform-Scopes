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
# jclass RootContextView extends HttpStoreComponentView implements TransformTemplateInterface
# jfield RootContextView logUtil
global RootContextView__sinit = 0:i64
# jsig RootContextView__clinit -> i64
fn RootContextView__clinit ()
    returning i64
    if ((deref RootContextView__sinit) != 0:i64)
        return 0:i64
    RootContextView__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    return 0:i64
# jsig RootContextView__initFields i64 -> i64
fn RootContextView__initFields (this)
    returning i64
    let this = (jI this)
    (RootContextView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RootContextView__init_1 i64 i64 -> i64
fn RootContextView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RootContextView__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (RootContextView__uget_logUtil this) (jr_concat (jr_str "View Name: ") (jm_getName_0 (deref l_transformInfoInterface))) this (jr_str "RootContextView()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig RootContextView__new_1 i64 -> i64
fn RootContextView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (RootContextView__clinit)
    local this : i64 = (jnew (deref jcid_RootContextView) (deref jsize_RootContextView))
    (RootContextView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RootContextView__m_view_0 i64 -> i64
fn RootContextView__m_view_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (RootContextView__uget_logUtil this) (jr_concat (jr_str "View Name: ") (jm_getName_0 (jm_getTransformInfoInterface_0 this))) this (jr_str "view()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_viewName : i64 = (jm_getName_0 this)
        if ((deref jexc) != 0:i64)
            break;
        local l_componentInterface : i64 = (jm_getInstance_3__hUSU (TransformFactory__s_getInstance_0) (RootContextView__uget_abeClientInformation this) (deref l_viewName) (jm_getTransformInfoInterface_0 this))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_view_0 (deref l_componentInterface))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (RootContextView__uget_logUtil this) (jgetf_EXCEPTION (RootContextView__uget_commonStrings this)) this (jr_str "view()") (deref l_e))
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
# jsig RootContextView__m_getName_0 i64 -> i64
fn RootContextView__m_getName_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_objectConfig : i64 = (NoTemplateTransformInfoObjectConfig__new_2 (jm_getTransformInfoInterface_0 this) (jm_toXmlDoc_0 (jm_getObjectConfigInterface_0 (jm_getTransformInfoInterface_0 this))))
        if ((deref jexc) != 0:i64)
            break;
        local l_componentsVector : i64 = (jm_getTransforms_0 (deref l_objectConfig))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_size_0 (deref l_componentsVector)) == 0:i64)))
            (jthrow (Exception__new_1 (jr_str "Template View Not Set - No Components")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jm_size_0 (deref l_componentsVector)) > 1:i64)))
            (jthrow (Exception__new_1 (jr_concat (jr_str "To Many Root Template Views: ") (jr_strOfLong (jm_size_0 (deref l_componentsVector))))))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_transformInfoInterface : i64 = (jm_get_1__hI (deref l_componentsVector) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_viewName : i64 = (jm_getName_0 (deref l_transformInfoInterface))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (RootContextView__uget_logUtil this) (jr_concat (jr_str "Root Template With View Name: ") (deref l_viewName)) this (jr_str "getName()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_viewName)))
            (jthrow (Exception__new_1 (jr_str "Template View Not Set - No View Name")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_viewName)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (RootContextView__uget_logUtil this) (jgetf_EXCEPTION (RootContextView__uget_commonStrings this)) this (jr_str "getName()") (deref l_e))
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

