# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.form.item
# jclass ABTextItem extends CustomCustomItem implements ABCustomItemInterface
global ABTextItem__sinit = 0:i64
# jsig ABTextItem__clinit -> i64
fn ABTextItem__clinit ()
    returning i64
    if ((deref ABTextItem__sinit) != 0:i64)
        return 0:i64
    ABTextItem__sinit = 1:i64
    (CustomCustomItem__clinit)
    return 0:i64
# jsig ABTextItem__initFields i64 -> i64
fn ABTextItem__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ABTextItem__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn ABTextItem__init_5 (this p_label p_layout p_altText p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_label = (jI p_label)
    let p_layout = (jI p_layout)
    let p_altText = (jI p_altText)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_label : i64 = p_label
    local l_layout : i64 = p_layout
    local l_altText : i64 = p_altText
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (CustomCustomItem__init_3 this (deref l_label) (deref l_backgroundBasicColor) (deref l_foregroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ABTextItem__initFields this)
    return 0:i64
# jsig ABTextItem__new_5 i64 i64 i64 i64 i64 -> i64
fn ABTextItem__new_5 (p_label p_layout p_altText p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let p_label = (jI p_label)
    let p_layout = (jI p_layout)
    let p_altText = (jI p_altText)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (ABTextItem__clinit)
    local this : i64 = (jnew (deref jcid_ABTextItem) (deref jsize_ABTextItem))
    (ABTextItem__init_5 (deref this) p_label p_layout p_altText p_backgroundBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ABTextItem__m_keyPressed_1__pI i64 i64 -> i64
fn ABTextItem__m_keyPressed_1__pI (this p_keyCode)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    local l_keyCode : i64 = p_keyCode
    return 0:i64
# jsig ABTextItem__m_paintUnselected_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn ABTextItem__m_paintUnselected_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    return 0:i64
# jsig ABTextItem__m_getLabelStringComponent_0 i64 -> i64
fn ABTextItem__m_getLabelStringComponent_0 (this)
    returning i64
    let this = (jI this)
    return (ABStringComponent__sget_NULL_STRING_COMPONENT)
# jsig ABTextItem__m_getMinimumWidth_0 i64 -> i64
fn ABTextItem__m_getMinimumWidth_0 (this)
    returning i64
    let this = (jI this)
    return (CustomCustomItem__m_getMinimumWidth_0 this)
# jsig ABTextItem__m_getMinimumHeight_0 i64 -> i64
fn ABTextItem__m_getMinimumHeight_0 (this)
    returning i64
    let this = (jI this)
    return (CustomCustomItem__m_getMinimumHeight_0 this)
# jsig ABTextItem__m_getLabel_0 i64 -> i64
fn ABTextItem__m_getLabel_0 (this)
    returning i64
    let this = (jI this)
    return (CustomCustomItem__m_getLabel_0 this)
# jsig ABTextItem__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn ABTextItem__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (CustomCustomItem__m_paintXY_3__hOII__xGraphics_int_int this (deref l_graphics) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

