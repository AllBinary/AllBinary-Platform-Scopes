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
# jclass BasicErrorNodeUtil extends Object
global BasicErrorNodeUtil__sinit = 0:i64
# jsig BasicErrorNodeUtil__clinit -> i64
fn BasicErrorNodeUtil__clinit ()
    returning i64
    if ((deref BasicErrorNodeUtil__sinit) != 0:i64)
        return 0:i64
    BasicErrorNodeUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicErrorNodeUtil__initFields i64 -> i64
fn BasicErrorNodeUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicErrorNodeUtil__init_0 i64 -> i64
fn BasicErrorNodeUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicErrorNodeUtil__initFields this)
    return 0:i64
# jsig BasicErrorNodeUtil__new_0 -> i64
fn BasicErrorNodeUtil__new_0 ()
    returning i64
    (BasicErrorNodeUtil__clinit)
    local this : i64 = (jnew (deref jcid_BasicErrorNodeUtil) (deref jsize_BasicErrorNodeUtil))
    (BasicErrorNodeUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicErrorNodeUtil__s_get_2__pOS i64 i64 -> i64
fn BasicErrorNodeUtil__s_get_2__pOS (p_document p_errorText)
    returning i64
    let p_document = (jI p_document)
    let p_errorText = (jI p_errorText)
    (BasicErrorNodeUtil__clinit)
    local l_document : i64 = p_document
    local l_errorText : i64 = p_errorText
    loop ()
        local l_node : i64 = (jm_createElement_1__hS (deref l_document) (jgetf_NAME (ErrorData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (jgetf_TEXT (ErrorData__s_getInstance_0)) (deref l_errorText)))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_node)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (Exception__new_1 (jr_str "Error Node Creation Failure")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

