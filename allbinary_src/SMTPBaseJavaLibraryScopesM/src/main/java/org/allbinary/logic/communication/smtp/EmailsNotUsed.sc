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
# jpackage org.allbinary.logic.communication.smtp
# jclass EmailsNotUsed extends Object implements DomNodeInterface
# jfield EmailsNotUsed logUtil commonStrings emailInfoVector
global EmailsNotUsed__sinit = 0:i64
# jsig EmailsNotUsed__clinit -> i64
fn EmailsNotUsed__clinit ()
    returning i64
    if ((deref EmailsNotUsed__sinit) != 0:i64)
        return 0:i64
    EmailsNotUsed__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig EmailsNotUsed__initFields i64 -> i64
fn EmailsNotUsed__initFields (this)
    returning i64
    let this = (jI this)
    (EmailsNotUsed__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EmailsNotUsed__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig EmailsNotUsed__init_0 i64 -> i64
fn EmailsNotUsed__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EmailsNotUsed__initFields this)
    (EmailsNotUsed__uset_emailInfoVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig EmailsNotUsed__new_0 -> i64
fn EmailsNotUsed__new_0 ()
    returning i64
    (EmailsNotUsed__clinit)
    local this : i64 = (jnew (deref jcid_EmailsNotUsed) (deref jsize_EmailsNotUsed))
    (EmailsNotUsed__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig EmailsNotUsed__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn EmailsNotUsed__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PAYMENT (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (EmailsNotUsed__uget_logUtil this) (jgetf_START (EmailsNotUsed__uget_commonStrings this)) this (jr_str "toXmlNode"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_node : i64 = (jm_createElement_1__hS (deref l_document) (EmailData__sget_NAME))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 (EmailsNotUsed__uget_emailInfoVector this))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N72063 : bool = true
        loop ()
            if (not (deref jfirst_N72063))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N72063 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_email : i64 = (jm_get_1__hI (EmailsNotUsed__uget_emailInfoVector this) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_emailNode : i64 = (jm_toXmlNode_1__hO__xDocument (deref l_email) (deref l_document))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_emailNode) != 0:i64)))
                (jm_appendChild_1__hO__xNode (deref l_node) (deref l_emailNode))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PAYMENT (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (EmailsNotUsed__uget_logUtil this) (jgetf_END (EmailsNotUsed__uget_commonStrings this)) this (jr_str "toXmlNode()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_node)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (EmailsNotUsed__uget_logUtil this) (jgetf_EXCEPTION (EmailsNotUsed__uget_commonStrings this)) this (jr_str "toXmlNode()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        local l_error : i64 = (jr_str "Error Processing Order.  Please contact us if error persists.<p/>")
        return (BasicErrorNodeUtil__s_get_2__hOS__xDocument_String (deref l_document) (deref l_error))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

