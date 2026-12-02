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
# jpackage org.allbinary.logic.io.file.filter
# jclass BasicFileFilterUtil extends Object
global BasicFileFilterUtil__sinit = 0:i64
# jsig BasicFileFilterUtil__clinit -> i64
fn BasicFileFilterUtil__clinit ()
    returning i64
    if ((deref BasicFileFilterUtil__sinit) != 0:i64)
        return 0:i64
    BasicFileFilterUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicFileFilterUtil__initFields i64 -> i64
fn BasicFileFilterUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicFileFilterUtil__init_0 i64 -> i64
fn BasicFileFilterUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicFileFilterUtil__initFields this)
    return 0:i64
# jsig BasicFileFilterUtil__new_0 -> i64
fn BasicFileFilterUtil__new_0 ()
    returning i64
    (BasicFileFilterUtil__clinit)
    local this : i64 = (jnew (deref jcid_BasicFileFilterUtil) (deref jsize_BasicFileFilterUtil))
    (BasicFileFilterUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicFileFilterUtil__s_getInstance_1__pS i64 -> i64
fn BasicFileFilterUtil__s_getInstance_1__pS (p_extension)
    returning i64
    let p_extension = (jI p_extension)
    (BasicFileFilterUtil__clinit)
    local l_extension : i64 = p_extension
    local l_vector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (deref l_extension))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_includeFileExtensionsBooleanFileVisitor : i64 = (IncludeFileExtensionsBooleanFileVisitor__new_1 (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (VisitorFileFilter__new_1 (deref l_includeFileExtensionsBooleanFileVisitor))

