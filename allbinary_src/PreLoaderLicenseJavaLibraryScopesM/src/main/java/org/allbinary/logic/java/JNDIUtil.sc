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
# jpackage org.allbinary.logic.java
# jclass JNDIUtil extends Object
global JNDIUtil__sinit = 0:i64
# jsig JNDIUtil__clinit -> i64
fn JNDIUtil__clinit ()
    returning i64
    if ((deref JNDIUtil__sinit) != 0:i64)
        return 0:i64
    JNDIUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig JNDIUtil__initFields i64 -> i64
fn JNDIUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig JNDIUtil__init_0 i64 -> i64
fn JNDIUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (JNDIUtil__initFields this)
# jsig JNDIUtil__new_0 -> i64
fn JNDIUtil__new_0 ()
    returning i64
    (JNDIUtil__clinit)
    local this : i64 = (jnew (deref jcid_JNDIUtil) (deref jsize_JNDIUtil))
    (JNDIUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

