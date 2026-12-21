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
# jpackage org.allbinary.data.tree.dom.document
# jclass DomDocumentHelper extends Object
global DomDocumentHelper__sinit = 0:i64
# jsig DomDocumentHelper__clinit -> i64
fn DomDocumentHelper__clinit ()
    returning i64
    if ((deref DomDocumentHelper__sinit) != 0:i64)
        return 0:i64
    DomDocumentHelper__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig DomDocumentHelper__initFields i64 -> i64
fn DomDocumentHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DomDocumentHelper__init_0 i64 -> i64
fn DomDocumentHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DomDocumentHelper__initFields this)
    return 0:i64
# jsig DomDocumentHelper__new_0 -> i64
fn DomDocumentHelper__new_0 ()
    returning i64
    (DomDocumentHelper__clinit)
    local this : i64 = (jnew (deref jcid_DomDocumentHelper) (deref jsize_DomDocumentHelper))
    (DomDocumentHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DomDocumentHelper__s_init_0 -> i64
fn DomDocumentHelper__s_init_0 ()
    returning i64
    (DomDocumentHelper__clinit)
    local l_commonPhoneStrings : i64 = (CommonPhoneStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (System__s_setProperty_2__hSS (jr_str "jdk.xml.maxElementDepth") (jgetf_ZERO (deref l_commonPhoneStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (System__s_setProperty_2__hSS (jr_str "jdk.xml.xpathExprOpLimit") (jgetf_ZERO (deref l_commonPhoneStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (System__s_setProperty_2__hSS (jr_str "jdk.xml.xpathTotalOpLimit") (jgetf_ZERO (deref l_commonPhoneStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_LIMIT : i64 = (jr_str "500000")
    (System__s_setProperty_2__hSS (jr_str "jdk.xml.maxGeneralEntitySizeLimit") (deref l_LIMIT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (System__s_setProperty_2__hSS (jr_str "jdk.xml.totalEntitySizeLimit") (deref l_LIMIT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DomDocumentHelper__s_create_0 -> i64
fn DomDocumentHelper__s_create_0 ()
    returning i64
    (DomDocumentHelper__clinit)
    loop ()
        local l_factory : i64 = (DocumentBuilderFactory__s_newInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_builder : i64 = (jm_newDocumentBuilder_0 (deref l_factory))
        if ((deref jexc) != 0:i64)
            break;
        local l_document : i64 = (jm_newDocument_0 (deref l_builder))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_document)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DomDocumentHelper__s_create_1__pO i64 -> i64
fn DomDocumentHelper__s_create_1__pO (p_inputStream)
    returning i64
    let p_inputStream = (jI p_inputStream)
    (DomDocumentHelper__clinit)
    local l_inputStream : i64 = p_inputStream
    loop ()
        local l_factory : i64 = (DocumentBuilderFactory__s_newInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_builder : i64 = (jm_newDocumentBuilder_0 (deref l_factory))
        if ((deref jexc) != 0:i64)
            break;
        local l_document : i64 = (jm_parse_1__hO__xInputStream (deref l_builder) (deref l_inputStream))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_document)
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
# jsig DomDocumentHelper__s_create_1__pS i64 -> i64
fn DomDocumentHelper__s_create_1__pS (p_xmlString)
    returning i64
    let p_xmlString = (jI p_xmlString)
    (DomDocumentHelper__clinit)
    local l_xmlString : i64 = p_xmlString
    loop ()
        local l_factory : i64 = (DocumentBuilderFactory__s_newInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_builder : i64 = (jm_newDocumentBuilder_0 (deref l_factory))
        if ((deref jexc) != 0:i64)
            break;
        local l_document : i64 = (jm_parse_1__hO__xStringBufferInputStream (deref l_builder) (StringBufferInputStream__new_1 (deref l_xmlString)))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_document)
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

