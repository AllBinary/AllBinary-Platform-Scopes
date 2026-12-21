#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2022 AllBinary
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
# jclass AbXslHelper extends Object
global AbXslHelper__sinit = 0:i64
global AbXslHelper__sv_instance = 0:i64
# jsig AbXslHelper__sget_instance -> i64
fn AbXslHelper__sget_instance ()
    returning i64
    (AbXslHelper__clinit)
    return (deref AbXslHelper__sv_instance)
# jsig AbXslHelper__sset_instance i64 -> i64
fn AbXslHelper__sset_instance (v)
    returning i64
    let v = (jI v)
    (AbXslHelper__clinit)
    AbXslHelper__sv_instance = v
    return v
# jsig AbXslHelper__clinit -> i64
fn AbXslHelper__clinit ()
    returning i64
    if ((deref AbXslHelper__sinit) != 0:i64)
        return 0:i64
    AbXslHelper__sinit = 1:i64
    (Object__clinit)
    AbXslHelper__sv_instance = (AbXslHelper__new_0)
    return 0:i64
# jsig AbXslHelper__initFields i64 -> i64
fn AbXslHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AbXslHelper__init_0 i64 -> i64
fn AbXslHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AbXslHelper__initFields this)
# jsig AbXslHelper__new_0 -> i64
fn AbXslHelper__new_0 ()
    returning i64
    (AbXslHelper__clinit)
    local this : i64 = (jnew (deref jcid_AbXslHelper) (deref jsize_AbXslHelper))
    (AbXslHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbXslHelper__s_getInstance_0 -> i64
fn AbXslHelper__s_getInstance_0 ()
    returning i64
    (AbXslHelper__clinit)
    return (AbXslHelper__sget_instance)
# jsig AbXslHelper__m_translate_2__pOO__xAbFile_AbFile i64 i64 i64 -> i64
fn AbXslHelper__m_translate_2__pOO__xAbFile_AbFile (this p_xslFile p_xmlFile)
    returning i64
    let this = (jI this)
    let p_xslFile = (jI p_xslFile)
    let p_xmlFile = (jI p_xmlFile)
    local l_xslFile : i64 = p_xslFile
    local l_xmlFile : i64 = p_xmlFile
    return (jm_translate_2__hSS this (jm_getAbsolutePath_0 (deref l_xslFile)) (jm_getAbsolutePath_0 (deref l_xmlFile)))
# jsig AbXslHelper__m_translate_2__pOO__xAbPath_AbPath i64 i64 i64 -> i64
fn AbXslHelper__m_translate_2__pOO__xAbPath_AbPath (this p_xslPath p_xmlPath)
    returning i64
    let this = (jI this)
    let p_xslPath = (jI p_xslPath)
    let p_xmlPath = (jI p_xmlPath)
    local l_xslPath : i64 = p_xslPath
    local l_xmlPath : i64 = p_xmlPath
    return (jm_translate_2__hSS this (jm_getPath_0 (deref l_xslPath)) (jm_getPath_0 (deref l_xmlPath)))
# jsig AbXslHelper__m_translate_2__pSS i64 i64 i64 -> i64
fn AbXslHelper__m_translate_2__pSS (this p_xsltFilePath p_xmlFilePath)
    returning i64
    let this = (jI this)
    let p_xsltFilePath = (jI p_xsltFilePath)
    let p_xmlFilePath = (jI p_xmlFilePath)
    local l_xsltFilePath : i64 = p_xsltFilePath
    local l_xmlFilePath : i64 = p_xmlFilePath
    loop ()
        local l_outputStream : i64 = (ByteArrayOutputStream__new_0)
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (jm_translate_3__hOOO__xStreamSource_StreamSource_StreamResult (XslHelper__s_getInstance_0) (StreamSource__new_1 (deref l_xsltFilePath)) (StreamSource__new_1 (deref l_xmlFilePath)) (StreamResult__new_1 (deref l_outputStream))))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

