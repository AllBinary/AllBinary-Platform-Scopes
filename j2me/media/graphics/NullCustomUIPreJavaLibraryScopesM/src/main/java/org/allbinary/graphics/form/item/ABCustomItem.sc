# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.form.item
# jclass ABCustomItem extends Object
global ABCustomItem__sinit = 0:i64
global ABCustomItem__sv_NULL_CUSTOM_ITEM = 0:i64
# jsig ABCustomItem__sget_NULL_CUSTOM_ITEM -> i64
fn ABCustomItem__sget_NULL_CUSTOM_ITEM ()
    returning i64
    (ABCustomItem__clinit)
    return (deref ABCustomItem__sv_NULL_CUSTOM_ITEM)
# jsig ABCustomItem__sset_NULL_CUSTOM_ITEM i64 -> i64
fn ABCustomItem__sset_NULL_CUSTOM_ITEM (v)
    returning i64
    let v = (jI v)
    (ABCustomItem__clinit)
    ABCustomItem__sv_NULL_CUSTOM_ITEM = v
    return v
# jsig ABCustomItem__clinit -> i64
fn ABCustomItem__clinit ()
    returning i64
    if ((deref ABCustomItem__sinit) != 0:i64)
        return 0:i64
    ABCustomItem__sinit = 1:i64
    (Object__clinit)
    ABCustomItem__sv_NULL_CUSTOM_ITEM = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig ABCustomItem__initFields i64 -> i64
fn ABCustomItem__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ABCustomItem__s_getNullInstance_0 -> i64
fn ABCustomItem__s_getNullInstance_0 ()
    returning i64
    (ABCustomItem__clinit)
    if (jt (jb ((ABCustomItem__sget_NULL_CUSTOM_ITEM) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (ABCustomItem__sset_NULL_CUSTOM_ITEM (ABCustomItem__new_3 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (jgetf_BLACK (BasicColorFactory__s_getInstance_0)) (jgetf_WHITE (BasicColorFactory__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (ABCustomItem__sget_NULL_CUSTOM_ITEM)
# jsig ABCustomItem__init_3 i64 i64 i64 i64 -> i64
fn ABCustomItem__init_3 (this p_label p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_label = (jI p_label)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_label : i64 = p_label
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ABCustomItem__initFields this)
    return 0:i64
# jsig ABCustomItem__new_3 i64 i64 i64 -> i64
fn ABCustomItem__new_3 (p_label p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let p_label = (jI p_label)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (ABCustomItem__clinit)
    local this : i64 = (jnew (deref jcid_ABCustomItem) (deref jsize_ABCustomItem))
    (ABCustomItem__init_3 (deref this) p_label p_backgroundBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ABCustomItem__m_setOwner_1__pO__xScreen i64 i64 -> i64
fn ABCustomItem__m_setOwner_1__pO__xScreen (this p_owner)
    returning i64
    let this = (jI this)
    let p_owner = (jI p_owner)
    local l_owner : i64 = p_owner
    return 0:i64
# jsig ABCustomItem__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn ABCustomItem__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    return 0:i64
# jsig ABCustomItem__m_paintUnselected_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn ABCustomItem__m_paintUnselected_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    return 0:i64
# jsig ABCustomItem__m_isFocusable_0 i64 -> i64
fn ABCustomItem__m_isFocusable_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ABCustomItem__m_getLabel_0 i64 -> i64
fn ABCustomItem__m_getLabel_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
# jsig ABCustomItem__m_setLabel_1__pS i64 i64 -> i64
fn ABCustomItem__m_setLabel_1__pS (this p_label)
    returning i64
    let this = (jI this)
    let p_label = (jI p_label)
    local l_label : i64 = p_label
    return 0:i64
# jsig ABCustomItem__m_getHeight_0 i64 -> i64
fn ABCustomItem__m_getHeight_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ABCustomItem__m_setHeight_1__pI i64 i64 -> i64
fn ABCustomItem__m_setHeight_1__pI (this p_height)
    returning i64
    let this = (jI this)
    let p_height = (jI p_height)
    local l_height : i64 = p_height
    return 0:i64
# jsig ABCustomItem__m_getValue_0 i64 -> i64
fn ABCustomItem__m_getValue_0 (this)
    returning i64
    let this = (jI this)
    return (jd 0.0:f64)
# jsig ABCustomItem__m_setValue_1__pD i64 i64 -> i64
fn ABCustomItem__m_setValue_1__pD (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return 0:i64
# jsig ABCustomItem__m_getMinimumWidth_0 i64 -> i64
fn ABCustomItem__m_getMinimumWidth_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ABCustomItem__m_getMinimumHeight_0 i64 -> i64
fn ABCustomItem__m_getMinimumHeight_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ABCustomItem__m_preMeasurement_1__pO__xGraphics i64 i64 -> i64
fn ABCustomItem__m_preMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64

