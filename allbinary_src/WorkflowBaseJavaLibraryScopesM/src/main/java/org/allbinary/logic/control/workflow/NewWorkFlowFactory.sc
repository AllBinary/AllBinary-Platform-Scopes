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
# jpackage org.allbinary.logic.control.workflow
# jclass NewWorkFlowFactory extends Object
# jfield NewWorkFlowFactory logUtil
global NewWorkFlowFactory__sinit = 0:i64
global NewWorkFlowFactory__sv_instance = 0:i64
# jsig NewWorkFlowFactory__sget_instance -> i64
fn NewWorkFlowFactory__sget_instance ()
    returning i64
    (NewWorkFlowFactory__clinit)
    return (deref NewWorkFlowFactory__sv_instance)
# jsig NewWorkFlowFactory__sset_instance i64 -> i64
fn NewWorkFlowFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (NewWorkFlowFactory__clinit)
    NewWorkFlowFactory__sv_instance = v
    return v
# jsig NewWorkFlowFactory__clinit -> i64
fn NewWorkFlowFactory__clinit ()
    returning i64
    if ((deref NewWorkFlowFactory__sinit) != 0:i64)
        return 0:i64
    NewWorkFlowFactory__sinit = 1:i64
    (Object__clinit)
    NewWorkFlowFactory__sv_instance = (NewWorkFlowFactory__new_0)
    return 0:i64
# jsig NewWorkFlowFactory__initFields i64 -> i64
fn NewWorkFlowFactory__initFields (this)
    returning i64
    let this = (jI this)
    (NewWorkFlowFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NewWorkFlowFactory__s_getInstance_0 -> i64
fn NewWorkFlowFactory__s_getInstance_0 ()
    returning i64
    (NewWorkFlowFactory__clinit)
    return (NewWorkFlowFactory__sget_instance)
# jsig NewWorkFlowFactory__init_0 i64 -> i64
fn NewWorkFlowFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NewWorkFlowFactory__initFields this)
    return 0:i64
# jsig NewWorkFlowFactory__new_0 -> i64
fn NewWorkFlowFactory__new_0 ()
    returning i64
    (NewWorkFlowFactory__clinit)
    local this : i64 = (jnew (deref jcid_NewWorkFlowFactory) (deref jsize_NewWorkFlowFactory))
    (NewWorkFlowFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NewWorkFlowFactory__m_getInstance_3__pOOO__xAbeClientInformationInterface_HashMap_PageContext i64 i64 i64 i64 -> i64
fn NewWorkFlowFactory__m_getInstance_3__pOOO__xAbeClientInformationInterface_HashMap_PageContext (this p_abeClientInformation p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    loop ()
        local l_className : i64 = (jm_get_1__hS (deref l_hashMap) (DynamicObjectData__sget_NAME))
        if ((deref jexc) != 0:i64)
            break;
        local l_params : i64 = (jr_newArray 2:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_classes : i64 = (jr_newArray 2:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_classes) 0:i64 (jr_classNameOf (deref l_hashMap)))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_classes) 1:i64 (jm_getClass_2__hOS__xAbeClientInformationInterface_String (AbeFactory__s_getInstance_0) (deref l_abeClientInformation) (jr_str "javax.servlet.jsp.PageContext")))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_params) 0:i64 (deref l_hashMap))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_params) 1:i64 (deref l_pageContext))
        if ((deref jexc) != 0:i64)
            break;
        local l_anyType : i64 = (jm_getInstance_4__hOSAA__xAbeClientInformationInterface_String_ClassA_AnyA (AbeFactory__s_getInstance_0) (deref l_abeClientInformation) (deref l_className) (deref l_classes) (deref l_params))
        if ((deref jexc) != 0:i64)
            break;
        return (WorkFlowWrapper__new_1 (deref l_anyType))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (NewWorkFlowFactory__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "getInstance(HashMap)") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
                local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_put_4__hSOSU (NewWorkFlowFactory__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "getInstance(HashMap)") (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            (jthrow (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NewWorkFlowFactory__m_getInstance_2__pOS__xAbeClientInformationInterface_String i64 i64 i64 -> i64
fn NewWorkFlowFactory__m_getInstance_2__pOS__xAbeClientInformationInterface_String (this p_abeClientInformation p_className)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_className = (jI p_className)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_className : i64 = p_className
    loop ()
        local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((deref l_className) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (deref l_className) (jgetf_EMPTY_STRING (deref l_stringUtil))) != 0:i64))))))
            local l_anyType : i64 = (jm_getInstance_4__hOSNN (AbeFactory__s_getInstance_0) (deref l_abeClientInformation) (deref l_className) 0:i64 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            return (WorkFlowWrapper__new_1 (deref l_anyType))
        else
            (jthrow (Exception__new_1 (jr_str "No WorkFlow ClassName")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (NewWorkFlowFactory__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_GET_INSTANCE (deref l_commonStrings)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
                local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_put_4__hSOSU (NewWorkFlowFactory__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_GET_INSTANCE (deref l_commonStrings)) (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            (jthrow (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

