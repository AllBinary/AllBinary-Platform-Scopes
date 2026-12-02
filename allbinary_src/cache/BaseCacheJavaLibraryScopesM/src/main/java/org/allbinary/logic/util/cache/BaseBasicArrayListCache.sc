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
# jpackage org.allbinary.logic.util.cache
# jclass BaseBasicArrayListCache extends Object
# jfield BaseBasicArrayListCache list
global BaseBasicArrayListCache__sinit = 0:i64
# jsig BaseBasicArrayListCache__clinit -> i64
fn BaseBasicArrayListCache__clinit ()
    returning i64
    if ((deref BaseBasicArrayListCache__sinit) != 0:i64)
        return 0:i64
    BaseBasicArrayListCache__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BaseBasicArrayListCache__initFields i64 -> i64
fn BaseBasicArrayListCache__initFields (this)
    returning i64
    let this = (jI this)
    (BaseBasicArrayListCache__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseBasicArrayListCache__init_0 i64 -> i64
fn BaseBasicArrayListCache__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BaseBasicArrayListCache__initFields this)
# jsig BaseBasicArrayListCache__new_0 -> i64
fn BaseBasicArrayListCache__new_0 ()
    returning i64
    (BaseBasicArrayListCache__clinit)
    local this : i64 = (jnew (deref jcid_BaseBasicArrayListCache) (deref jsize_BaseBasicArrayListCache))
    (BaseBasicArrayListCache__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BaseBasicArrayListCache__m_log_0 i64 -> i64
fn BaseBasicArrayListCache__m_log_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "S: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (BaseBasicArrayListCache__uget_list this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

