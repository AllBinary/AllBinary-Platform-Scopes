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
# jpackage org.allbinary.data.tree.dom
# jclass ToDomHelper extends Object
global ToDomHelper__sinit = 0:i64
# jsig ToDomHelper__clinit -> i64
fn ToDomHelper__clinit ()
    returning i64
    if ((deref ToDomHelper__sinit) != 0:i64)
        return 0:i64
    ToDomHelper__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ToDomHelper__initFields i64 -> i64
fn ToDomHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ToDomHelper__init_0 i64 -> i64
fn ToDomHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ToDomHelper__initFields this)
    return 0:i64
# jsig ToDomHelper__new_0 -> i64
fn ToDomHelper__new_0 ()
    returning i64
    (ToDomHelper__clinit)
    local this : i64 = (jnew (deref jcid_ToDomHelper) (deref jsize_ToDomHelper))
    (ToDomHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ToDomHelper__s_convertNull_1__pS i64 -> i64
fn ToDomHelper__s_convertNull_1__pS (p_value)
    returning i64
    let p_value = (jI p_value)
    (ToDomHelper__clinit)
    local l_value : i64 = p_value
    if (jt (jb ((deref l_value) == 0:i64)))
        l_value = (jgetf_NULL_STRING (StringUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_value)

