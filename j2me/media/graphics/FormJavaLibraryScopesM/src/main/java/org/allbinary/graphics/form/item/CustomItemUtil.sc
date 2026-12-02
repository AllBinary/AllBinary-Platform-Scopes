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
# jpackage org.allbinary.graphics.form.item
# jclass CustomItemUtil extends Object
# jfield CustomItemUtil CUSTOM_ITEM_ARRAY
global CustomItemUtil__sinit = 0:i64
global CustomItemUtil__sv_instance = 0:i64
# jsig CustomItemUtil__sget_instance -> i64
fn CustomItemUtil__sget_instance ()
    returning i64
    (CustomItemUtil__clinit)
    return (deref CustomItemUtil__sv_instance)
# jsig CustomItemUtil__sset_instance i64 -> i64
fn CustomItemUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (CustomItemUtil__clinit)
    CustomItemUtil__sv_instance = v
    return v
# jsig CustomItemUtil__clinit -> i64
fn CustomItemUtil__clinit ()
    returning i64
    if ((deref CustomItemUtil__sinit) != 0:i64)
        return 0:i64
    CustomItemUtil__sinit = 1:i64
    (Object__clinit)
    CustomItemUtil__sv_instance = (CustomItemUtil__new_0)
    return 0:i64
# jsig CustomItemUtil__initFields i64 -> i64
fn CustomItemUtil__initFields (this)
    returning i64
    let this = (jI this)
    (CustomItemUtil__uset_CUSTOM_ITEM_ARRAY this (jr_newArray 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomItemUtil__init_0 i64 -> i64
fn CustomItemUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CustomItemUtil__initFields this)
# jsig CustomItemUtil__new_0 -> i64
fn CustomItemUtil__new_0 ()
    returning i64
    (CustomItemUtil__clinit)
    local this : i64 = (jnew (deref jcid_CustomItemUtil) (deref jsize_CustomItemUtil))
    (CustomItemUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CustomItemUtil__s_getInstance_0 -> i64
fn CustomItemUtil__s_getInstance_0 ()
    returning i64
    (CustomItemUtil__clinit)
    return (CustomItemUtil__sget_instance)

