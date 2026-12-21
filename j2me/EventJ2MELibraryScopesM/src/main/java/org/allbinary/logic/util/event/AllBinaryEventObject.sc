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
# jpackage org.allbinary.logic.util.event
# jclass AllBinaryEventObject extends Object
# jfield AllBinaryEventObject source
global AllBinaryEventObject__sinit = 0:i64
global AllBinaryEventObject__sv_NULL_EVENT = 0:i64
# jsig AllBinaryEventObject__sget_NULL_EVENT -> i64
fn AllBinaryEventObject__sget_NULL_EVENT ()
    returning i64
    (AllBinaryEventObject__clinit)
    return (deref AllBinaryEventObject__sv_NULL_EVENT)
# jsig AllBinaryEventObject__sset_NULL_EVENT i64 -> i64
fn AllBinaryEventObject__sset_NULL_EVENT (v)
    returning i64
    let v = (jI v)
    (AllBinaryEventObject__clinit)
    AllBinaryEventObject__sv_NULL_EVENT = v
    return v
# jsig AllBinaryEventObject__clinit -> i64
fn AllBinaryEventObject__clinit ()
    returning i64
    if ((deref AllBinaryEventObject__sinit) != 0:i64)
        return 0:i64
    AllBinaryEventObject__sinit = 1:i64
    (Object__clinit)
    AllBinaryEventObject__sv_NULL_EVENT = (AllBinaryEventObject__new_1 (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))
    return 0:i64
# jsig AllBinaryEventObject__initFields i64 -> i64
fn AllBinaryEventObject__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryEventObject__init_1 i64 i64 -> i64
fn AllBinaryEventObject__init_1 (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryEventObject__initFields this)
    (AllBinaryEventObject__uset_source this (deref l_anyType))
    return 0:i64
# jsig AllBinaryEventObject__new_1 i64 -> i64
fn AllBinaryEventObject__new_1 (p_anyType)
    returning i64
    let p_anyType = (jI p_anyType)
    (AllBinaryEventObject__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryEventObject) (deref jsize_AllBinaryEventObject))
    (AllBinaryEventObject__init_1 (deref this) p_anyType)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryEventObject__m_getSource_0 i64 -> i64
fn AllBinaryEventObject__m_getSource_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryEventObject__uget_source this)
# jsig AllBinaryEventObject__m_setSource_1__pO__xAny i64 i64 -> i64
fn AllBinaryEventObject__m_setSource_1__pO__xAny (this p_source)
    returning i64
    let this = (jI this)
    let p_source = (jI p_source)
    local l_source : i64 = p_source
    (AllBinaryEventObject__uset_source this (deref l_source))
    return 0:i64

