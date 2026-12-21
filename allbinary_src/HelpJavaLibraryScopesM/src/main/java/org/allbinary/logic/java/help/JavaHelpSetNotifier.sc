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
# jpackage org.allbinary.logic.java.help
# jclass JavaHelpSetNotifier extends Object
global JavaHelpSetNotifier__sinit = 0:i64
global JavaHelpSetNotifier__sv_vector = 0:i64
# jsig JavaHelpSetNotifier__sget_vector -> i64
fn JavaHelpSetNotifier__sget_vector ()
    returning i64
    (JavaHelpSetNotifier__clinit)
    return (deref JavaHelpSetNotifier__sv_vector)
# jsig JavaHelpSetNotifier__sset_vector i64 -> i64
fn JavaHelpSetNotifier__sset_vector (v)
    returning i64
    let v = (jI v)
    (JavaHelpSetNotifier__clinit)
    JavaHelpSetNotifier__sv_vector = v
    return v
# jsig JavaHelpSetNotifier__clinit -> i64
fn JavaHelpSetNotifier__clinit ()
    returning i64
    if ((deref JavaHelpSetNotifier__sinit) != 0:i64)
        return 0:i64
    JavaHelpSetNotifier__sinit = 1:i64
    (Object__clinit)
    JavaHelpSetNotifier__sv_vector = (BasicArrayListD__new_0)
    return 0:i64
# jsig JavaHelpSetNotifier__initFields i64 -> i64
fn JavaHelpSetNotifier__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig JavaHelpSetNotifier__init_0 i64 -> i64
fn JavaHelpSetNotifier__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (JavaHelpSetNotifier__initFields this)
    return 0:i64
# jsig JavaHelpSetNotifier__new_0 -> i64
fn JavaHelpSetNotifier__new_0 ()
    returning i64
    (JavaHelpSetNotifier__clinit)
    local this : i64 = (jnew (deref jcid_JavaHelpSetNotifier) (deref jsize_JavaHelpSetNotifier))
    (JavaHelpSetNotifier__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig JavaHelpSetNotifier__s_get_0 -> i64
fn JavaHelpSetNotifier__s_get_0 ()
    returning i64
    (JavaHelpSetNotifier__clinit)
    return (JavaHelpSetNotifier__sget_vector)
# jsig JavaHelpSetNotifier__s_isNotified_1__pO i64 -> i64
fn JavaHelpSetNotifier__s_isNotified_1__pO (p_helpSet)
    returning i64
    let p_helpSet = (jI p_helpSet)
    (JavaHelpSetNotifier__clinit)
    local l_helpSet : i64 = p_helpSet
    local l_isNotified : i64 = 0:i64
    local l_url : i64 = (jm_getHelpSetURL_0 (deref l_helpSet))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (JavaHelpSetNotifier__sget_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_urlArray : i64 = (jm_toArray_0 (JavaHelpSetNotifier__sget_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N67186 : bool = true
    loop ()
        if (not (deref jfirst_N67186))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N67186 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        local l_nextURL : i64 = (jr_aget (deref l_urlArray) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (jm_toString_0 (deref l_url)) (jm_toString_0 (deref l_nextURL))) == 0:i64)))
            l_isNotified = 1:i64
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xURL (JavaHelpSetNotifier__sget_vector) (deref l_url))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_isNotified)

