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
# jclass ColorFromEventUtil extends Object
# jfield ColorFromEventUtil YELLOW COLOR_INT
global ColorFromEventUtil__sinit = 0:i64
global ColorFromEventUtil__sv_instance = 0:i64
# jsig ColorFromEventUtil__sget_instance -> i64
fn ColorFromEventUtil__sget_instance ()
    returning i64
    (ColorFromEventUtil__clinit)
    return (deref ColorFromEventUtil__sv_instance)
# jsig ColorFromEventUtil__sset_instance i64 -> i64
fn ColorFromEventUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ColorFromEventUtil__clinit)
    ColorFromEventUtil__sv_instance = v
    return v
# jsig ColorFromEventUtil__clinit -> i64
fn ColorFromEventUtil__clinit ()
    returning i64
    if ((deref ColorFromEventUtil__sinit) != 0:i64)
        return 0:i64
    ColorFromEventUtil__sinit = 1:i64
    (Object__clinit)
    ColorFromEventUtil__sv_instance = (ColorFromEventUtil__new_0)
    return 0:i64
# jsig ColorFromEventUtil__initFields i64 -> i64
fn ColorFromEventUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ColorFromEventUtil__uset_YELLOW this (jgetf_YELLOW (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorFromEventUtil__uset_COLOR_INT this (jm_intValue_0 (ColorFromEventUtil__uget_YELLOW this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorFromEventUtil__init_0 i64 -> i64
fn ColorFromEventUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ColorFromEventUtil__initFields this)
# jsig ColorFromEventUtil__new_0 -> i64
fn ColorFromEventUtil__new_0 ()
    returning i64
    (ColorFromEventUtil__clinit)
    local this : i64 = (jnew (deref jcid_ColorFromEventUtil) (deref jsize_ColorFromEventUtil))
    (ColorFromEventUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ColorFromEventUtil__s_getInstance_0 -> i64
fn ColorFromEventUtil__s_getInstance_0 ()
    returning i64
    (ColorFromEventUtil__clinit)
    return (ColorFromEventUtil__sget_instance)
# jsig ColorFromEventUtil__m_getForegroundColor_1__pO__xAllBinaryGameCanvas i64 i64 -> i64
fn ColorFromEventUtil__m_getForegroundColor_1__pO__xAllBinaryGameCanvas (this p_gameCanvasInterface)
    returning i64
    let this = (jI this)
    let p_gameCanvasInterface = (jI p_gameCanvasInterface)
    local l_gameCanvasInterface : i64 = p_gameCanvasInterface
    local l_color : i64 = (ColorFromEventUtil__uget_YELLOW this)
    local l_geographicMapCompositeInterface : i64 = (jm_getLayerManager_0 (deref l_gameCanvasInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapInterface : i64 = (jr_aget (jm_getGeographicMapInterface_0 (deref l_geographicMapCompositeInterface)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_geographicMapInterface) != 0:i64)))
        local l_foregroundBasicColor : i64 = (jm_getForegroundBasicColor_0 (deref l_geographicMapInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_color = (deref l_foregroundBasicColor)
        _;
    return (deref l_color)

