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
# jpackage org.allbinary.input.automation.module
# jclass DefaultListModelHelper extends Object
# jfield DefaultListModelHelper defaultListModel vector
global DefaultListModelHelper__sinit = 0:i64
# jsig DefaultListModelHelper__clinit -> i64
fn DefaultListModelHelper__clinit ()
    returning i64
    if ((deref DefaultListModelHelper__sinit) != 0:i64)
        return 0:i64
    DefaultListModelHelper__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig DefaultListModelHelper__initFields i64 -> i64
fn DefaultListModelHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DefaultListModelHelper__init_0 i64 -> i64
fn DefaultListModelHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DefaultListModelHelper__initFields this)
    (DefaultListModelHelper__uset_vector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DefaultListModelHelper__uset_defaultListModel this (DefaultListModel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DefaultListModelHelper__new_0 -> i64
fn DefaultListModelHelper__new_0 ()
    returning i64
    (DefaultListModelHelper__clinit)
    local this : i64 = (jnew (deref jcid_DefaultListModelHelper) (deref jsize_DefaultListModelHelper))
    (DefaultListModelHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DefaultListModelHelper__m_initDefaultModelList_0 i64 -> i64
fn DefaultListModelHelper__m_initDefaultModelList_0 (this)
    returning i64
    let this = (jI this)
    (DefaultListModelHelper__uset_defaultListModel this (DefaultListModel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (DefaultListModelHelper__uget_vector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N67593 : bool = true
    loop ()
        if (not (deref jfirst_N67593))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67593 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_moduleName : i64 = (jm_get_1__hI (DefaultListModelHelper__uget_vector this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addElement_1__hS (DefaultListModelHelper__uget_defaultListModel this) (deref l_moduleName))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DefaultListModelHelper__m_getListModel_0 i64 -> i64
fn DefaultListModelHelper__m_getListModel_0 (this)
    returning i64
    let this = (jI this)
    return (DefaultListModelHelper__uget_defaultListModel this)
# jsig DefaultListModelHelper__m_add_1__pS i64 i64 -> i64
fn DefaultListModelHelper__m_add_1__pS (this p_string)
    returning i64
    let this = (jI this)
    let p_string = (jI p_string)
    local l_string : i64 = p_string
    (jm_add_1__hS (DefaultListModelHelper__uget_vector this) (deref l_string))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DefaultListModelHelper__m_remove_1__pS i64 i64 -> i64
fn DefaultListModelHelper__m_remove_1__pS (this p_string)
    returning i64
    let this = (jI this)
    let p_string = (jI p_string)
    local l_string : i64 = p_string
    (jm_remove_1__hS (DefaultListModelHelper__uget_vector this) (deref l_string))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

