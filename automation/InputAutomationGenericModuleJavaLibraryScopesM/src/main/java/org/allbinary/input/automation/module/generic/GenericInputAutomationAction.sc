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
# jpackage org.allbinary.input.automation.module.generic
# jclass GenericInputAutomationAction extends Object implements InputAutomationActionInterface
global GenericInputAutomationAction__sinit = 0:i64
# jsig GenericInputAutomationAction__clinit -> i64
fn GenericInputAutomationAction__clinit ()
    returning i64
    if ((deref GenericInputAutomationAction__sinit) != 0:i64)
        return 0:i64
    GenericInputAutomationAction__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GenericInputAutomationAction__initFields i64 -> i64
fn GenericInputAutomationAction__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericInputAutomationAction__init_0 i64 -> i64
fn GenericInputAutomationAction__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericInputAutomationAction__initFields this)
    return 0:i64
# jsig GenericInputAutomationAction__new_0 -> i64
fn GenericInputAutomationAction__new_0 ()
    returning i64
    (GenericInputAutomationAction__clinit)
    local this : i64 = (jnew (deref jcid_GenericInputAutomationAction) (deref jsize_GenericInputAutomationAction))
    (GenericInputAutomationAction__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericInputAutomationAction__m_test_0 i64 -> i64
fn GenericInputAutomationAction__m_test_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericInputAutomationAction__m_getInputRobotInterfaceArray_0 i64 -> i64
fn GenericInputAutomationAction__m_getInputRobotInterfaceArray_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

