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
# jpackage views.business.context.modules.storefront.customizer
# jclass CustomizerUtil extends Object
# jfield CustomizerUtil logUtil
global CustomizerUtil__sinit = 0:i64
global CustomizerUtil__sv_instance = 0:i64
# jsig CustomizerUtil__sget_instance -> i64
fn CustomizerUtil__sget_instance ()
    returning i64
    (CustomizerUtil__clinit)
    return (deref CustomizerUtil__sv_instance)
# jsig CustomizerUtil__sset_instance i64 -> i64
fn CustomizerUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (CustomizerUtil__clinit)
    CustomizerUtil__sv_instance = v
    return v
# jsig CustomizerUtil__clinit -> i64
fn CustomizerUtil__clinit ()
    returning i64
    if ((deref CustomizerUtil__sinit) != 0:i64)
        return 0:i64
    CustomizerUtil__sinit = 1:i64
    (Object__clinit)
    CustomizerUtil__sv_instance = (CustomizerUtil__new_0)
    return 0:i64
# jsig CustomizerUtil__initFields i64 -> i64
fn CustomizerUtil__initFields (this)
    returning i64
    let this = (jI this)
    (CustomizerUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomizerUtil__s_getInstance_0 -> i64
fn CustomizerUtil__s_getInstance_0 ()
    returning i64
    (CustomizerUtil__clinit)
    return (CustomizerUtil__sget_instance)
# jsig CustomizerUtil__init_0 i64 -> i64
fn CustomizerUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomizerUtil__initFields this)
    return 0:i64
