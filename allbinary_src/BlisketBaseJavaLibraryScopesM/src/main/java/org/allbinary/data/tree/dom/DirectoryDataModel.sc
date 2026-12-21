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
# jpackage org.allbinary.data.tree.dom
# jclass DirectoryDataModel extends Object implements DomNodeInterface TransformInterface
# jfield DirectoryDataModel fileBasicArrayList transformDocumentInterface NO_TYPE
global DirectoryDataModel__sinit = 0:i64
# jsig DirectoryDataModel__clinit -> i64
fn DirectoryDataModel__clinit ()
    returning i64
    if ((deref DirectoryDataModel__sinit) != 0:i64)
        return 0:i64
    DirectoryDataModel__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig DirectoryDataModel__initFields i64 -> i64
fn DirectoryDataModel__initFields (this)
    returning i64
    let this = (jI this)
    (DirectoryDataModel__uset_NO_TYPE this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DirectoryDataModel__init_1 i64 i64 -> i64
fn DirectoryDataModel__init_1 (this p_file)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    local l_file : i64 = p_file
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectoryDataModel__initFields this)
    (DirectoryDataModel__uset_fileBasicArrayList this (jm_search_1__hO__xAbFile (Directory__s_getInstance_0) (deref l_file)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectoryDataModel__uset_transformDocumentInterface this (TransformDocumentFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DirectoryDataModel__new_1 i64 -> i64
fn DirectoryDataModel__new_1 (p_file)
    returning i64
    let p_file = (jI p_file)
    (DirectoryDataModel__clinit)
    local this : i64 = (jnew (deref jcid_DirectoryDataModel) (deref jsize_DirectoryDataModel))
    (DirectoryDataModel__init_1 (deref this) p_file)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DirectoryDataModel__m_getTypeId_0 i64 -> i64
fn DirectoryDataModel__m_getTypeId_0 (this)
    returning i64
    let this = (jI this)
    return (DirectoryDataModel__uget_NO_TYPE this)
# jsig DirectoryDataModel__m_getTransformInfoInterface_0 i64 -> i64
fn DirectoryDataModel__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DirectoryDataModel__m_setTransformDocumentInterface_1__pO__xTransformDocumentInterface i64 i64 -> i64
fn DirectoryDataModel__m_setTransformDocumentInterface_1__pO__xTransformDocumentInterface (this p_transformDocumentInterface)
    returning i64
    let this = (jI this)
    let p_transformDocumentInterface = (jI p_transformDocumentInterface)
    local l_transformDocumentInterface : i64 = p_transformDocumentInterface
    (DirectoryDataModel__uset_transformDocumentInterface this (deref l_transformDocumentInterface))
    return 0:i64
# jsig DirectoryDataModel__m_getTransformDocumentInterface_0 i64 -> i64
fn DirectoryDataModel__m_getTransformDocumentInterface_0 (this)
    returning i64
    let this = (jI this)
    return (DirectoryDataModel__uget_transformDocumentInterface this)
# jsig DirectoryDataModel__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn DirectoryDataModel__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_dirNode : i64 = (jm_createElement_1__hS (deref l_document) (jr_str "dir"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (DirectoryDataModel__uget_fileBasicArrayList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nextFile : i64 = 0:i64
    local l_fileNode : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70985 : bool = true
    loop ()
        if (not (deref jfirst_N70985))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70985 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_nextFile = (jm_get_1__hI (DirectoryDataModel__uget_fileBasicArrayList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_fileNode = (jm_toXmlNode_1__hO__xDocument (FileDomDataModel__new_1 (deref l_nextFile)) (deref l_document))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hO__xNode (deref l_dirNode) (deref l_fileNode))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_dirNode)
# jsig DirectoryDataModel__m_toXmlDoc_0 i64 -> i64
fn DirectoryDataModel__m_toXmlDoc_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getDoc_0 (jm_getTransformDocumentInterface_0 this))
# jsig DirectoryDataModel__m_view_0 i64 -> i64
fn DirectoryDataModel__m_view_0 (this)
    returning i64
    let this = (jI this)
    local l_node : i64 = (jm_toXmlNode_1__hU this (jm_getDoc_0 (jm_getTransformDocumentInterface_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (jm_getBaseNode_0 (jm_getTransformDocumentInterface_0 this)) (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (XmlDocumentHelper__s_toString_1__hU (jm_getDoc_0 (jm_getTransformDocumentInterface_0 this)))

