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
# jpackage org.allbinary.animation.vector
# jclass VectorCenterGenerator extends Object
# jfield VectorCenterGenerator logUtil commonStrings minX minY maxX maxY dx dy width height
global VectorCenterGenerator__sinit = 0:i64
# jsig VectorCenterGenerator__clinit -> i64
fn VectorCenterGenerator__clinit ()
    returning i64
    if ((deref VectorCenterGenerator__sinit) != 0:i64)
        return 0:i64
    VectorCenterGenerator__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig VectorCenterGenerator__initFields i64 -> i64
fn VectorCenterGenerator__initFields (this)
    returning i64
    let this = (jI this)
    (VectorCenterGenerator__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorCenterGenerator__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorCenterGenerator__uset_minX this (Integer__sget_MAX_VALUE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorCenterGenerator__uset_minY this (Integer__sget_MAX_VALUE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorCenterGenerator__uset_maxX this (Integer__sget_MIN_VALUE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorCenterGenerator__uset_maxY this (Integer__sget_MIN_VALUE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorCenterGenerator__uset_dx this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorCenterGenerator__uset_dy this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorCenterGenerator__init_0 i64 -> i64
fn VectorCenterGenerator__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorCenterGenerator__initFields this)
    return 0:i64
# jsig VectorCenterGenerator__new_0 -> i64
fn VectorCenterGenerator__new_0 ()
    returning i64
    (VectorCenterGenerator__clinit)
    local this : i64 = (jnew (deref jcid_VectorCenterGenerator) (deref jsize_VectorCenterGenerator))
    (VectorCenterGenerator__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig VectorCenterGenerator__m_calculate_1__pO__xHashMap i64 i64 -> i64
fn VectorCenterGenerator__m_calculate_1__pO__xHashMap (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    local l_graphicItemArray : i64 = (jm_toArray_0 (jm_keySet_0 (deref l_hashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_graphicItemArray))
    local l_index : i64 = 0:i64
    local jfirst_N70048 : bool = true
    loop ()
        if (not (deref jfirst_N70048))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70048 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_item : i64 = (jm_get_1__hO (deref l_hashMap) (jr_aget (deref l_graphicItemArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getName_0 (deref l_item)) == (LinesGraphicItem__s_getStaticName_0))))
            (jm_getInstance_1__hU this (jm_getPoints_0 (jm_getPointsInterface_0 (deref l_item))))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (VectorCenterGenerator__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "minX: ") (jr_strOfLong (VectorCenterGenerator__uget_minX this))) (jr_str " minY: ")) (jr_strOfLong (VectorCenterGenerator__uget_minY this))) (jr_str " maxX: ")) (jr_strOfLong (VectorCenterGenerator__uget_maxX this))) (jr_str " maxY: ")) (jr_strOfLong (VectorCenterGenerator__uget_maxY this))) this (jgetf_GET_INSTANCE (VectorCenterGenerator__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setWidth_1__hI this (ji ((VectorCenterGenerator__uget_maxX this) - (VectorCenterGenerator__uget_minX this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHeight_1__hI this (ji ((VectorCenterGenerator__uget_maxY this) - (VectorCenterGenerator__uget_minY this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_max : i64 = (jm_getWidth_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((VectorCenterGenerator__u_getHeight_0 this) > (deref l_max))))
        l_max = (jm_getHeight_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_middle : i64 = (jidiv (deref l_max) 2:i64)
    local l_commonLabels : i64 = (CommonLabels__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_s : i64 = (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jgetf_WIDTH_LABEL (deref l_commonLabels))) (VectorCenterGenerator__u_getWidth_0 this)) (jgetf_HEIGHT_LABEL (deref l_commonLabels))) (VectorCenterGenerator__u_getHeight_0 this)) (jr_str " max: ")) (deref l_max)) (jr_str " middle: ")) (deref l_middle)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (VectorCenterGenerator__uget_logUtil this) (deref l_s) this (jgetf_GET_INSTANCE (VectorCenterGenerator__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_currentMiddleX : i64 = (ji ((VectorCenterGenerator__uget_minX this) + (jidiv (jm_getWidth_0 this) 2:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_currentMiddleY : i64 = (ji ((VectorCenterGenerator__uget_minY this) + (jidiv (jm_getHeight_0 this) 2:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorCenterGenerator__uset_dx this (ji ((deref l_middle) - (deref l_currentMiddleX))))
    (VectorCenterGenerator__uset_dy this (ji ((deref l_middle) - (deref l_currentMiddleY))))
    return 0:i64
# jsig VectorCenterGenerator__m_transform_1__pO__xHashMap i64 i64 -> i64
fn VectorCenterGenerator__m_transform_1__pO__xHashMap (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (jm_calculate_1__hO__xHashMap this (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (VectorCenterGenerator__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str " dx: ")) (VectorCenterGenerator__uget_dx this)) (jr_str " dy: ")) (VectorCenterGenerator__uget_dy this))) this (jgetf_GET_INSTANCE (VectorCenterGenerator__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_graphicItemArray : i64 = (jm_toArray_0 (jm_keySet_0 (deref l_hashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_graphicItemArray))
    local l_index : i64 = 0:i64
    local jfirst_N71514 : bool = true
    loop ()
        if (not (deref jfirst_N71514))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71514 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_item : i64 = (jm_get_1__hO (deref l_hashMap) (jr_aget (deref l_graphicItemArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        local l_list : i64 = (VectorCenterGenerator__s_translate_3__hUII (jm_getPoints_0 (jm_getPointsInterface_0 (deref l_item))) (VectorCenterGenerator__uget_dx this) (VectorCenterGenerator__uget_dy this))
        if ((deref jexc) != 0:i64)
            break;
        local l_newPoints : i64 = (Points__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_addPoints_1__hO__xBasicArrayList (deref l_newPoints) (deref l_list))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setPointsInterface_1__hO__xPoints (deref l_item) (deref l_newPoints))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorCenterGenerator__m_getInstance_1__pO__xBasicArrayList i64 i64 -> i64
fn VectorCenterGenerator__m_getInstance_1__pO__xBasicArrayList (this p_pointVector)
    returning i64
    let this = (jI this)
    let p_pointVector = (jI p_pointVector)
    local l_pointVector : i64 = p_pointVector
    loop ()
        local l_size : i64 = (jm_size_0 (deref l_pointVector))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N71963 : bool = true
        loop ()
            if (not (deref jfirst_N71963))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N71963 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_point : i64 = (jm_get_1__hI (deref l_pointVector) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_getX_0 (deref l_point)) < (VectorCenterGenerator__uget_minX this))))
                (VectorCenterGenerator__uset_minX this (jm_getX_0 (deref l_point)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if (jt (jb ((jm_getX_0 (deref l_point)) > (VectorCenterGenerator__uget_maxX this))))
                (VectorCenterGenerator__uset_maxX this (jm_getX_0 (deref l_point)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if (jt (jb ((jm_getY_0 (deref l_point)) < (VectorCenterGenerator__uget_minY this))))
                (VectorCenterGenerator__uset_minY this (jm_getY_0 (deref l_point)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if (jt (jb ((jm_getY_0 (deref l_point)) > (VectorCenterGenerator__uget_maxY this))))
                (VectorCenterGenerator__uset_maxY this (jm_getY_0 (deref l_point)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (VectorCenterGenerator__uget_logUtil this) (jgetf_EXCEPTION (VectorCenterGenerator__uget_commonStrings this)) this (jgetf_GET_INSTANCE (VectorCenterGenerator__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorCenterGenerator__s_translate_3__pOII i64 i64 i64 -> i64
fn VectorCenterGenerator__s_translate_3__pOII (p_list p_x p_y)
    returning i64
    let p_list = (jI p_list)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    (VectorCenterGenerator__clinit)
    local l_list : i64 = p_list
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_graphicsPipe : i64 = (BasicGraphicsPipeline__new_1 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_createMatrix_0 (deref l_graphicsPipe))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_translate_2__hII (deref l_graphicsPipe) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getMatrix_0 (deref l_graphicsPipe))
# jsig VectorCenterGenerator__m_getWidth_0 i64 -> i64
fn VectorCenterGenerator__m_getWidth_0 (this)
    returning i64
    let this = (jI this)
    return (VectorCenterGenerator__uget_width this)
# jsig VectorCenterGenerator__m_setWidth_1__pI i64 i64 -> i64
fn VectorCenterGenerator__m_setWidth_1__pI (this p_width)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    local l_width : i64 = p_width
    (VectorCenterGenerator__uset_width this (deref l_width))
    return 0:i64
# jsig VectorCenterGenerator__m_getHeight_0 i64 -> i64
fn VectorCenterGenerator__m_getHeight_0 (this)
    returning i64
    let this = (jI this)
    return (VectorCenterGenerator__uget_height this)
# jsig VectorCenterGenerator__m_setHeight_1__pI i64 i64 -> i64
fn VectorCenterGenerator__m_setHeight_1__pI (this p_height)
    returning i64
    let this = (jI this)
    let p_height = (jI p_height)
    local l_height : i64 = p_height
    (VectorCenterGenerator__uset_height this (deref l_height))
    return 0:i64

