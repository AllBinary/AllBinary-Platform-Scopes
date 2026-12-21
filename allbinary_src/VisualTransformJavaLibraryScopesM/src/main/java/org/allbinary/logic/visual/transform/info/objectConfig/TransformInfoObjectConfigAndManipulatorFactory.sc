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
# jpackage org.allbinary.logic.visual.transform.info.objectConfig
# jclass TransformInfoObjectConfigAndManipulatorFactory extends TransformInfoObjectConfigAndManipulatorFactoryBase
# jfield TransformInfoObjectConfigAndManipulatorFactory logUtil
global TransformInfoObjectConfigAndManipulatorFactory__sinit = 0:i64
global TransformInfoObjectConfigAndManipulatorFactory__sv_instance = 0:i64
# jsig TransformInfoObjectConfigAndManipulatorFactory__sget_instance -> i64
fn TransformInfoObjectConfigAndManipulatorFactory__sget_instance ()
    returning i64
    (TransformInfoObjectConfigAndManipulatorFactory__clinit)
    return (deref TransformInfoObjectConfigAndManipulatorFactory__sv_instance)
# jsig TransformInfoObjectConfigAndManipulatorFactory__sset_instance i64 -> i64
fn TransformInfoObjectConfigAndManipulatorFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (TransformInfoObjectConfigAndManipulatorFactory__clinit)
    TransformInfoObjectConfigAndManipulatorFactory__sv_instance = v
    return v
# jsig TransformInfoObjectConfigAndManipulatorFactory__clinit -> i64
fn TransformInfoObjectConfigAndManipulatorFactory__clinit ()
    returning i64
    if ((deref TransformInfoObjectConfigAndManipulatorFactory__sinit) != 0:i64)
        return 0:i64
    TransformInfoObjectConfigAndManipulatorFactory__sinit = 1:i64
    (TransformInfoObjectConfigAndManipulatorFactoryBase__clinit)
    TransformInfoObjectConfigAndManipulatorFactory__sv_instance = (TransformInfoObjectConfigAndManipulatorFactory__new_0)
    return 0:i64
# jsig TransformInfoObjectConfigAndManipulatorFactory__initFields i64 -> i64
fn TransformInfoObjectConfigAndManipulatorFactory__initFields (this)
    returning i64
    let this = (jI this)
    (TransformInfoObjectConfigAndManipulatorFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoObjectConfigAndManipulatorFactory__s_getInstance_0 -> i64
fn TransformInfoObjectConfigAndManipulatorFactory__s_getInstance_0 ()
    returning i64
    (TransformInfoObjectConfigAndManipulatorFactory__clinit)
    return (TransformInfoObjectConfigAndManipulatorFactory__sget_instance)
# jsig TransformInfoObjectConfigAndManipulatorFactory__init_0 i64 -> i64
fn TransformInfoObjectConfigAndManipulatorFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (TransformInfoObjectConfigAndManipulatorFactoryBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoObjectConfigAndManipulatorFactory__initFields this)
    return 0:i64
# jsig TransformInfoObjectConfigAndManipulatorFactory__new_0 -> i64
fn TransformInfoObjectConfigAndManipulatorFactory__new_0 ()
    returning i64
    (TransformInfoObjectConfigAndManipulatorFactory__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoObjectConfigAndManipulatorFactory) (deref jsize_TransformInfoObjectConfigAndManipulatorFactory))
    (TransformInfoObjectConfigAndManipulatorFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoObjectConfigAndManipulatorFactory__m_getInstance_3__pOOO__xAbeClientInformationInterface_TransformInfoInterface_AbPath i64 i64 i64 i64 -> i64
fn TransformInfoObjectConfigAndManipulatorFactory__m_getInstance_3__pOOO__xAbeClientInformationInterface_TransformInfoInterface_AbPath (this p_abeClientInformation p_transformInfoInterface p_objectConfigFileAbPath)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_objectConfigFileAbPath = (jI p_objectConfigFileAbPath)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_objectConfigFileAbPath : i64 = p_objectConfigFileAbPath
    loop ()
        local l_data : i64 = (jm_get_1__hO__xAbPath (CryptFileReader__new_2 (jgetf_UNCRYPTED_EXTENSION (TransformInfoObjectConfigData__s_getInstance_0)) (jgetf_ENCRYPTED_EXTENSION (TransformInfoObjectConfigData__s_getInstance_0))) (deref l_objectConfigFileAbPath))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_getInstance_3__hOOU this (deref l_abeClientInformation) (deref l_transformInfoInterface) (DomDocumentHelper__s_create_1__hS (deref l_data)))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TransformInfoObjectConfigAndManipulatorFactory__uget_logUtil this) (jr_str "Could Not Load Object Config") (TransformInfoObjectConfigAndManipulatorFactory__s_getInstance_0) (jgetf_GET_INSTANCE (TransformInfoObjectConfigAndManipulatorFactory__uget_commonStrings this)) (deref l_e))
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
# jsig TransformInfoObjectConfigAndManipulatorFactory__m_getInstance_2__pOO__xAbeClientInformationInterface_TransformInfoInterface i64 i64 i64 -> i64
fn TransformInfoObjectConfigAndManipulatorFactory__m_getInstance_2__pOO__xAbeClientInformationInterface_TransformInfoInterface (this p_abeClientInformation p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    loop ()
        local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((deref l_transformInfoInterface) != 0:i64))) and (jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (jm_getStoreName_0 (deref l_transformInfoInterface))))))))
            return (GenericStoreTransformInfoObjectConfig__new_2 (deref l_abeClientInformation) (deref l_transformInfoInterface))
        else
            return (TransformInfoObjectConfig__new_1 (deref l_transformInfoInterface))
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
            (jm_put_4__hSOSU (TransformInfoObjectConfigAndManipulatorFactory__uget_logUtil this) (jgetf_EXCEPTION (TransformInfoObjectConfigAndManipulatorFactory__uget_commonStrings this)) (TransformInfoObjectConfigAndManipulatorFactory__s_getInstance_0) (jgetf_GET_INSTANCE (TransformInfoObjectConfigAndManipulatorFactory__uget_commonStrings this)) (deref l_e))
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
# jsig TransformInfoObjectConfigAndManipulatorFactory__m_getInstance_3__pOOO__xAbeClientInformationInterface_TransformInfoInterface_Document i64 i64 i64 i64 -> i64
fn TransformInfoObjectConfigAndManipulatorFactory__m_getInstance_3__pOOO__xAbeClientInformationInterface_TransformInfoInterface_Document (this p_abeClientInformation p_transformInfoInterface p_document)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_document = (jI p_document)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_document : i64 = p_document
    loop ()
        local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((deref l_transformInfoInterface) != 0:i64))) and (jt (jnot (jm_isEmpty_1__hS (deref l_stringValidationUtil) (jm_getStoreName_0 (deref l_transformInfoInterface))))))))
            return (GenericStoreTransformInfoObjectConfig__new_3 (deref l_abeClientInformation) (deref l_transformInfoInterface) (deref l_document))
        else
            return (TransformInfoObjectConfig__new_2 (deref l_transformInfoInterface) (deref l_document))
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
            (jm_put_4__hSOSU (TransformInfoObjectConfigAndManipulatorFactory__uget_logUtil this) (jgetf_EXCEPTION (TransformInfoObjectConfigAndManipulatorFactory__uget_commonStrings this)) (TransformInfoObjectConfigAndManipulatorFactory__s_getInstance_0) (jr_str "getInstance(document)") (deref l_e))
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

