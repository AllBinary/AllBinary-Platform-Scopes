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
# jpackage org.allbinary.media.graphics.geography.pathfinding
# jclass PathFinderGraphVisitorFactoryBase extends Object
global PathFinderGraphVisitorFactoryBase__sinit = 0:i64
# jsig PathFinderGraphVisitorFactoryBase__clinit -> i64
fn PathFinderGraphVisitorFactoryBase__clinit ()
    returning i64
    if ((deref PathFinderGraphVisitorFactoryBase__sinit) != 0:i64)
        return 0:i64
    PathFinderGraphVisitorFactoryBase__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PathFinderGraphVisitorFactoryBase__initFields i64 -> i64
fn PathFinderGraphVisitorFactoryBase__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PathFinderGraphVisitorFactoryBase__init_0 i64 -> i64
fn PathFinderGraphVisitorFactoryBase__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PathFinderGraphVisitorFactoryBase__initFields this)
# jsig PathFinderGraphVisitorFactoryBase__new_0 -> i64
fn PathFinderGraphVisitorFactoryBase__new_0 ()
    returning i64
    (PathFinderGraphVisitorFactoryBase__clinit)
    local this : i64 = (jnew (deref jcid_PathFinderGraphVisitorFactoryBase) (deref jsize_PathFinderGraphVisitorFactoryBase))
    (PathFinderGraphVisitorFactoryBase__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PathFinderGraphVisitorFactoryBase__m_getInstance_1__pO__xBasicGeographicMap i64 i64 -> i64
fn PathFinderGraphVisitorFactoryBase__m_getInstance_1__pO__xBasicGeographicMap (this p_geographicMapInterface)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

