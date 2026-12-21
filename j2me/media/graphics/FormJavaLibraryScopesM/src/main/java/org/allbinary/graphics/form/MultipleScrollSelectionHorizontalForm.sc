# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.form
# jclass MultipleScrollSelectionHorizontalForm extends ScrollSelectionForm implements UpdateMyFontInterface
# jfield MultipleScrollSelectionHorizontalForm rectPaintable multipleScrollSelectionHorizontalFormTypeItemIndexPaintable backgroundColor myFontProcessor logged fontHeight
global MultipleScrollSelectionHorizontalForm__sinit = 0:i64
# jsig MultipleScrollSelectionHorizontalForm__clinit -> i64
fn MultipleScrollSelectionHorizontalForm__clinit ()
    returning i64
    if ((deref MultipleScrollSelectionHorizontalForm__sinit) != 0:i64)
        return 0:i64
    MultipleScrollSelectionHorizontalForm__sinit = 1:i64
    (ScrollSelectionForm__clinit)
    return 0:i64
# jsig MultipleScrollSelectionHorizontalForm__initFields i64 -> i64
fn MultipleScrollSelectionHorizontalForm__initFields (this)
    returning i64
    let this = (jI this)
    (MultipleScrollSelectionHorizontalForm__uset_rectPaintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipleScrollSelectionHorizontalForm__uset_multipleScrollSelectionHorizontalFormTypeItemIndexPaintable this (ItemIndexPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipleScrollSelectionHorizontalForm__uset_backgroundColor this (jm_intValue_0 (jgetf_TRANSPARENT_GREY (BasicColorFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipleScrollSelectionHorizontalForm__uset_myFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipleScrollSelectionHorizontalForm__uset_logged this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipleScrollSelectionHorizontalForm__uset_fontHeight this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MultipleScrollSelectionHorizontalForm__s_createForm_7__pSAOOIOO i64 i64 i64 i64 i64 i64 i64 -> i64
fn MultipleScrollSelectionHorizontalForm__s_createForm_7__pSAOOIOO (p_title p_items p_rectangle p_formType p_border p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let p_title = (jI p_title)
    let p_items = (jI p_items)
    let p_rectangle = (jI p_rectangle)
    let p_formType = (jI p_formType)
    let p_border = (jI p_border)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (MultipleScrollSelectionHorizontalForm__clinit)
    local l_title : i64 = p_title
    local l_items : i64 = p_items
    local l_rectangle : i64 = p_rectangle
    local l_formType : i64 = p_formType
    local l_border : i64 = p_border
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    local l_scrollSelectionForm : i64 = (MultipleScrollSelectionHorizontalForm__new_6 (deref l_title) (deref l_items) (ItemPaintableFactory__s_getInstance_0) (deref l_border) (deref l_backgroundBasicColor) (deref l_foregroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_2__hOO__xRectangle_FormType (deref l_scrollSelectionForm) (deref l_rectangle) (deref l_formType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_scrollSelectionForm)
# jsig MultipleScrollSelectionHorizontalForm__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn MultipleScrollSelectionHorizontalForm__init_6 (this p_title p_items p_formPaintableFactory p_border p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_title = (jI p_title)
    let p_items = (jI p_items)
    let p_formPaintableFactory = (jI p_formPaintableFactory)
    let p_border = (jI p_border)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_title : i64 = p_title
    local l_items : i64 = p_items
    local l_formPaintableFactory : i64 = p_formPaintableFactory
    local l_border : i64 = p_border
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (ScrollSelectionForm__init_7 this (deref l_title) (deref l_items) (deref l_formPaintableFactory) (deref l_border) 3:i64 (deref l_backgroundBasicColor) (deref l_foregroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipleScrollSelectionHorizontalForm__initFields this)
    if (jt (jb ((jt (J2MEUtil__s_isJ2ME_0)) or (jt (J2MEUtil__s_isHTML_0)))))
        _;
    else
        (MultipleScrollSelectionHorizontalForm__uset_rectPaintable this (MultipleScrollSelectionFormRectPaintable__new_1 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig MultipleScrollSelectionHorizontalForm__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn MultipleScrollSelectionHorizontalForm__new_6 (p_title p_items p_formPaintableFactory p_border p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let p_title = (jI p_title)
    let p_items = (jI p_items)
    let p_formPaintableFactory = (jI p_formPaintableFactory)
    let p_border = (jI p_border)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (MultipleScrollSelectionHorizontalForm__clinit)
    local this : i64 = (jnew (deref jcid_MultipleScrollSelectionHorizontalForm) (deref jsize_MultipleScrollSelectionHorizontalForm))
    (MultipleScrollSelectionHorizontalForm__init_6 (deref this) p_title p_items p_formPaintableFactory p_border p_backgroundBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MultipleScrollSelectionHorizontalForm__m_fillRect_1__pO__xGraphics i64 i64 -> i64
fn MultipleScrollSelectionHorizontalForm__m_fillRect_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_setColor_1__hI (deref l_graphics) (MultipleScrollSelectionHorizontalForm__uget_backgroundColor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fillRect_4__hUUII (deref l_graphics) (MultipleScrollSelectionHorizontalForm__uget_x this) (MultipleScrollSelectionHorizontalForm__uget_y this) (jm_getWidth_0 (MultipleScrollSelectionHorizontalForm__uget_rectangle this)) (jm_getHeight_0 (MultipleScrollSelectionHorizontalForm__uget_rectangle this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MultipleScrollSelectionHorizontalForm__m_init_2__pOO__xRectangle_FormType i64 i64 i64 -> i64
fn MultipleScrollSelectionHorizontalForm__m_init_2__pOO__xRectangle_FormType (this p_rectangle p_formType)
    returning i64
    let this = (jI this)
    let p_rectangle = (jI p_rectangle)
    let p_formType = (jI p_formType)
    local l_rectangle : i64 = p_rectangle
    local l_formType : i64 = p_formType
    (ScrollSelectionForm__m_init_2__hOO__xRectangle_FormType this (deref l_rectangle) (deref l_formType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_formTypeFactory : i64 = (FormTypeFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_formType) == (jgetf_HORIZONTAL_FORM (deref l_formTypeFactory)))))
        (MultipleScrollSelectionHorizontalForm__uset_multipleScrollSelectionHorizontalFormTypeItemIndexPaintable this (MultipleScrollSelectionFormHorizontalPaintable__new_1 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((deref l_formType) == (jgetf_VERTICAL_CENTER_FORM (deref l_formTypeFactory)))))
            (MultipleScrollSelectionHorizontalForm__uset_multipleScrollSelectionHorizontalFormTypeItemIndexPaintable this (MultipleScrollSelectionFormVerticalPaintable__new_1 this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jb ((deref l_formType) == (jgetf_NULL_FORM_TYPE (deref l_formTypeFactory)))))
                _;
            else
                (jthrow (Exception__new_1 (jgetf_UNK (deref l_formTypeFactory))))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return 0:i64
# jsig MultipleScrollSelectionHorizontalForm__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn MultipleScrollSelectionHorizontalForm__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipleScrollSelectionHorizontalForm__uset_fontHeight this (jm_getHeight_0 (deref l_font)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipleScrollSelectionHorizontalForm__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MultipleScrollSelectionHorizontalForm__m_paintHorizontal_5__pOIOII__xGraphics_int_ABCustomItem_int_int i64 i64 i64 i64 i64 i64 -> i64
fn MultipleScrollSelectionHorizontalForm__m_paintHorizontal_5__pOIOII__xGraphics_int_ABCustomItem_int_int (this p_graphics p_index p_item p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_index = (jI p_index)
    let p_item = (jI p_item)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_graphics : i64 = p_graphics
    local l_index : i64 = p_index
    local l_item : i64 = p_item
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_dx2 : i64 = (ji ((jm_paintItem_5__hOIOII__xGraphics_int_ABCustomItem_int_int this (deref l_graphics) (deref l_index) (deref l_item) (deref l_dx) (deref l_dy)) + (MultipleScrollSelectionHorizontalForm__uget_border this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_4__hOIII__xGraphics_int_int_int (MultipleScrollSelectionHorizontalForm__uget_paintable this) (deref l_graphics) (deref l_index) (deref l_dx) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_dx = (deref l_dx2)
    return (deref l_dx)
# jsig MultipleScrollSelectionHorizontalForm__m_paintVertical_5__pOIOII__xGraphics_int_ABCustomItem_int_int i64 i64 i64 i64 i64 i64 -> i64
fn MultipleScrollSelectionHorizontalForm__m_paintVertical_5__pOIOII__xGraphics_int_ABCustomItem_int_int (this p_graphics p_index p_item p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_index = (jI p_index)
    let p_item = (jI p_item)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_graphics : i64 = p_graphics
    local l_index : i64 = p_index
    local l_item : i64 = p_item
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    (jm_paintItem_5__hOIOII__xGraphics_int_ABCustomItem_int_int this (deref l_graphics) (deref l_index) (deref l_item) (deref l_dx) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_4__hOIII__xGraphics_int_int_int (MultipleScrollSelectionHorizontalForm__uget_paintable this) (deref l_graphics) (deref l_index) (deref l_dx) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_dx)
# jsig MultipleScrollSelectionHorizontalForm__m_getStartIndex_0 i64 -> i64
fn MultipleScrollSelectionHorizontalForm__m_getStartIndex_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getSelectedIndex_0 this)
# jsig MultipleScrollSelectionHorizontalForm__m_paint_1__pO__xGraphics i64 i64 -> i64
fn MultipleScrollSelectionHorizontalForm__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    loop ()
        (jm_process_1__hO__xGraphics (MultipleScrollSelectionHorizontalForm__uget_myFontProcessor this) (deref l_graphics))
        if ((deref jexc) != 0:i64)
            break;
        local l_start : i64 = (jm_getStartIndex_0 this)
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 this)
        if ((deref jexc) != 0:i64)
            break;
        local l_dx : i64 = (MultipleScrollSelectionHorizontalForm__uget_x this)
        local l_dy : i64 = (MultipleScrollSelectionHorizontalForm__uget_y this)
        (jm_paint_1__hO__xGraphics (MultipleScrollSelectionHorizontalForm__uget_rectPaintable this) (deref l_graphics))
        if ((deref jexc) != 0:i64)
            break;
        (jm_drawString_4__hUUUI (deref l_graphics) (jm_getTitle_0 this) (MultipleScrollSelectionHorizontalForm__uget_x this) (ji ((MultipleScrollSelectionHorizontalForm__uget_y this) - (MultipleScrollSelectionHorizontalForm__uget_fontHeight this))) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_item : i64 = 0:i64
        local l_index : i64 = (deref l_start)
        local jfirst_N77557 : bool = true
        loop ()
            if (not (deref jfirst_N77557))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N77557 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            l_item = (jm_get_1__hI this (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_dx) >= (jm_getMaxX_0 (MultipleScrollSelectionHorizontalForm__uget_rectangle this)))))
                if (jt (MultipleScrollSelectionHorizontalForm__uget_logged this))
                    _;
                else
                    (MultipleScrollSelectionHorizontalForm__uset_logged this 1:i64)
                    (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "painting beyond maxx: ")) (jm_getMaxX_0 (MultipleScrollSelectionHorizontalForm__uget_rectangle this)))) this (jgetf_PAINT (MultipleScrollSelectionHorizontalForm__uget_canvasStrings this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            l_dx = (jm_paint_5__hOIOII__xGraphics_int_ABCustomItem_int_int (MultipleScrollSelectionHorizontalForm__uget_multipleScrollSelectionHorizontalFormTypeItemIndexPaintable this) (deref l_graphics) (deref l_index) (deref l_item) (deref l_dx) (deref l_dy))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (PreLogUtil__s_put_3__hSOS (jgetf_EXCEPTION (MultipleScrollSelectionHorizontalForm__uget_commonStrings this)) this (jgetf_PAINT (MultipleScrollSelectionHorizontalForm__uget_canvasStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

