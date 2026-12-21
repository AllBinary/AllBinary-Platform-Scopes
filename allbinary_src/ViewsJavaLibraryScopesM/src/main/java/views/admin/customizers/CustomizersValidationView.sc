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
# jpackage views.admin.customizers
# jclass CustomizersValidationView extends CustomizersView implements ValidationComponentInterface
# jfield CustomizersValidationView logUtil
global CustomizersValidationView__sinit = 0:i64
# jsig CustomizersValidationView__clinit -> i64
fn CustomizersValidationView__clinit ()
    returning i64
    if ((deref CustomizersValidationView__sinit) != 0:i64)
        return 0:i64
    CustomizersValidationView__sinit = 1:i64
    (CustomizersView__clinit)
    return 0:i64
# jsig CustomizersValidationView__initFields i64 -> i64
fn CustomizersValidationView__initFields (this)
    returning i64
    let this = (jI this)
    (CustomizersValidationView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomizersValidationView__init_1 i64 i64 -> i64
fn CustomizersValidationView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (CustomizersView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomizersValidationView__initFields this)
    return 0:i64
# jsig CustomizersValidationView__new_1 i64 -> i64
fn CustomizersValidationView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (CustomizersValidationView__clinit)
    local this : i64 = (jnew (deref jcid_CustomizersValidationView) (deref jsize_CustomizersValidationView))
    (CustomizersValidationView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CustomizersValidationView__m_isValid_0 i64 -> i64
fn CustomizersValidationView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((jm_size_0 (CustomizersValidationView__uget_customizersVector this)) > 0:i64)))
            return 1:i64
        else
            return 0:i64
# jsig CustomizersValidationView__m_validationInfo_0 i64 -> i64
fn CustomizersValidationView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (jr_str "No Customizers")
# jsig CustomizersValidationView__m_toValidationInfoDoc_0 i64 -> i64
fn CustomizersValidationView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CustomizersValidationView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn CustomizersValidationView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig CustomizersValidationView__m_getTransformInfoInterface_0 i64 -> i64
fn CustomizersValidationView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (CustomizersView__m_getTransformInfoInterface_0 this)

