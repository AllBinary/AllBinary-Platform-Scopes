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
# jpackage org.allbinary.audio
# jclass AudioContentTypeData extends Object
# jfield AudioContentTypeData name
global AudioContentTypeData__sinit = 0:i64
# jsig AudioContentTypeData__clinit -> i64
fn AudioContentTypeData__clinit ()
    returning i64
    if ((deref AudioContentTypeData__sinit) != 0:i64)
        return 0:i64
    AudioContentTypeData__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AudioContentTypeData__initFields i64 -> i64
fn AudioContentTypeData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AudioContentTypeData__init_1 i64 i64 -> i64
fn AudioContentTypeData__init_1 (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AudioContentTypeData__initFields this)
    (AudioContentTypeData__uset_name this (deref l_name))
    return 0:i64
# jsig AudioContentTypeData__new_1 i64 -> i64
fn AudioContentTypeData__new_1 (p_name)
    returning i64
    let p_name = (jI p_name)
    (AudioContentTypeData__clinit)
    local this : i64 = (jnew (deref jcid_AudioContentTypeData) (deref jsize_AudioContentTypeData))
    (AudioContentTypeData__init_1 (deref this) p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AudioContentTypeData__m_getName_0 i64 -> i64
fn AudioContentTypeData__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (AudioContentTypeData__uget_name this)

