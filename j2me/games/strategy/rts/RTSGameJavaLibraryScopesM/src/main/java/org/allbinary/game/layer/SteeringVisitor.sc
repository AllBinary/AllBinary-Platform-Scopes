#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2003 AllBinary 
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
# jpackage org.allbinary.game.layer
# jclass SteeringVisitor extends Visitor
# jfield SteeringVisitor list
global SteeringVisitor__sinit = 0:i64
# jsig SteeringVisitor__clinit -> i64
fn SteeringVisitor__clinit ()
    returning i64
    if ((deref SteeringVisitor__sinit) != 0:i64)
        return 0:i64
    SteeringVisitor__sinit = 1:i64
    (Visitor__clinit)
    return 0:i64
# jsig SteeringVisitor__initFields i64 -> i64
fn SteeringVisitor__initFields (this)
    returning i64
    let this = (jI this)
    (SteeringVisitor__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SteeringVisitor__init_0 i64 -> i64
fn SteeringVisitor__init_0 (this)
    returning i64
    let this = (jI this)
    (Visitor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SteeringVisitor__initFields this)
# jsig SteeringVisitor__new_0 -> i64
fn SteeringVisitor__new_0 ()
    returning i64
    (SteeringVisitor__clinit)
    local this : i64 = (jnew (deref jcid_SteeringVisitor) (deref jsize_SteeringVisitor))
    (SteeringVisitor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SteeringVisitor__m_getList_0 i64 -> i64
fn SteeringVisitor__m_getList_0 (this)
    returning i64
    let this = (jI this)
    return (SteeringVisitor__uget_list this)

