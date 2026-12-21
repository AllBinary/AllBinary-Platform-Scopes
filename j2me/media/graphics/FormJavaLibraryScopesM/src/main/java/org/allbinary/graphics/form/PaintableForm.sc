# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.form
# jclass PaintableForm extends ABCustomForm
# jfield PaintableForm canvasStrings rectangle x y formType
global PaintableForm__sinit = 0:i64
global PaintableForm__sv_NULL_PAINTABLE_FORM = 0:i64
# jsig PaintableForm__sget_NULL_PAINTABLE_FORM -> i64
fn PaintableForm__sget_NULL_PAINTABLE_FORM ()
    returning i64
    (PaintableForm__clinit)
    return (deref PaintableForm__sv_NULL_PAINTABLE_FORM)
# jsig PaintableForm__sset_NULL_PAINTABLE_FORM i64 -> i64
fn PaintableForm__sset_NULL_PAINTABLE_FORM (v)
    returning i64
    let v = (jI v)
    (PaintableForm__clinit)
    PaintableForm__sv_NULL_PAINTABLE_FORM = v
    return v
# jsig PaintableForm__clinit -> i64
fn PaintableForm__clinit ()
    returning i64
    if ((deref PaintableForm__sinit) != 0:i64)
        return 0:i64
    PaintableForm__sinit = 1:i64
    (ABCustomForm__clinit)
    PaintableForm__sv_NULL_PAINTABLE_FORM = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig PaintableForm__initFields i64 -> i64
fn PaintableForm__initFields (this)
    returning i64
    let this = (jI this)
    (PaintableForm__uset_canvasStrings this (CanvasStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaintableForm__uset_rectangle this (RectangleFactory__sget_SINGLETON))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaintableForm__uset_formType this (jgetf_NULL_FORM_TYPE (FormTypeFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaintableForm__s_getNullPaintableForm_0 -> i64
fn PaintableForm__s_getNullPaintableForm_0 ()
    returning i64
    (PaintableForm__clinit)
    if (jt (jb ((PaintableForm__sget_NULL_PAINTABLE_FORM) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (PaintableForm__sset_NULL_PAINTABLE_FORM (PaintableForm__new_4 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (jr_newArray 0:i64) (jgetf_BLACK (BasicColorFactory__s_getInstance_0)) (jgetf_WHITE (BasicColorFactory__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (PaintableForm__sget_NULL_PAINTABLE_FORM)
# jsig PaintableForm__init_4 i64 i64 i64 i64 i64 -> i64
fn PaintableForm__init_4 (this p_title p_items p_backgroundBasicColor p_foregroundBasicColor)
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
    (ABCustomForm__init_4 this (deref l_title) (deref l_items) (deref l_backgroundBasicColor) (deref l_foregroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaintableForm__initFields this)
    (jm_setSelectedIndex_1__hI this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaintableForm__new_4 i64 i64 i64 i64 -> i64
fn PaintableForm__new_4 (p_title p_items p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let p_title = (jI p_title)
    let p_items = (jI p_items)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (PaintableForm__clinit)
    local this : i64 = (jnew (deref jcid_PaintableForm) (deref jsize_PaintableForm))
    (PaintableForm__init_4 (deref this) p_title p_items p_backgroundBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaintableForm__m_init_2__pOO__xRectangle_FormType i64 i64 i64 -> i64
fn PaintableForm__m_init_2__pOO__xRectangle_FormType (this p_rectangle p_formType)
    returning i64
    let this = (jI this)
    let p_rectangle = (jI p_rectangle)
    let p_formType = (jI p_formType)
    local l_rectangle : i64 = p_rectangle
    local l_formType : i64 = p_formType
    (PaintableForm__uset_rectangle this (deref l_rectangle))
    local l_point : i64 = (jm_getPoint_0 (PaintableForm__uget_rectangle this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaintableForm__uset_x this (jm_getX_0 (deref l_point)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaintableForm__uset_y this (jm_getY_0 (deref l_point)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaintableForm__uset_formType this (deref l_formType))
    return 0:i64
# jsig PaintableForm__m_getWidth_0 i64 -> i64
fn PaintableForm__m_getWidth_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getWidth_0 (PaintableForm__uget_rectangle this))

