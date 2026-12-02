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
# jpackage org.allbinary.graphics.form.item.validation
# jclass PasswordValidator extends TextFieldItemValidator
global PasswordValidator__sinit = 0:i64
# jsig PasswordValidator__clinit -> i64
fn PasswordValidator__clinit ()
    returning i64
    if ((deref PasswordValidator__sinit) != 0:i64)
        return 0:i64
    PasswordValidator__sinit = 1:i64
    (TextFieldItemValidator__clinit)
    return 0:i64
# jsig PasswordValidator__initFields i64 -> i64
fn PasswordValidator__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PasswordValidator__init_4 i64 i64 i64 i64 i64 -> i64
fn PasswordValidator__init_4 (this p_textFieldItem p_min p_max p_allowOnEmpty)
    returning i64
    let this = (jI this)
    let p_textFieldItem = (jI p_textFieldItem)
    let p_min = (jI p_min)
    let p_max = (jI p_max)
    let p_allowOnEmpty = (jI p_allowOnEmpty)
    local l_textFieldItem : i64 = p_textFieldItem
    local l_min : i64 = p_min
    local l_max : i64 = p_max
    local l_allowOnEmpty : i64 = p_allowOnEmpty
    (TextFieldItemValidator__init_4 this (deref l_textFieldItem) (deref l_min) (deref l_max) (deref l_allowOnEmpty))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PasswordValidator__initFields this)
    return 0:i64
# jsig PasswordValidator__new_4 i64 i64 i64 i64 -> i64
fn PasswordValidator__new_4 (p_textFieldItem p_min p_max p_allowOnEmpty)
    returning i64
    let p_textFieldItem = (jI p_textFieldItem)
    let p_min = (jI p_min)
    let p_max = (jI p_max)
    let p_allowOnEmpty = (jI p_allowOnEmpty)
    (PasswordValidator__clinit)
    local this : i64 = (jnew (deref jcid_PasswordValidator) (deref jsize_PasswordValidator))
    (PasswordValidator__init_4 (deref this) p_textFieldItem p_min p_max p_allowOnEmpty)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

