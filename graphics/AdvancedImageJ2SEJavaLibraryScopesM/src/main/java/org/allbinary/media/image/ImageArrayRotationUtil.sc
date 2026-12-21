#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.media.image
# jclass ImageArrayRotationUtil extends Object
# jfield ImageArrayRotationUtil logUtil commonStrings TOTAL_ANGLE
global ImageArrayRotationUtil__sinit = 0:i64
global ImageArrayRotationUtil__sv_instance = 0:i64
# jsig ImageArrayRotationUtil__sget_instance -> i64
fn ImageArrayRotationUtil__sget_instance ()
    returning i64
    (ImageArrayRotationUtil__clinit)
    return (deref ImageArrayRotationUtil__sv_instance)
# jsig ImageArrayRotationUtil__sset_instance i64 -> i64
fn ImageArrayRotationUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ImageArrayRotationUtil__clinit)
    ImageArrayRotationUtil__sv_instance = v
    return v
# jsig ImageArrayRotationUtil__clinit -> i64
fn ImageArrayRotationUtil__clinit ()
    returning i64
    if ((deref ImageArrayRotationUtil__sinit) != 0:i64)
        return 0:i64
    ImageArrayRotationUtil__sinit = 1:i64
    (Object__clinit)
    ImageArrayRotationUtil__sv_instance = (ImageArrayRotationUtil__new_0)
    return 0:i64
# jsig ImageArrayRotationUtil__initFields i64 -> i64
fn ImageArrayRotationUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ImageArrayRotationUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageArrayRotationUtil__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageArrayRotationUtil__uset_TOTAL_ANGLE this (jr_str "totalAngle: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageArrayRotationUtil__init_0 i64 -> i64
fn ImageArrayRotationUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ImageArrayRotationUtil__initFields this)
# jsig ImageArrayRotationUtil__new_0 -> i64
fn ImageArrayRotationUtil__new_0 ()
    returning i64
    (ImageArrayRotationUtil__clinit)
    local this : i64 = (jnew (deref jcid_ImageArrayRotationUtil) (deref jsize_ImageArrayRotationUtil))
    (ImageArrayRotationUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageArrayRotationUtil__s_getInstance_0 -> i64
fn ImageArrayRotationUtil__s_getInstance_0 ()
    returning i64
    (ImageArrayRotationUtil__clinit)
    return (ImageArrayRotationUtil__sget_instance)
# jsig ImageArrayRotationUtil__m_process_3__pOSO__xImageProcessorInput_String_ImageProcessedVisitor i64 i64 i64 i64 -> i64
fn ImageArrayRotationUtil__m_process_3__pOSO__xImageProcessorInput_String_ImageProcessedVisitor (this p_imageProcessorInput p_input p_visitor)
    returning i64
    let this = (jI this)
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    let p_input = (jI p_input)
    let p_visitor = (jI p_visitor)
    local l_imageProcessorInput : i64 = p_imageProcessorInput
    local l_input : i64 = p_input
    local l_visitor : i64 = p_visitor
    local l_totalAngle : i64 = 0:i64
    if (jt (jb ((deref l_input) == (jgetf_UP (ImageArrayRotationUtil__uget_commonStrings this)))))
        l_totalAngle = (Integer__s_valueOf_1__hI -90:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((deref l_input) == (jgetf_DOWN (ImageArrayRotationUtil__uget_commonStrings this)))))
            l_totalAngle = (Integer__s_valueOf_1__hI 90:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            l_totalAngle = (Integer__s_valueOfString_1 (deref l_input))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    local l_generatedBufferedImage : i64 = 0:i64
    local l_bufferedImageArray : i64 = (jm_getBufferedImageArray_0 (deref l_imageProcessorInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N68476 : bool = true
    loop ()
        if (not (deref jfirst_N68476))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68476 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_bufferedImageArray))))))
            break;
        (jm_putF_3__hSOS (ImageArrayRotationUtil__uget_logUtil this) (jr_concat (ImageArrayRotationUtil__uget_TOTAL_ANGLE this) (jr_strOf (deref l_totalAngle))) this (jgetf_RUN (ImageArrayRotationUtil__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        l_generatedBufferedImage = (jm_getRotatedImage_2__hOI (ImageJ2SERotationUtil__s_getInstance_0) (jr_aget (deref l_bufferedImageArray) (deref l_index)) (jm_intValue_0 (deref l_totalAngle)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_visit_3__hOSI__xBufferedImage_String_int (deref l_visitor) (deref l_generatedBufferedImage) (deref l_input) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

