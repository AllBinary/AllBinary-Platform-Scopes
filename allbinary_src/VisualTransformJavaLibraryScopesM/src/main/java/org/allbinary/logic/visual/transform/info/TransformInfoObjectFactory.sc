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
# jpackage org.allbinary.logic.visual.transform.info
# jclass TransformInfoObjectFactory extends Object
# jfield TransformInfoObjectFactory logUtil
global TransformInfoObjectFactory__sinit = 0:i64
global TransformInfoObjectFactory__sv_instance = 0:i64
# jsig TransformInfoObjectFactory__sget_instance -> i64
fn TransformInfoObjectFactory__sget_instance ()
    returning i64
    (TransformInfoObjectFactory__clinit)
    return (deref TransformInfoObjectFactory__sv_instance)
# jsig TransformInfoObjectFactory__sset_instance i64 -> i64
fn TransformInfoObjectFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (TransformInfoObjectFactory__clinit)
    TransformInfoObjectFactory__sv_instance = v
    return v
# jsig TransformInfoObjectFactory__clinit -> i64
fn TransformInfoObjectFactory__clinit ()
    returning i64
    if ((deref TransformInfoObjectFactory__sinit) != 0:i64)
        return 0:i64
    TransformInfoObjectFactory__sinit = 1:i64
    (Object__clinit)
    TransformInfoObjectFactory__sv_instance = (TransformInfoObjectFactory__new_0)
    return 0:i64
# jsig TransformInfoObjectFactory__initFields i64 -> i64
fn TransformInfoObjectFactory__initFields (this)
    returning i64
    let this = (jI this)
    (TransformInfoObjectFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoObjectFactory__s_getInstance_0 -> i64
fn TransformInfoObjectFactory__s_getInstance_0 ()
    returning i64
    (TransformInfoObjectFactory__clinit)
    return (TransformInfoObjectFactory__sget_instance)
# jsig TransformInfoObjectFactory__init_0 i64 -> i64
fn TransformInfoObjectFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoObjectFactory__initFields this)
    return 0:i64
# jsig TransformInfoObjectFactory__new_0 -> i64
fn TransformInfoObjectFactory__new_0 ()
    returning i64
    (TransformInfoObjectFactory__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoObjectFactory) (deref jsize_TransformInfoObjectFactory))
    (TransformInfoObjectFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoObjectFactory__m_getInstance_2__pOO__xAbeClientInformationInterface_TransformInfoInterface i64 i64 i64 -> i64
fn TransformInfoObjectFactory__m_getInstance_2__pOO__xAbeClientInformationInterface_TransformInfoInterface (this p_abeClientInformation p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORY (LogConfigTypeFactory__s_getInstance_0))))
            local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (TransformInfoObjectFactory__uget_logUtil this) (jr_concat (jr_str "Creating View: ") (jm_getName_0 (deref l_transformInfoInterface))) this (jgetf_GET_INSTANCE (deref l_commonStrings)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_params : i64 = (jr_newArray 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_classes : i64 = (jr_newArray 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_classes) 0:i64 (jr_str "TransformInfoInterface"))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_params) 0:i64 (deref l_transformInfoInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_anyType : i64 = (jm_getInstance_4__hOSAA__xAbeClientInformationInterface_String_ClassA_AnyA (AbeFactory__s_getInstance_0) (deref l_abeClientInformation) (jm_getObjectFile_0 (deref l_transformInfoInterface)) (deref l_classes) (deref l_params))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_anyType) == 0:i64)))
            if (jt (jb ((deref l_transformInfoInterface) != 0:i64)))
                local l_stringBuffer : i64 = (StringMaker__new_0)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0ANo Such View Name: "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_transformInfoInterface)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0ANo Such View Object: "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jm_getObjectFile_0 (deref l_transformInfoInterface)))
                if ((deref jexc) != 0:i64)
                    break;
                (jthrow (Exception__new_1 (jm_toString_0 (deref l_stringBuffer))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                (jthrow (Exception__new_1 (jr_str "No Such View Object since transformInfo is null")))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        return (deref l_anyType)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_LicensingException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed To Get Instance: ")
        if (jt (jb ((deref l_transformInfoInterface) != 0:i64)))
            l_error = (jr_concat (deref l_error) (jm_getName_0 (deref l_transformInfoInterface)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
            local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (TransformInfoObjectFactory__uget_logUtil this) (deref l_error) this (jgetf_GET_INSTANCE (deref l_commonStrings)) (deref l_e))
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
            local l_error : i64 = (jr_str "Failed To Get Instance: ")
            if (jt (jb ((deref l_transformInfoInterface) != 0:i64)))
                l_error = (jr_concat (deref l_error) (jm_getName_0 (deref l_transformInfoInterface)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERFACTORYERROR (LogConfigTypeFactory__s_getInstance_0))))
                local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_put_4__hSOSU (TransformInfoObjectFactory__uget_logUtil this) (deref l_error) this (jgetf_GET_INSTANCE (deref l_commonStrings)) (deref l_e))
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

