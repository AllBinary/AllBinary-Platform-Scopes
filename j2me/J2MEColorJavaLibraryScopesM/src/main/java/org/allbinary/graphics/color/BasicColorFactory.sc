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
# jpackage org.allbinary.graphics.color
# jclass BasicColorFactory extends Object
# jfield BasicColorFactory NULL_COLOR TAN SKIN_PINK RED LIGHT_RED DARK_GREEN GREEN LIGHT_GREEN PURPLE BLUE LIGHT_BLUE VERY_LIGHT_BLUE PUCE AQUA YELLOW PINK BLACK GREY LIGHT_GREY DARK_GREY ORANGE BROWN WHITE TRANSPARENT_COLOR TRANSPARENT_GREY TRANSPARENT_BLACK TRANSPARENT_RED CLEAR_COLOR BORDER_COLOR
global BasicColorFactory__sinit = 0:i64
global BasicColorFactory__sv_instance = 0:i64
# jsig BasicColorFactory__sget_instance -> i64
fn BasicColorFactory__sget_instance ()
    returning i64
    (BasicColorFactory__clinit)
    return (deref BasicColorFactory__sv_instance)
# jsig BasicColorFactory__sset_instance i64 -> i64
fn BasicColorFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (BasicColorFactory__clinit)
    BasicColorFactory__sv_instance = v
    return v
# jsig BasicColorFactory__clinit -> i64
fn BasicColorFactory__clinit ()
    returning i64
    if ((deref BasicColorFactory__sinit) != 0:i64)
        return 0:i64
    BasicColorFactory__sinit = 1:i64
    (Object__clinit)
    BasicColorFactory__sv_instance = (BasicColorFactory__new_0)
    return 0:i64
