#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.media
# jclass DisplaysUtil extends Object
global DisplaysUtil__sinit = 0:i64
global DisplaysUtil__sv_instance = 0:i64
# jsig DisplaysUtil__sget_instance -> i64
fn DisplaysUtil__sget_instance ()
    returning i64
    (DisplaysUtil__clinit)
    return (deref DisplaysUtil__sv_instance)
# jsig DisplaysUtil__sset_instance i64 -> i64
fn DisplaysUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (DisplaysUtil__clinit)
    DisplaysUtil__sv_instance = v
    return v
# jsig DisplaysUtil__clinit -> i64
fn DisplaysUtil__clinit ()
    returning i64
    if ((deref DisplaysUtil__sinit) != 0:i64)
        return 0:i64
    DisplaysUtil__sinit = 1:i64
    (Object__clinit)
    DisplaysUtil__sv_instance = (DisplaysUtil__new_0)
    return 0:i64
# jsig DisplaysUtil__initFields i64 -> i64
fn DisplaysUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DisplaysUtil__init_0 i64 -> i64
fn DisplaysUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DisplaysUtil__initFields this)
# jsig DisplaysUtil__new_0 -> i64
fn DisplaysUtil__new_0 ()
    returning i64
    (DisplaysUtil__clinit)
    local this : i64 = (jnew (deref jcid_DisplaysUtil) (deref jsize_DisplaysUtil))
    (DisplaysUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DisplaysUtil__s_getInstance_0 -> i64
fn DisplaysUtil__s_getInstance_0 ()
    returning i64
    (DisplaysUtil__clinit)
    return (DisplaysUtil__sget_instance)
# jsig DisplaysUtil__m_getPrimaryScreenSize_0 i64 -> i64
fn DisplaysUtil__m_getPrimaryScreenSize_0 (this)
    returning i64
    let this = (jI this)
    local l_dimension : i64 = (jm_getScreenSize_0 (Toolkit__s_getDefaultToolkit_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (Rectangle__new_3 (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0)) (jgetf_width (deref l_dimension)) (jgetf_height (deref l_dimension)))
# jsig DisplaysUtil__m_getScreenSizesAsRectangleArray_0 i64 -> i64
fn DisplaysUtil__m_getScreenSizesAsRectangleArray_0 (this)
    returning i64
    let this = (jI this)
    local l_graphicsEnvironment : i64 = (GraphicsEnvironment__s_getLocalGraphicsEnvironment_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_graphicsDeviceArray : i64 = (jm_getScreenDevices_0 (deref l_graphicsEnvironment))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_graphicsDevice : i64 = 0:i64
    local l_displayMode : i64 = 0:i64
    local l_rectangle : i64 = 0:i64
    local l_size : i64 = (jr_alen (deref l_graphicsDeviceArray))
    local l_rectangleArray : i64 = (jr_newArray (deref l_size))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N67116 : bool = true
    loop ()
        if (not (deref jfirst_N67116))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67116 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_graphicsDevice = (jr_aget (deref l_graphicsDeviceArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_displayMode = (jm_getDisplayMode_0 (deref l_graphicsDevice))
        if ((deref jexc) != 0:i64)
            break;
        l_rectangle = (Rectangle__new_3 (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0)) (jm_getWidth_0 (deref l_displayMode)) (jm_getHeight_0 (deref l_displayMode)))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_rectangleArray) (deref l_index) (deref l_rectangle))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_rectangleArray)

