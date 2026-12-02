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
# jpackage org.allbinary.graphics.color
# jclass ColorTemperatureUtil extends Object
# jfield ColorTemperatureUtil basicColorFactory
global ColorTemperatureUtil__sinit = 0:i64
global ColorTemperatureUtil__sv_instance = 0:i64
# jsig ColorTemperatureUtil__sget_instance -> i64
fn ColorTemperatureUtil__sget_instance ()
    returning i64
    (ColorTemperatureUtil__clinit)
    return (deref ColorTemperatureUtil__sv_instance)
# jsig ColorTemperatureUtil__sset_instance i64 -> i64
fn ColorTemperatureUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ColorTemperatureUtil__clinit)
    ColorTemperatureUtil__sv_instance = v
    return v
# jsig ColorTemperatureUtil__clinit -> i64
fn ColorTemperatureUtil__clinit ()
    returning i64
    if ((deref ColorTemperatureUtil__sinit) != 0:i64)
        return 0:i64
    ColorTemperatureUtil__sinit = 1:i64
    (Object__clinit)
    ColorTemperatureUtil__sv_instance = (ColorTemperatureUtil__new_0)
    return 0:i64
# jsig ColorTemperatureUtil__initFields i64 -> i64
fn ColorTemperatureUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ColorTemperatureUtil__uset_basicColorFactory this (BasicColorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorTemperatureUtil__init_0 i64 -> i64
fn ColorTemperatureUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ColorTemperatureUtil__initFields this)
# jsig ColorTemperatureUtil__new_0 -> i64
fn ColorTemperatureUtil__new_0 ()
    returning i64
    (ColorTemperatureUtil__clinit)
    local this : i64 = (jnew (deref jcid_ColorTemperatureUtil) (deref jsize_ColorTemperatureUtil))
    (ColorTemperatureUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ColorTemperatureUtil__s_getInstance_0 -> i64
fn ColorTemperatureUtil__s_getInstance_0 ()
    returning i64
    (ColorTemperatureUtil__clinit)
    return (ColorTemperatureUtil__sget_instance)
# jsig ColorTemperatureUtil__m_getBasicColor_1__pI i64 i64 -> i64
fn ColorTemperatureUtil__m_getBasicColor_1__pI (this p_thirdTemp)
    returning i64
    let this = (jI this)
    let p_thirdTemp = (jI p_thirdTemp)
    local l_thirdTemp : i64 = p_thirdTemp
    local l_basicColor : i64 = (jgetf_RED (ColorTemperatureUtil__uget_basicColorFactory this))
    if (jt (jb ((deref l_thirdTemp) > 3700:i64)))
        l_basicColor = (jgetf_PURPLE (ColorTemperatureUtil__uget_basicColorFactory this))
        _;
    else
        if (jt (jb ((deref l_thirdTemp) > 3200:i64)))
            l_basicColor = (jgetf_BLUE (ColorTemperatureUtil__uget_basicColorFactory this))
            _;
        else
            if (jt (jb ((deref l_thirdTemp) > 2700:i64)))
                l_basicColor = (jgetf_PUCE (ColorTemperatureUtil__uget_basicColorFactory this))
                _;
            else
                if (jt (jb ((deref l_thirdTemp) > 2200:i64)))
                    l_basicColor = (jgetf_WHITE (ColorTemperatureUtil__uget_basicColorFactory this))
                    _;
                else
                    if (jt (jb ((deref l_thirdTemp) > 1700:i64)))
                        l_basicColor = (jgetf_GREEN (ColorTemperatureUtil__uget_basicColorFactory this))
                        _;
                    else
                        if (jt (jb ((deref l_thirdTemp) > 1200:i64)))
                            l_basicColor = (jgetf_YELLOW (ColorTemperatureUtil__uget_basicColorFactory this))
                            _;
                        else
                            if (jt (jb ((deref l_thirdTemp) > 700:i64)))
                                l_basicColor = (jgetf_ORANGE (ColorTemperatureUtil__uget_basicColorFactory this))
                                _;
                            _;
                        _;
                    _;
                _;
            _;
        _;
    return (deref l_basicColor)