# jsig BasicColorFactory__initFields i64 -> i64
fn BasicColorFactory__initFields (this)
    returning i64
    let this = (jI this)
    (BasicColorFactory__uset_NULL_COLOR this (jm_createInstanceARGB_5__hIIIIS this 255:i64 255:i64 255:i64 255:i64 (jr_str "null color")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_TAN this (jm_createInstance_1__hI this 15325365:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_SKIN_PINK this (jm_createInstance_1__hI this 16633550:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_RED this (jm_createInstanceAN_3__hIIS this (jgetf_ALPHA (BasicColorUtil__s_getInstance_0)) 16711680:i64 (jr_str "red")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_LIGHT_RED this (jm_createInstanceAN_3__hIIS this (jgetf_ALPHA (BasicColorUtil__s_getInstance_0)) 16752800:i64 (jr_str "light red")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_DARK_GREEN this (jm_createInstance_1__hI this 65280:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_GREEN this (jm_createInstanceAN_3__hIIS this (jgetf_ALPHA (BasicColorUtil__s_getInstance_0)) 56576:i64 (jr_str "green")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_LIGHT_GREEN this (jm_createInstance_1__hI this 30464:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_PURPLE this (jm_createInstanceAN_3__hIIS this (jgetf_ALPHA (BasicColorUtil__s_getInstance_0)) 4194368:i64 (jr_str "purple")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_BLUE this (jm_createInstanceAN_3__hIIS this (jgetf_ALPHA (BasicColorUtil__s_getInstance_0)) 255:i64 (jr_str "blue")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_LIGHT_BLUE this (jm_createInstance_1__hI this 43775:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_VERY_LIGHT_BLUE this (jm_createInstance_1__hI this 51:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_PUCE this (jm_createInstance_1__hI this 16711850:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_AQUA this (jm_createInstance_1__hI this 65535:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_YELLOW this (jm_createInstanceAN_3__hIIS this (jgetf_ALPHA (BasicColorUtil__s_getInstance_0)) 16776960:i64 (jr_str "yellow")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_PINK this (jm_createInstance_1__hI this 16711935:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_BLACK this (jm_createInstanceAN_3__hIIS this (jgetf_ALPHA (BasicColorUtil__s_getInstance_0)) 0:i64 (jr_str "black")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_GREY this (jm_createInstanceAN_3__hIIS this (jgetf_ALPHA (BasicColorUtil__s_getInstance_0)) 11184810:i64 (jr_str "grey")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_LIGHT_GREY this (jm_createInstance_1__hI this 12632256:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_DARK_GREY this (jm_createInstance_1__hI this 4210752:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_ORANGE this (jm_createInstance_1__hI this 14710552:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_BROWN this (jm_createInstance_1__hI this 9792256:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_WHITE this (jm_createInstance_1__hI this 16777215:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_TRANSPARENT_COLOR this (jm_createInstanceAN_3__hIIS this 0:i64 0:i64 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_TRANSPARENT_GREY this (jm_createInstanceAN_3__hIIS this 1375731712:i64 15527148:i64 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_TRANSPARENT_BLACK this (jm_createInstanceAN_3__hIIS this 1375731712:i64 0:i64 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_TRANSPARENT_RED this (jm_createInstanceAN_3__hIIS this 1375731712:i64 16711680:i64 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_CLEAR_COLOR this (BasicColorFactory__uget_BLACK this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicColorFactory__uset_BORDER_COLOR this (BasicColorFactory__uget_WHITE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicColorFactory__init_0 i64 -> i64
fn BasicColorFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BasicColorFactory__initFields this)
# jsig BasicColorFactory__new_0 -> i64
fn BasicColorFactory__new_0 ()
    returning i64
    (BasicColorFactory__clinit)
    local this : i64 = (jnew (deref jcid_BasicColorFactory) (deref jsize_BasicColorFactory))
    (BasicColorFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicColorFactory__s_getInstance_0 -> i64
fn BasicColorFactory__s_getInstance_0 ()
    returning i64
    (BasicColorFactory__clinit)
    return (BasicColorFactory__sget_instance)
# jsig BasicColorFactory__m_createInstance_1__pI i64 i64 -> i64
fn BasicColorFactory__m_createInstance_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return (BasicColor__new_3 (jgetf_ALPHA (BasicColorUtil__s_getInstance_0)) (deref l_value) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
# jsig BasicColorFactory__m_createInstanceA_2__pII i64 i64 i64 -> i64
fn BasicColorFactory__m_createInstanceA_2__pII (this p_alphaValue p_value)
    returning i64
    let this = (jI this)
    let p_alphaValue = (jI p_alphaValue)
    let p_value = (jI p_value)
    local l_alphaValue : i64 = p_alphaValue
    local l_value : i64 = p_value
    return (BasicColor__new_3 (deref l_alphaValue) (deref l_value) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
# jsig BasicColorFactory__m_createInstanceAN_3__pIIS i64 i64 i64 i64 -> i64
fn BasicColorFactory__m_createInstanceAN_3__pIIS (this p_alphaValue p_value p_name)
    returning i64
    let this = (jI this)
    let p_alphaValue = (jI p_alphaValue)
    let p_value = (jI p_value)
    let p_name = (jI p_name)
    local l_alphaValue : i64 = p_alphaValue
    local l_value : i64 = p_value
    local l_name : i64 = p_name
    return (BasicColor__new_3 (deref l_alphaValue) (deref l_value) (deref l_name))
# jsig BasicColorFactory__m_createInstanceARGB_5__pIIIIS i64 i64 i64 i64 i64 i64 -> i64
fn BasicColorFactory__m_createInstanceARGB_5__pIIIIS (this p_alphaValue p_r p_g p_b p_name)
    returning i64
    let this = (jI this)
    let p_alphaValue = (jI p_alphaValue)
    let p_r = (jI p_r)
    let p_g = (jI p_g)
    let p_b = (jI p_b)
    let p_name = (jI p_name)
    local l_alphaValue : i64 = p_alphaValue
    local l_r : i64 = p_r
    local l_g : i64 = p_g
    local l_b : i64 = p_b
    local l_name : i64 = p_name
    local l_ALPHA_MASK : i64 = (ji 4278190080:i64)
    return (BasicColor__new_3 (deref l_alphaValue) (ji ((ji ((ji (((jishl (deref l_alphaValue) 24:i64) & (deref l_ALPHA_MASK)) + ((jishl (deref l_r) 16:i64) & 16711680:i64))) + ((jishl (deref l_g) 8:i64) & 65280:i64))) + ((deref l_b) & 255:i64))) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))

