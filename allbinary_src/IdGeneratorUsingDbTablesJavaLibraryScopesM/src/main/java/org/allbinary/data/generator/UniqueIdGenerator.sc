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
# jpackage org.allbinary.data.generator
# jclass UniqueIdGenerator extends Object implements IdGeneratorInterface
# jfield UniqueIdGenerator logUtil idGeneratorEntity name
global UniqueIdGenerator__sinit = 0:i64
global UniqueIdGenerator__sv_EXT = 0:i64
# jsig UniqueIdGenerator__sget_EXT -> i64
fn UniqueIdGenerator__sget_EXT ()
    returning i64
    (UniqueIdGenerator__clinit)
    return (deref UniqueIdGenerator__sv_EXT)
# jsig UniqueIdGenerator__sset_EXT i64 -> i64
fn UniqueIdGenerator__sset_EXT (v)
    returning i64
    let v = (jI v)
    (UniqueIdGenerator__clinit)
    UniqueIdGenerator__sv_EXT = v
    return v
# jsig UniqueIdGenerator__clinit -> i64
fn UniqueIdGenerator__clinit ()
    returning i64
    if ((deref UniqueIdGenerator__sinit) != 0:i64)
        return 0:i64
    UniqueIdGenerator__sinit = 1:i64
    (Object__clinit)
    UniqueIdGenerator__sv_EXT = (jr_str ".unq")
    return 0:i64
# jsig UniqueIdGenerator__initFields i64 -> i64
fn UniqueIdGenerator__initFields (this)
    returning i64
    let this = (jI this)
    (UniqueIdGenerator__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UniqueIdGenerator__init_0 i64 -> i64
fn UniqueIdGenerator__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UniqueIdGenerator__initFields this)
    (UniqueIdGenerator__uset_idGeneratorEntity this (IdGeneratorEntityFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UniqueIdGenerator__new_0 -> i64
fn UniqueIdGenerator__new_0 ()
    returning i64
    (UniqueIdGenerator__clinit)
    local this : i64 = (jnew (deref jcid_UniqueIdGenerator) (deref jsize_UniqueIdGenerator))
    (UniqueIdGenerator__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UniqueIdGenerator__m_initialize_1__pI i64 i64 -> i64
fn UniqueIdGenerator__m_initialize_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    loop ()
        local l_vector : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (UniqueIdGenerator__uget_name this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (jm_toString_0 (Long__s_valueOf_1__hI (deref l_value))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_insert_1__hO__xBasicArrayList (UniqueIdGenerator__uget_idGeneratorEntity this) (deref l_vector))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_IDLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (UniqueIdGenerator__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "initialize") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UniqueIdGenerator__m_setFile_2__pSS i64 i64 i64 -> i64
fn UniqueIdGenerator__m_setFile_2__pSS (this p_filePathName p_name)
    returning i64
    let this = (jI this)
    let p_filePathName = (jI p_filePathName)
    let p_name = (jI p_name)
    local l_filePathName : i64 = p_filePathName
    local l_name : i64 = p_name
    (UniqueIdGenerator__uset_name this (deref l_name))
    return 0:i64
# jsig UniqueIdGenerator__m_getNext_0 i64 -> i64
fn UniqueIdGenerator__m_getNext_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_idLong : i64 = (jm_get_1__hS (UniqueIdGenerator__uget_idGeneratorEntity this) (UniqueIdGenerator__uget_name this))
        if ((deref jexc) != 0:i64)
            break;
        local l_newValue : i64 = (Long__s_valueOf_1__hL (jladd (jm_longValue_0 (deref l_idLong)) 1:i64))
        if ((deref jexc) != 0:i64)
            break;
        (jm_update_2__hSO__xString_Long (UniqueIdGenerator__uget_idGeneratorEntity this) (UniqueIdGenerator__uget_name this) (deref l_newValue))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (deref l_idLong))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_IDLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (UniqueIdGenerator__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "getNext") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

