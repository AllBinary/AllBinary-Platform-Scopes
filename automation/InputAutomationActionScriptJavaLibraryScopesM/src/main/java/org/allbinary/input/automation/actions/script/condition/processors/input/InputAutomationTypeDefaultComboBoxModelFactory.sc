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
# jclass InputAutomationTypeDefaultComboBoxModelFactory extends Object
global InputAutomationTypeDefaultComboBoxModelFactory__sinit = 0:i64
# jsig InputAutomationTypeDefaultComboBoxModelFactory__clinit -> i64
fn InputAutomationTypeDefaultComboBoxModelFactory__clinit ()
    returning i64
    if ((deref InputAutomationTypeDefaultComboBoxModelFactory__sinit) != 0:i64)
        return 0:i64
    InputAutomationTypeDefaultComboBoxModelFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InputAutomationTypeDefaultComboBoxModelFactory__initFields i64 -> i64
fn InputAutomationTypeDefaultComboBoxModelFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputAutomationTypeDefaultComboBoxModelFactory__init_0 i64 -> i64
fn InputAutomationTypeDefaultComboBoxModelFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationTypeDefaultComboBoxModelFactory__initFields this)
    return 0:i64
# jsig InputAutomationTypeDefaultComboBoxModelFactory__new_0 -> i64
fn InputAutomationTypeDefaultComboBoxModelFactory__new_0 ()
    returning i64
    (InputAutomationTypeDefaultComboBoxModelFactory__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationTypeDefaultComboBoxModelFactory) (deref jsize_InputAutomationTypeDefaultComboBoxModelFactory))
    (InputAutomationTypeDefaultComboBoxModelFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationTypeDefaultComboBoxModelFactory__s_getInstance_0 -> i64
fn InputAutomationTypeDefaultComboBoxModelFactory__s_getInstance_0 ()
    returning i64
    (InputAutomationTypeDefaultComboBoxModelFactory__clinit)
    local l_defaultComboBoxModel : i64 = (DefaultComboBoxModel__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_set : i64 = (jm_keySet_0 (jm_get_0 (InputRobotFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nameArray : i64 = (jm_toArray_0 (deref l_set))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_nameArray))
    local l_index : i64 = 0:i64
    local jfirst_N67200 : bool = true
    loop ()
        if (not (deref jfirst_N67200))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67200 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_addElement_1__hO__xString (deref l_defaultComboBoxModel) (jr_aget (deref l_nameArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_defaultComboBoxModel)

