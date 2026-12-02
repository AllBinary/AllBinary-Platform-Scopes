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
# jclass PaymentIdGenerator extends UniqueIdGenerator
# jfield PaymentIdGenerator IDFILE
global PaymentIdGenerator__sinit = 0:i64
# jsig PaymentIdGenerator__clinit -> i64
fn PaymentIdGenerator__clinit ()
    returning i64
    if ((deref PaymentIdGenerator__sinit) != 0:i64)
        return 0:i64
    PaymentIdGenerator__sinit = 1:i64
    (UniqueIdGenerator__clinit)
    return 0:i64
# jsig PaymentIdGenerator__initFields i64 -> i64
fn PaymentIdGenerator__initFields (this)
    returning i64
    let this = (jI this)
    (PaymentIdGenerator__uset_IDFILE this (jr_str "paymentId"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentIdGenerator__init_0 i64 -> i64
fn PaymentIdGenerator__init_0 (this)
    returning i64
    let this = (jI this)
    (UniqueIdGenerator__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentIdGenerator__initFields this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (URLGLOBALS__s_getMainPath_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_INIT_PATH (PATH_GLOBALS__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (PaymentIdGenerator__uget_IDFILE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (UniqueIdGenerator__sget_EXT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UniqueIdGenerator__m_setFile_2__hSS this (jm_toString_0 (deref l_stringBuffer)) (PaymentIdGenerator__uget_IDFILE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentIdGenerator__new_0 -> i64
fn PaymentIdGenerator__new_0 ()
    returning i64
    (PaymentIdGenerator__clinit)
    local this : i64 = (jnew (deref jcid_PaymentIdGenerator) (deref jsize_PaymentIdGenerator))
    (PaymentIdGenerator__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

