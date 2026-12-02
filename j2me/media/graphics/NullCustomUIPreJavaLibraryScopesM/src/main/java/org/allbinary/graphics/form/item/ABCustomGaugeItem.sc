# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.form.item
# jclass ABCustomGaugeItem extends ABCustomItem
global ABCustomGaugeItem__sinit = 0:i64
global ABCustomGaugeItem__sv_NULL_GAUGE_ITEM = 0:i64
# jsig ABCustomGaugeItem__sget_NULL_GAUGE_ITEM -> i64
fn ABCustomGaugeItem__sget_NULL_GAUGE_ITEM ()
    returning i64
    (ABCustomGaugeItem__clinit)
    return (deref ABCustomGaugeItem__sv_NULL_GAUGE_ITEM)
# jsig ABCustomGaugeItem__sset_NULL_GAUGE_ITEM i64 -> i64
fn ABCustomGaugeItem__sset_NULL_GAUGE_ITEM (v)
    returning i64
    let v = (jI v)
    (ABCustomGaugeItem__clinit)
    ABCustomGaugeItem__sv_NULL_GAUGE_ITEM = v
    return v
# jsig ABCustomGaugeItem__clinit -> i64
fn ABCustomGaugeItem__clinit ()
    returning i64
    if ((deref ABCustomGaugeItem__sinit) != 0:i64)
        return 0:i64
    ABCustomGaugeItem__sinit = 1:i64
    (ABCustomItem__clinit)
    ABCustomGaugeItem__sv_NULL_GAUGE_ITEM = (ABCustomGaugeItem__new_5 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) 1:i64 0:i64 (jgetf_BLACK (BasicColorFactory__s_getInstance_0)) (jgetf_WHITE (BasicColorFactory__s_getInstance_0)))
    return 0:i64
# jsig ABCustomGaugeItem__initFields i64 -> i64
fn ABCustomGaugeItem__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ABCustomGaugeItem__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn ABCustomGaugeItem__init_5 (this p_label p_maxValue p_initialValue p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_label = (jI p_label)
    let p_maxValue = (jI p_maxValue)
    let p_initialValue = (jI p_initialValue)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_label : i64 = p_label
    local l_maxValue : i64 = p_maxValue
    local l_initialValue : i64 = p_initialValue
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (ABCustomItem__init_3 this (deref l_label) (deref l_backgroundBasicColor) (deref l_foregroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ABCustomGaugeItem__initFields this)
    return 0:i64
# jsig ABCustomGaugeItem__new_5 i64 i64 i64 i64 i64 -> i64
fn ABCustomGaugeItem__new_5 (p_label p_maxValue p_initialValue p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let p_label = (jI p_label)
    let p_maxValue = (jI p_maxValue)
    let p_initialValue = (jI p_initialValue)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (ABCustomGaugeItem__clinit)
    local this : i64 = (jnew (deref jcid_ABCustomGaugeItem) (deref jsize_ABCustomGaugeItem))
    (ABCustomGaugeItem__init_5 (deref this) p_label p_maxValue p_initialValue p_backgroundBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

