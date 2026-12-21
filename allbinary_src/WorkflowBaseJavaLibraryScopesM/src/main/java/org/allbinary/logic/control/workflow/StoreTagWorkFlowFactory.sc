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
# jclass StoreTagWorkFlowFactory extends Object
# jfield StoreTagWorkFlowFactory logUtil
global StoreTagWorkFlowFactory__sinit = 0:i64
global StoreTagWorkFlowFactory__sv_instance = 0:i64
# jsig StoreTagWorkFlowFactory__sget_instance -> i64
fn StoreTagWorkFlowFactory__sget_instance ()
    returning i64
    (StoreTagWorkFlowFactory__clinit)
    return (deref StoreTagWorkFlowFactory__sv_instance)
# jsig StoreTagWorkFlowFactory__sset_instance i64 -> i64
fn StoreTagWorkFlowFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (StoreTagWorkFlowFactory__clinit)
    StoreTagWorkFlowFactory__sv_instance = v
    return v
# jsig StoreTagWorkFlowFactory__clinit -> i64
fn StoreTagWorkFlowFactory__clinit ()
    returning i64
    if ((deref StoreTagWorkFlowFactory__sinit) != 0:i64)
        return 0:i64
    StoreTagWorkFlowFactory__sinit = 1:i64
    (Object__clinit)
    StoreTagWorkFlowFactory__sv_instance = (StoreTagWorkFlowFactory__new_0)
    return 0:i64
# jsig StoreTagWorkFlowFactory__initFields i64 -> i64
fn StoreTagWorkFlowFactory__initFields (this)
    returning i64
    let this = (jI this)
    (StoreTagWorkFlowFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreTagWorkFlowFactory__s_getInstance_0 -> i64
fn StoreTagWorkFlowFactory__s_getInstance_0 ()
    returning i64
    (StoreTagWorkFlowFactory__clinit)
    return (StoreTagWorkFlowFactory__sget_instance)
# jsig StoreTagWorkFlowFactory__init_0 i64 -> i64
fn StoreTagWorkFlowFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreTagWorkFlowFactory__initFields this)
    return 0:i64
# jsig StoreTagWorkFlowFactory__new_0 -> i64
fn StoreTagWorkFlowFactory__new_0 ()
    returning i64
    (StoreTagWorkFlowFactory__clinit)
    local this : i64 = (jnew (deref jcid_StoreTagWorkFlowFactory) (deref jsize_StoreTagWorkFlowFactory))
    (StoreTagWorkFlowFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreTagWorkFlowFactory__m_getInstance_3__pOOO__xAbeClientInformationInterface_HashMap_PageContext i64 i64 i64 i64 -> i64
fn StoreTagWorkFlowFactory__m_getInstance_3__pOOO__xAbeClientInformationInterface_HashMap_PageContext (this p_abeClientInformation p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    loop ()
        local l_workFlowClassName : i64 = (jm_get_1__hS (deref l_propertiesHashMap) (DynamicObjectData__sget_NAME))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORY (LogConfigTypeFactory__s_getInstance_0))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Creating WorkFlow: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_workFlowClassName))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "->"))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_classNameOf (StoreTagWorkFlowFactory__sget_instance)))
            if ((deref jexc) != 0:i64)
                break;
            local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (StoreTagWorkFlowFactory__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_GET_INSTANCE (deref l_commonStrings)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_params : i64 = (jr_newArray 2:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_classes : i64 = (jr_newArray 2:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_classes) 0:i64 (jr_classNameOf (deref l_propertiesHashMap)))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_classes) 1:i64 (jm_getClass_2__hOS__xAbeClientInformationInterface_String (AbeFactory__s_getInstance_0) (deref l_abeClientInformation) (jr_str "javax.servlet.jsp.PageContext")))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_params) 0:i64 (deref l_propertiesHashMap))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_params) 1:i64 (deref l_pageContext))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_getInstance_4__hOSAA__xAbeClientInformationInterface_String_ClassA_AnyA (AbeFactory__s_getInstance_0) (deref l_abeClientInformation) (deref l_workFlowClassName) (deref l_classes) (deref l_params))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            local l_workFlowClassName : i64 = (jm_get_1__hS (deref l_propertiesHashMap) (DynamicObjectData__sget_NAME))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Error Creating WorkFlow: "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (deref l_workFlowClassName))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "->"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_classNameOf (StoreTagWorkFlowFactory__sget_instance)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (StoreTagWorkFlowFactory__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_GET_INSTANCE (deref l_commonStrings)) (deref l_e))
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
                local l_workFlowClassName : i64 = (jm_get_1__hS (deref l_propertiesHashMap) (DynamicObjectData__sget_NAME))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                local l_stringBuffer : i64 = (StringMaker__new_0)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "Error Creating WorkFlow: "))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (deref l_workFlowClassName))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "->"))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jr_classNameOf (StoreTagWorkFlowFactory__sget_instance)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_put_4__hSOSU (StoreTagWorkFlowFactory__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_GET_INSTANCE (deref l_commonStrings)) (deref l_e))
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

