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
# jpackage org.allbinary.graphics.opengles
# jclass CurrentDisplayableFactory extends Object
# jfield CurrentDisplayableFactory commonStrings canvasStrings stringUtil SET_DISPLAYABLE SET_RUNNABLE CLEAR_RUNNABLE SET_USED_RUNNABLE RUNNABLE RUNNABLE_WAS_ALREADY_IN_USE DEFAULT_CHILD_NAME_LIST displayable openGlReadydisplayable runnable usedRunnable
global CurrentDisplayableFactory__sinit = 0:i64
global CurrentDisplayableFactory__sv_instance = 0:i64
# jsig CurrentDisplayableFactory__sget_instance -> i64
fn CurrentDisplayableFactory__sget_instance ()
    returning i64
    (CurrentDisplayableFactory__clinit)
    return (deref CurrentDisplayableFactory__sv_instance)
# jsig CurrentDisplayableFactory__sset_instance i64 -> i64
fn CurrentDisplayableFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (CurrentDisplayableFactory__clinit)
    CurrentDisplayableFactory__sv_instance = v
    return v
# jsig CurrentDisplayableFactory__clinit -> i64
fn CurrentDisplayableFactory__clinit ()
    returning i64
    if ((deref CurrentDisplayableFactory__sinit) != 0:i64)
        return 0:i64
    CurrentDisplayableFactory__sinit = 1:i64
    (Object__clinit)
    CurrentDisplayableFactory__sv_instance = (CurrentDisplayableFactory__new_0)
    return 0:i64
