#
# * 
# * To change this license header, choose License Headers in Project Properties. 
# * To change this template file, choose Tools | Templates 
# * and open the template in the editor.  
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.input.automation.actions.script
# jclass JTreeInterfaceFactory extends Object
# jfield JTreeInterfaceFactory jTreeInterface
global JTreeInterfaceFactory__sinit = 0:i64
global JTreeInterfaceFactory__sv_instance = 0:i64
# jsig JTreeInterfaceFactory__sget_instance -> i64
fn JTreeInterfaceFactory__sget_instance ()
    returning i64
    (JTreeInterfaceFactory__clinit)
    return (deref JTreeInterfaceFactory__sv_instance)
# jsig JTreeInterfaceFactory__sset_instance i64 -> i64
fn JTreeInterfaceFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (JTreeInterfaceFactory__clinit)
    JTreeInterfaceFactory__sv_instance = v
    return v
# jsig JTreeInterfaceFactory__clinit -> i64
fn JTreeInterfaceFactory__clinit ()
    returning i64
    if ((deref JTreeInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    JTreeInterfaceFactory__sinit = 1:i64
    (Object__clinit)
    JTreeInterfaceFactory__sv_instance = (JTreeInterfaceFactory__new_0)
    return 0:i64
# jsig JTreeInterfaceFactory__initFields i64 -> i64
fn JTreeInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig JTreeInterfaceFactory__init_0 i64 -> i64
fn JTreeInterfaceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (JTreeInterfaceFactory__initFields this)
# jsig JTreeInterfaceFactory__new_0 -> i64
fn JTreeInterfaceFactory__new_0 ()
    returning i64
    (JTreeInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_JTreeInterfaceFactory) (deref jsize_JTreeInterfaceFactory))
    (JTreeInterfaceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig JTreeInterfaceFactory__s_getInstance_0 -> i64
fn JTreeInterfaceFactory__s_getInstance_0 ()
    returning i64
    (JTreeInterfaceFactory__clinit)
    return (JTreeInterfaceFactory__sget_instance)
# jsig JTreeInterfaceFactory__m_set_1__pO__xJTreeInterface i64 i64 -> i64
fn JTreeInterfaceFactory__m_set_1__pO__xJTreeInterface (this p_jTreeInterface)
    returning i64
    let this = (jI this)
    let p_jTreeInterface = (jI p_jTreeInterface)
    local l_jTreeInterface : i64 = p_jTreeInterface
    (JTreeInterfaceFactory__uset_jTreeInterface this (deref l_jTreeInterface))
    return 0:i64
# jsig JTreeInterfaceFactory__m_getJTreeInterface_0 i64 -> i64
fn JTreeInterfaceFactory__m_getJTreeInterface_0 (this)
    returning i64
    let this = (jI this)
    return (JTreeInterfaceFactory__uget_jTreeInterface this)

