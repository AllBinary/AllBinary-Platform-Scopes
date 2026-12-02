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
# jpackage org.allbinary.game.collision
# jclass CollidableBaseBehaviorFactory extends Object implements CollidableBaseBehaviorFactoryInterface
global CollidableBaseBehaviorFactory__sinit = 0:i64
# jsig CollidableBaseBehaviorFactory__clinit -> i64
fn CollidableBaseBehaviorFactory__clinit ()
    returning i64
    if ((deref CollidableBaseBehaviorFactory__sinit) != 0:i64)
        return 0:i64
    CollidableBaseBehaviorFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CollidableBaseBehaviorFactory__initFields i64 -> i64
fn CollidableBaseBehaviorFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CollidableBaseBehaviorFactory__init_0 i64 -> i64
fn CollidableBaseBehaviorFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CollidableBaseBehaviorFactory__initFields this)
# jsig CollidableBaseBehaviorFactory__new_0 -> i64
fn CollidableBaseBehaviorFactory__new_0 ()
    returning i64
    (CollidableBaseBehaviorFactory__clinit)
    local this : i64 = (jnew (deref jcid_CollidableBaseBehaviorFactory) (deref jsize_CollidableBaseBehaviorFactory))
    (CollidableBaseBehaviorFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CollidableBaseBehaviorFactory__m_createBehavior_0 i64 -> i64
fn CollidableBaseBehaviorFactory__m_createBehavior_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