# jsig CurrentDisplayableFactory__initFields i64 -> i64
fn CurrentDisplayableFactory__initFields (this)
    returning i64
    let this = (jI this)
    (CurrentDisplayableFactory__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentDisplayableFactory__uset_canvasStrings this (CanvasStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentDisplayableFactory__uset_stringUtil this (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentDisplayableFactory__uset_SET_DISPLAYABLE this (jr_str "setDisplayable"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentDisplayableFactory__uset_SET_RUNNABLE this (jr_str "setRunnable"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentDisplayableFactory__uset_CLEAR_RUNNABLE this (jr_str "clearRunnable"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentDisplayableFactory__uset_SET_USED_RUNNABLE this (jr_str "setUsedRunnable"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentDisplayableFactory__uset_RUNNABLE this (jr_str "Runnable: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentDisplayableFactory__uset_RUNNABLE_WAS_ALREADY_IN_USE this (jr_str "Runnable was already in use: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentDisplayableFactory__uset_DEFAULT_CHILD_NAME_LIST this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentDisplayableFactory__uset_displayable this (NullDisplayable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentDisplayableFactory__uset_openGlReadydisplayable this (NullDisplayable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentDisplayableFactory__uset_runnable this (NullWaitGameRunnable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentDisplayableFactory__uset_usedRunnable this (NullWaitGameRunnable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CurrentDisplayableFactory__s_getInstance_0 -> i64
fn CurrentDisplayableFactory__s_getInstance_0 ()
    returning i64
    (CurrentDisplayableFactory__clinit)
    return (CurrentDisplayableFactory__sget_instance)
# jsig CurrentDisplayableFactory__init_0 i64 -> i64
fn CurrentDisplayableFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentDisplayableFactory__initFields this)
    (jm_add_1__hS (CurrentDisplayableFactory__uget_DEFAULT_CHILD_NAME_LIST this) (jgetf_ABOUT (CurrentDisplayableFactory__uget_canvasStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (CurrentDisplayableFactory__uget_DEFAULT_CHILD_NAME_LIST this) (jgetf_OPTIONS (CurrentDisplayableFactory__uget_canvasStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (CurrentDisplayableFactory__uget_DEFAULT_CHILD_NAME_LIST this) (GameInputMappingCanvas__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (CurrentDisplayableFactory__uget_DEFAULT_CHILD_NAME_LIST this) (GameInputMappingInstructionsCanvas__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (CurrentDisplayableFactory__uget_DEFAULT_CHILD_NAME_LIST this) (HighScoresCanvas__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CurrentDisplayableFactory__new_0 -> i64
fn CurrentDisplayableFactory__new_0 ()
    returning i64
    (CurrentDisplayableFactory__clinit)
    local this : i64 = (jnew (deref jcid_CurrentDisplayableFactory) (deref jsize_CurrentDisplayableFactory))
    (CurrentDisplayableFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CurrentDisplayableFactory__m_setMyCanvas_1__pO__xMyCanvas i64 i64 -> i64
fn CurrentDisplayableFactory__m_setMyCanvas_1__pO__xMyCanvas (this p_displayable)
    returning i64
    let this = (jI this)
    let p_displayable = (jI p_displayable)
    local l_displayable : i64 = p_displayable
    if (jt (jb (jisa (jclass (CurrentDisplayableFactory__uget_displayable this)) (deref jcid_MyCanvas))))
        if (jt (jm_hasChild_1__hO__xMyCanvas (deref l_displayable) (CurrentDisplayableFactory__uget_displayable this)))
            (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Child Displayable is already set for: ")) (jm_toString_1__hO__xMyCanvas (CurrentDisplayableFactory__uget_stringUtil this) (deref l_displayable)))) this (CurrentDisplayableFactory__uget_SET_DISPLAYABLE this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return 0:i64
        _;
    (jm_setDisplayable_1__hO__xMyCanvas this (deref l_displayable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CurrentDisplayableFactory__m_setDisplayable_1__pO__xDisplayable i64 i64 -> i64
fn CurrentDisplayableFactory__m_setDisplayable_1__pO__xDisplayable (this p_displayable)
    returning i64
    let this = (jI this)
    let p_displayable = (jI p_displayable)
    local l_displayable : i64 = p_displayable
    (CurrentDisplayableFactory__uset_displayable this (deref l_displayable))
    (jm_setOpenGlReadydisplayable_1__hO__xDisplayable this (deref l_displayable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CurrentDisplayableFactory__m_setOpenGlReadydisplayable_1__pO__xDisplayable i64 i64 -> i64
fn CurrentDisplayableFactory__m_setOpenGlReadydisplayable_1__pO__xDisplayable (this p_openGlReadydisplayable)
    returning i64
    let this = (jI this)
    let p_openGlReadydisplayable = (jI p_openGlReadydisplayable)
    local l_openGlReadydisplayable : i64 = p_openGlReadydisplayable
    (CurrentDisplayableFactory__uset_openGlReadydisplayable this (deref l_openGlReadydisplayable))
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CurrentDisplayableFactory__m_getOpenGlReadydisplayable_0 i64 -> i64
fn CurrentDisplayableFactory__m_getOpenGlReadydisplayable_0 (this)
    returning i64
    let this = (jI this)
    return (CurrentDisplayableFactory__uget_openGlReadydisplayable this)
# jsig CurrentDisplayableFactory__m_setRunnable_1__pO__xGameRunnable i64 i64 -> i64
fn CurrentDisplayableFactory__m_setRunnable_1__pO__xGameRunnable (this p_runnable)
    returning i64
    let this = (jI this)
    let p_runnable = (jI p_runnable)
    local l_runnable : i64 = p_runnable
    (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (CurrentDisplayableFactory__uget_RUNNABLE this)) (jm_toString_1__hO__xGameRunnable (CurrentDisplayableFactory__uget_stringUtil this) (deref l_runnable)))) this (CurrentDisplayableFactory__uget_SET_RUNNABLE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentDisplayableFactory__uset_runnable this (deref l_runnable))
    if (jt (jb ((CurrentDisplayableFactory__uget_usedRunnable this) != (CurrentDisplayableFactory__uget_runnable this))))
        (jm_update_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (CurrentDisplayableFactory__uget_RUNNABLE_WAS_ALREADY_IN_USE this)) (jm_toString_1__hO__xGameRunnable (CurrentDisplayableFactory__uget_stringUtil this) (deref l_runnable)))) this (CurrentDisplayableFactory__uget_SET_RUNNABLE this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig CurrentDisplayableFactory__m_clearRunnable_0 i64 -> i64
fn CurrentDisplayableFactory__m_clearRunnable_0 (this)
    returning i64
    let this = (jI this)
    (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (CurrentDisplayableFactory__uget_RUNNABLE this)) (jm_toString_1__hU (CurrentDisplayableFactory__uget_stringUtil this) (NullRunnable__s_getInstance_0)))) this (CurrentDisplayableFactory__uget_CLEAR_RUNNABLE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setUsedRunnable_1__hU this (NullWaitGameRunnable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CurrentDisplayableFactory__m_update_0 i64 -> i64
fn CurrentDisplayableFactory__m_update_0 (this)
    returning i64
    let this = (jI this)
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringMaker : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringMaker) (jm_toString_1__hO (CurrentDisplayableFactory__uget_stringUtil this) (CurrentDisplayableFactory__uget_openGlReadydisplayable this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (SWTUtil__sget_isSWT)) and (jt (jnot (jm_isDefault_1__hU (deref l_features) (jgetf_OPENGL (OpenGLFeatureFactory__s_getInstance_0))))))))
        (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hU (jm_append_1__hS (jm_append_1__hU (deref l_stringMaker) (jgetf_SPACE (deref l_commonSeps))) (SWTUtil__sget_SWT)) (jgetf_SPACE (deref l_commonSeps))) (CurrentDisplayableFactory__uget_RUNNABLE this)) (jm_toString_1__hU (CurrentDisplayableFactory__uget_stringUtil this) (NullRunnable__s_getInstance_0)))) this (jgetf_UPDATE (CurrentDisplayableFactory__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setUsedRunnable_1__hU this (NullWaitGameRunnable__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (J2MEUtil__s_isHTML_0))
            (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hU (jm_append_1__hS (jm_append_1__hU (deref l_stringMaker) (jgetf_SPACE (deref l_commonSeps))) (jgetf_HTML (GraphicsStrings__s_getInstance_0))) (jgetf_SPACE (deref l_commonSeps))) (CurrentDisplayableFactory__uget_RUNNABLE this)) (jm_toString_1__hO (CurrentDisplayableFactory__uget_stringUtil this) (CurrentDisplayableFactory__uget_runnable this)))) this (jgetf_UPDATE (CurrentDisplayableFactory__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_setUsedRunnable_1__hO this (CurrentDisplayableFactory__uget_runnable this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jb ((jt (jb ((jt (jb (jisa (jclass (CurrentDisplayableFactory__uget_openGlReadydisplayable this)) (deref jcid_DemoCanvas)))) or (jt (jb (jisa (jclass (CurrentDisplayableFactory__uget_openGlReadydisplayable this)) (deref jcid_AllBinaryGameCanvas))))))) or (jt (jm_isDefault_1__hU (deref l_features) (jgetf_OPENGL (OpenGLFeatureFactory__s_getInstance_0)))))))
                (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hU (jm_append_1__hS (jm_append_1__hU (deref l_stringMaker) (jgetf_SPACE (deref l_commonSeps))) (jm_toString_0 (jgetf_OPENGL (OpenGLFeatureFactory__s_getInstance_0)))) (jgetf_SPACE (deref l_commonSeps))) (CurrentDisplayableFactory__uget_RUNNABLE this)) (jm_toString_1__hO (CurrentDisplayableFactory__uget_stringUtil this) (CurrentDisplayableFactory__uget_runnable this)))) this (jgetf_UPDATE (CurrentDisplayableFactory__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_setUsedRunnable_1__hO this (CurrentDisplayableFactory__uget_runnable this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (CurrentDisplayableFactory__uget_RUNNABLE this)) (jm_toString_1__hU (CurrentDisplayableFactory__uget_stringUtil this) (NullRunnable__s_getInstance_0)))) this (jgetf_UPDATE (CurrentDisplayableFactory__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_setUsedRunnable_1__hU this (NullWaitGameRunnable__s_getInstance_0))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return 0:i64
# jsig CurrentDisplayableFactory__m_getDisplayable_0 i64 -> i64
fn CurrentDisplayableFactory__m_getDisplayable_0 (this)
    returning i64
    let this = (jI this)
    return (CurrentDisplayableFactory__uget_displayable this)
# jsig CurrentDisplayableFactory__m_getUsedRunnable_0 i64 -> i64
fn CurrentDisplayableFactory__m_getUsedRunnable_0 (this)
    returning i64
    let this = (jI this)
    return (CurrentDisplayableFactory__uget_usedRunnable this)
# jsig CurrentDisplayableFactory__m_setUsedRunnable_1__pO__xGameRunnable i64 i64 -> i64
fn CurrentDisplayableFactory__m_setUsedRunnable_1__pO__xGameRunnable (this p_usedRunnable)
    returning i64
    let this = (jI this)
    let p_usedRunnable = (jI p_usedRunnable)
    local l_usedRunnable : i64 = p_usedRunnable
    (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (CurrentDisplayableFactory__uget_RUNNABLE this)) (jm_toString_1__hO (CurrentDisplayableFactory__uget_stringUtil this) (CurrentDisplayableFactory__uget_runnable this))) (jgetf_COLON_SEP (CommonSeps__s_getInstance_0))) (jm_toString_1__hO__xGameRunnable (CurrentDisplayableFactory__uget_stringUtil this) (deref l_usedRunnable)))) this (CurrentDisplayableFactory__uget_SET_USED_RUNNABLE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentDisplayableFactory__uset_usedRunnable this (deref l_usedRunnable))
    return 0:i64

