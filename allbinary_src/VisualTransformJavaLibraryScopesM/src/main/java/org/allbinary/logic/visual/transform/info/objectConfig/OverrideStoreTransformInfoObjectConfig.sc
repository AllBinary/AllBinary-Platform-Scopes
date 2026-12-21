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
# jclass OverrideStoreTransformInfoObjectConfig extends GenericStoreTransformInfoObjectConfig
global OverrideStoreTransformInfoObjectConfig__sinit = 0:i64
# jsig OverrideStoreTransformInfoObjectConfig__clinit -> i64
fn OverrideStoreTransformInfoObjectConfig__clinit ()
    returning i64
    if ((deref OverrideStoreTransformInfoObjectConfig__sinit) != 0:i64)
        return 0:i64
    OverrideStoreTransformInfoObjectConfig__sinit = 1:i64
    (GenericStoreTransformInfoObjectConfig__clinit)
    return 0:i64
# jsig OverrideStoreTransformInfoObjectConfig__initFields i64 -> i64
fn OverrideStoreTransformInfoObjectConfig__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OverrideStoreTransformInfoObjectConfig__init_2 i64 i64 i64 -> i64
fn OverrideStoreTransformInfoObjectConfig__init_2 (this p_abeClientInformation p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (GenericStoreTransformInfoObjectConfig__init_2 this (deref l_abeClientInformation) (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OverrideStoreTransformInfoObjectConfig__initFields this)
    return 0:i64
# jsig OverrideStoreTransformInfoObjectConfig__new_2 i64 i64 -> i64
fn OverrideStoreTransformInfoObjectConfig__new_2 (p_abeClientInformation p_transformInfoInterface)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (OverrideStoreTransformInfoObjectConfig__clinit)
    local this : i64 = (jnew (deref jcid_OverrideStoreTransformInfoObjectConfig) (deref jsize_OverrideStoreTransformInfoObjectConfig))
    (OverrideStoreTransformInfoObjectConfig__init_2 (deref this) p_abeClientInformation p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OverrideStoreTransformInfoObjectConfig__init_3 i64 i64 i64 i64 -> i64
fn OverrideStoreTransformInfoObjectConfig__init_3 (this p_abeClientInformation p_transformInfoInterface p_document)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_document = (jI p_document)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_document : i64 = p_document
    (GenericStoreTransformInfoObjectConfig__init_3 this (deref l_abeClientInformation) (deref l_transformInfoInterface) (deref l_document))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OverrideStoreTransformInfoObjectConfig__initFields this)
    (jm_setDocument_1__hO this (jm_generate_1__hU this (jm_toXmlDoc_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OverrideStoreTransformInfoObjectConfig__new_3 i64 i64 i64 -> i64
fn OverrideStoreTransformInfoObjectConfig__new_3 (p_abeClientInformation p_transformInfoInterface p_document)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_document = (jI p_document)
    (OverrideStoreTransformInfoObjectConfig__clinit)
    local this : i64 = (jnew (deref jcid_OverrideStoreTransformInfoObjectConfig) (deref jsize_OverrideStoreTransformInfoObjectConfig))
    (OverrideStoreTransformInfoObjectConfig__init_3 (deref this) p_abeClientInformation p_transformInfoInterface p_document)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OverrideStoreTransformInfoObjectConfig__init_4 i64 i64 i64 i64 i64 -> i64
fn OverrideStoreTransformInfoObjectConfig__init_4 (this p_abeClientInformation p_transformInfoInterface p_name p_type)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_name = (jI p_name)
    let p_type = (jI p_type)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_name : i64 = p_name
    local l_type : i64 = p_type
    (GenericStoreTransformInfoObjectConfig__init_4 this (deref l_abeClientInformation) (deref l_transformInfoInterface) (deref l_name) (deref l_type))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OverrideStoreTransformInfoObjectConfig__initFields this)
    (jm_setDocument_1__hO this (jm_generate_1__hU this (jm_toXmlDoc_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OverrideStoreTransformInfoObjectConfig__new_4 i64 i64 i64 i64 -> i64
fn OverrideStoreTransformInfoObjectConfig__new_4 (p_abeClientInformation p_transformInfoInterface p_name p_type)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_name = (jI p_name)
    let p_type = (jI p_type)
    (OverrideStoreTransformInfoObjectConfig__clinit)
    local this : i64 = (jnew (deref jcid_OverrideStoreTransformInfoObjectConfig) (deref jsize_OverrideStoreTransformInfoObjectConfig))
    (OverrideStoreTransformInfoObjectConfig__init_4 (deref this) p_abeClientInformation p_transformInfoInterface p_name p_type)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OverrideStoreTransformInfoObjectConfig__m_generate_1__pO__xDocument i64 i64 -> i64
fn OverrideStoreTransformInfoObjectConfig__m_generate_1__pO__xDocument (this p_objectConfigDocument)
    returning i64
    let this = (jI this)
    let p_objectConfigDocument = (jI p_objectConfigDocument)
    local l_objectConfigDocument : i64 = p_objectConfigDocument
    local l_newObjectConfigDocument : i64 = (GenericStoreTransformInfoObjectConfig__m_generate_1__hO__xDocument this (deref l_objectConfigDocument))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_newObjectConfigDocument)

