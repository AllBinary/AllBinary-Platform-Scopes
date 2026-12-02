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
# jclass ViewPositionFactory extends Object implements ViewPositionFactoryInterface
global ViewPositionFactory__sinit = 0:i64
# jsig ViewPositionFactory__clinit -> i64
fn ViewPositionFactory__clinit ()
    returning i64
    if ((deref ViewPositionFactory__sinit) != 0:i64)
        return 0:i64
    ViewPositionFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ViewPositionFactory__initFields i64 -> i64
fn ViewPositionFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ViewPositionFactory__init_0 i64 -> i64
fn ViewPositionFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ViewPositionFactory__initFields this)
# jsig ViewPositionFactory__new_0 -> i64
fn ViewPositionFactory__new_0 ()
    returning i64
    (ViewPositionFactory__clinit)
    local this : i64 = (jnew (deref jcid_ViewPositionFactory) (deref jsize_ViewPositionFactory))
    (ViewPositionFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ViewPositionFactory__m_getInstance_0 i64 -> i64
fn ViewPositionFactory__m_getInstance_0 (this)
    returning i64
    let this = (jI this)
    return (ViewPosition__s_getInstanceD_0)

