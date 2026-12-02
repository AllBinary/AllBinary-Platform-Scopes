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
# jpackage admin.taghelpers
# jclass TagHelper extends Object implements TagHelperInterface
# jfield TagHelper commonStrings
global TagHelper__sinit = 0:i64
# jsig TagHelper__clinit -> i64
fn TagHelper__clinit ()
    returning i64
    if ((deref TagHelper__sinit) != 0:i64)
        return 0:i64
    TagHelper__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TagHelper__initFields i64 -> i64
fn TagHelper__initFields (this)
    returning i64
    let this = (jI this)
    (TagHelper__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TagHelper__init_0 i64 -> i64
fn TagHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TagHelper__initFields this)
# jsig TagHelper__new_0 -> i64
fn TagHelper__new_0 ()
    returning i64
    (TagHelper__clinit)
    local this : i64 = (jnew (deref jcid_TagHelper) (deref jsize_TagHelper))
    (TagHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

