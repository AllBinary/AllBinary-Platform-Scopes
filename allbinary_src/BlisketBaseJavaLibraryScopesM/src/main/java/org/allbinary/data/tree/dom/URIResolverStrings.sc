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
# jpackage org.allbinary.data.tree.dom
# jclass URIResolverStrings extends Object
# jfield URIResolverStrings IMPORT_URL ATTEMPT BASE NEW_PATH NOTE URL_GLOBAL REQUIRED_EXTENSION RESOLVE
global URIResolverStrings__sinit = 0:i64
global URIResolverStrings__sv_instance = 0:i64
# jsig URIResolverStrings__sget_instance -> i64
fn URIResolverStrings__sget_instance ()
    returning i64
    (URIResolverStrings__clinit)
    return (deref URIResolverStrings__sv_instance)
# jsig URIResolverStrings__sset_instance i64 -> i64
fn URIResolverStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (URIResolverStrings__clinit)
    URIResolverStrings__sv_instance = v
    return v
# jsig URIResolverStrings__clinit -> i64
fn URIResolverStrings__clinit ()
    returning i64
    if ((deref URIResolverStrings__sinit) != 0:i64)
        return 0:i64
    URIResolverStrings__sinit = 1:i64
    (Object__clinit)
    URIResolverStrings__sv_instance = (URIResolverStrings__new_0)
    return 0:i64
# jsig URIResolverStrings__initFields i64 -> i64
fn URIResolverStrings__initFields (this)
    returning i64
    let this = (jI this)
    (URIResolverStrings__uset_IMPORT_URL this (jr_str "/{import url}"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (URIResolverStrings__uset_ATTEMPT this (jr_str "attempt to use xsl:import: href="))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (URIResolverStrings__uset_BASE this (jr_str "\x0ABase= "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (URIResolverStrings__uset_NEW_PATH this (jr_str "\x0ANew path= "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (URIResolverStrings__uset_NOTE this (jr_str "\x0ANote: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (URIResolverStrings__uset_URL_GLOBAL this (jr_str " is a urlglobal"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (URIResolverStrings__uset_REQUIRED_EXTENSION this (jr_str "\x0ARequired Extension: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (URIResolverStrings__uset_RESOLVE this (jr_str "resolve"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig URIResolverStrings__init_0 i64 -> i64
fn URIResolverStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (URIResolverStrings__initFields this)
# jsig URIResolverStrings__new_0 -> i64
fn URIResolverStrings__new_0 ()
    returning i64
    (URIResolverStrings__clinit)
    local this : i64 = (jnew (deref jcid_URIResolverStrings) (deref jsize_URIResolverStrings))
    (URIResolverStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig URIResolverStrings__s_getInstance_0 -> i64
fn URIResolverStrings__s_getInstance_0 ()
    returning i64
    (URIResolverStrings__clinit)
    return (URIResolverStrings__sget_instance)

