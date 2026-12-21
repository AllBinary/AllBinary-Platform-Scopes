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
# jclass GenericValidator extends ValidatorBase
global GenericValidator__sinit = 0:i64
# jsig GenericValidator__clinit -> i64
fn GenericValidator__clinit ()
    returning i64
    if ((deref GenericValidator__sinit) != 0:i64)
        return 0:i64
    GenericValidator__sinit = 1:i64
    (ValidatorBase__clinit)
    return 0:i64
# jsig GenericValidator__initFields i64 -> i64
fn GenericValidator__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericValidator__init_0 i64 -> i64
fn GenericValidator__init_0 (this)
    returning i64
    let this = (jI this)
    (ValidatorBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericValidator__initFields this)
    return 0:i64
# jsig GenericValidator__new_0 -> i64
fn GenericValidator__new_0 ()
    returning i64
    (GenericValidator__clinit)
    local this : i64 = (jnew (deref jcid_GenericValidator) (deref jsize_GenericValidator))
    (GenericValidator__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericValidator__m_toValidationInfoDoc_0 i64 -> i64
fn GenericValidator__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericValidator__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn GenericValidator__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64

