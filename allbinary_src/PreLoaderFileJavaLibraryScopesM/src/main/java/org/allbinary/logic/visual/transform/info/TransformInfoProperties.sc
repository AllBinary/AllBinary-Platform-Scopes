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
# jclass TransformInfoProperties extends Object
# jfield TransformInfoProperties name label description objectFileName objectConfigFileName templateFileName
global TransformInfoProperties__sinit = 0:i64
# jsig TransformInfoProperties__clinit -> i64
fn TransformInfoProperties__clinit ()
    returning i64
    if ((deref TransformInfoProperties__sinit) != 0:i64)
        return 0:i64
    TransformInfoProperties__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TransformInfoProperties__initFields i64 -> i64
fn TransformInfoProperties__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformInfoProperties__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn TransformInfoProperties__init_6 (this p_name p_label p_description p_objectFileName p_objectConfigFileName p_templateFileName)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_label = (jI p_label)
    let p_description = (jI p_description)
    let p_objectFileName = (jI p_objectFileName)
    let p_objectConfigFileName = (jI p_objectConfigFileName)
    let p_templateFileName = (jI p_templateFileName)
    local l_name : i64 = p_name
    local l_label : i64 = p_label
    local l_description : i64 = p_description
    local l_objectFileName : i64 = p_objectFileName
    local l_objectConfigFileName : i64 = p_objectConfigFileName
    local l_templateFileName : i64 = p_templateFileName
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoProperties__initFields this)
    (TransformInfoProperties__uset_name this (deref l_name))
    (TransformInfoProperties__uset_label this (deref l_label))
    (TransformInfoProperties__uset_description this (deref l_description))
    (TransformInfoProperties__uset_objectFileName this (deref l_objectFileName))
    (TransformInfoProperties__uset_templateFileName this (deref l_templateFileName))
    (TransformInfoProperties__uset_objectConfigFileName this (deref l_objectConfigFileName))
    return 0:i64
# jsig TransformInfoProperties__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn TransformInfoProperties__new_6 (p_name p_label p_description p_objectFileName p_objectConfigFileName p_templateFileName)
    returning i64
    let p_name = (jI p_name)
    let p_label = (jI p_label)
    let p_description = (jI p_description)
    let p_objectFileName = (jI p_objectFileName)
    let p_objectConfigFileName = (jI p_objectConfigFileName)
    let p_templateFileName = (jI p_templateFileName)
    (TransformInfoProperties__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoProperties) (deref jsize_TransformInfoProperties))
    (TransformInfoProperties__init_6 (deref this) p_name p_label p_description p_objectFileName p_objectConfigFileName p_templateFileName)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoProperties__m_setName_1__pS i64 i64 -> i64
fn TransformInfoProperties__m_setName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TransformInfoProperties__uset_name this (deref l_value))
    return 0:i64
# jsig TransformInfoProperties__m_setDescription_1__pS i64 i64 -> i64
fn TransformInfoProperties__m_setDescription_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TransformInfoProperties__uset_description this (deref l_value))
    return 0:i64
# jsig TransformInfoProperties__m_setViewFile_1__pS i64 i64 -> i64
fn TransformInfoProperties__m_setViewFile_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TransformInfoProperties__uset_objectFileName this (deref l_value))
    return 0:i64
# jsig TransformInfoProperties__m_setTemplateFile_1__pS i64 i64 -> i64
fn TransformInfoProperties__m_setTemplateFile_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TransformInfoProperties__uset_templateFileName this (deref l_value))
    return 0:i64
# jsig TransformInfoProperties__m_setObjectConfigFile_1__pS i64 i64 -> i64
fn TransformInfoProperties__m_setObjectConfigFile_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (TransformInfoProperties__uset_objectConfigFileName this (deref l_value))
    return 0:i64
# jsig TransformInfoProperties__m_getName_0 i64 -> i64
fn TransformInfoProperties__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (TransformInfoProperties__uget_name this)
# jsig TransformInfoProperties__m_getLabel_0 i64 -> i64
fn TransformInfoProperties__m_getLabel_0 (this)
    returning i64
    let this = (jI this)
    return (TransformInfoProperties__uget_label this)
# jsig TransformInfoProperties__m_getDescription_0 i64 -> i64
fn TransformInfoProperties__m_getDescription_0 (this)
    returning i64
    let this = (jI this)
    return (TransformInfoProperties__uget_description this)
# jsig TransformInfoProperties__m_getViewFile_0 i64 -> i64
fn TransformInfoProperties__m_getViewFile_0 (this)
    returning i64
    let this = (jI this)
    return (TransformInfoProperties__uget_objectFileName this)
# jsig TransformInfoProperties__m_getTemplateFile_0 i64 -> i64
fn TransformInfoProperties__m_getTemplateFile_0 (this)
    returning i64
    let this = (jI this)
    return (TransformInfoProperties__uget_templateFileName this)
# jsig TransformInfoProperties__m_getObjectConfigFile_0 i64 -> i64
fn TransformInfoProperties__m_getObjectConfigFile_0 (this)
    returning i64
    let this = (jI this)
    return (TransformInfoProperties__uget_objectConfigFileName this)

