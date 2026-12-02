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
# jpackage org.allbinary.input.automation.actions.script.condition.processors.input
# jclass KeyNameDefaultComboBoxModelFactory extends Object
global KeyNameDefaultComboBoxModelFactory__sinit = 0:i64
# jsig KeyNameDefaultComboBoxModelFactory__clinit -> i64
fn KeyNameDefaultComboBoxModelFactory__clinit ()
    returning i64
    if ((deref KeyNameDefaultComboBoxModelFactory__sinit) != 0:i64)
        return 0:i64
    KeyNameDefaultComboBoxModelFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig KeyNameDefaultComboBoxModelFactory__initFields i64 -> i64
fn KeyNameDefaultComboBoxModelFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig KeyNameDefaultComboBoxModelFactory__init_0 i64 -> i64
fn KeyNameDefaultComboBoxModelFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (KeyNameDefaultComboBoxModelFactory__initFields this)
    return 0:i64
# jsig KeyNameDefaultComboBoxModelFactory__new_0 -> i64
fn KeyNameDefaultComboBoxModelFactory__new_0 ()
    returning i64
    (KeyNameDefaultComboBoxModelFactory__clinit)
    local this : i64 = (jnew (deref jcid_KeyNameDefaultComboBoxModelFactory) (deref jsize_KeyNameDefaultComboBoxModelFactory))
    (KeyNameDefaultComboBoxModelFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig KeyNameDefaultComboBoxModelFactory__s_getInstance_0 -> i64
fn KeyNameDefaultComboBoxModelFactory__s_getInstance_0 ()
    returning i64
    (KeyNameDefaultComboBoxModelFactory__clinit)
    local l_defaultComboBoxModel : i64 = (DefaultComboBoxModel__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keyArray : i64 = (KeySingletonFactory__s_getArray_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N66702 : bool = true
    loop ()
        if (not (deref jfirst_N66702))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N66702 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_keyArray))))))
            break;
        local l_keyAsString : i64 = (AwtKeyEvent__s_getKeyText_1__hO (jr_aget (deref l_keyArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addElement_1__hS (deref l_defaultComboBoxModel) (deref l_keyAsString))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_defaultComboBoxModel)

