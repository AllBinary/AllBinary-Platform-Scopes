# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.form.item
# jclass ABCustomImageItem extends ABCustomItem
# jfield ABCustomImageItem yOffset
global ABCustomImageItem__sinit = 0:i64
# jsig ABCustomImageItem__clinit -> i64
fn ABCustomImageItem__clinit ()
    returning i64
    if ((deref ABCustomImageItem__sinit) != 0:i64)
        return 0:i64
    ABCustomImageItem__sinit = 1:i64
    (ABCustomItem__clinit)
    return 0:i64
# jsig ABCustomImageItem__initFields i64 -> i64
fn ABCustomImageItem__initFields (this)
    returning i64
    let this = (jI this)
    (ABCustomImageItem__uset_yOffset this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ABCustomImageItem__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn ABCustomImageItem__init_6 (this p_label p_image p_layout p_altText p_basicColor p_yOffset)
    returning i64
    let this = (jI this)
    let p_label = (jI p_label)
    let p_image = (jI p_image)
    let p_layout = (jI p_layout)
    let p_altText = (jI p_altText)
    let p_basicColor = (jI p_basicColor)
    let p_yOffset = (jI p_yOffset)
    local l_label : i64 = p_label
    local l_image : i64 = p_image
    local l_layout : i64 = p_layout
    local l_altText : i64 = p_altText
    local l_basicColor : i64 = p_basicColor
    local l_yOffset : i64 = p_yOffset
    (ABCustomItem__init_3 this (deref l_label) (deref l_basicColor) (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ABCustomImageItem__initFields this)
    return 0:i64
# jsig ABCustomImageItem__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn ABCustomImageItem__new_6 (p_label p_image p_layout p_altText p_basicColor p_yOffset)
    returning i64
    let p_label = (jI p_label)
    let p_image = (jI p_image)
    let p_layout = (jI p_layout)
    let p_altText = (jI p_altText)
    let p_basicColor = (jI p_basicColor)
    let p_yOffset = (jI p_yOffset)
    (ABCustomImageItem__clinit)
    local this : i64 = (jnew (deref jcid_ABCustomImageItem) (deref jsize_ABCustomImageItem))
    (ABCustomImageItem__init_6 (deref this) p_label p_image p_layout p_altText p_basicColor p_yOffset)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ABCustomImageItem__m_getImage_0 i64 -> i64
fn ABCustomImageItem__m_getImage_0 (this)
    returning i64
    let this = (jI this)
    return (NullImage__sget_NULL_IMAGE)

