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
# jpackage org.allbinary.logic.system.hardware.components
# jclass Component extends Object
# jfield Component name
global Component__sinit = 0:i64
# jsig Component__clinit -> i64
fn Component__clinit ()
    returning i64
    if ((deref Component__sinit) != 0:i64)
        return 0:i64
    Component__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Component__initFields i64 -> i64
fn Component__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Component__init_1 i64 i64 -> i64
fn Component__init_1 (this p_componentName)
    returning i64
    let this = (jI this)
    let p_componentName = (jI p_componentName)
    local l_componentName : i64 = p_componentName
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Component__initFields this)
    (Component__uset_name this (deref l_componentName))
    return 0:i64
# jsig Component__new_1 i64 -> i64
fn Component__new_1 (p_componentName)
    returning i64
    let p_componentName = (jI p_componentName)
    (Component__clinit)
    local this : i64 = (jnew (deref jcid_Component) (deref jsize_Component))
    (Component__init_1 (deref this) p_componentName)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Component__m_toString_0 i64 -> i64
fn Component__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (Component__uget_name this)

