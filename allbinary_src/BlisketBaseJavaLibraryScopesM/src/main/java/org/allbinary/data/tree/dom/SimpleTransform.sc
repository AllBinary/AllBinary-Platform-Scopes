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
# jclass SimpleTransform extends Object
# jfield SimpleTransform xsltFilePath dataFilePath
global SimpleTransform__sinit = 0:i64
# jsig SimpleTransform__clinit -> i64
fn SimpleTransform__clinit ()
    returning i64
    if ((deref SimpleTransform__sinit) != 0:i64)
        return 0:i64
    SimpleTransform__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig SimpleTransform__initFields i64 -> i64
fn SimpleTransform__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SimpleTransform__init_2 i64 i64 i64 -> i64
fn SimpleTransform__init_2 (this p_xsltFilePath p_dataFilePath)
    returning i64
    let this = (jI this)
    let p_xsltFilePath = (jI p_xsltFilePath)
    let p_dataFilePath = (jI p_dataFilePath)
    local l_xsltFilePath : i64 = p_xsltFilePath
    local l_dataFilePath : i64 = p_dataFilePath
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleTransform__initFields this)
    (SimpleTransform__uset_xsltFilePath this (deref l_xsltFilePath))
    (SimpleTransform__uset_dataFilePath this (deref l_dataFilePath))
    return 0:i64
# jsig SimpleTransform__new_2 i64 i64 -> i64
fn SimpleTransform__new_2 (p_xsltFilePath p_dataFilePath)
    returning i64
    let p_xsltFilePath = (jI p_xsltFilePath)
    let p_dataFilePath = (jI p_dataFilePath)
    (SimpleTransform__clinit)
    local this : i64 = (jnew (deref jcid_SimpleTransform) (deref jsize_SimpleTransform))
    (SimpleTransform__init_2 (deref this) p_xsltFilePath p_dataFilePath)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SimpleTransform__m_transform_0 i64 -> i64
fn SimpleTransform__m_transform_0 (this)
    returning i64
    let this = (jI this)
    local l_inputStream : i64 = (AbFileLocalInputStream__new_1 (AbFile__s_createAbFileFromAbPath_1__hO (SimpleTransform__uget_xsltFilePath this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_document : i64 = (DomDocumentHelper__s_create_1__hO__xAbFileLocalInputStream (AbFileLocalInputStream__new_1 (AbFile__s_createAbFileFromAbPath_1__hO (SimpleTransform__uget_dataFilePath this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_result : i64 = (jm_translate_2__hOO__xStreamSource_StreamSource (XslHelper__s_getInstance_0) (StreamSource__new_1 (deref l_inputStream)) (StreamSource__new_1 (StringBufferInputStream__new_1 (XmlDocumentHelper__s_toString_1__hO__xDocument (deref l_document)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_result)

