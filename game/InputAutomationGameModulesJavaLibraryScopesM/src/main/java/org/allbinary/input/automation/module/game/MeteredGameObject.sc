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
# jpackage org.allbinary.input.automation.module.game
# jclass MeteredGameObject extends Object implements MeteredGameObjectInterface
# jfield MeteredGameObject ratios good dropping minX maxX y size RATIOS_LABEL IS_GOOD_LABEL IS_DROPPPING_LABEL
global MeteredGameObject__sinit = 0:i64
# jsig MeteredGameObject__clinit -> i64
fn MeteredGameObject__clinit ()
    returning i64
    if ((deref MeteredGameObject__sinit) != 0:i64)
        return 0:i64
    MeteredGameObject__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MeteredGameObject__initFields i64 -> i64
fn MeteredGameObject__initFields (this)
    returning i64
    let this = (jI this)
    (MeteredGameObject__uset_good this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MeteredGameObject__uset_dropping this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MeteredGameObject__uset_RATIOS_LABEL this (jr_str "Ratios: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MeteredGameObject__uset_IS_GOOD_LABEL this (jr_str "isGood: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MeteredGameObject__uset_IS_DROPPPING_LABEL this (jr_str "isDropping: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MeteredGameObject__init_4 i64 i64 i64 i64 i64 -> i64
fn MeteredGameObject__init_4 (this p_bufferedImage p_minX p_maxX p_y)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_minX = (jI p_minX)
    let p_maxX = (jI p_maxX)
    let p_y = (jI p_y)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_minX : i64 = p_minX
    local l_maxX : i64 = p_maxX
    local l_y : i64 = p_y
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MeteredGameObject__initFields this)
    (jm_setRatios_1__hA__xDoubleA this (jr_newArray (jr_alen (deref l_bufferedImage))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinX_1__hO__xInteger this (deref l_minX))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMaxX_1__hO__xInteger this (deref l_maxX))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setY_1__hO__xInteger this (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSize_1__hU this (jlsub (deref l_maxX) (deref l_minX)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N67251 : bool = true
    loop ()
        if (not (deref jfirst_N67251))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67251 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_bufferedImage))))))
            break;
        local l_nominator : i64 = (GraphicsAnalysisUtil__s_getNominator_4__hOOOO (jr_aget (deref l_bufferedImage) (deref l_index)) (jm_getMinX_0 this) (jm_getMaxX_0 this) (jm_getY_0 this))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (jm_getRatios_0 this) (deref l_index) (Double__new_1 (jd ((jf (deref l_nominator)) / (jf (jm_getSize_0 this))))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jf (jm_doubleValue_0 (jr_aget (jm_getRatios_0 this) (ji ((jr_alen (deref l_bufferedImage)) - 1:i64))))) > (jf (jd (bitcast 4606551914852185539:i64 f64))))))
        (jm_setGood_1__hZ this 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setGood_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jf (jm_doubleValue_0 (jr_aget (jm_getRatios_0 this) (ji ((jr_alen (deref l_bufferedImage)) - 1:i64))))) < (jf (jm_doubleValue_0 (jr_aget (jm_getRatios_0 this) 0:i64))))))
        (jm_setDropping_1__hZ this 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setDropping_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig MeteredGameObject__new_4 i64 i64 i64 i64 -> i64
fn MeteredGameObject__new_4 (p_bufferedImage p_minX p_maxX p_y)
    returning i64
    let p_bufferedImage = (jI p_bufferedImage)
    let p_minX = (jI p_minX)
    let p_maxX = (jI p_maxX)
    let p_y = (jI p_y)
    (MeteredGameObject__clinit)
    local this : i64 = (jnew (deref jcid_MeteredGameObject) (deref jsize_MeteredGameObject))
    (MeteredGameObject__init_4 (deref this) p_bufferedImage p_minX p_maxX p_y)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MeteredGameObject__m_isGood_0 i64 -> i64
fn MeteredGameObject__m_isGood_0 (this)
    returning i64
    let this = (jI this)
    return (MeteredGameObject__uget_good this)
# jsig MeteredGameObject__m_setGood_1__pZ i64 i64 -> i64
fn MeteredGameObject__m_setGood_1__pZ (this p_good)
    returning i64
    let this = (jI this)
    let p_good = (jI p_good)
    local l_good : i64 = p_good
    (MeteredGameObject__uset_good this (deref l_good))
    return 0:i64
# jsig MeteredGameObject__m_isDropping_0 i64 -> i64
fn MeteredGameObject__m_isDropping_0 (this)
    returning i64
    let this = (jI this)
    return (MeteredGameObject__uget_dropping this)
# jsig MeteredGameObject__m_setDropping_1__pZ i64 i64 -> i64
fn MeteredGameObject__m_setDropping_1__pZ (this p_dropping)
    returning i64
    let this = (jI this)
    let p_dropping = (jI p_dropping)
    local l_dropping : i64 = p_dropping
    (MeteredGameObject__uset_dropping this (deref l_dropping))
    return 0:i64
# jsig MeteredGameObject__m_getRatios_0 i64 -> i64
fn MeteredGameObject__m_getRatios_0 (this)
    returning i64
    let this = (jI this)
    return (MeteredGameObject__uget_ratios this)
# jsig MeteredGameObject__m_toString_0 i64 -> i64
fn MeteredGameObject__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (MeteredGameObject__uget_RATIOS_LABEL this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N68308 : bool = true
    loop ()
        if (not (deref jfirst_N68308))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68308 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (jm_getRatios_0 this))))))
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jr_aget (jm_getRatios_0 this) (deref l_index))))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_index) < (ji ((jr_alen (jm_getRatios_0 this)) - 1:i64)))))
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA_SEP (deref l_commonSeps)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (MeteredGameObject__uget_IS_GOOD_LABEL this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isGood_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (MeteredGameObject__uget_IS_DROPPPING_LABEL this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isDropping_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig MeteredGameObject__m_setRatios_1__pA__xDoubleA i64 i64 -> i64
fn MeteredGameObject__m_setRatios_1__pA__xDoubleA (this p_ratios)
    returning i64
    let this = (jI this)
    let p_ratios = (jI p_ratios)
    local l_ratios : i64 = p_ratios
    (MeteredGameObject__uset_ratios this (deref l_ratios))
    return 0:i64
# jsig MeteredGameObject__m_getMinX_0 i64 -> i64
fn MeteredGameObject__m_getMinX_0 (this)
    returning i64
    let this = (jI this)
    return (MeteredGameObject__uget_minX this)
# jsig MeteredGameObject__m_setMinX_1__pO__xInteger i64 i64 -> i64
fn MeteredGameObject__m_setMinX_1__pO__xInteger (this p_minX)
    returning i64
    let this = (jI this)
    let p_minX = (jI p_minX)
    local l_minX : i64 = p_minX
    (MeteredGameObject__uset_minX this (deref l_minX))
    return 0:i64
# jsig MeteredGameObject__m_getMaxX_0 i64 -> i64
fn MeteredGameObject__m_getMaxX_0 (this)
    returning i64
    let this = (jI this)
    return (MeteredGameObject__uget_maxX this)
# jsig MeteredGameObject__m_setMaxX_1__pO__xInteger i64 i64 -> i64
fn MeteredGameObject__m_setMaxX_1__pO__xInteger (this p_maxX)
    returning i64
    let this = (jI this)
    let p_maxX = (jI p_maxX)
    local l_maxX : i64 = p_maxX
    (MeteredGameObject__uset_maxX this (deref l_maxX))
    return 0:i64
# jsig MeteredGameObject__m_getY_0 i64 -> i64
fn MeteredGameObject__m_getY_0 (this)
    returning i64
    let this = (jI this)
    return (MeteredGameObject__uget_y this)
# jsig MeteredGameObject__m_setY_1__pO__xInteger i64 i64 -> i64
fn MeteredGameObject__m_setY_1__pO__xInteger (this p_y)
    returning i64
    let this = (jI this)
    let p_y = (jI p_y)
    local l_y : i64 = p_y
    (MeteredGameObject__uset_y this (deref l_y))
    return 0:i64
# jsig MeteredGameObject__m_getSize_0 i64 -> i64
fn MeteredGameObject__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return (MeteredGameObject__uget_size this)
# jsig MeteredGameObject__m_setSize_1__pO__xInteger i64 i64 -> i64
fn MeteredGameObject__m_setSize_1__pO__xInteger (this p_size)
    returning i64
    let this = (jI this)
    let p_size = (jI p_size)
    local l_size : i64 = p_size
    (MeteredGameObject__uset_size this (deref l_size))
    return 0:i64