# jsig CustomizerUtil__new_0 -> i64
fn CustomizerUtil__new_0 ()
    returning i64
    (CustomizerUtil__clinit)
    local this : i64 = (jnew (deref jcid_CustomizerUtil) (deref jsize_CustomizerUtil))
    (CustomizerUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CustomizerUtil__m_getTransformInfoInterfaceToCustomize_2__pOO__xTransformInfoInterface_TransformInfoInterface i64 i64 i64 -> i64
fn CustomizerUtil__m_getTransformInfoInterfaceToCustomize_2__pOO__xTransformInfoInterface_TransformInfoInterface (this p_customizerTransformInfoInterface p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_customizerTransformInfoInterface = (jI p_customizerTransformInfoInterface)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_customizerTransformInfoInterface : i64 = p_customizerTransformInfoInterface
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (CustomizerUtil__uget_logUtil this) (jr_concat (jr_str "View Name: ") (jm_getName_0 (deref l_customizerTransformInfoInterface))) this (jr_str "getTransformInfoInterfaceToCustomize()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_transformInfoEntityInterface : i64 = (TransformInfoEntityBuilder__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_viewName : i64 = (jm_getName_0 (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_httpTransformInfoInterface : i64 = (deref l_customizerTransformInfoInterface)
    local l_customizedTransformInfoInterface : i64 = (jm_get_3__hSUU (deref l_transformInfoEntityInterface) (deref l_viewName) (jm_getPropertiesHashMap_0 (deref l_httpTransformInfoInterface)) (jm_getPageContext_0 (deref l_httpTransformInfoInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_customizedTransformInfoInterface)
# jsig CustomizerUtil__m_getTransformInfoObjectConfigComponentNodesToCustomize_2__pOO__xTransformInfoInterface_TransformInfoInterface i64 i64 i64 -> i64
fn CustomizerUtil__m_getTransformInfoObjectConfigComponentNodesToCustomize_2__pOO__xTransformInfoInterface_TransformInfoInterface (this p_customizerTransformInfoInterface p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_customizerTransformInfoInterface = (jI p_customizerTransformInfoInterface)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_customizerTransformInfoInterface : i64 = p_customizerTransformInfoInterface
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (CustomizerUtil__uget_logUtil this) (jr_concat (jr_str "View Name: ") (jm_getName_0 (deref l_customizerTransformInfoInterface))) this (jr_str "getTransformInfoObjectConfigComponentNodesToCustomize()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_transformInfoEntityInterface : i64 = (TransformInfoEntityBuilder__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_viewName : i64 = (jm_getName_0 (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_httpTransformInfoInterface : i64 = (deref l_customizerTransformInfoInterface)
    local l_customizedTransformInfoInterface : i64 = (jm_get_3__hSUU (deref l_transformInfoEntityInterface) (deref l_viewName) (jm_getPropertiesHashMap_0 (deref l_httpTransformInfoInterface)) (jm_getPageContext_0 (deref l_httpTransformInfoInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getTransformInfoObjectConfigComponentNodes_1__hO__xTransformInfoInterface this (deref l_customizedTransformInfoInterface))
# jsig CustomizerUtil__m_getTransformInfoObjectConfigComponentNodes_1__pO__xTransformInfoInterface i64 i64 -> i64
fn CustomizerUtil__m_getTransformInfoObjectConfigComponentNodes_1__pO__xTransformInfoInterface (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (CustomizerUtil__uget_logUtil this) (jr_concat (jr_str "View Name: ") (jm_getName_0 (deref l_transformInfoInterface))) this (jr_str "getTransformInfoObjectConfigComponentNodes()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_transformInfoObjectConfigInterface : i64 = (jm_getObjectConfigInterface_0 (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getTransforms_0 (deref l_transformInfoObjectConfigInterface))
# jsig CustomizerUtil__m_getTransformInfoObjectConfigGroupComponentNodes_1__pO__xTransformInfoInterface i64 i64 -> i64
fn CustomizerUtil__m_getTransformInfoObjectConfigGroupComponentNodes_1__pO__xTransformInfoInterface (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (CustomizerUtil__uget_logUtil this) (jr_concat (jr_str "View Name: ") (jm_getName_0 (deref l_transformInfoInterface))) this (jr_str "getTransformInfoObjectConfigComponentNodes()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_transformInfoObjectConfigInterface : i64 = (jm_getObjectConfigInterface_0 (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getGroupTransforms_0 (deref l_transformInfoObjectConfigInterface))
# jsig CustomizerUtil__m_insert_2__pOO__xTransformInfoInterface_DomNodeInterface i64 i64 i64 -> i64
fn CustomizerUtil__m_insert_2__pOO__xTransformInfoInterface_DomNodeInterface (this p_transformInfoInterface p_domNodeInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_domNodeInterface = (jI p_domNodeInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_domNodeInterface : i64 = p_domNodeInterface
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (CustomizerUtil__uget_logUtil this) (jr_concat (jr_str "View Name: ") (jm_getName_0 (deref l_transformInfoInterface))) this (jr_str "insert()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_transformInfoEntityInterface : i64 = (TransformInfoEntityBuilder__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_allViewsToBeModified : i64 = (jm_getTransformInfoObjectConfigGroupComponentNodes_1__hO__xTransformInfoInterface this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_document : i64 = (DomDocumentHelper__s_create_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_document) (jm_toXmlNode_1__hO__xDocument (deref l_domNodeInterface) (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_documentString : i64 = (XmlDocumentHelper__s_toString_1__hO__xDocument (deref l_document))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Total Views For Modification: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (deref l_allViewsToBeModified)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " New Xml/Data: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (deref l_documentString))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (CustomizerUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "insert()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setData_1__hS (deref l_transformInfoInterface) (deref l_documentString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_allViewsToBeModified))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N76681 : bool = true
    loop ()
        if (not (deref jfirst_N76681))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N76681 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_transformInfo : i64 = (jm_get_1__hI (deref l_allViewsToBeModified) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_viewNameOfViewToBeModified : i64 = (jm_getName_0 (deref l_transformInfo))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_transformInfoInterface)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " is modifying view: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_viewNameOfViewToBeModified))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (CustomizerUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "insert()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_httpTransformInfoInterface : i64 = (deref l_transformInfoInterface)
        local l_specifiedTransformInfoInterface : i64 = (jm_get_3__hSUU (deref l_transformInfoEntityInterface) (deref l_viewNameOfViewToBeModified) (jm_getPropertiesHashMap_0 (deref l_httpTransformInfoInterface)) (jm_getPageContext_0 (deref l_httpTransformInfoInterface)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_specifiedTransformInfoInterface) == 0:i64)))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_transformInfoInterface)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " is unable to add data to view: "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (deref l_viewNameOfViewToBeModified))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " since it does not exist"))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (CustomizerUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "insert()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        else
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (CustomizerUtil__uget_logUtil this) (jr_concat (jr_concat (jm_getName_0 (deref l_transformInfoInterface)) (jr_str " is adding data to view: ")) (deref l_viewNameOfViewToBeModified)) this (jr_str "insert()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (deref l_viewNameOfViewToBeModified))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " is changing data in "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jm_getDataFilePath_0 (deref l_specifiedTransformInfoInterface))))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " to the following data:\x0A"))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (deref l_documentString))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (CustomizerUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "insert()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            (jm_write_2__hOS__xTransformInfoInterface_String this (deref l_specifiedTransformInfoInterface) (deref l_documentString))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomizerUtil__m_write_2__pOS__xTransformInfoInterface_String i64 i64 i64 -> i64
fn CustomizerUtil__m_write_2__pOS__xTransformInfoInterface_String (this p_specifiedTransformInfoInterface p_documentString)
    returning i64
    let this = (jI this)
    let p_specifiedTransformInfoInterface = (jI p_specifiedTransformInfoInterface)
    let p_documentString = (jI p_documentString)
    local l_specifiedTransformInfoInterface : i64 = p_specifiedTransformInfoInterface
    local l_documentString : i64 = p_documentString
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (CustomizerUtil__uget_logUtil this) (jr_concat (jr_str "View Name: ") (jm_getName_0 (deref l_specifiedTransformInfoInterface))) this (jr_str "write()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_transformInfoEntityInterface : i64 = (TransformInfoEntityBuilder__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setData_1__hS (deref l_specifiedTransformInfoInterface) (deref l_documentString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_1__hU (deref l_transformInfoEntityInterface) (jm_toHashMap_0 (deref l_specifiedTransformInfoInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomizerUtil__m_getViewDataForComponentsInObjectConfig_1__pO__xTransformInfoInterface i64 i64 -> i64
fn CustomizerUtil__m_getViewDataForComponentsInObjectConfig_1__pO__xTransformInfoInterface (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (CustomizerUtil__uget_logUtil this) (jr_concat (jr_str "View Name: ") (jm_getName_0 (deref l_transformInfoInterface))) this (jr_str "getViewDataForComponentsInObjectConfig()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_transformInfoObjectConfigInterface : i64 = (jm_getObjectConfigInterface_0 (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_allViewsToBeModified : i64 = (jm_getGroupTransforms_0 (deref l_transformInfoObjectConfigInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_transformInfoEntityInterface : i64 = (TransformInfoEntityBuilder__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_allViewsToBeModified))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N78738 : bool = true
    loop ()
        if (not (deref jfirst_N78738))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N78738 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_nextTransformInfoInterface : i64 = (jm_get_1__hI (deref l_allViewsToBeModified) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_viewNameOfViewToBeModified : i64 = (jm_getName_0 (deref l_nextTransformInfoInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_httpTransformInfoInterface : i64 = (deref l_transformInfoInterface)
        local l_specifiedTransformInfoInterface : i64 = (jm_get_3__hSUU (deref l_transformInfoEntityInterface) (deref l_viewNameOfViewToBeModified) (jm_getPropertiesHashMap_0 (deref l_httpTransformInfoInterface)) (jm_getPageContext_0 (deref l_httpTransformInfoInterface)))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_getDataDocument_0 (deref l_specifiedTransformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jthrow (Exception__new_1 (jr_str "No Components Specified in ObjectConfig")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

