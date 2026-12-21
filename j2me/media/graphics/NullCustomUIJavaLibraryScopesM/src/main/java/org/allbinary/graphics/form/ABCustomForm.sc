# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.form
# jclass ABCustomForm extends CustomScreen
# jfield ABCustomForm logUtil commonStrings
global ABCustomForm__sinit = 0:i64
# jsig ABCustomForm__clinit -> i64
fn ABCustomForm__clinit ()
    returning i64
    if ((deref ABCustomForm__sinit) != 0:i64)
        return 0:i64
    ABCustomForm__sinit = 1:i64
    (CustomScreen__clinit)
    return 0:i64
# jsig ABCustomForm__initFields i64 -> i64
fn ABCustomForm__initFields (this)
    returning i64
    let this = (jI this)
    (ABCustomForm__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ABCustomForm__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ABCustomForm__init_4 i64 i64 i64 i64 i64 -> i64
fn ABCustomForm__init_4 (this p_title p_items p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_title = (jI p_title)
    let p_items = (jI p_items)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_title : i64 = p_title
    local l_items : i64 = p_items
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (CustomScreen__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ABCustomForm__initFields this)
    return 0:i64
# jsig ABCustomForm__new_4 i64 i64 i64 i64 -> i64
fn ABCustomForm__new_4 (p_title p_items p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let p_title = (jI p_title)
    let p_items = (jI p_items)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (ABCustomForm__clinit)
    local this : i64 = (jnew (deref jcid_ABCustomForm) (deref jsize_ABCustomForm))
    (ABCustomForm__init_4 (deref this) p_title p_items p_backgroundBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ABCustomForm__m_getAllitems_0 i64 -> i64
fn ABCustomForm__m_getAllitems_0 (this)
    returning i64
    let this = (jI this)
    return (jr_newArray 0:i64)
# jsig ABCustomForm__m_size_0 i64 -> i64
fn ABCustomForm__m_size_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ABCustomForm__m_setSelectedIndex_1__pI i64 i64 -> i64
fn ABCustomForm__m_setSelectedIndex_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return 0:i64
# jsig ABCustomForm__m_getSelectedIndex_0 i64 -> i64
fn ABCustomForm__m_getSelectedIndex_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ABCustomForm__m_deleteAll_0 i64 -> i64
fn ABCustomForm__m_deleteAll_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ABCustomForm__m_delete_1__pI i64 i64 -> i64
fn ABCustomForm__m_delete_1__pI (this p_itemNum)
    returning i64
    let this = (jI this)
    let p_itemNum = (jI p_itemNum)
    local l_itemNum : i64 = p_itemNum
    return 0:i64
# jsig ABCustomForm__m_append_1__pO__xABCustomItem i64 i64 -> i64
fn ABCustomForm__m_append_1__pO__xABCustomItem (this p_item)
    returning i64
    let this = (jI this)
    let p_item = (jI p_item)
    local l_item : i64 = p_item
    return -1:i64
# jsig ABCustomForm__m_insert_2__pIO__xint_ABCustomItem i64 i64 i64 -> i64
fn ABCustomForm__m_insert_2__pIO__xint_ABCustomItem (this p_itemNum p_item)
    returning i64
    let this = (jI this)
    let p_itemNum = (jI p_itemNum)
    let p_item = (jI p_item)
    local l_itemNum : i64 = p_itemNum
    local l_item : i64 = p_item
    return 0:i64
# jsig ABCustomForm__m_set_2__pIO__xint_ABCustomItem i64 i64 i64 -> i64
fn ABCustomForm__m_set_2__pIO__xint_ABCustomItem (this p_itemNum p_item)
    returning i64
    let this = (jI this)
    let p_itemNum = (jI p_itemNum)
    let p_item = (jI p_item)
    local l_itemNum : i64 = p_itemNum
    local l_item : i64 = p_item
    return 0:i64
# jsig ABCustomForm__m_get_1__pI i64 i64 -> i64
fn ABCustomForm__m_get_1__pI (this p_itemNum)
    returning i64
    let this = (jI this)
    let p_itemNum = (jI p_itemNum)
    local l_itemNum : i64 = p_itemNum
    return (ABCustomItem__s_getNullInstance_0)
# jsig ABCustomForm__m_getWidth_0 i64 -> i64
fn ABCustomForm__m_getWidth_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ABCustomForm__m_paint_1__pO__xGraphics i64 i64 -> i64
fn ABCustomForm__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64
# jsig ABCustomForm__m_getTitle_0 i64 -> i64
fn ABCustomForm__m_getTitle_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))

