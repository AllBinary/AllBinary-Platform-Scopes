#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2011 AllBinary
# * 
# * By agreeing to this license you and any business entity you represent are
# * legally bound to the AllBinary Open License Version 1 legal agreement.
# * 
# * You may obtain the AllBinary Open License Version 1 legal agreement from
# * AllBinary or the root directory of AllBinary's AllBinary Platform repository.
# * 
# * Created By: Travis Berthelot
# *  
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.game.displayable.canvas
# jclass BasicPopupMenuPaintable extends Paintable implements UpdateMyFontInterface
# jfield BasicPopupMenuPaintable basicSetColorUtil drawStringUtil label foregroundBasicColor myFontProcessor rectangle BORDER heightOffset offset animationInterface
global BasicPopupMenuPaintable__sinit = 0:i64
global BasicPopupMenuPaintable__sv_NAME = 0:i64
# jsig BasicPopupMenuPaintable__sget_NAME -> i64
fn BasicPopupMenuPaintable__sget_NAME ()
    returning i64
    (BasicPopupMenuPaintable__clinit)
    return (deref BasicPopupMenuPaintable__sv_NAME)
# jsig BasicPopupMenuPaintable__sset_NAME i64 -> i64
fn BasicPopupMenuPaintable__sset_NAME (v)
    returning i64
    let v = (jI v)
    (BasicPopupMenuPaintable__clinit)
    BasicPopupMenuPaintable__sv_NAME = v
    return v
# jsig BasicPopupMenuPaintable__clinit -> i64
fn BasicPopupMenuPaintable__clinit ()
    returning i64
    if ((deref BasicPopupMenuPaintable__sinit) != 0:i64)
        return 0:i64
    BasicPopupMenuPaintable__sinit = 1:i64
    (Paintable__clinit)
    BasicPopupMenuPaintable__sv_NAME = (jr_str "MENU")
    return 0:i64
