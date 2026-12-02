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
# jpackage org.allbinary.view
# jclass CenterStaticViewPositionFactory extends Object
global CenterStaticViewPositionFactory__sinit = 0:i64
# jsig CenterStaticViewPositionFactory__clinit -> i64
fn CenterStaticViewPositionFactory__clinit ()
    returning i64
    if ((deref CenterStaticViewPositionFactory__sinit) != 0:i64)
        return 0:i64
    CenterStaticViewPositionFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CenterStaticViewPositionFactory__initFields i64 -> i64
fn CenterStaticViewPositionFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CenterStaticViewPositionFactory__init_0 i64 -> i64
fn CenterStaticViewPositionFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CenterStaticViewPositionFactory__initFields this)
    return 0:i64
# jsig CenterStaticViewPositionFactory__new_0 -> i64
fn CenterStaticViewPositionFactory__new_0 ()
    returning i64
    (CenterStaticViewPositionFactory__clinit)
    local this : i64 = (jnew (deref jcid_CenterStaticViewPositionFactory) (deref jsize_CenterStaticViewPositionFactory))
    (CenterStaticViewPositionFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CenterStaticViewPositionFactory__m_getInstance_1__pI i64 i64 -> i64
fn CenterStaticViewPositionFactory__m_getInstance_1__pI (this p_z)
    returning i64
    let this = (jI this)
    let p_z = (jI p_z)
    local l_z : i64 = p_z
    local l_displayInfoSingleton : i64 = (DisplayInfoSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (StaticViewPosition__new_3 (jishr (jm_getLastWidth_0 (deref l_displayInfoSingleton)) 1:i64) (jishr (jm_getLastHeight_0 (deref l_displayInfoSingleton)) 1:i64) (deref l_z))

