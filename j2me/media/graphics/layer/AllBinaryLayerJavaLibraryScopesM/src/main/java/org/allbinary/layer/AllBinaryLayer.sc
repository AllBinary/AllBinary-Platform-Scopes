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
# jpackage org.allbinary.layer
# jclass AllBinaryLayer extends Layer implements LayerInterface
# jfield AllBinaryLayer viewPositionEvent halfWidth halfHeight name viewPosition
global AllBinaryLayer__sinit = 0:i64
global AllBinaryLayer__sv_NULL_ALLBINARY_LAYER = 0:i64
# jsig AllBinaryLayer__sget_NULL_ALLBINARY_LAYER -> i64
fn AllBinaryLayer__sget_NULL_ALLBINARY_LAYER ()
    returning i64
    (AllBinaryLayer__clinit)
    return (deref AllBinaryLayer__sv_NULL_ALLBINARY_LAYER)
# jsig AllBinaryLayer__sset_NULL_ALLBINARY_LAYER i64 -> i64
fn AllBinaryLayer__sset_NULL_ALLBINARY_LAYER (v)
    returning i64
    let v = (jI v)
    (AllBinaryLayer__clinit)
    AllBinaryLayer__sv_NULL_ALLBINARY_LAYER = v
    return v
global AllBinaryLayer__sv_TYPE = 0:i64
# jsig AllBinaryLayer__sget_TYPE -> i64
fn AllBinaryLayer__sget_TYPE ()
    returning i64
    (AllBinaryLayer__clinit)
    return (deref AllBinaryLayer__sv_TYPE)
# jsig AllBinaryLayer__sset_TYPE i64 -> i64
fn AllBinaryLayer__sset_TYPE (v)
    returning i64
    let v = (jI v)
    (AllBinaryLayer__clinit)
    AllBinaryLayer__sv_TYPE = v
    return v
# jsig AllBinaryLayer__clinit -> i64
fn AllBinaryLayer__clinit ()
    returning i64
    if ((deref AllBinaryLayer__sinit) != 0:i64)
        return 0:i64
    AllBinaryLayer__sinit = 1:i64
    (Layer__clinit)
    AllBinaryLayer__sv_NULL_ALLBINARY_LAYER = (AllBinaryLayer__new_3 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (RectangleFactory__sget_SINGLETON) (ViewPositionBase__sget_NULL_VIEW_POSITION))
    AllBinaryLayer__sv_TYPE = (jr_str "Type: ")
    return 0:i64
