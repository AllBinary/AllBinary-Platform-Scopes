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
# jclass DbWorkFlowFactory extends Object
# jfield DbWorkFlowFactory logUtil
global DbWorkFlowFactory__sinit = 0:i64
global DbWorkFlowFactory__sv_instance = 0:i64
# jsig DbWorkFlowFactory__sget_instance -> i64
fn DbWorkFlowFactory__sget_instance ()
    returning i64
    (DbWorkFlowFactory__clinit)
    return (deref DbWorkFlowFactory__sv_instance)
# jsig DbWorkFlowFactory__sset_instance i64 -> i64
fn DbWorkFlowFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (DbWorkFlowFactory__clinit)
    DbWorkFlowFactory__sv_instance = v
    return v
# jsig DbWorkFlowFactory__clinit -> i64
fn DbWorkFlowFactory__clinit ()
    returning i64
    if ((deref DbWorkFlowFactory__sinit) != 0:i64)
        return 0:i64
    DbWorkFlowFactory__sinit = 1:i64
    (Object__clinit)
    DbWorkFlowFactory__sv_instance = (DbWorkFlowFactory__new_0)
    return 0:i64
# jsig DbWorkFlowFactory__initFields i64 -> i64
fn DbWorkFlowFactory__initFields (this)
    returning i64
    let this = (jI this)
    (DbWorkFlowFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DbWorkFlowFactory__s_getInstance_0 -> i64
fn DbWorkFlowFactory__s_getInstance_0 ()
    returning i64
    (DbWorkFlowFactory__clinit)
    return (DbWorkFlowFactory__sget_instance)
# jsig DbWorkFlowFactory__init_0 i64 -> i64
fn DbWorkFlowFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DbWorkFlowFactory__initFields this)
    return 0:i64
# jsig DbWorkFlowFactory__new_0 -> i64
fn DbWorkFlowFactory__new_0 ()
    returning i64
    (DbWorkFlowFactory__clinit)
    local this : i64 = (jnew (deref jcid_DbWorkFlowFactory) (deref jsize_DbWorkFlowFactory))
    (DbWorkFlowFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DbWorkFlowFactory__m_getInstance_2__pOO__xAbeClientInformationInterface_HashMap i64 i64 i64 -> i64
fn DbWorkFlowFactory__m_getInstance_2__pOO__xAbeClientInformationInterface_HashMap (this p_abeClientInformation p_hashMap)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_hashMap = (jI p_hashMap)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_hashMap : i64 = p_hashMap
    loop ()
        local l_className : i64 = (jm_get_1__hS (deref l_hashMap) (DynamicObjectData__sget_NAME))
        if ((deref jexc) != 0:i64)
            break;
        local l_params : i64 = (jr_newArray 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_classes : i64 = (jr_newArray 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_classes) 0:i64 (jr_classNameOf (deref l_hashMap)))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_params) 0:i64 (deref l_hashMap))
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
            (jm_put_4__hSOSU (DbWorkFlowFactory__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "getInstance(HashMap)") (deref l_e))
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
                (jm_put_4__hSOSU (DbWorkFlowFactory__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "getInstance(HashMap)") (deref l_e))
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

