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
# jclass MyFormUtil extends Object
# jfield MyFormUtil logUtil commonStrings popupMenuRectangle
global MyFormUtil__sinit = 0:i64
global MyFormUtil__sv_instance = 0:i64
# jsig MyFormUtil__sget_instance -> i64
fn MyFormUtil__sget_instance ()
    returning i64
    (MyFormUtil__clinit)
    return (deref MyFormUtil__sv_instance)
# jsig MyFormUtil__sset_instance i64 -> i64
fn MyFormUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (MyFormUtil__clinit)
    MyFormUtil__sv_instance = v
    return v
# jsig MyFormUtil__clinit -> i64
fn MyFormUtil__clinit ()
    returning i64
    if ((deref MyFormUtil__sinit) != 0:i64)
        return 0:i64
    MyFormUtil__sinit = 1:i64
    (Object__clinit)
    MyFormUtil__sv_instance = (MyFormUtil__new_0)
    return 0:i64
# jsig MyFormUtil__initFields i64 -> i64
fn MyFormUtil__initFields (this)
    returning i64
    let this = (jI this)
    (MyFormUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFormUtil__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyFormUtil__uset_popupMenuRectangle this (RectangleFactory__sget_SINGLETON))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyFormUtil__init_0 i64 -> i64
fn MyFormUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MyFormUtil__initFields this)
# jsig MyFormUtil__new_0 -> i64
fn MyFormUtil__new_0 ()
    returning i64
    (MyFormUtil__clinit)
    local this : i64 = (jnew (deref jcid_MyFormUtil) (deref jsize_MyFormUtil))
    (MyFormUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyFormUtil__s_getInstance_0 -> i64
fn MyFormUtil__s_getInstance_0 ()
    returning i64
    (MyFormUtil__clinit)
    return (MyFormUtil__sget_instance)
# jsig MyFormUtil__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn MyFormUtil__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_displayInfo : i64 = (DisplayInfoSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_isOpenGL : i64 = (jm_isDefault_1__hU (deref l_features) (jgetf_OPENGL (OpenGLFeatureFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_TOTAL_CHAR_WIDTH : i64 = (do (if (jt (jb ((jt (jm_isJOGL_0 (SWTJOGLProcessor__s_getInstance_0))) and (jt (deref l_isOpenGL))))) 2:i64) (else 3:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_width : i64 = (MyFontProcessor__s_defaultStringWidth_2__hOI__xFont_int (deref l_font) (deref l_TOTAL_CHAR_WIDTH))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pointFactory : i64 = (PointFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getLastHeight_0 (deref l_displayInfo)) < 320:i64)))
        (MyFormUtil__uset_popupMenuRectangle this (Rectangle__new_3 (jm_createXY_2__hII (deref l_pointFactory) 0:i64 25:i64) (deref l_width) (ji ((ji ((jm_getHeight_0 (deref l_font)) * 4:i64)) + 2:i64))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (MyFormUtil__uset_popupMenuRectangle this (Rectangle__new_3 (jm_createXY_2__hII (deref l_pointFactory) 0:i64 (ji ((jm_getLastHalfHeight_0 (deref l_displayInfo)) - 70:i64))) (deref l_width) (ji ((jm_getHeight_0 (deref l_font)) * 5:i64))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig MyFormUtil__m_getPopupMenuRectangle_0 i64 -> i64
fn MyFormUtil__m_getPopupMenuRectangle_0 (this)
    returning i64
    let this = (jI this)
    return (MyFormUtil__uget_popupMenuRectangle this)

