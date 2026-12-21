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
# jpackage org.allbinary.logic.visual.transform.info.objectConfig.generator
# jclass TransformInfoObjectConfigGeneratorFactory extends Object implements TransformInfoObjectConfigGeneratorFactoryInterface
# jfield TransformInfoObjectConfigGeneratorFactory logUtil
global TransformInfoObjectConfigGeneratorFactory__sinit = 0:i64
global TransformInfoObjectConfigGeneratorFactory__sv_instance = 0:i64
# jsig TransformInfoObjectConfigGeneratorFactory__sget_instance -> i64
fn TransformInfoObjectConfigGeneratorFactory__sget_instance ()
    returning i64
    (TransformInfoObjectConfigGeneratorFactory__clinit)
    return (deref TransformInfoObjectConfigGeneratorFactory__sv_instance)
# jsig TransformInfoObjectConfigGeneratorFactory__sset_instance i64 -> i64
fn TransformInfoObjectConfigGeneratorFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (TransformInfoObjectConfigGeneratorFactory__clinit)
    TransformInfoObjectConfigGeneratorFactory__sv_instance = v
    return v
# jsig TransformInfoObjectConfigGeneratorFactory__clinit -> i64
fn TransformInfoObjectConfigGeneratorFactory__clinit ()
    returning i64
    if ((deref TransformInfoObjectConfigGeneratorFactory__sinit) != 0:i64)
        return 0:i64
    TransformInfoObjectConfigGeneratorFactory__sinit = 1:i64
    (Object__clinit)
    TransformInfoObjectConfigGeneratorFactory__sv_instance = (TransformInfoObjectConfigGeneratorFactory__new_0)
    return 0:i64
# jsig TransformInfoObjectConfigGeneratorFactory__initFields i64 -> i64
fn TransformInfoObjectConfigGeneratorFactory__initFields (this)
    returning i64
    let this = (jI this)
    (TransformInfoObjectConfigGeneratorFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoObjectConfigGeneratorFactory__s_getInstance_0 -> i64
fn TransformInfoObjectConfigGeneratorFactory__s_getInstance_0 ()
    returning i64
    (TransformInfoObjectConfigGeneratorFactory__clinit)
    return (TransformInfoObjectConfigGeneratorFactory__sget_instance)
# jsig TransformInfoObjectConfigGeneratorFactory__init_0 i64 -> i64
fn TransformInfoObjectConfigGeneratorFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoObjectConfigGeneratorFactory__initFields this)
    return 0:i64
# jsig TransformInfoObjectConfigGeneratorFactory__new_0 -> i64
fn TransformInfoObjectConfigGeneratorFactory__new_0 ()
    returning i64
    (TransformInfoObjectConfigGeneratorFactory__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoObjectConfigGeneratorFactory) (deref jsize_TransformInfoObjectConfigGeneratorFactory))
    (TransformInfoObjectConfigGeneratorFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoObjectConfigGeneratorFactory__m_getInstance_1__pO__xTransformInfoInterface i64 i64 -> i64
fn TransformInfoObjectConfigGeneratorFactory__m_getInstance_1__pO__xTransformInfoInterface (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_type : i64 = (jm_getOutputTypeName_0 (jm_getObjectConfigInterface_0 (deref l_transformInfoInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (TransformInfoObjectConfigGeneratorFactory__uget_logUtil this) (jr_concat (jr_str "Generating Instance for type: ") (deref l_type)) this (jgetf_GET_INSTANCE (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jt (jb ((jt (jb ((deref l_type) == 0:i64))) or (jt (jb ((jm_compareTo_1__hS (deref l_type) (jgetf_RESPONSE (InputOutputTypeData__s_getInstance_0))) == 0:i64)))))) or (jt (jm_isChild_0 (deref l_transformInfoInterface))))))
        return (BasicGenerator__new_0)
    else
        if (jt (jb ((jm_compareTo_1__hS (deref l_type) (jgetf_FILE (InputOutputTypeData__s_getInstance_0))) == 0:i64)))
            return (StoreFileGenerator__new_1 (deref l_transformInfoInterface))
        else
            (jthrow (Exception__new_1 (jr_str "No Such TransformInfoObjectConfigGenerator Type")))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64

