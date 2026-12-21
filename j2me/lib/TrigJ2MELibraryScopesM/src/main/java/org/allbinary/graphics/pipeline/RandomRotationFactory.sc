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
# jpackage org.allbinary.graphics.pipeline
# jclass RandomRotationFactory extends Object
# jfield RandomRotationFactory myRandomFactory angleFactory
global RandomRotationFactory__sinit = 0:i64
global RandomRotationFactory__sv_instance = 0:i64
# jsig RandomRotationFactory__sget_instance -> i64
fn RandomRotationFactory__sget_instance ()
    returning i64
    (RandomRotationFactory__clinit)
    return (deref RandomRotationFactory__sv_instance)
# jsig RandomRotationFactory__sset_instance i64 -> i64
fn RandomRotationFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (RandomRotationFactory__clinit)
    RandomRotationFactory__sv_instance = v
    return v
# jsig RandomRotationFactory__clinit -> i64
fn RandomRotationFactory__clinit ()
    returning i64
    if ((deref RandomRotationFactory__sinit) != 0:i64)
        return 0:i64
    RandomRotationFactory__sinit = 1:i64
    (Object__clinit)
    RandomRotationFactory__sv_instance = (RandomRotationFactory__new_0)
    return 0:i64
# jsig RandomRotationFactory__initFields i64 -> i64
fn RandomRotationFactory__initFields (this)
    returning i64
    let this = (jI this)
    (RandomRotationFactory__uset_myRandomFactory this (MyRandomFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RandomRotationFactory__uset_angleFactory this (AngleFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RandomRotationFactory__init_0 i64 -> i64
fn RandomRotationFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RandomRotationFactory__initFields this)
# jsig RandomRotationFactory__new_0 -> i64
fn RandomRotationFactory__new_0 ()
    returning i64
    (RandomRotationFactory__clinit)
    local this : i64 = (jnew (deref jcid_RandomRotationFactory) (deref jsize_RandomRotationFactory))
    (RandomRotationFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RandomRotationFactory__s_getInstance_0 -> i64
fn RandomRotationFactory__s_getInstance_0 ()
    returning i64
    (RandomRotationFactory__clinit)
    return (RandomRotationFactory__sget_instance)
# jsig RandomRotationFactory__m_getInstanceList_2__pOI__xBasicArrayList_int i64 i64 i64 -> i64
fn RandomRotationFactory__m_getInstanceList_2__pOI__xBasicArrayList_int (this p_vector p_howMuch)
    returning i64
    let this = (jI this)
    let p_vector = (jI p_vector)
    let p_howMuch = (jI p_howMuch)
    local l_vector : i64 = p_vector
    local l_howMuch : i64 = p_howMuch
    local l_graphicsPipe : i64 = (BasicGraphicsPipeline__new_1 (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_createMatrix_0 (deref l_graphicsPipe))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_rotateToAngle_1__hU (deref l_graphicsPipe) (jm_getAt_1__hI (RandomRotationFactory__uget_angleFactory this) (jm_getNextRandomAngle_1__hI this (deref l_howMuch))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getMatrix_0 (deref l_graphicsPipe))
# jsig RandomRotationFactory__m_getNextRandomAngle_1__pI i64 i64 -> i64
fn RandomRotationFactory__m_getNextRandomAngle_1__pI (this p_howMuch)
    returning i64
    let this = (jI this)
    let p_howMuch = (jI p_howMuch)
    local l_howMuch : i64 = p_howMuch
    return (jm_getNextInt_1__hI (RandomRotationFactory__uget_myRandomFactory this) (ji ((deref l_howMuch) * 10:i64)))

