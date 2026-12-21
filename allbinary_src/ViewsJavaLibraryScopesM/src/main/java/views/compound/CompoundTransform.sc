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
# jpackage views.compound
# jclass CompoundTransform extends AbTransformer
# jfield CompoundTransform logUtil abeClientInformation
global CompoundTransform__sinit = 0:i64
# jsig CompoundTransform__clinit -> i64
fn CompoundTransform__clinit ()
    returning i64
    if ((deref CompoundTransform__sinit) != 0:i64)
        return 0:i64
    CompoundTransform__sinit = 1:i64
    (AbTransformer__clinit)
    return 0:i64
# jsig CompoundTransform__initFields i64 -> i64
fn CompoundTransform__initFields (this)
    returning i64
    let this = (jI this)
    (CompoundTransform__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CompoundTransform__uset_abeClientInformation this (ServiceClientInformationInterfaceFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CompoundTransform__init_1 i64 i64 -> i64
fn CompoundTransform__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (AbTransformer__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CompoundTransform__initFields this)
    (jm_setURIResolver_1__hO__xURIResolver this (StoreUriResolver__new_2 (jm_getTransformInfoInterface_0 this) (jm_getURIResolver_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_objectConfig : i64 = (CompoundContextTransformInfoObjectConfig__new_3 (CompoundTransform__uget_abeClientInformation this) (jm_getTransformInfoInterface_0 this) (jm_toXmlDoc_0 (jm_getObjectConfigInterface_0 (jm_getTransformInfoInterface_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (CompoundTransform__uget_logUtil this) (jr_concat (jr_str "\x0AObjectConfig: \x0A") (jm_toString_0 (deref l_objectConfig))) this (jgetf_CONSTRUCTOR (CompoundTransform__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_templateInputStream : i64 = (jm_createInputStream_0 (deref l_objectConfig))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setInputStream_1__hO__xInputStream this (deref l_templateInputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CompoundTransform__new_1 i64 -> i64
fn CompoundTransform__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (CompoundTransform__clinit)
    local this : i64 = (jnew (deref jcid_CompoundTransform) (deref jsize_CompoundTransform))
    (CompoundTransform__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

