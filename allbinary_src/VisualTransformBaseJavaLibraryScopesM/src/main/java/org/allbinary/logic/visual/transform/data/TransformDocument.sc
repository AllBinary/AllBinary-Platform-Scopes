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
# jpackage org.allbinary.logic.visual.transform.data
# jclass TransformDocument extends Object implements TransformDocumentInterface
# jfield TransformDocument logUtil commonStrings baseNode document
global TransformDocument__sinit = 0:i64
# jsig TransformDocument__clinit -> i64
fn TransformDocument__clinit ()
    returning i64
    if ((deref TransformDocument__sinit) != 0:i64)
        return 0:i64
    TransformDocument__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TransformDocument__initFields i64 -> i64
fn TransformDocument__initFields (this)
    returning i64
    let this = (jI this)
    (TransformDocument__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformDocument__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformDocument__init_0 i64 -> i64
fn TransformDocument__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformDocument__initFields this)
    loop ()
        (TransformDocument__uset_document this (DomDocumentHelper__s_create_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_allbinaryNode : i64 = (jm_createElement_1__hS (TransformDocument__uget_document this) (jr_str "allbinary"))
        if ((deref jexc) != 0:i64)
            break;
        (TransformDocument__uset_baseNode this (deref l_allbinaryNode))
        (jm_appendChild_1__hO (TransformDocument__uget_document this) (TransformDocument__uget_baseNode this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hOOS (TransformDocument__uget_logUtil this) (jm_log_0 this) this (jgetf_CONSTRUCTOR (TransformDocument__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TransformDocument__uget_logUtil this) (jgetf_EXCEPTION (TransformDocument__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (TransformDocument__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformDocument__new_0 -> i64
fn TransformDocument__new_0 ()
    returning i64
    (TransformDocument__clinit)
    local this : i64 = (jnew (deref jcid_TransformDocument) (deref jsize_TransformDocument))
    (TransformDocument__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformDocument__m_getBaseNode_0 i64 -> i64
fn TransformDocument__m_getBaseNode_0 (this)
    returning i64
    let this = (jI this)
    return (TransformDocument__uget_baseNode this)
# jsig TransformDocument__m_getDoc_0 i64 -> i64
fn TransformDocument__m_getDoc_0 (this)
    returning i64
    let this = (jI this)
    return (TransformDocument__uget_document this)
# jsig TransformDocument__m_log_0 i64 -> i64
fn TransformDocument__m_log_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((TransformDocument__uget_baseNode this) != 0:i64)))
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "BaseNode: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hU (deref l_stringBuffer) (jm_getNodeName_0 (TransformDocument__uget_baseNode this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Log-Error: BaseNode is Null"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0ADocument: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (XmlDocumentHelper__s_toString_1__hO (TransformDocument__uget_document this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

