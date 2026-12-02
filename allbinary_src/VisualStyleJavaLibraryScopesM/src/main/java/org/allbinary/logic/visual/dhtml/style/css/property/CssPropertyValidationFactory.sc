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
# jpackage org.allbinary.logic.visual.dhtml.style.css.property
# jclass CssPropertyValidationFactory extends Object
global CssPropertyValidationFactory__sinit = 0:i64
# jsig CssPropertyValidationFactory__clinit -> i64
fn CssPropertyValidationFactory__clinit ()
    returning i64
    if ((deref CssPropertyValidationFactory__sinit) != 0:i64)
        return 0:i64
    CssPropertyValidationFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CssPropertyValidationFactory__initFields i64 -> i64
fn CssPropertyValidationFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CssPropertyValidationFactory__init_0 i64 -> i64
fn CssPropertyValidationFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CssPropertyValidationFactory__initFields this)
    return 0:i64
# jsig CssPropertyValidationFactory__new_0 -> i64
fn CssPropertyValidationFactory__new_0 ()
    returning i64
    (CssPropertyValidationFactory__clinit)
    local this : i64 = (jnew (deref jcid_CssPropertyValidationFactory) (deref jsize_CssPropertyValidationFactory))
    (CssPropertyValidationFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CssPropertyValidationFactory__s_getInstance_1__pO i64 -> i64
fn CssPropertyValidationFactory__s_getInstance_1__pO (p_node)
    returning i64
    let p_node = (jI p_node)
    (CssPropertyValidationFactory__clinit)
    local l_node : i64 = p_node
    return (FontFamilyValidation__new_1 (deref l_node))

