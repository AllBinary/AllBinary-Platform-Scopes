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
# jpackage org.allbinary.logic.visual.transform
# jclass TransformFactory extends Object
# jfield TransformFactory logUtil commonStrings
global TransformFactory__sinit = 0:i64
global TransformFactory__sv_instance = 0:i64
# jsig TransformFactory__sget_instance -> i64
fn TransformFactory__sget_instance ()
    returning i64
    (TransformFactory__clinit)
    return (deref TransformFactory__sv_instance)
# jsig TransformFactory__sset_instance i64 -> i64
fn TransformFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (TransformFactory__clinit)
    TransformFactory__sv_instance = v
    return v
# jsig TransformFactory__clinit -> i64
fn TransformFactory__clinit ()
    returning i64
    if ((deref TransformFactory__sinit) != 0:i64)
        return 0:i64
    TransformFactory__sinit = 1:i64
    (Object__clinit)
    TransformFactory__sv_instance = (TransformFactory__new_0)
    return 0:i64
# jsig TransformFactory__initFields i64 -> i64
fn TransformFactory__initFields (this)
    returning i64
    let this = (jI this)
    (TransformFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformFactory__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformFactory__s_getInstance_0 -> i64
fn TransformFactory__s_getInstance_0 ()
    returning i64
    (TransformFactory__clinit)
    return (TransformFactory__sget_instance)
# jsig TransformFactory__init_0 i64 -> i64
fn TransformFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformFactory__initFields this)
    return 0:i64
# jsig TransformFactory__new_0 -> i64
fn TransformFactory__new_0 ()
    returning i64
    (TransformFactory__clinit)
    local this : i64 = (jnew (deref jcid_TransformFactory) (deref jsize_TransformFactory))
    (TransformFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformFactory__m_getInstance_3__pOSO__xAbeClientInformationInterface_String_TransformInfoInterface i64 i64 i64 i64 -> i64
fn TransformFactory__m_getInstance_3__pOSO__xAbeClientInformationInterface_String_TransformInfoInterface (this p_abeClientInformation p_viewName p_ownerTransformInfoInterface)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_viewName = (jI p_viewName)
    let p_ownerTransformInfoInterface = (jI p_ownerTransformInfoInterface)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_viewName : i64 = p_viewName
    local l_ownerTransformInfoInterface : i64 = p_ownerTransformInfoInterface
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORY (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TransformFactory__uget_logUtil this) (jr_concat (jr_str "Creating Transform: ") (deref l_viewName)) this (jgetf_GET_INSTANCE (TransformFactory__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_ownerTransformInfoHttpInterface : i64 = (deref l_ownerTransformInfoInterface)
        local l_transformInfoEntity : i64 = (TransformInfoEntityBuilder__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_transformInfoInterface : i64 = (jm_get_3__hSUU (deref l_transformInfoEntity) (deref l_viewName) (jm_getPropertiesHashMap_0 (deref l_ownerTransformInfoHttpInterface)) (jm_getPageContext_0 (deref l_ownerTransformInfoHttpInterface)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_transformInfoInterface) == 0:i64)))
            (jthrow (Exception__new_1 (jr_concat (jr_str "No Such View In DB: ") (deref l_viewName))))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_setChild_0 (deref l_transformInfoInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_anyType : i64 = (jm_getInstance_2__hOO__xAbeClientInformationInterface_TransformInfoInterface (TransformInfoObjectFactory__s_getInstance_0) (deref l_abeClientInformation) (deref l_transformInfoInterface))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORY (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TransformFactory__uget_logUtil this) (jr_concat (jr_str "Created Transform: ") (deref l_viewName)) this (jgetf_GET_INSTANCE (TransformFactory__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_anyType)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TransformFactory__uget_logUtil this) (jgetf_EXCEPTION (TransformFactory__uget_commonStrings this)) this (jgetf_GET_INSTANCE (TransformFactory__uget_commonStrings this)) (deref l_e))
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
# jsig TransformFactory__m_getInstance_3__pOOO__xAbeClientInformationInterface_HashMap_PageContext i64 i64 i64 i64 -> i64
fn TransformFactory__m_getInstance_3__pOOO__xAbeClientInformationInterface_HashMap_PageContext (this p_abeClientInformation p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    loop ()
        local l_transformInfoData : i64 = (TransformInfoData__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORY (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TransformFactory__uget_logUtil this) (jr_concat (jr_str "Creating Transform: ") (jr_strOf (jm_get_1__hS (deref l_propertiesHashMap) (jgetf_NAME (deref l_transformInfoData))))) this (jgetf_GET_INSTANCE (TransformFactory__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_transformInfoEntity : i64 = (TransformInfoEntityBuilder__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_transformInfoInterface : i64 = (jm_get_3__hOOO__xString_HashMap_PageContext (deref l_transformInfoEntity) (jm_get_1__hS (deref l_propertiesHashMap) (jgetf_NAME (deref l_transformInfoData))) (deref l_propertiesHashMap) (deref l_pageContext))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_transformInfoInterface) != 0:i64)))
            (jm_override_1__hO__xHashMap (deref l_transformInfoInterface) (deref l_propertiesHashMap))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            l_transformInfoInterface = (TransformInfoHttpFactory__s_getInstance_2__hOO__xHashMap_PageContext (deref l_propertiesHashMap) (deref l_pageContext))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_anyType : i64 = (jm_getInstance_2__hOO__xAbeClientInformationInterface_TransformInfoInterface (TransformInfoObjectFactory__s_getInstance_0) (deref l_abeClientInformation) (deref l_transformInfoInterface))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORY (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TransformFactory__uget_logUtil this) (jr_concat (jr_str "Created Transform: ") (jr_strOf (jm_get_1__hS (deref l_propertiesHashMap) (jgetf_NAME (deref l_transformInfoData))))) this (jgetf_GET_INSTANCE (TransformFactory__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_anyType)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Failed To Get Instance: "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_get_1__hS (deref l_propertiesHashMap) (jgetf_NAME (TransformInfoData__s_getInstance_0)))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "->TransformFactory"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (TransformFactory__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_GET_INSTANCE (TransformFactory__uget_commonStrings this)) (deref l_e))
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
# jsig TransformFactory__m_getInstance_2__pOO__xAbeClientInformationInterface_TransformInfoInterface i64 i64 i64 -> i64
fn TransformFactory__m_getInstance_2__pOO__xAbeClientInformationInterface_TransformInfoInterface (this p_abeClientInformation p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORY (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TransformFactory__uget_logUtil this) (jr_concat (jr_str "Creating Transform: ") (jm_getName_0 (deref l_transformInfoInterface))) this (jr_str "getInstance(TransformInfoInterface)"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_anyType : i64 = (jm_getInstance_2__hOO__xAbeClientInformationInterface_TransformInfoInterface (TransformInfoObjectFactory__s_getInstance_0) (deref l_abeClientInformation) (deref l_transformInfoInterface))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORY (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TransformFactory__uget_logUtil this) (jr_concat (jr_str "Created Transform: ") (jm_getName_0 (deref l_transformInfoInterface))) this (jr_str "getInstance(TransformInfoInterface)"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_anyType)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TransformFactory__uget_logUtil this) (jgetf_EXCEPTION (TransformFactory__uget_commonStrings this)) this (jr_str "getInstance(TransformInfoInterface)") (deref l_e))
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

