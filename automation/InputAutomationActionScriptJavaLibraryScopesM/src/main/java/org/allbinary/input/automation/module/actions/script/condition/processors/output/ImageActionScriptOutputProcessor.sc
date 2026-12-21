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
# jpackage org.allbinary.input.automation.module.actions.script.condition.processors.output
# jclass ImageActionScriptOutputProcessor extends Object
# jfield ImageActionScriptOutputProcessor logUtil
global ImageActionScriptOutputProcessor__sinit = 0:i64
# jsig ImageActionScriptOutputProcessor__clinit -> i64
fn ImageActionScriptOutputProcessor__clinit ()
    returning i64
    if ((deref ImageActionScriptOutputProcessor__sinit) != 0:i64)
        return 0:i64
    ImageActionScriptOutputProcessor__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ImageActionScriptOutputProcessor__initFields i64 -> i64
fn ImageActionScriptOutputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (ImageActionScriptOutputProcessor__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageActionScriptOutputProcessor__init_0 i64 -> i64
fn ImageActionScriptOutputProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageActionScriptOutputProcessor__initFields this)
    return 0:i64
# jsig ImageActionScriptOutputProcessor__new_0 -> i64
fn ImageActionScriptOutputProcessor__new_0 ()
    returning i64
    (ImageActionScriptOutputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_ImageActionScriptOutputProcessor) (deref jsize_ImageActionScriptOutputProcessor))
    (ImageActionScriptOutputProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageActionScriptOutputProcessor__s_process_2__pOO i64 i64 -> i64
fn ImageActionScriptOutputProcessor__s_process_2__pOO (p_imageActionScriptOutputInterface p_frame)
    returning i64
    let p_imageActionScriptOutputInterface = (jI p_imageActionScriptOutputInterface)
    let p_frame = (jI p_frame)
    (ImageActionScriptOutputProcessor__clinit)
    local l_imageActionScriptOutputInterface : i64 = p_imageActionScriptOutputInterface
    local l_frame : i64 = p_frame
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSSS (deref l_logUtil) (jr_concat (jr_str "Start - Processing at: ") (jm_toString_0 (deref l_imageActionScriptOutputInterface))) (jr_str "ImageActionScriptOutputProcessor") (jgetf_PROCESS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageTypes : i64 = (jm_getImageTypes_0 (deref l_imageActionScriptOutputInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_vector : i64 = (jm_getVector_0 (deref l_imageTypes))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N68760 : bool = true
    loop ()
        if (not (deref jfirst_N68760))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68760 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_imageType : i64 = (jm_get_1__hI (deref l_vector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_imageIOInterface : i64 = (InputImageIOInterfaceFactory__s_getInstance_1__hO__xInputImageType (deref l_imageType))
        if ((deref jexc) != 0:i64)
            break;
        (jm_save_1__hO__xLong (deref l_imageIOInterface) (deref l_frame))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

