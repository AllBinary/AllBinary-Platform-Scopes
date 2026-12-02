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
# jpackage org.allbinary.logic.java.anyType.clazz.loader
# jclass ClassLoaderUtil extends Object
global ClassLoaderUtil__sinit = 0:i64
# jsig ClassLoaderUtil__clinit -> i64
fn ClassLoaderUtil__clinit ()
    returning i64
    if ((deref ClassLoaderUtil__sinit) != 0:i64)
        return 0:i64
    ClassLoaderUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ClassLoaderUtil__initFields i64 -> i64
fn ClassLoaderUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ClassLoaderUtil__init_0 i64 -> i64
fn ClassLoaderUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ClassLoaderUtil__initFields this)
    return 0:i64
# jsig ClassLoaderUtil__new_0 -> i64
fn ClassLoaderUtil__new_0 ()
    returning i64
    (ClassLoaderUtil__clinit)
    local this : i64 = (jnew (deref jcid_ClassLoaderUtil) (deref jsize_ClassLoaderUtil))
    (ClassLoaderUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ClassLoaderUtil__s_getName_1__pO i64 -> i64
fn ClassLoaderUtil__s_getName_1__pO (p_anyType)
    returning i64
    let p_anyType = (jI p_anyType)
    (ClassLoaderUtil__clinit)
    local l_anyType : i64 = p_anyType
    local l_classLoader : i64 = (jm_getClassLoader_0 (jr_classNameOf (deref l_anyType)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_classLoader) != 0:i64)))
        return (jr_concat (jr_str "ClassLoader: ") (jr_classNameOf (deref l_classLoader)))
    (jthrow (Exception__new_1 (jr_str "Unable to get ClassLoader")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

