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
# jclass KeyCharDefaultComboBoxModelFactory extends Object
global KeyCharDefaultComboBoxModelFactory__sinit = 0:i64
# jsig KeyCharDefaultComboBoxModelFactory__clinit -> i64
fn KeyCharDefaultComboBoxModelFactory__clinit ()
    returning i64
    if ((deref KeyCharDefaultComboBoxModelFactory__sinit) != 0:i64)
        return 0:i64
    KeyCharDefaultComboBoxModelFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig KeyCharDefaultComboBoxModelFactory__initFields i64 -> i64
fn KeyCharDefaultComboBoxModelFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig KeyCharDefaultComboBoxModelFactory__init_0 i64 -> i64
fn KeyCharDefaultComboBoxModelFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (KeyCharDefaultComboBoxModelFactory__initFields this)
    return 0:i64
# jsig KeyCharDefaultComboBoxModelFactory__new_0 -> i64
fn KeyCharDefaultComboBoxModelFactory__new_0 ()
    returning i64
    (KeyCharDefaultComboBoxModelFactory__clinit)
    local this : i64 = (jnew (deref jcid_KeyCharDefaultComboBoxModelFactory) (deref jsize_KeyCharDefaultComboBoxModelFactory))
    (KeyCharDefaultComboBoxModelFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig KeyCharDefaultComboBoxModelFactory__s_getInstance_0 -> i64
fn KeyCharDefaultComboBoxModelFactory__s_getInstance_0 ()
    returning i64
    (KeyCharDefaultComboBoxModelFactory__clinit)
    local l_defaultComboBoxModel : i64 = (DefaultComboBoxModel__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keyArray : i64 = (KeySingletonFactory__s_getArray_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N66921 : bool = true
    loop ()
        if (not (deref jfirst_N66921))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N66921 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_keyArray))))))
            break;
        local l_nextKey : i64 = (jr_aget (deref l_keyArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_keyStroke : i64 = (KeyStroke__s_getKeyStroke_2__hII (jm_intValue_0 (deref l_nextKey)) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_keyChar : i64 = (KeyStrokeMap__s_getChar_1__hO__xKeyStroke (deref l_keyStroke))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addElement_1__hS (deref l_defaultComboBoxModel) (jr_strOfChar (deref l_keyChar)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_defaultComboBoxModel)

