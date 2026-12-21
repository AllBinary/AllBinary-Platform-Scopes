# Generated Code Do Not Modify
# jpackage org.allbinary.animation.vector
# jclass ARectangleFilledAnimation extends RectangleFilledAnimation
# jfield ARectangleFilledAnimation x y
global ARectangleFilledAnimation__sinit = 0:i64
# jsig ARectangleFilledAnimation__clinit -> i64
fn ARectangleFilledAnimation__clinit ()
    returning i64
    if ((deref ARectangleFilledAnimation__sinit) != 0:i64)
        return 0:i64
    ARectangleFilledAnimation__sinit = 1:i64
    (RectangleFilledAnimation__clinit)
    return 0:i64
# jsig ARectangleFilledAnimation__initFields i64 -> i64
fn ARectangleFilledAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ARectangleFilledAnimation__init_0 i64 -> i64
fn ARectangleFilledAnimation__init_0 (this)
    returning i64
    let this = (jI this)
    (RectangleFilledAnimation__init_3 this 0:i64 0:i64 (jgetf_BLACK (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ARectangleFilledAnimation__initFields this)
    return 0:i64
# jsig ARectangleFilledAnimation__new_0 -> i64
fn ARectangleFilledAnimation__new_0 ()
    returning i64
    (ARectangleFilledAnimation__clinit)
    local this : i64 = (jnew (deref jcid_ARectangleFilledAnimation) (deref jsize_ARectangleFilledAnimation))
    (ARectangleFilledAnimation__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ARectangleFilledAnimation__m_nextFrame_0 i64 -> i64
fn ARectangleFilledAnimation__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ARectangleFilledAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn ARectangleFilledAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_unusedX p_unusedY)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_unusedX = (jI p_unusedX)
    let p_unusedY = (jI p_unusedY)
    local l_graphics : i64 = p_graphics
    local l_unusedX : i64 = p_unusedX
    local l_unusedY : i64 = p_unusedY
    (RectangleFilledAnimation__m_paintXY_3__hOII__xGraphics_int_int this (deref l_graphics) (ARectangleFilledAnimation__uget_x this) (ARectangleFilledAnimation__uget_y this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

