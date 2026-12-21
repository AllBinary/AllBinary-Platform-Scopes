#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jclass Validation extends Object implements ValidationInterface
# jfield Validation commonStrings
global Validation__sinit = 0:i64
# jsig Validation__clinit -> i64
fn Validation__clinit ()
    returning i64
    if ((deref Validation__sinit) != 0:i64)
        return 0:i64
    Validation__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Validation__initFields i64 -> i64
fn Validation__initFields (this)
    returning i64
    let this = (jI this)
    (Validation__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Validation__init_0 i64 -> i64
fn Validation__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (Validation__initFields this)
# jsig Validation__new_0 -> i64
fn Validation__new_0 ()
    returning i64
    (Validation__clinit)
    local this : i64 = (jnew (deref jcid_Validation) (deref jsize_Validation))
    (Validation__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Validation__m_isValid_0 i64 -> i64
fn Validation__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Validation__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn Validation__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Validation__m_toValidationInfoDoc_0 i64 -> i64
fn Validation__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Validation__m_validationInfo_0 i64 -> i64
fn Validation__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

