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
# jclass DomDocumentFileHelper extends Object
global DomDocumentFileHelper__sinit = 0:i64
# jsig DomDocumentFileHelper__clinit -> i64
fn DomDocumentFileHelper__clinit ()
    returning i64
    if ((deref DomDocumentFileHelper__sinit) != 0:i64)
        return 0:i64
    DomDocumentFileHelper__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig DomDocumentFileHelper__initFields i64 -> i64
fn DomDocumentFileHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DomDocumentFileHelper__init_0 i64 -> i64
fn DomDocumentFileHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DomDocumentFileHelper__initFields this)
    return 0:i64
# jsig DomDocumentFileHelper__new_0 -> i64
fn DomDocumentFileHelper__new_0 ()
    returning i64
    (DomDocumentFileHelper__clinit)
    local this : i64 = (jnew (deref jcid_DomDocumentFileHelper) (deref jsize_DomDocumentFileHelper))
    (DomDocumentFileHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DomDocumentFileHelper__s_createDocument_1__pO i64 -> i64
fn DomDocumentFileHelper__s_createDocument_1__pO (p_xmlFile)
    returning i64
    let p_xmlFile = (jI p_xmlFile)
    (DomDocumentFileHelper__clinit)
    local l_xmlFile : i64 = p_xmlFile
    loop ()
        return (DomDocumentHelper__s_create_1__hU (AbFileInputStream__s_createFromAbFile_1__hO__xAbFile (deref l_xmlFile)))
# jsig DomDocumentFileHelper__s_save_2__pOO i64 i64 -> i64
fn DomDocumentFileHelper__s_save_2__pOO (p_file p_document)
    returning i64
    let p_file = (jI p_file)
    let p_document = (jI p_document)
    (DomDocumentFileHelper__clinit)
    local l_file : i64 = p_file
    local l_document : i64 = p_document
    local l_dataOutputStream : i64 = 0:i64
    loop ()
        local l_copyTransformerFactory : i64 = (TransformerFactory__s_newInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_copyTransformer : i64 = (jm_newTransformer_0 (deref l_copyTransformerFactory))
        if ((deref jexc) != 0:i64)
            break;
        local l_domSource : i64 = (DOMSource__new_1 (deref l_document))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isFile_0 (deref l_file)))
            (jm_delete_0 (deref l_file))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_createNewFile_0 (deref l_file))
        if ((deref jexc) != 0:i64)
            break;
        l_dataOutputStream = (jm_getInstanceForAbFile_1__hO__xAbFile (DataOutputStreamFactory__s_getInstance_0) (deref l_file))
        if ((deref jexc) != 0:i64)
            break;
        local l_streamResult : i64 = (StreamResult__new_1 (deref l_dataOutputStream))
        if ((deref jexc) != 0:i64)
            break;
        (jm_transform_2__hOO__xDOMSource_StreamResult (deref l_copyTransformer) (deref l_domSource) (deref l_streamResult))
        if ((deref jexc) != 0:i64)
            break;
        (jm_flush_0 (deref l_dataOutputStream))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local jsave_N71470 : i64 = (deref jexc)
    jexc = 0:i64
    (jm_close_1__hO__xAbDataOutputStream (StreamUtil__s_getInstance_0) (deref l_dataOutputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N71470)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

