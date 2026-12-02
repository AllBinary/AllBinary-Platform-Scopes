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
# jpackage org.allbinary.game.collision
# jclass CollidableHelperFactory extends Object
global CollidableHelperFactory__sinit = 0:i64
# jsig CollidableHelperFactory__clinit -> i64
fn CollidableHelperFactory__clinit ()
    returning i64
    if ((deref CollidableHelperFactory__sinit) != 0:i64)
        return 0:i64
    CollidableHelperFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CollidableHelperFactory__initFields i64 -> i64
fn CollidableHelperFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CollidableHelperFactory__init_0 i64 -> i64
fn CollidableHelperFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CollidableHelperFactory__initFields this)
# jsig CollidableHelperFactory__new_0 -> i64
fn CollidableHelperFactory__new_0 ()
    returning i64
    (CollidableHelperFactory__clinit)
    local this : i64 = (jnew (deref jcid_CollidableHelperFactory) (deref jsize_CollidableHelperFactory))
    (CollidableHelperFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CollidableHelperFactory__s_getInstance_0 -> i64
fn CollidableHelperFactory__s_getInstance_0 ()
    returning i64
    (CollidableHelperFactory__clinit)
    if (jt (jm_isFeature_1__hU (Features__s_getInstance_0) (jgetf_COLLISIONS_WITH_SOURCE (GameFeatureFactory__s_getInstance_0))))
        return (CollisionHelper__new_1 (AllBinaryLayer__sget_NULL_ALLBINARY_LAYER))
    else
        return (SourceCollisionHelper__new_1 (AllBinaryLayer__sget_NULL_ALLBINARY_LAYER))

