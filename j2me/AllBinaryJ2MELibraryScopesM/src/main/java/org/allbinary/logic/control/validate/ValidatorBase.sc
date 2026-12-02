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
# jpackage org.allbinary.logic.control.validate
# jclass ValidatorBase extends Object implements ValidatorBaseInterface
global ValidatorBase__sinit = 0:i64
global ValidatorBase__sv_instance = 0:i64
# jsig ValidatorBase__sget_instance -> i64
fn ValidatorBase__sget_instance ()
    returning i64
    (ValidatorBase__clinit)
    return (deref ValidatorBase__sv_instance)
# jsig ValidatorBase__sset_instance i64 -> i64
fn ValidatorBase__sset_instance (v)
    returning i64
    let v = (jI v)
    (ValidatorBase__clinit)
    ValidatorBase__sv_instance = v
    return v
# jsig ValidatorBase__clinit -> i64
fn ValidatorBase__clinit ()
    returning i64
    if ((deref ValidatorBase__sinit) != 0:i64)
        return 0:i64
    ValidatorBase__sinit = 1:i64
    (Object__clinit)
    ValidatorBase__sv_instance = (ValidatorBase__new_0)
    return 0:i64
# jsig ValidatorBase__initFields i64 -> i64
fn ValidatorBase__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ValidatorBase__s_getInstance_0 -> i64
fn ValidatorBase__s_getInstance_0 ()
    returning i64
    (ValidatorBase__clinit)
    return (ValidatorBase__sget_instance)
# jsig ValidatorBase__init_0 i64 -> i64
fn ValidatorBase__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ValidatorBase__initFields this)
    return 0:i64
# jsig ValidatorBase__new_0 -> i64
fn ValidatorBase__new_0 ()
    returning i64
    (ValidatorBase__clinit)
    local this : i64 = (jnew (deref jcid_ValidatorBase) (deref jsize_ValidatorBase))
    (ValidatorBase__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ValidatorBase__m_isValid_0 i64 -> i64
fn ValidatorBase__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_TRUE (BooleanFactory__s_getInstance_0))
# jsig ValidatorBase__m_validationInfo_0 i64 -> i64
fn ValidatorBase__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
# jsig ValidatorBase__m_toHashtable_0 i64 -> i64
fn ValidatorBase__m_toHashtable_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_NULL_TABLE (StdUtil__s_getInstance_0))
# jsig ValidatorBase__m_toList_0 i64 -> i64
fn ValidatorBase__m_toList_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0))

