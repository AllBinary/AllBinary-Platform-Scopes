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
# jpackage org.allbinary.graphics.form.item
# jclass CommandTextItemArrayFactory extends Object
# jfield CommandTextItemArrayFactory list visitorInterface
global CommandTextItemArrayFactory__sinit = 0:i64
# jsig CommandTextItemArrayFactory__clinit -> i64
fn CommandTextItemArrayFactory__clinit ()
    returning i64
    if ((deref CommandTextItemArrayFactory__sinit) != 0:i64)
        return 0:i64
    CommandTextItemArrayFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CommandTextItemArrayFactory__initFields i64 -> i64
fn CommandTextItemArrayFactory__initFields (this)
    returning i64
    let this = (jI this)
    (CommandTextItemArrayFactory__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommandTextItemArrayFactory__init_1 i64 i64 -> i64
fn CommandTextItemArrayFactory__init_1 (this p_visitorInterface)
    returning i64
    let this = (jI this)
    let p_visitorInterface = (jI p_visitorInterface)
    local l_visitorInterface : i64 = p_visitorInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommandTextItemArrayFactory__initFields this)
    (CommandTextItemArrayFactory__uset_visitorInterface this (deref l_visitorInterface))
    return 0:i64
# jsig CommandTextItemArrayFactory__new_1 i64 -> i64
fn CommandTextItemArrayFactory__new_1 (p_visitorInterface)
    returning i64
    let p_visitorInterface = (jI p_visitorInterface)
    (CommandTextItemArrayFactory__clinit)
    local this : i64 = (jnew (deref jcid_CommandTextItemArrayFactory) (deref jsize_CommandTextItemArrayFactory))
    (CommandTextItemArrayFactory__init_1 (deref this) p_visitorInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CommandTextItemArrayFactory__m_getInstance_3__pOOO__xAny_BasicColor_BasicColor i64 i64 i64 i64 -> i64
fn CommandTextItemArrayFactory__m_getInstance_3__pOOO__xAny_BasicColor_BasicColor (this p_vector p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_vector = (jI p_vector)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_vector : i64 = p_vector
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    local l_vectorUtil : i64 = (VectorUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_getSize_1__hO__xAny (deref l_vectorUtil) (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (CommandTextItemArrayFactory__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_textItem : i64 = 0:i64
    local l_priorityLimit : i64 = 7:i64
    local l_displayInfo : i64 = (DisplayInfoSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_isLargeEnoughDisplayForBigMenu : i64 = (jb ((jt (jb ((jt (jm_isPortrait_0 (deref l_displayInfo))) and (jt (jb ((jm_getLastHeight_0 (deref l_displayInfo)) >= (jgetf_MEDIUM_WIDTH (ScreenInfo__s_getInstance_0)))))))) or (jt (jb ((jt (jnot (jm_isPortrait_0 (deref l_displayInfo)))) and (jt (jb ((jm_getLastWidth_0 (deref l_displayInfo)) >= (jgetf_MEDIUM_WIDTH (ScreenInfo__s_getInstance_0))))))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jnot (deref l_isLargeEnoughDisplayForBigMenu))) and (jt (jb ((deref l_size) > 3:i64))))))
        l_priorityLimit = 3:i64
        _;
    local l_command : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N73899 : bool = true
    loop ()
        if (not (deref jfirst_N73899))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73899 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_command = (jm_elementAt_2__hOI__xAny_int (deref l_vectorUtil) (deref l_vector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getPriority_0 (deref l_command)) < (deref l_priorityLimit))))
            local l_aBoolean : i64 = (jm_visit_1__hO__xCommand (CommandTextItemArrayFactory__uget_visitorInterface this) (deref l_command))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_booleanValue_0 (deref l_aBoolean)))
                l_textItem = (CommandTextItem__new_5 (deref l_command) (LcduiImageItem__sget_LAYOUT_DEFAULT) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (deref l_backgroundBasicColor) (deref l_foregroundBasicColor))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_add_1__hO__xCommandTextItem (CommandTextItemArrayFactory__uget_list this) (deref l_textItem))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_textItemArray : i64 = (jr_newArray (jm_size_0 (CommandTextItemArrayFactory__uget_list this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size2 : i64 = (jr_alen (deref l_textItemArray))
    local l_index : i64 = 0:i64
    local jfirst_N74434 : bool = true
    loop ()
        if (not (deref jfirst_N74434))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N74434 = false
        if (not (jt (jb ((deref l_index) < (deref l_size2)))))
            break;
        (jr_aset (deref l_textItemArray) (deref l_index) (jr_aget (jgetf_objectArray (CommandTextItemArrayFactory__uget_list this)) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_textItemArray)

