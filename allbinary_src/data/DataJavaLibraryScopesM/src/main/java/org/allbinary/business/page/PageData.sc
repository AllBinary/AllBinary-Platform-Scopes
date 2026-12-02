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
# jpackage org.allbinary.business.page
# jclass PageData extends Object
# jfield PageData NAME
global PageData__sinit = 0:i64
global PageData__sv_instance = 0:i64
# jsig PageData__sget_instance -> i64
fn PageData__sget_instance ()
    returning i64
    (PageData__clinit)
    return (deref PageData__sv_instance)
# jsig PageData__sset_instance i64 -> i64
fn PageData__sset_instance (v)
    returning i64
    let v = (jI v)
    (PageData__clinit)
    PageData__sv_instance = v
    return v
# jsig PageData__clinit -> i64
fn PageData__clinit ()
    returning i64
    if ((deref PageData__sinit) != 0:i64)
        return 0:i64
    PageData__sinit = 1:i64
    (Object__clinit)
    PageData__sv_instance = (PageData__new_0)
    return 0:i64
# jsig PageData__initFields i64 -> i64
fn PageData__initFields (this)
    returning i64
    let this = (jI this)
    (PageData__uset_NAME this (jr_str "PAGE_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PageData__s_getInstance_0 -> i64
fn PageData__s_getInstance_0 ()
    returning i64
    (PageData__clinit)
    return (PageData__sget_instance)
# jsig PageData__init_0 i64 -> i64
fn PageData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PageData__initFields this)
    return 0:i64
# jsig PageData__new_0 -> i64
fn PageData__new_0 ()
    returning i64
    (PageData__clinit)
    local this : i64 = (jnew (deref jcid_PageData) (deref jsize_PageData))
    (PageData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

