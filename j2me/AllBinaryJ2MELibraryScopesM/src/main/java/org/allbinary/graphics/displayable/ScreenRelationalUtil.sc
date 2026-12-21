# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.displayable
# jclass ScreenRelationalUtil extends Object
global ScreenRelationalUtil__sinit = 0:i64
global ScreenRelationalUtil__sv_instance = 0:i64
# jsig ScreenRelationalUtil__sget_instance -> i64
fn ScreenRelationalUtil__sget_instance ()
    returning i64
    (ScreenRelationalUtil__clinit)
    return (deref ScreenRelationalUtil__sv_instance)
# jsig ScreenRelationalUtil__sset_instance i64 -> i64
fn ScreenRelationalUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ScreenRelationalUtil__clinit)
    ScreenRelationalUtil__sv_instance = v
    return v
# jsig ScreenRelationalUtil__clinit -> i64
fn ScreenRelationalUtil__clinit ()
    returning i64
    if ((deref ScreenRelationalUtil__sinit) != 0:i64)
        return 0:i64
    ScreenRelationalUtil__sinit = 1:i64
    (Object__clinit)
    ScreenRelationalUtil__sv_instance = (ScreenRelationalUtil__new_0)
    return 0:i64
# jsig ScreenRelationalUtil__initFields i64 -> i64
fn ScreenRelationalUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ScreenRelationalUtil__init_0 i64 -> i64
fn ScreenRelationalUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ScreenRelationalUtil__initFields this)
# jsig ScreenRelationalUtil__new_0 -> i64
fn ScreenRelationalUtil__new_0 ()
    returning i64
    (ScreenRelationalUtil__clinit)
    local this : i64 = (jnew (deref jcid_ScreenRelationalUtil) (deref jsize_ScreenRelationalUtil))
    (ScreenRelationalUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ScreenRelationalUtil__s_getInstance_0 -> i64
fn ScreenRelationalUtil__s_getInstance_0 ()
    returning i64
    (ScreenRelationalUtil__clinit)
    return (ScreenRelationalUtil__sget_instance)
# jsig ScreenRelationalUtil__m_getScaleImage_1__pO__xImage i64 i64 -> i64
fn ScreenRelationalUtil__m_getScaleImage_1__pO__xImage (this p_image)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    local l_image : i64 = p_image
    return (jm_getScaleWH_2__hII this (jm_getWidth_0 (deref l_image)) (jm_getHeight_0 (deref l_image)))
# jsig ScreenRelationalUtil__m_getScaleWH_2__pII i64 i64 i64 -> i64
fn ScreenRelationalUtil__m_getScaleWH_2__pII (this p_aWidth p_aHeight)
    returning i64
    let this = (jI this)
    let p_aWidth = (jI p_aWidth)
    let p_aHeight = (jI p_aHeight)
    local l_aWidth : i64 = p_aWidth
    local l_aHeight : i64 = p_aHeight
    return (jm_getScaleWHA_3__hIII this (deref l_aWidth) (deref l_aHeight) 20:i64)
# jsig ScreenRelationalUtil__m_getScaleWHA_3__pIII i64 i64 i64 i64 -> i64
fn ScreenRelationalUtil__m_getScaleWHA_3__pIII (this p_aWidth p_aHeight p_add)
    returning i64
    let this = (jI this)
    let p_aWidth = (jI p_aWidth)
    let p_aHeight = (jI p_aHeight)
    let p_add = (jI p_add)
    local l_aWidth : i64 = p_aWidth
    local l_aHeight : i64 = p_aHeight
    local l_add : i64 = p_add
    local l_displayInfoSingleton : i64 = (DisplayInfoSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_last : i64 = (jm_getLast_0 (deref l_displayInfoSingleton))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_width : i64 = (jd2f (jl2d (jr_aget (deref l_last) (jgetf_WIDTH (deref l_displayInfoSingleton)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_height : i64 = (jd2f (jl2d (jr_aget (deref l_last) (jgetf_HEIGHT (deref l_displayInfoSingleton)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_largestSize : i64 = (deref l_width)
    if (jt (jb ((jf (deref l_largestSize)) < (jf (deref l_height)))))
        l_largestSize = (deref l_height)
        _;
    local l_scale : i64 = (jd2f (jd ((jf (deref l_largestSize)) / (jf (jd2f (jl2d (deref l_aWidth)))))))
    return (deref l_scale)
# jsig ScreenRelationalUtil__m_getScaledHeight_2__pII i64 i64 i64 -> i64
fn ScreenRelationalUtil__m_getScaledHeight_2__pII (this p_aWidth p_aHeight)
    returning i64
    let this = (jI this)
    let p_aWidth = (jI p_aWidth)
    let p_aHeight = (jI p_aHeight)
    local l_aWidth : i64 = p_aWidth
    local l_aHeight : i64 = p_aHeight
    return (jr_d2i (jd2f (jd ((jf (jm_getScaleWH_2__hII this (deref l_aWidth) (deref l_aHeight))) * (jf (jd2f (jl2d (deref l_aHeight))))))))
# jsig ScreenRelationalUtil__m_getScaledHeightAdd_3__pIII i64 i64 i64 i64 -> i64
fn ScreenRelationalUtil__m_getScaledHeightAdd_3__pIII (this p_aWidth p_aHeight p_add)
    returning i64
    let this = (jI this)
    let p_aWidth = (jI p_aWidth)
    let p_aHeight = (jI p_aHeight)
    let p_add = (jI p_add)
    local l_aWidth : i64 = p_aWidth
    local l_aHeight : i64 = p_aHeight
    local l_add : i64 = p_add
    return (jr_d2i (jd2f (jd ((jf (jm_getScaleWHA_3__hIII this (deref l_aWidth) (deref l_aHeight) (deref l_add))) * (jf (jd2f (jl2d (deref l_aHeight))))))))

