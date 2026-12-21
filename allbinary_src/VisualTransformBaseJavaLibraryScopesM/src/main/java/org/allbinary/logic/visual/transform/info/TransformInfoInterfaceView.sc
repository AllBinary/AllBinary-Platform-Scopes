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
# jclass TransformInfoInterfaceView extends Object implements DomNodeInterface
# jfield TransformInfoInterfaceView transformInfoInterface
global TransformInfoInterfaceView__sinit = 0:i64
# jsig TransformInfoInterfaceView__clinit -> i64
fn TransformInfoInterfaceView__clinit ()
    returning i64
    if ((deref TransformInfoInterfaceView__sinit) != 0:i64)
        return 0:i64
    TransformInfoInterfaceView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TransformInfoInterfaceView__initFields i64 -> i64
fn TransformInfoInterfaceView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformInfoInterfaceView__init_1 i64 i64 -> i64
fn TransformInfoInterfaceView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoInterfaceView__initFields this)
    (TransformInfoInterfaceView__uset_transformInfoInterface this (deref l_transformInfoInterface))
    return 0:i64
# jsig TransformInfoInterfaceView__new_1 i64 -> i64
fn TransformInfoInterfaceView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (TransformInfoInterfaceView__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoInterfaceView) (deref jsize_TransformInfoInterfaceView))
    (TransformInfoInterfaceView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoInterfaceView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn TransformInfoInterfaceView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return (ModDomHelper__s_createNameValueNodes_3__hOSU (deref l_document) (jgetf_NAME (TransformInfoData__s_getInstance_0)) (jm_toHashMap_0 (TransformInfoInterfaceView__uget_transformInfoInterface this)))

