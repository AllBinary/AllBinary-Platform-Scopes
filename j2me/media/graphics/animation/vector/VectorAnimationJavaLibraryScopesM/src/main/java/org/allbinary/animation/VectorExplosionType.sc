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
# jpackage org.allbinary.animation
# jclass VectorExplosionType extends Object
global VectorExplosionType__sinit = 0:i64
# jsig VectorExplosionType__clinit -> i64
fn VectorExplosionType__clinit ()
    returning i64
    if ((deref VectorExplosionType__sinit) != 0:i64)
        return 0:i64
    VectorExplosionType__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig VectorExplosionType__initFields i64 -> i64
fn VectorExplosionType__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig VectorExplosionType__init_0 i64 -> i64
fn VectorExplosionType__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (VectorExplosionType__initFields this)
# jsig VectorExplosionType__new_0 -> i64
fn VectorExplosionType__new_0 ()
    returning i64
    (VectorExplosionType__clinit)
    local this : i64 = (jnew (deref jcid_VectorExplosionType) (deref jsize_VectorExplosionType))
    (VectorExplosionType__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

