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
# jclass TransformInfoObjectConfigNoManipulationFactory extends Object
# jfield TransformInfoObjectConfigNoManipulationFactory logUtil
global TransformInfoObjectConfigNoManipulationFactory__sinit = 0:i64
global TransformInfoObjectConfigNoManipulationFactory__sv_instance = 0:i64
# jsig TransformInfoObjectConfigNoManipulationFactory__sget_instance -> i64
fn TransformInfoObjectConfigNoManipulationFactory__sget_instance ()
    returning i64
    (TransformInfoObjectConfigNoManipulationFactory__clinit)
    return (deref TransformInfoObjectConfigNoManipulationFactory__sv_instance)
# jsig TransformInfoObjectConfigNoManipulationFactory__sset_instance i64 -> i64
fn TransformInfoObjectConfigNoManipulationFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (TransformInfoObjectConfigNoManipulationFactory__clinit)
    TransformInfoObjectConfigNoManipulationFactory__sv_instance = v
    return v
# jsig TransformInfoObjectConfigNoManipulationFactory__clinit -> i64
fn TransformInfoObjectConfigNoManipulationFactory__clinit ()
    returning i64
    if ((deref TransformInfoObjectConfigNoManipulationFactory__sinit) != 0:i64)
        return 0:i64
    TransformInfoObjectConfigNoManipulationFactory__sinit = 1:i64
    (Object__clinit)
    TransformInfoObjectConfigNoManipulationFactory__sv_instance = (TransformInfoObjectConfigNoManipulationFactory__new_0)
    return 0:i64
# jsig TransformInfoObjectConfigNoManipulationFactory__initFields i64 -> i64
fn TransformInfoObjectConfigNoManipulationFactory__initFields (this)
    returning i64
    let this = (jI this)
    (TransformInfoObjectConfigNoManipulationFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoObjectConfigNoManipulationFactory__s_getInstance_0 -> i64
fn TransformInfoObjectConfigNoManipulationFactory__s_getInstance_0 ()
    returning i64
    (TransformInfoObjectConfigNoManipulationFactory__clinit)
    return (TransformInfoObjectConfigNoManipulationFactory__sget_instance)
# jsig TransformInfoObjectConfigNoManipulationFactory__init_0 i64 -> i64
fn TransformInfoObjectConfigNoManipulationFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoObjectConfigNoManipulationFactory__initFields this)
    return 0:i64
# jsig TransformInfoObjectConfigNoManipulationFactory__new_0 -> i64
fn TransformInfoObjectConfigNoManipulationFactory__new_0 ()
    returning i64
    (TransformInfoObjectConfigNoManipulationFactory__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoObjectConfigNoManipulationFactory) (deref jsize_TransformInfoObjectConfigNoManipulationFactory))
    (TransformInfoObjectConfigNoManipulationFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoObjectConfigNoManipulationFactory__m_getInstance_2__pOO__xTransformInfoInterface_AbPath i64 i64 i64 -> i64
fn TransformInfoObjectConfigNoManipulationFactory__m_getInstance_2__pOO__xTransformInfoInterface_AbPath (this p_transformInfoInterface p_objectConfigFileAbPath)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_objectConfigFileAbPath = (jI p_objectConfigFileAbPath)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_objectConfigFileAbPath : i64 = p_objectConfigFileAbPath
    loop ()
        local l_transformInfoObjectConfigData : i64 = (TransformInfoObjectConfigData__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_data : i64 = (jm_get_1__hO__xAbPath (CryptFileReader__new_2 (jgetf_UNCRYPTED_EXTENSION (deref l_transformInfoObjectConfigData)) (jgetf_ENCRYPTED_EXTENSION (jm_getInstance_0 (deref l_transformInfoObjectConfigData)))) (deref l_objectConfigFileAbPath))
        if ((deref jexc) != 0:i64)
            break;
        return (TransformInfoObjectConfig__new_2 (deref l_transformInfoInterface) (DomDocumentHelper__s_create_1__hS (deref l_data)))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TransformInfoObjectConfigNoManipulationFactory__uget_logUtil this) (jr_str "Could Not Load Object Config") this (jgetf_GET_INSTANCE (deref l_commonStrings)) (deref l_e))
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

