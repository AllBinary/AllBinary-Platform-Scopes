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
# jpackage org.allbinary.business.category
# jclass CategoryComponent extends CategoryView implements TransformInterface
# jfield CategoryComponent NO_TYPE
global CategoryComponent__sinit = 0:i64
# jsig CategoryComponent__clinit -> i64
fn CategoryComponent__clinit ()
    returning i64
    if ((deref CategoryComponent__sinit) != 0:i64)
        return 0:i64
    CategoryComponent__sinit = 1:i64
    (CategoryView__clinit)
    return 0:i64
# jsig CategoryComponent__initFields i64 -> i64
fn CategoryComponent__initFields (this)
    returning i64
    let this = (jI this)
    (CategoryComponent__uset_NO_TYPE this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryComponent__init_1 i64 i64 -> i64
fn CategoryComponent__init_1 (this p_categoryInterface)
    returning i64
    let this = (jI this)
    let p_categoryInterface = (jI p_categoryInterface)
    local l_categoryInterface : i64 = p_categoryInterface
    (CategoryView__init_1 this (deref l_categoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryComponent__initFields this)
    return 0:i64
# jsig CategoryComponent__new_1 i64 -> i64
fn CategoryComponent__new_1 (p_categoryInterface)
    returning i64
    let p_categoryInterface = (jI p_categoryInterface)
    (CategoryComponent__clinit)
    local this : i64 = (jnew (deref jcid_CategoryComponent) (deref jsize_CategoryComponent))
    (CategoryComponent__init_1 (deref this) p_categoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CategoryComponent__m_getTypeId_0 i64 -> i64
fn CategoryComponent__m_getTypeId_0 (this)
    returning i64
    let this = (jI this)
    return (CategoryComponent__uget_NO_TYPE this)
# jsig CategoryComponent__m_getTransformDocumentInterface_0 i64 -> i64
fn CategoryComponent__m_getTransformDocumentInterface_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CategoryComponent__m_getTransformInfoInterface_0 i64 -> i64
fn CategoryComponent__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CategoryComponent__m_setTransformDocumentInterface_1__pO__xTransformDocumentInterface i64 i64 -> i64
fn CategoryComponent__m_setTransformDocumentInterface_1__pO__xTransformDocumentInterface (this p_viewDocumentInterface)
    returning i64
    let this = (jI this)
    let p_viewDocumentInterface = (jI p_viewDocumentInterface)
    local l_viewDocumentInterface : i64 = p_viewDocumentInterface
    return 0:i64
# jsig CategoryComponent__m_toXmlDoc_0 i64 -> i64
fn CategoryComponent__m_toXmlDoc_0 (this)
    returning i64
    let this = (jI this)
    local l_document : i64 = (DomDocumentHelper__s_create_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_document) (jm_toXmlNode_1__hO__xDocument (CategoryView__new_1 (jm_getCategoryInterface_0 this)) (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_document)
# jsig CategoryComponent__m_view_0 i64 -> i64
fn CategoryComponent__m_view_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

