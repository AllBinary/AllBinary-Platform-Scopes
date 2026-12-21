# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.form.item
# jclass ABTextFieldItem extends ABTextItem
# jfield ABTextFieldItem font
global ABTextFieldItem__sinit = 0:i64
# jsig ABTextFieldItem__clinit -> i64
fn ABTextFieldItem__clinit ()
    returning i64
    if ((deref ABTextFieldItem__sinit) != 0:i64)
        return 0:i64
    ABTextFieldItem__sinit = 1:i64
    (ABTextItem__clinit)
    return 0:i64
# jsig ABTextFieldItem__initFields i64 -> i64
fn ABTextFieldItem__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ABTextFieldItem__init_10 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn ABTextFieldItem__init_10 (this p_canvas p_visitor p_label p_value p_maxSize p_layout p_altText p_font p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_canvas = (jI p_canvas)
    let p_visitor = (jI p_visitor)
    let p_label = (jI p_label)
    let p_value = (jI p_value)
    let p_maxSize = (jI p_maxSize)
    let p_layout = (jI p_layout)
    let p_altText = (jI p_altText)
    let p_font = (jI p_font)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_canvas : i64 = p_canvas
    local l_visitor : i64 = p_visitor
    local l_label : i64 = p_label
    local l_value : i64 = p_value
    local l_maxSize : i64 = p_maxSize
    local l_layout : i64 = p_layout
    local l_altText : i64 = p_altText
    local l_font : i64 = p_font
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (ABTextItem__init_5 this (deref l_label) (deref l_layout) (deref l_altText) (deref l_backgroundBasicColor) (deref l_foregroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ABTextFieldItem__initFields this)
    (ABTextFieldItem__uset_font this (deref l_font))
    return 0:i64
# jsig ABTextFieldItem__new_10 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn ABTextFieldItem__new_10 (p_canvas p_visitor p_label p_value p_maxSize p_layout p_altText p_font p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let p_canvas = (jI p_canvas)
    let p_visitor = (jI p_visitor)
    let p_label = (jI p_label)
    let p_value = (jI p_value)
    let p_maxSize = (jI p_maxSize)
    let p_layout = (jI p_layout)
    let p_altText = (jI p_altText)
    let p_font = (jI p_font)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (ABTextFieldItem__clinit)
    local this : i64 = (jnew (deref jcid_ABTextFieldItem) (deref jsize_ABTextFieldItem))
    (ABTextFieldItem__init_10 (deref this) p_canvas p_visitor p_label p_value p_maxSize p_layout p_altText p_font p_backgroundBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ABTextFieldItem__m_getLabel_0 i64 -> i64
fn ABTextFieldItem__m_getLabel_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
# jsig ABTextFieldItem__m_setLabel_1__pS i64 i64 -> i64
fn ABTextFieldItem__m_setLabel_1__pS (this p_label)
    returning i64
    let this = (jI this)
    let p_label = (jI p_label)
    local l_label : i64 = p_label
    return 0:i64
# jsig ABTextFieldItem__m_getString_0 i64 -> i64
fn ABTextFieldItem__m_getString_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
# jsig ABTextFieldItem__m_setString_1__pS i64 i64 -> i64
fn ABTextFieldItem__m_setString_1__pS (this p_string)
    returning i64
    let this = (jI this)
    let p_string = (jI p_string)
    local l_string : i64 = p_string
    return 0:i64
# jsig ABTextFieldItem__m_setFocus_1__pZ i64 i64 -> i64
fn ABTextFieldItem__m_setFocus_1__pZ (this p_state)
    returning i64
    let this = (jI this)
    let p_state = (jI p_state)
    local l_state : i64 = p_state
    return 0:i64
# jsig ABTextFieldItem__m_getFontHeight_0 i64 -> i64
fn ABTextFieldItem__m_getFontHeight_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getHeight_0 (ABTextFieldItem__uget_font this))
# jsig ABTextFieldItem__m_setBackgroundBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn ABTextFieldItem__m_setBackgroundBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    return 0:i64
# jsig ABTextFieldItem__m_setForegroundBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn ABTextFieldItem__m_setForegroundBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    return 0:i64

