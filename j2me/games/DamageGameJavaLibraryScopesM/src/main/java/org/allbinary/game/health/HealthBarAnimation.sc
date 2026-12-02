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
# jpackage org.allbinary.game.health
# jclass HealthBarAnimation extends Animation
# jfield HealthBarAnimation basicColorFactory x2 thickness location allbinaryLayer
global HealthBarAnimation__sinit = 0:i64
# jsig HealthBarAnimation__clinit -> i64
fn HealthBarAnimation__clinit ()
    returning i64
    if ((deref HealthBarAnimation__sinit) != 0:i64)
        return 0:i64
    HealthBarAnimation__sinit = 1:i64
    (Animation__clinit)
    return 0:i64
# jsig HealthBarAnimation__initFields i64 -> i64
fn HealthBarAnimation__initFields (this)
    returning i64
    let this = (jI this)
    (HealthBarAnimation__uset_basicColorFactory this (BasicColorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HealthBarAnimation__init_2 i64 i64 i64 -> i64
fn HealthBarAnimation__init_2 (this p_layerInterface p_location)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    let p_location = (jI p_location)
    local l_layerInterface : i64 = p_layerInterface
    local l_location : i64 = p_location
    (Animation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HealthBarAnimation__initFields this)
    (HealthBarAnimation__uset_allbinaryLayer this (deref l_layerInterface))
    (HealthBarAnimation__uset_location this (deref l_location))
    local l_basicHudFactory : i64 = (BasicHudFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((HealthBarAnimation__uget_location this) != (jgetf_TOPLEFT (deref l_basicHudFactory))))) and (jt (jb ((HealthBarAnimation__uget_location this) != (jgetf_BOTTOMLEFT (deref l_basicHudFactory))))))))
        (jthrow (Exception__new_1 (jr_str "Location Not Valid")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jm_getWidth_0 (deref l_layerInterface)) > 40:i64)))
        (HealthBarAnimation__uset_thickness this 3:i64)
        _;
    else
        if (jt (jb ((jm_getWidth_0 (deref l_layerInterface)) > 20:i64)))
            (HealthBarAnimation__uset_thickness this 2:i64)
            _;
        else
            (HealthBarAnimation__uset_thickness this 1:i64)
            _;
        _;
    return 0:i64
# jsig HealthBarAnimation__new_2 i64 i64 -> i64
fn HealthBarAnimation__new_2 (p_layerInterface p_location)
    returning i64
    let p_layerInterface = (jI p_layerInterface)
    let p_location = (jI p_location)
    (HealthBarAnimation__clinit)
    local this : i64 = (jnew (deref jcid_HealthBarAnimation) (deref jsize_HealthBarAnimation))
    (HealthBarAnimation__init_2 (deref this) p_layerInterface p_location)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HealthBarAnimation__m_onHealthChange_1__pI i64 i64 -> i64
fn HealthBarAnimation__m_onHealthChange_1__pI (this p_newX2)
    returning i64
    let this = (jI this)
    let p_newX2 = (jI p_newX2)
    local l_newX2 : i64 = p_newX2
    (HealthBarAnimation__uset_x2 this (deref l_newX2))
    local l_quarter : i64 = (jishr (jm_getWidth_0 (HealthBarAnimation__uget_allbinaryLayer this)) 2:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((HealthBarAnimation__uget_x2 this) > (ji ((deref l_quarter) * 3:i64)))))
        (HealthBarAnimation__uset_basicColor this (jgetf_GREEN (HealthBarAnimation__uget_basicColorFactory this)))
        (HealthBarAnimation__uset_colorP this (jm_intValue_0 (HealthBarAnimation__uget_basicColor this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((HealthBarAnimation__uget_x2 this) > (ji ((deref l_quarter) * 2:i64)))))
            (HealthBarAnimation__uset_basicColor this (jgetf_YELLOW (HealthBarAnimation__uget_basicColorFactory this)))
            (HealthBarAnimation__uset_colorP this (jm_intValue_0 (HealthBarAnimation__uget_basicColor this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jb ((HealthBarAnimation__uget_x2 this) > (deref l_quarter))))
                (HealthBarAnimation__uset_basicColor this (jgetf_ORANGE (HealthBarAnimation__uget_basicColorFactory this)))
                (HealthBarAnimation__uset_colorP this (jm_intValue_0 (HealthBarAnimation__uget_basicColor this)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                (HealthBarAnimation__uset_basicColor this (jgetf_RED (HealthBarAnimation__uget_basicColorFactory this)))
                (HealthBarAnimation__uset_colorP this (jm_intValue_0 (HealthBarAnimation__uget_basicColor this)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return 0:i64
# jsig HealthBarAnimation__m_getY_0 i64 -> i64
fn HealthBarAnimation__m_getY_0 (this)
    returning i64
    let this = (jI this)
    local l_basicHudFactory : i64 = (BasicHudFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((HealthBarAnimation__uget_location this) == (jgetf_TOPLEFT (deref l_basicHudFactory)))))
        return (ji ((jm_getY_0 (jm_getViewPosition_0 (HealthBarAnimation__uget_allbinaryLayer this))) - 4:i64))
    else
        if (jt (jb ((HealthBarAnimation__uget_location this) == (jgetf_BOTTOMLEFT (deref l_basicHudFactory)))))
            return (ji ((jm_getY2_0 (jm_getViewPosition_0 (HealthBarAnimation__uget_allbinaryLayer this))) + 4:i64))
        _;
    return -1:i64

