#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2002 AllBinary 
# *  
# * By agreeing to this license you and any business entity you represent are 
# * legally bound to the AllBinary Open License Version 1 legal agreement. 
# *  
# * You may obtain the AllBinary Open License Version 1 legal agreement from 
# * AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
# *  
# * Created By: Travis Berthelot  
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.game.layer.capital.event
# jclass CapitalEvent extends AllBinaryEventObject
# jfield CapitalEvent value
global CapitalEvent__sinit = 0:i64
# jsig CapitalEvent__clinit -> i64
fn CapitalEvent__clinit ()
    returning i64
    if ((deref CapitalEvent__sinit) != 0:i64)
        return 0:i64
    CapitalEvent__sinit = 1:i64
    (AllBinaryEventObject__clinit)
    return 0:i64
# jsig CapitalEvent__initFields i64 -> i64
fn CapitalEvent__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CapitalEvent__init_1 i64 i64 -> i64
fn CapitalEvent__init_1 (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (AllBinaryEventObject__init_1 this (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CapitalEvent__initFields this)
    return 0:i64
# jsig CapitalEvent__new_1 i64 -> i64
fn CapitalEvent__new_1 (p_anyType)
    returning i64
    let p_anyType = (jI p_anyType)
    (CapitalEvent__clinit)
    local this : i64 = (jnew (deref jcid_CapitalEvent) (deref jsize_CapitalEvent))
    (CapitalEvent__init_1 (deref this) p_anyType)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CapitalEvent__m_toString_0 i64 -> i64
fn CapitalEvent__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "CapitalEvent: Value: \x0A"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getValue_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig CapitalEvent__m_getValue_0 i64 -> i64
fn CapitalEvent__m_getValue_0 (this)
    returning i64
    let this = (jI this)
    return (CapitalEvent__uget_value this)
# jsig CapitalEvent__m_setValue_1__pI i64 i64 -> i64
fn CapitalEvent__m_setValue_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (CapitalEvent__uset_value this (deref l_value))
    return 0:i64

