# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.form.item
# jclass CustomCustomItem extends ABCustomItem implements UpdateMyFontInterface
# jfield CustomCustomItem updateMyFontProcessor myFontProcessor
global CustomCustomItem__sinit = 0:i64
# jsig CustomCustomItem__clinit -> i64
fn CustomCustomItem__clinit ()
    returning i64
    if ((deref CustomCustomItem__sinit) != 0:i64)
        return 0:i64
    CustomCustomItem__sinit = 1:i64
    (ABCustomItem__clinit)
    return 0:i64
# jsig CustomCustomItem__initFields i64 -> i64
fn CustomCustomItem__initFields (this)
    returning i64
    let this = (jI this)
    (CustomCustomItem__uset_updateMyFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomCustomItem__uset_myFontProcessor this (CustomCustomItem__uget_updateMyFontProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomCustomItem__init_3 i64 i64 i64 i64 -> i64
fn CustomCustomItem__init_3 (this p_label p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_label = (jI p_label)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_label : i64 = p_label
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (ABCustomItem__init_3 this (deref l_label) (deref l_backgroundBasicColor) (deref l_foregroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomCustomItem__initFields this)
    return 0:i64
# jsig CustomCustomItem__new_3 i64 i64 i64 -> i64
fn CustomCustomItem__new_3 (p_label p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let p_label = (jI p_label)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (CustomCustomItem__clinit)
    local this : i64 = (jnew (deref jcid_CustomCustomItem) (deref jsize_CustomCustomItem))
    (CustomCustomItem__init_3 (deref this) p_label p_backgroundBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CustomCustomItem__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn CustomCustomItem__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64