# jsig AllBinaryLayer__initFields i64 -> i64
fn AllBinaryLayer__initFields (this)
    returning i64
    let this = (jI this)
    (AllBinaryLayer__uset_viewPositionEvent this (ViewPositionEvent__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryLayer__uset_viewPosition this (ViewPositionBase__sget_NULL_VIEW_POSITION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryLayer__init_3 i64 i64 i64 i64 -> i64
fn AllBinaryLayer__init_3 (this p_name p_rectangle p_viewPosition)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_rectangle = (jI p_rectangle)
    let p_viewPosition = (jI p_viewPosition)
    local l_name : i64 = p_name
    local l_rectangle : i64 = p_rectangle
    local l_viewPosition : i64 = p_viewPosition
    (Layer__init_2 this (jm_getWidth_0 (deref l_rectangle)) (jm_getHeight_0 (deref l_rectangle)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryLayer__initFields this)
    local l_localName : i64 = 0:i64
    l_localName = (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (deref l_name)) (jgetf_COLON (CommonSeps__s_getInstance_0))) (Integer__s_toHexString_1__hI (jm_hashCode_1__hO (TsUtil__s_getInstance_0) this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryLayer__uset_name this (deref l_localName))
    local l_point : i64 = (jm_getPoint_0 (deref l_rectangle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPosition_3__hIII this (jm_getX_0 (deref l_point)) (jm_getY_0 (deref l_point)) (jm_getZ_0 (deref l_point)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHalfWidth_1__hI this (jishr (jm_getWidth_0 this) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHalfHeight_1__hI this (jishr (jm_getHeight_0 this) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryLayer__uset_viewPosition this (deref l_viewPosition))
    (jm_setAllbinaryLayer_1__hO (AllBinaryLayer__uget_viewPosition this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryLayer__new_3 i64 i64 i64 -> i64
fn AllBinaryLayer__new_3 (p_name p_rectangle p_viewPosition)
    returning i64
    let p_name = (jI p_name)
    let p_rectangle = (jI p_rectangle)
    let p_viewPosition = (jI p_viewPosition)
    (AllBinaryLayer__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryLayer) (deref jsize_AllBinaryLayer))
    (AllBinaryLayer__init_3 (deref this) p_name p_rectangle p_viewPosition)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryLayer__m_setPosition_3__pIII i64 i64 i64 i64 -> i64
fn AllBinaryLayer__m_setPosition_3__pIII (this p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    (Layer__m_setPosition_3__hIII this (deref l_x) (deref l_y) (deref l_z))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryLayer__m_moveDXYZ_3__pIII i64 i64 i64 i64 -> i64
fn AllBinaryLayer__m_moveDXYZ_3__pIII (this p_dx p_dy p_dz)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_dz = (jI p_dz)
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_dz : i64 = p_dz
    (Layer__m_moveDXYZ_3__hIII this (deref l_dx) (deref l_dy) (deref l_dz))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryLayer__m_getXP_0 i64 -> i64
fn AllBinaryLayer__m_getXP_0 (this)
    returning i64
    let this = (jI this)
    return (Layer__m_getXP_0 this)
# jsig AllBinaryLayer__m_getYP_0 i64 -> i64
fn AllBinaryLayer__m_getYP_0 (this)
    returning i64
    let this = (jI this)
    return (Layer__m_getYP_0 this)
# jsig AllBinaryLayer__m_getZP_0 i64 -> i64
fn AllBinaryLayer__m_getZP_0 (this)
    returning i64
    let this = (jI this)
    return (Layer__m_getZP_0 this)
# jsig AllBinaryLayer__m_getWidth_0 i64 -> i64
fn AllBinaryLayer__m_getWidth_0 (this)
    returning i64
    let this = (jI this)
    return (Layer__m_getWidth_0 this)
# jsig AllBinaryLayer__m_getHeight_0 i64 -> i64
fn AllBinaryLayer__m_getHeight_0 (this)
    returning i64
    let this = (jI this)
    return (Layer__m_getHeight_0 this)
# jsig AllBinaryLayer__m_setVisible_1__pZ i64 i64 -> i64
fn AllBinaryLayer__m_setVisible_1__pZ (this p_visible)
    returning i64
    let this = (jI this)
    let p_visible = (jI p_visible)
    local l_visible : i64 = p_visible
    (Layer__m_setVisible_1__hZ this (deref l_visible))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryLayer__m_isVisible_0 i64 -> i64
fn AllBinaryLayer__m_isVisible_0 (this)
    returning i64
    let this = (jI this)
    return (Layer__m_isVisible_0 this)
# jsig AllBinaryLayer__m_paint_1__pO__xGraphics i64 i64 -> i64
fn AllBinaryLayer__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (Layer__m_paint_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryLayer__m_onChangeEvent_1__pO__xViewPositionEvent i64 i64 -> i64
fn AllBinaryLayer__m_onChangeEvent_1__pO__xViewPositionEvent (this p_layerManagerEvent)
    returning i64
    let this = (jI this)
    let p_layerManagerEvent = (jI p_layerManagerEvent)
    local l_layerManagerEvent : i64 = p_layerManagerEvent
    return 0:i64
# jsig AllBinaryLayer__m_paintThreed_1__pO__xGraphics i64 i64 -> i64
fn AllBinaryLayer__m_paintThreed_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64
# jsig AllBinaryLayer__m_release_0 i64 -> i64
fn AllBinaryLayer__m_release_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryLayer__m_getX2_0 i64 -> i64
fn AllBinaryLayer__m_getX2_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((jm_getXP_0 this) + (jm_getWidth_0 this)))
# jsig AllBinaryLayer__m_getY2_0 i64 -> i64
fn AllBinaryLayer__m_getY2_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((jm_getYP_0 this) + (jm_getHeight_0 this)))
# jsig AllBinaryLayer__m_getZ2_0 i64 -> i64
fn AllBinaryLayer__m_getZ2_0 (this)
    returning i64
    let this = (jI this)
    return (ji (jladd (jm_getZP_0 this) (jm_getDepth_0 this)))
# jsig AllBinaryLayer__m_getName_0 i64 -> i64
fn AllBinaryLayer__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryLayer__uget_name this)
# jsig AllBinaryLayer__m_setHalfWidth_1__pI i64 i64 -> i64
fn AllBinaryLayer__m_setHalfWidth_1__pI (this p_halfWidth)
    returning i64
    let this = (jI this)
    let p_halfWidth = (jI p_halfWidth)
    local l_halfWidth : i64 = p_halfWidth
    (AllBinaryLayer__uset_halfWidth this (deref l_halfWidth))
    return 0:i64
# jsig AllBinaryLayer__m_getHalfWidth_0 i64 -> i64
fn AllBinaryLayer__m_getHalfWidth_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryLayer__uget_halfWidth this)
# jsig AllBinaryLayer__m_setHalfHeight_1__pI i64 i64 -> i64
fn AllBinaryLayer__m_setHalfHeight_1__pI (this p_halfHeight)
    returning i64
    let this = (jI this)
    let p_halfHeight = (jI p_halfHeight)
    local l_halfHeight : i64 = p_halfHeight
    (AllBinaryLayer__uset_halfHeight this (deref l_halfHeight))
    return 0:i64
# jsig AllBinaryLayer__m_getHalfHeight_0 i64 -> i64
fn AllBinaryLayer__m_getHalfHeight_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryLayer__uget_halfHeight this)
# jsig AllBinaryLayer__m_getHalfDepth_0 i64 -> i64
fn AllBinaryLayer__m_getHalfDepth_0 (this)
    returning i64
    let this = (jI this)
    return (jidiv (ji (jm_getDepth_0 this)) 2:i64)
# jsig AllBinaryLayer__m_getViewPosition_0 i64 -> i64
fn AllBinaryLayer__m_getViewPosition_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryLayer__uget_viewPosition this)
# jsig AllBinaryLayer__m_setViewPosition_1__pO__xViewPositionBase i64 i64 -> i64
fn AllBinaryLayer__m_setViewPosition_1__pO__xViewPositionBase (this p_viewPosition)
    returning i64
    let this = (jI this)
    let p_viewPosition = (jI p_viewPosition)
    local l_viewPosition : i64 = p_viewPosition
    (AllBinaryLayer__uset_viewPosition this (deref l_viewPosition))
    return 0:i64
# jsig AllBinaryLayer__m_getGroupInterface_0 i64 -> i64
fn AllBinaryLayer__m_getGroupInterface_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_NONE_ARRAY (BasicGroupFactory__s_getInstance_0))
# jsig AllBinaryLayer__m_implmentsTickableInterface_0 i64 -> i64
fn AllBinaryLayer__m_implmentsTickableInterface_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryLayer__m_implmentsGameInputInterface_0 i64 -> i64
fn AllBinaryLayer__m_implmentsGameInputInterface_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryLayer__m_implmentsArtificialIntelligenceCompositeInterface_0 i64 -> i64
fn AllBinaryLayer__m_implmentsArtificialIntelligenceCompositeInterface_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryLayer__m_implmentsCollidableInterface_0 i64 -> i64
fn AllBinaryLayer__m_implmentsCollidableInterface_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryLayer__m_implementsThreedInterface_0 i64 -> i64
fn AllBinaryLayer__m_implementsThreedInterface_0 (this)
    returning i64
    let this = (jI this)
    return (jm_isAnyThreed_0 (OpenGLFeatureUtil__s_getInstance_0))
# jsig AllBinaryLayer__m_getType_0 i64 -> i64
fn AllBinaryLayer__m_getType_0 (this)
    returning i64
    let this = (jI this)
    return -1:i64
# jsig AllBinaryLayer__m_getMultiPlayerType_0 i64 -> i64
fn AllBinaryLayer__m_getMultiPlayerType_0 (this)
    returning i64
    let this = (jI this)
    return -1:i64
# jsig AllBinaryLayer__m_toStringAppend_1__pO__xStringMaker i64 i64 -> i64
fn AllBinaryLayer__m_toStringAppend_1__pO__xStringMaker (this p_stringBuffer)
    returning i64
    let this = (jI this)
    let p_stringBuffer = (jI p_stringBuffer)
    local l_stringBuffer : i64 = p_stringBuffer
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_positionStrings : i64 = (PositionStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonLabels : i64 = (CommonLabels__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_COLON (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_stringBuffer) (jr_strOf (AllBinaryLayer__sget_TYPE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getType_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_X_LABEL (deref l_positionStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getXP_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_Y_LABEL (deref l_positionStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getYP_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_Z_LABEL (deref l_positionStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getZP_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_WIDTH_LABEL (deref l_commonLabels)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getWidth_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_HEIGHT_LABEL (deref l_commonLabels)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getHeight_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryLayer__m_toString_0 i64 -> i64
fn AllBinaryLayer__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_toStringAppend_1__hO__xStringMaker this (deref l_stringBuffer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

