# Generated Code Do Not Modify
# jpackage org.allbinary.animation
# jclass FillAnimation extends IndexedAnimation
# jfield FillAnimation pixelBuffer width height
global FillAnimation__sinit = 0:i64
# jsig FillAnimation__clinit -> i64
fn FillAnimation__clinit ()
    returning i64
    if ((deref FillAnimation__sinit) != 0:i64)
        return 0:i64
    FillAnimation__sinit = 1:i64
    (IndexedAnimation__clinit)
    return 0:i64
# jsig FillAnimation__initFields i64 -> i64
fn FillAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FillAnimation__init_4 i64 i64 i64 i64 i64 -> i64
fn FillAnimation__init_4 (this p_pixelBuffer p_width p_height p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_pixelBuffer = (jI p_pixelBuffer)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_pixelBuffer : i64 = p_pixelBuffer
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_animationBehavior : i64 = p_animationBehavior
    (IndexedAnimation__init_1 this (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FillAnimation__initFields this)
    (FillAnimation__uset_width this 100:i64)
    (FillAnimation__uset_height this 100:i64)
    (FillAnimation__uset_pixelBuffer this (deref l_pixelBuffer))
    return 0:i64
# jsig FillAnimation__new_4 i64 i64 i64 i64 -> i64
fn FillAnimation__new_4 (p_pixelBuffer p_width p_height p_animationBehavior)
    returning i64
    let p_pixelBuffer = (jI p_pixelBuffer)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_animationBehavior = (jI p_animationBehavior)
    (FillAnimation__clinit)
    local this : i64 = (jnew (deref jcid_FillAnimation) (deref jsize_FillAnimation))
    (FillAnimation__init_4 (deref this) p_pixelBuffer p_width p_height p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FillAnimation__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn FillAnimation__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    local l_changed : i64 = 0:i64
    if (jt (jb ((jt (jb ((jm_getBasicColorP_0 this) == 0:i64))) or (jt (jb ((jm_intValue_0 (jm_getBasicColorP_0 this)) != (jm_intValue_0 (deref l_basicColor))))))))
        l_changed = 1:i64
        _;
    (IndexedAnimation__m_setBasicColorP_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_changed))
        (jm_updateModifiers_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig FillAnimation__m_changeBasicColor_1__pO__xBasicColor i64 i64 -> i64
fn FillAnimation__m_changeBasicColor_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    local l_changed : i64 = 0:i64
    if (jt (jb ((jt (jb ((jm_getChangeBasicColor_0 this) == 0:i64))) or (jt (jb ((jm_intValue_0 (jm_getChangeBasicColor_0 this)) != (jm_intValue_0 (deref l_basicColor))))))))
        l_changed = 1:i64
        _;
    (IndexedAnimation__m_changeBasicColor_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_changed))
        (jm_updateModifiers_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig FillAnimation__m_setAlpha_1__pI i64 i64 -> i64
fn FillAnimation__m_setAlpha_1__pI (this p_alpha)
    returning i64
    let this = (jI this)
    let p_alpha = (jI p_alpha)
    local l_alpha : i64 = p_alpha
    local l_changed : i64 = 0:i64
    if (jt (jb ((FillAnimation__uget_alphaP this) != (deref l_alpha))))
        l_changed = 1:i64
        _;
    (IndexedAnimation__m_setAlpha_1__hI this (deref l_alpha))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_changed))
        (jm_updateModifiers_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig FillAnimation__m_setScale_2__pDD i64 i64 i64 -> i64
fn FillAnimation__m_setScale_2__pDD (this p_scaleX p_scaleY)
    returning i64
    let this = (jI this)
    let p_scaleX = (jI p_scaleX)
    let p_scaleY = (jI p_scaleY)
    local l_scaleX : i64 = p_scaleX
    local l_scaleY : i64 = p_scaleY
    return 0:i64
# jsig FillAnimation__m_setMaxScale_2__pDD i64 i64 i64 -> i64
fn FillAnimation__m_setMaxScale_2__pDD (this p_maxScaleX p_maxScaleY)
    returning i64
    let this = (jI this)
    let p_maxScaleX = (jI p_maxScaleX)
    let p_maxScaleY = (jI p_maxScaleY)
    local l_maxScaleX : i64 = p_maxScaleX
    local l_maxScaleY : i64 = p_maxScaleY
    return 0:i64
# jsig FillAnimation__m_updateModifiers_0 i64 -> i64
fn FillAnimation__m_updateModifiers_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FillAnimation__m_paint_1__pO__xGraphics i64 i64 -> i64
fn FillAnimation__m_paint_1__pO__xGraphics (this p_g)
    returning i64
    let this = (jI this)
    let p_g = (jI p_g)
    local l_g : i64 = p_g
    (jm_drawRGB_8__hAIIIIIIZ__xintA_int_int_int_int_int_int_boolean (deref l_g) (FillAnimation__uget_pixelBuffer this) 0:i64 (FillAnimation__uget_width this) 0:i64 0:i64 (FillAnimation__uget_width this) (FillAnimation__uget_height this) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

