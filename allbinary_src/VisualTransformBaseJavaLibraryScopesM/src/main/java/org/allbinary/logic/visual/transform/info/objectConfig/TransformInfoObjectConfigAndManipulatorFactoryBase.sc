#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jclass TransformInfoObjectConfigAndManipulatorFactoryBase extends Object implements TransformInfoObjectConfigAndManipulatorFactoryInterface
# jfield TransformInfoObjectConfigAndManipulatorFactoryBase commonStrings
global TransformInfoObjectConfigAndManipulatorFactoryBase__sinit = 0:i64
# jsig TransformInfoObjectConfigAndManipulatorFactoryBase__clinit -> i64
fn TransformInfoObjectConfigAndManipulatorFactoryBase__clinit ()
    returning i64
    if ((deref TransformInfoObjectConfigAndManipulatorFactoryBase__sinit) != 0:i64)
        return 0:i64
    TransformInfoObjectConfigAndManipulatorFactoryBase__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TransformInfoObjectConfigAndManipulatorFactoryBase__initFields i64 -> i64
fn TransformInfoObjectConfigAndManipulatorFactoryBase__initFields (this)
    returning i64
    let this = (jI this)
    (TransformInfoObjectConfigAndManipulatorFactoryBase__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoObjectConfigAndManipulatorFactoryBase__init_0 i64 -> i64
fn TransformInfoObjectConfigAndManipulatorFactoryBase__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TransformInfoObjectConfigAndManipulatorFactoryBase__initFields this)
# jsig TransformInfoObjectConfigAndManipulatorFactoryBase__new_0 -> i64
fn TransformInfoObjectConfigAndManipulatorFactoryBase__new_0 ()
    returning i64
    (TransformInfoObjectConfigAndManipulatorFactoryBase__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoObjectConfigAndManipulatorFactoryBase) (deref jsize_TransformInfoObjectConfigAndManipulatorFactoryBase))
    (TransformInfoObjectConfigAndManipulatorFactoryBase__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoObjectConfigAndManipulatorFactoryBase__m_getInstance_3__pOOO__xAbeClientInformationInterface_TransformInfoInterface_AbPath i64 i64 i64 i64 -> i64
fn TransformInfoObjectConfigAndManipulatorFactoryBase__m_getInstance_3__pOOO__xAbeClientInformationInterface_TransformInfoInterface_AbPath (this p_abeClientInformation p_transformInfoInterface p_objectConfigFileAbPath)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_objectConfigFileAbPath = (jI p_objectConfigFileAbPath)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_objectConfigFileAbPath : i64 = p_objectConfigFileAbPath
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoObjectConfigAndManipulatorFactoryBase__m_getInstance_2__pOO__xAbeClientInformationInterface_TransformInfoInterface i64 i64 i64 -> i64
fn TransformInfoObjectConfigAndManipulatorFactoryBase__m_getInstance_2__pOO__xAbeClientInformationInterface_TransformInfoInterface (this p_abeClientInformation p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoObjectConfigAndManipulatorFactoryBase__m_getInstance_3__pOOO__xAbeClientInformationInterface_TransformInfoInterface_Document i64 i64 i64 i64 -> i64
fn TransformInfoObjectConfigAndManipulatorFactoryBase__m_getInstance_3__pOOO__xAbeClientInformationInterface_TransformInfoInterface_Document (this p_abeClientInformation p_transformInfoInterface p_document)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_document = (jI p_document)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_document : i64 = p_document
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