# jsig BasicPopupMenuPaintable__initFields i64 -> i64
fn BasicPopupMenuPaintable__initFields (this)
    returning i64
    let this = (jI this)
    (BasicPopupMenuPaintable__uset_basicSetColorUtil this (BasicColorSetUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicPopupMenuPaintable__uset_drawStringUtil this (DrawVerticalStringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicPopupMenuPaintable__uset_myFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicPopupMenuPaintable__init_3 i64 i64 i64 i64 -> i64
fn BasicPopupMenuPaintable__init_3 (this p_rectangle p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_rectangle = (jI p_rectangle)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_rectangle : i64 = p_rectangle
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (Paintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicPopupMenuPaintable__initFields this)
    (BasicPopupMenuPaintable__uset_foregroundBasicColor this (deref l_foregroundBasicColor))
    (BasicPopupMenuPaintable__uset_label this (BasicPopupMenuPaintable__sget_NAME))
    (BasicPopupMenuPaintable__uset_rectangle this (deref l_rectangle))
    if (jt (jb ((jt (J2MEUtil__s_isJ2ME_0)) or (jt (J2MEUtil__s_isHTML_0)))))
        (BasicPopupMenuPaintable__uset_animationInterface this (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) 0:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (BasicPopupMenuPaintable__uset_animationInterface this (RectangleFilledAnimation__new_3 (jm_getWidth_0 (BasicPopupMenuPaintable__uget_rectangle this)) (jm_getHeight_0 (BasicPopupMenuPaintable__uget_rectangle this)) (jgetf_TRANSPARENT_GREY (BasicColorFactory__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_init_1__hO__xRectangle this (deref l_rectangle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicPopupMenuPaintable__new_3 i64 i64 i64 -> i64
fn BasicPopupMenuPaintable__new_3 (p_rectangle p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let p_rectangle = (jI p_rectangle)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (BasicPopupMenuPaintable__clinit)
    local this : i64 = (jnew (deref jcid_BasicPopupMenuPaintable) (deref jsize_BasicPopupMenuPaintable))
    (BasicPopupMenuPaintable__init_3 (deref this) p_rectangle p_backgroundBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicPopupMenuPaintable__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn BasicPopupMenuPaintable__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_isOpenGL : i64 = (jm_isDefault_1__hU (deref l_features) (jgetf_OPENGL (OpenGLFeatureFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateMeasurement_2__hOS__xGraphics_String (BasicPopupMenuPaintable__uget_drawStringUtil this) (deref l_graphics) (BasicPopupMenuPaintable__uget_label this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_BORDER : i64 = 0:i64
    if (jt (jb ((jt (J2MEUtil__s_isHTML_0)) or (jt (deref l_isOpenGL)))))
        l_BORDER = (jidiv (MyFontProcessor__s_defaultCharWidth_1__hO__xFont (deref l_font)) 2:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((jt (jb ((jt (AndroidUtil__s_isAndroid_0)) or (jt (J2MEUtil__s_isJ2SE_0))))) or (jt (SWTUtil__sget_isSWT)))))
            l_BORDER = (MyFontProcessor__s_defaultCharWidth_1__hO__xFont (deref l_font))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            l_BORDER = (ji ((MyFontProcessor__s_defaultCharWidth_1__hO__xFont (deref l_font)) * 2:i64))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    (BasicPopupMenuPaintable__uset_BORDER this (deref l_BORDER))
    (BasicPopupMenuPaintable__uset_heightOffset this (ji ((jm_getHeight_0 (BasicPopupMenuPaintable__uget_rectangle this)) - (ji ((jm_getHeight_0 (deref l_font)) * (jm_length_0 (BasicPopupMenuPaintable__sget_NAME)))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isAnyThreed_0 (OpenGLFeatureUtil__s_getInstance_0)))
        (BasicPopupMenuPaintable__uset_heightOffset this (ji ((BasicPopupMenuPaintable__uget_heightOffset this) - (ji ((jm_getHeight_0 (deref l_font)) + 2:i64)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (AndroidUtil__s_isAndroid_0))
            (BasicPopupMenuPaintable__uset_heightOffset this (jm_getHeight_0 (deref l_font)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (BasicPopupMenuPaintable__uset_heightOffset this (ji ((BasicPopupMenuPaintable__uget_heightOffset this) - (ji ((jm_getHeight_0 (deref l_font)) + 2:i64)))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    (BasicPopupMenuPaintable__uset_offset this (ji ((jishr (BasicPopupMenuPaintable__uget_heightOffset this) 1:i64) + (do (if (jt (jm_isJOGL_0 (SWTJOGLProcessor__s_getInstance_0))) 4:i64) (else 0:i64)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (TextAnimation__s_isFontTextureOffset_0)))
        (BasicPopupMenuPaintable__uset_BORDER this (jishr (jm_getWidth_0 (BasicPopupMenuPaintable__uget_rectangle this)) 1:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (BasicPopupMenuPaintable__uset_offset this (jishr (ji ((jm_getHeight_0 (BasicPopupMenuPaintable__uget_rectangle this)) - (ji ((jm_getHeight_0 (deref l_font)) * (jm_length_0 (BasicPopupMenuPaintable__uget_label this)))))) 1:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (BasicPopupMenuPaintable__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicPopupMenuPaintable__m_init_1__pO__xRectangle i64 i64 -> i64
fn BasicPopupMenuPaintable__m_init_1__pO__xRectangle (this p_rectangle)
    returning i64
    let this = (jI this)
    let p_rectangle = (jI p_rectangle)
    local l_rectangle : i64 = p_rectangle
    (BasicPopupMenuPaintable__uset_rectangle this (deref l_rectangle))
    local l_width : i64 = (jm_getWidth_0 (BasicPopupMenuPaintable__uget_rectangle this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_height : i64 = (jm_getHeight_0 (BasicPopupMenuPaintable__uget_rectangle this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (J2MEUtil__s_isJ2ME_0)) or (jt (J2MEUtil__s_isHTML_0)))))
        _;
    else
        local l_rectangleFilledAnimation : i64 = (BasicPopupMenuPaintable__uget_animationInterface this)
        (jm_setWidth_1__hI (deref l_rectangleFilledAnimation) (deref l_width))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setHeight_1__hI (deref l_rectangleFilledAnimation) (deref l_height))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig BasicPopupMenuPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn BasicPopupMenuPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_process_1__hO__xGraphics (BasicPopupMenuPaintable__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_point : i64 = (jm_getPoint_0 (BasicPopupMenuPaintable__uget_rectangle this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_x : i64 = (jm_getX_0 (deref l_point))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_y : i64 = (jm_getY_0 (deref l_point))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_width : i64 = (jm_getWidth_0 (BasicPopupMenuPaintable__uget_rectangle this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_height : i64 = (jm_getHeight_0 (BasicPopupMenuPaintable__uget_rectangle this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paintXY_3__hOII__xGraphics_int_int (BasicPopupMenuPaintable__uget_animationInterface this) (deref l_graphics) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_2__hOO (BasicPopupMenuPaintable__uget_basicSetColorUtil this) (deref l_graphics) (BasicPopupMenuPaintable__uget_foregroundBasicColor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paintVerticle_5__hOSIII__xGraphics_String_int_int_int (BasicPopupMenuPaintable__uget_drawStringUtil this) (deref l_graphics) (BasicPopupMenuPaintable__uget_label this) (ji ((deref l_x) + (BasicPopupMenuPaintable__uget_BORDER this))) (ji ((deref l_y) + (BasicPopupMenuPaintable__uget_offset this))) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawRect_4__hIIII (deref l_graphics) (deref l_x) (deref l_y) (deref l_width) (deref l_height))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

