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
# jclass DocumentToNode extends Object
global DocumentToNode__sinit = 0:i64
global DocumentToNode__sv_XMLROOT = 0:i64
# jsig DocumentToNode__sget_XMLROOT -> i64
fn DocumentToNode__sget_XMLROOT ()
    returning i64
    (DocumentToNode__clinit)
    return (deref DocumentToNode__sv_XMLROOT)
# jsig DocumentToNode__sset_XMLROOT i64 -> i64
fn DocumentToNode__sset_XMLROOT (v)
    returning i64
    let v = (jI v)
    (DocumentToNode__clinit)
    DocumentToNode__sv_XMLROOT = v
    return v
global DocumentToNode__sv_XMLROOTSTART = 0:i64
# jsig DocumentToNode__sget_XMLROOTSTART -> i64
fn DocumentToNode__sget_XMLROOTSTART ()
    returning i64
    (DocumentToNode__clinit)
    return (deref DocumentToNode__sv_XMLROOTSTART)
# jsig DocumentToNode__sset_XMLROOTSTART i64 -> i64
fn DocumentToNode__sset_XMLROOTSTART (v)
    returning i64
    let v = (jI v)
    (DocumentToNode__clinit)
    DocumentToNode__sv_XMLROOTSTART = v
    return v
global DocumentToNode__sv_XMLROOTEND = 0:i64
# jsig DocumentToNode__sget_XMLROOTEND -> i64
fn DocumentToNode__sget_XMLROOTEND ()
    returning i64
    (DocumentToNode__clinit)
    return (deref DocumentToNode__sv_XMLROOTEND)
# jsig DocumentToNode__sset_XMLROOTEND i64 -> i64
fn DocumentToNode__sset_XMLROOTEND (v)
    returning i64
    let v = (jI v)
    (DocumentToNode__clinit)
    DocumentToNode__sv_XMLROOTEND = v
    return v
global DocumentToNode__sv_XMLJSPROOTSTART = 0:i64
# jsig DocumentToNode__sget_XMLJSPROOTSTART -> i64
fn DocumentToNode__sget_XMLJSPROOTSTART ()
    returning i64
    (DocumentToNode__clinit)
    return (deref DocumentToNode__sv_XMLJSPROOTSTART)
# jsig DocumentToNode__sset_XMLJSPROOTSTART i64 -> i64
fn DocumentToNode__sset_XMLJSPROOTSTART (v)
    returning i64
    let v = (jI v)
    (DocumentToNode__clinit)
    DocumentToNode__sv_XMLJSPROOTSTART = v
    return v
global DocumentToNode__sv_XMLEND = 0:i64
# jsig DocumentToNode__sget_XMLEND -> i64
fn DocumentToNode__sget_XMLEND ()
    returning i64
    (DocumentToNode__clinit)
    return (deref DocumentToNode__sv_XMLEND)
# jsig DocumentToNode__sset_XMLEND i64 -> i64
fn DocumentToNode__sset_XMLEND (v)
    returning i64
    let v = (jI v)
    (DocumentToNode__clinit)
    DocumentToNode__sv_XMLEND = v
    return v
global DocumentToNode__sv_XMLJSPROOTENDSTART = 0:i64
# jsig DocumentToNode__sget_XMLJSPROOTENDSTART -> i64
fn DocumentToNode__sget_XMLJSPROOTENDSTART ()
    returning i64
    (DocumentToNode__clinit)
    return (deref DocumentToNode__sv_XMLJSPROOTENDSTART)
# jsig DocumentToNode__sset_XMLJSPROOTENDSTART i64 -> i64
fn DocumentToNode__sset_XMLJSPROOTENDSTART (v)
    returning i64
    let v = (jI v)
    (DocumentToNode__clinit)
    DocumentToNode__sv_XMLJSPROOTENDSTART = v
    return v
