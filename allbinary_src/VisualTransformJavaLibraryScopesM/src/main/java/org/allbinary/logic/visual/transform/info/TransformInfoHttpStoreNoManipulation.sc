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
# jclass TransformInfoHttpStoreNoManipulation extends TransformInfoHttpStore
global TransformInfoHttpStoreNoManipulation__sinit = 0:i64
# jsig TransformInfoHttpStoreNoManipulation__clinit -> i64
fn TransformInfoHttpStoreNoManipulation__clinit ()
    returning i64
    if ((deref TransformInfoHttpStoreNoManipulation__sinit) != 0:i64)
        return 0:i64
    TransformInfoHttpStoreNoManipulation__sinit = 1:i64
    (TransformInfoHttpStore__clinit)
    return 0:i64
# jsig TransformInfoHttpStoreNoManipulation__initFields i64 -> i64
fn TransformInfoHttpStoreNoManipulation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformInfoHttpStoreNoManipulation__init_2 i64 i64 i64 -> i64
fn TransformInfoHttpStoreNoManipulation__init_2 (this p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    (TransformInfoHttpStore__init_2 this (deref l_propertiesHashMap) (deref l_pageContext))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoHttpStoreNoManipulation__initFields this)
    return 0:i64
# jsig TransformInfoHttpStoreNoManipulation__new_2 i64 i64 -> i64
fn TransformInfoHttpStoreNoManipulation__new_2 (p_propertiesHashMap p_pageContext)
    returning i64
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    (TransformInfoHttpStoreNoManipulation__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoHttpStoreNoManipulation) (deref jsize_TransformInfoHttpStoreNoManipulation))
    (TransformInfoHttpStoreNoManipulation__init_2 (deref this) p_propertiesHashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoHttpStoreNoManipulation__m_setObjectConfigFile_1__pS i64 i64 -> i64
fn TransformInfoHttpStoreNoManipulation__m_setObjectConfigFile_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (jm_setObjectConfigFileName_1__hS this (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setObjectConfigInterface_1__hU this (jm_getInstance_2__hOU (TransformInfoObjectConfigNoManipulationFactory__s_getInstance_0) this (jm_getObjectConfigFilePath_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoHttpStoreNoManipulation__m_setObjectConfig_1__pS i64 i64 -> i64
fn TransformInfoHttpStoreNoManipulation__m_setObjectConfig_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (jthrow (Exception__new_1 (jr_str "Should not set from config")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

