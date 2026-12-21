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
# jclass FileDomDataModel extends Object implements DomNodeInterface
# jfield FileDomDataModel file
global FileDomDataModel__sinit = 0:i64
# jsig FileDomDataModel__clinit -> i64
fn FileDomDataModel__clinit ()
    returning i64
    if ((deref FileDomDataModel__sinit) != 0:i64)
        return 0:i64
    FileDomDataModel__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig FileDomDataModel__initFields i64 -> i64
fn FileDomDataModel__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FileDomDataModel__init_1 i64 i64 -> i64
fn FileDomDataModel__init_1 (this p_file)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    local l_file : i64 = p_file
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FileDomDataModel__initFields this)
    (FileDomDataModel__uset_file this (deref l_file))
    return 0:i64
# jsig FileDomDataModel__new_1 i64 -> i64
fn FileDomDataModel__new_1 (p_file)
    returning i64
    let p_file = (jI p_file)
    (FileDomDataModel__clinit)
    local this : i64 = (jnew (deref jcid_FileDomDataModel) (deref jsize_FileDomDataModel))
    (FileDomDataModel__init_1 (deref this) p_file)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FileDomDataModel__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn FileDomDataModel__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_tableMappingInterface : i64 = (FileTableMapping__new_1 (FileDomDataModel__uget_file this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (jm_toHashMap_0 (deref l_tableMappingInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ModDomHelper__s_createNodeWithValueNodes_3__hOSO__xDocument_String_HashMap (deref l_document) (jr_str "file") (deref l_hashMap))

