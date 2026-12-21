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
# jpackage org.allbinary.logic.system.security.licensing
# jclass PartnerIdentifierFileUtil extends Object
# jfield PartnerIdentifierFileUtil logUtil FILE_NAME
global PartnerIdentifierFileUtil__sinit = 0:i64
global PartnerIdentifierFileUtil__sv_instance = 0:i64
# jsig PartnerIdentifierFileUtil__sget_instance -> i64
fn PartnerIdentifierFileUtil__sget_instance ()
    returning i64
    (PartnerIdentifierFileUtil__clinit)
    return (deref PartnerIdentifierFileUtil__sv_instance)
# jsig PartnerIdentifierFileUtil__sset_instance i64 -> i64
fn PartnerIdentifierFileUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (PartnerIdentifierFileUtil__clinit)
    PartnerIdentifierFileUtil__sv_instance = v
    return v
# jsig PartnerIdentifierFileUtil__clinit -> i64
fn PartnerIdentifierFileUtil__clinit ()
    returning i64
    if ((deref PartnerIdentifierFileUtil__sinit) != 0:i64)
        return 0:i64
    PartnerIdentifierFileUtil__sinit = 1:i64
    (Object__clinit)
    PartnerIdentifierFileUtil__sv_instance = (PartnerIdentifierFileUtil__new_0)
    return 0:i64
# jsig PartnerIdentifierFileUtil__initFields i64 -> i64
fn PartnerIdentifierFileUtil__initFields (this)
    returning i64
    let this = (jI this)
    (PartnerIdentifierFileUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PartnerIdentifierFileUtil__uset_FILE_NAME this (jr_str "partner.txt"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PartnerIdentifierFileUtil__init_0 i64 -> i64
fn PartnerIdentifierFileUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PartnerIdentifierFileUtil__initFields this)
# jsig PartnerIdentifierFileUtil__new_0 -> i64
fn PartnerIdentifierFileUtil__new_0 ()
    returning i64
    (PartnerIdentifierFileUtil__clinit)
    local this : i64 = (jnew (deref jcid_PartnerIdentifierFileUtil) (deref jsize_PartnerIdentifierFileUtil))
    (PartnerIdentifierFileUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PartnerIdentifierFileUtil__s_getInstance_0 -> i64
fn PartnerIdentifierFileUtil__s_getInstance_0 ()
    returning i64
    (PartnerIdentifierFileUtil__clinit)
    return (PartnerIdentifierFileUtil__sget_instance)
# jsig PartnerIdentifierFileUtil__m_get_0 i64 -> i64
fn PartnerIdentifierFileUtil__m_get_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_resourceUtil : i64 = (ResourceUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_inputStream : i64 = (jm_getResourceAsStream_1__hS (deref l_resourceUtil) (PartnerIdentifierFileUtil__uget_FILE_NAME this))
        if ((deref jexc) != 0:i64)
            break;
        local l_inputStreamReader : i64 = (InputStreamReader__new_1 (deref l_inputStream))
        if ((deref jexc) != 0:i64)
            break;
        local l_chars : i64 = (jr_newArray 30:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_read_1__hA__xcharA (deref l_inputStreamReader) (deref l_chars))
        if ((deref jexc) != 0:i64)
            break;
        local l_partnerString : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_size) > 0:i64)))
            l_partnerString = (jr_newString3 (deref l_chars) 0:i64 (deref l_size))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_close_0 (deref l_inputStreamReader))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_partnerString)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (PartnerIdentifierFileUtil__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_GET (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jgetf_NULL_STRING (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

