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
# jpackage org.allbinary.media.graphics.geography.map
# jclass GeographicMapCellPositionBaseFactory extends Object
global GeographicMapCellPositionBaseFactory__sinit = 0:i64
# jsig GeographicMapCellPositionBaseFactory__clinit -> i64
fn GeographicMapCellPositionBaseFactory__clinit ()
    returning i64
    if ((deref GeographicMapCellPositionBaseFactory__sinit) != 0:i64)
        return 0:i64
    GeographicMapCellPositionBaseFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GeographicMapCellPositionBaseFactory__initFields i64 -> i64
fn GeographicMapCellPositionBaseFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GeographicMapCellPositionBaseFactory__init_0 i64 -> i64
fn GeographicMapCellPositionBaseFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GeographicMapCellPositionBaseFactory__initFields this)
# jsig GeographicMapCellPositionBaseFactory__new_0 -> i64
fn GeographicMapCellPositionBaseFactory__new_0 ()
    returning i64
    (GeographicMapCellPositionBaseFactory__clinit)
    local this : i64 = (jnew (deref jcid_GeographicMapCellPositionBaseFactory) (deref jsize_GeographicMapCellPositionBaseFactory))
    (GeographicMapCellPositionBaseFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GeographicMapCellPositionBaseFactory__m_getInstance_1__pO__xBasicGeographicMap i64 i64 -> i64
fn GeographicMapCellPositionBaseFactory__m_getInstance_1__pO__xBasicGeographicMap (this p_geographicMapInterface)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    return (BasicGeographicMapCellPositionFactory__new_1 (deref l_geographicMapInterface))

