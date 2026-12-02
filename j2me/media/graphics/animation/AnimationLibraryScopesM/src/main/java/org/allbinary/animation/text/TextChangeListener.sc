#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.animation.text
# jclass TextChangeListener extends Object
global TextChangeListener__sinit = 0:i64
global TextChangeListener__sv_instance = 0:i64
# jsig TextChangeListener__sget_instance -> i64
fn TextChangeListener__sget_instance ()
    returning i64
    (TextChangeListener__clinit)
    return (deref TextChangeListener__sv_instance)
# jsig TextChangeListener__sset_instance i64 -> i64
fn TextChangeListener__sset_instance (v)
    returning i64
    let v = (jI v)
    (TextChangeListener__clinit)
    TextChangeListener__sv_instance = v
    return v
# jsig TextChangeListener__clinit -> i64
fn TextChangeListener__clinit ()
    returning i64
    if ((deref TextChangeListener__sinit) != 0:i64)
        return 0:i64
    TextChangeListener__sinit = 1:i64
    (Object__clinit)
    TextChangeListener__sv_instance = (TextChangeListener__new_0)
    return 0:i64
# jsig TextChangeListener__initFields i64 -> i64
fn TextChangeListener__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TextChangeListener__init_0 i64 -> i64
fn TextChangeListener__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TextChangeListener__initFields this)
# jsig TextChangeListener__new_0 -> i64
fn TextChangeListener__new_0 ()
    returning i64
    (TextChangeListener__clinit)
    local this : i64 = (jnew (deref jcid_TextChangeListener) (deref jsize_TextChangeListener))
    (TextChangeListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TextChangeListener__s_getInstance_0 -> i64
fn TextChangeListener__s_getInstance_0 ()
    returning i64
    (TextChangeListener__clinit)
    return (TextChangeListener__sget_instance)
# jsig TextChangeListener__m_onMeasure_0 i64 -> i64
fn TextChangeListener__m_onMeasure_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

