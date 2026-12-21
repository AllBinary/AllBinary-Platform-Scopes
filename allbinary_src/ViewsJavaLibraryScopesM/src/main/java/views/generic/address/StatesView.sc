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
# jpackage views.generic.address
# jclass StatesView extends Object implements DomNodeInterface
# jfield StatesView logUtil commonStrings
global StatesView__sinit = 0:i64
# jsig StatesView__clinit -> i64
fn StatesView__clinit ()
    returning i64
    if ((deref StatesView__sinit) != 0:i64)
        return 0:i64
    StatesView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig StatesView__initFields i64 -> i64
fn StatesView__initFields (this)
    returning i64
    let this = (jI this)
    (StatesView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StatesView__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StatesView__init_0 i64 -> i64
fn StatesView__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StatesView__initFields this)
    return 0:i64
# jsig StatesView__new_0 -> i64
fn StatesView__new_0 ()
    returning i64
    (StatesView__clinit)
    local this : i64 = (jnew (deref jcid_StatesView) (deref jsize_StatesView))
    (StatesView__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StatesView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn StatesView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    loop ()
        local l_node : i64 = (jm_createElement_1__hS (deref l_document) (StreetAddressData__sget_STATES))
        if ((deref jexc) != 0:i64)
            break;
        local l_statesFile : i64 = (jr_concat (jr_concat (URLGLOBALS__s_getMainPath_0) (jgetf_LINEDATAPATH (FREEBLISKET_PATH_GLOBALS__s_getInstance_0))) (jr_str "states.txt"))
        if ((deref jexc) != 0:i64)
            break;
        local l_lineReader : i64 = (LineReader__new_1 (deref l_statesFile))
        if ((deref jexc) != 0:i64)
            break;
        loop ()
            if (jt (jm_hasNext_0 (deref l_lineReader)))
                local l_option : i64 = (jm_next_0 (deref l_lineReader))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (StreetAddressData__sget_STATE) (deref l_option)))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_node)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (StatesView__uget_logUtil this) (jgetf_FAILURE (StatesView__uget_commonStrings this)) this (jr_str "toXmlNode") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