# jsig DocumentToNode__clinit -> i64
fn DocumentToNode__clinit ()
    returning i64
    if ((deref DocumentToNode__sinit) != 0:i64)
        return 0:i64
    DocumentToNode__sinit = 1:i64
    (Object__clinit)
    DocumentToNode__sv_XMLROOT = (jr_str "<?xml version=\"1.0\" encoding=\"UTF-8\"?>")
    DocumentToNode__sv_XMLROOTSTART = (jr_str "<?xml")
    DocumentToNode__sv_XMLROOTEND = (jr_str "?>")
    DocumentToNode__sv_XMLJSPROOTSTART = (jr_str "<jsp:root")
    DocumentToNode__sv_XMLEND = (jr_str ">")
    DocumentToNode__sv_XMLJSPROOTENDSTART = (jr_str "</jsp:root")
    return 0:i64
# jsig DocumentToNode__initFields i64 -> i64
fn DocumentToNode__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DocumentToNode__init_0 i64 -> i64
fn DocumentToNode__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DocumentToNode__initFields this)
    return 0:i64
# jsig DocumentToNode__new_0 -> i64
fn DocumentToNode__new_0 ()
    returning i64
    (DocumentToNode__clinit)
    local this : i64 = (jnew (deref jcid_DocumentToNode) (deref jsize_DocumentToNode))
    (DocumentToNode__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DocumentToNode__s_convertDocumentToNodeString_1__pS i64 -> i64
fn DocumentToNode__s_convertDocumentToNodeString_1__pS (p_documentString)
    returning i64
    let p_documentString = (jI p_documentString)
    (DocumentToNode__clinit)
    local l_documentString : i64 = p_documentString
    l_documentString = (DocumentToNode__s_remove_3__hSSS (deref l_documentString) (DocumentToNode__sget_XMLJSPROOTSTART) (DocumentToNode__sget_XMLEND))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_documentString = (DocumentToNode__s_remove_3__hSSS (deref l_documentString) (DocumentToNode__sget_XMLJSPROOTENDSTART) (DocumentToNode__sget_XMLEND))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_replaceXmlRoot : i64 = (Replace__new_2 (DocumentToNode__uget_XMLROOT 0:i64) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_all_1__hS (deref l_replaceXmlRoot) (deref l_documentString))
# jsig DocumentToNode__s_removeXmlDefinitionFromDocumentString_1__pS i64 -> i64
fn DocumentToNode__s_removeXmlDefinitionFromDocumentString_1__pS (p_documentString)
    returning i64
    let p_documentString = (jI p_documentString)
    (DocumentToNode__clinit)
    local l_documentString : i64 = p_documentString
    return (DocumentToNode__s_remove_3__hSSS (deref l_documentString) (DocumentToNode__uget_XMLROOTSTART 0:i64) (DocumentToNode__uget_XMLROOTEND 0:i64))
# jsig DocumentToNode__s_remove_3__pSSS i64 i64 i64 -> i64
fn DocumentToNode__s_remove_3__pSSS (p_documentString p_start p_end)
    returning i64
    let p_documentString = (jI p_documentString)
    let p_start = (jI p_start)
    let p_end = (jI p_end)
    (DocumentToNode__clinit)
    local l_documentString : i64 = p_documentString
    local l_start : i64 = p_start
    local l_end : i64 = p_end
    local l_startIndex : i64 = 0:i64
    loop ()
        if (jt (jb ((do (l_startIndex = (jm_indexOf_1__hS (deref l_documentString) (deref l_start))) (deref l_startIndex)) != -1:i64)))
            if (jt (jb ((deref l_startIndex) >= 0:i64)))
                local l_endIndex : i64 = (jm_indexOf_2__hSI (deref l_documentString) (deref l_end) (deref l_startIndex))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_endIndex) >= 0:i64)))
                    local l_startString : i64 = (jm_substring_2__hII (deref l_documentString) 0:i64 (deref l_startIndex))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_resultString : i64 = (jm_substring_1__hI (deref l_documentString) (ji ((deref l_endIndex) + 1:i64)))
                    if ((deref jexc) != 0:i64)
                        break;
                    return (jr_concat (deref l_startString) (deref l_resultString))
                _;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_documentString)

