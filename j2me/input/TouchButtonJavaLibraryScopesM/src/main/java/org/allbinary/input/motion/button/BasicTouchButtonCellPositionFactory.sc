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
# jpackage org.allbinary.input.motion.button
# jclass BasicTouchButtonCellPositionFactory extends Object
# jfield BasicTouchButtonCellPositionFactory logUtil commonStrings TOP_RIGHT TOP_LEFT SECOND_FROM_TOP_LEFT SECOND_FROM_TOP_RIGHT TOP_SECOND_FROM_LEFT TOP_SECOND_FROM_RIGHT BOTTOM_RIGHT BOTTOM_SECOND_FROM_RIGHT SECOND_FROM_BOTTOM_RIGHT THIRD_FROM_BOTTOM_RIGHT FOURTH_FROM_BOTTOM_RIGHT SECOND_FROM_BOTTOM_SECOND_FROM_RIGHT SECOND_FROM_BOTTOM_THIRD_FROM_RIGHT SECOND_FROM_BOTTOM_FOURTH_FROM_RIGHT BOTTOM_THIRD_FROM_RIGHT BOTTOM_FOURTH_FROM_RIGHT BOTTOM_SECOND_FROM_LEFT SECOND_FROM_BOTTOM_LEFT THIRD_FROM_BOTTOM_LEFT BOTTOM_LEFT SECOND_FROM_BOTTOM_SECOND_FROM_LEFT
global BasicTouchButtonCellPositionFactory__sinit = 0:i64
# jsig BasicTouchButtonCellPositionFactory__clinit -> i64
fn BasicTouchButtonCellPositionFactory__clinit ()
    returning i64
    if ((deref BasicTouchButtonCellPositionFactory__sinit) != 0:i64)
        return 0:i64
    BasicTouchButtonCellPositionFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicTouchButtonCellPositionFactory__initFields i64 -> i64
fn BasicTouchButtonCellPositionFactory__initFields (this)
    returning i64
    let this = (jI this)
    (BasicTouchButtonCellPositionFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchButtonCellPositionFactory__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicTouchButtonCellPositionFactory__init_0 i64 -> i64
fn BasicTouchButtonCellPositionFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchButtonCellPositionFactory__initFields this)
    (jm_putF_3__hSOS (BasicTouchButtonCellPositionFactory__uget_logUtil this) (jgetf_START (BasicTouchButtonCellPositionFactory__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (BasicTouchButtonCellPositionFactory__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchButtonLocationHelper : i64 = (TouchButtonLocationHelper__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_cellPositionFactory : i64 = (CellPositionFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_2__hII (deref l_cellPositionFactory) (jm_getTotalColumns_0 (deref l_touchButtonLocationHelper)) (jm_getTotalRows_0 (deref l_touchButtonLocationHelper)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchButtonCellPositionFactory__uset_TOP_LEFT this (jm_getInstanceColRow_2__hII (deref l_cellPositionFactory) 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchButtonCellPositionFactory__uset_TOP_RIGHT this (jm_getInstanceColRow_2__hII (deref l_cellPositionFactory) (ji ((jm_getTotalColumns_0 (deref l_touchButtonLocationHelper)) - 1:i64)) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchButtonCellPositionFactory__uset_BOTTOM_LEFT this (jm_getInstanceColRow_2__hII (deref l_cellPositionFactory) 0:i64 (ji ((jm_getTotalRows_0 (deref l_touchButtonLocationHelper)) - 1:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchButtonCellPositionFactory__uset_BOTTOM_RIGHT this (jm_getInstanceColRow_2__hII (deref l_cellPositionFactory) (ji ((jm_getTotalColumns_0 (deref l_touchButtonLocationHelper)) - 1:i64)) (ji ((jm_getTotalRows_0 (deref l_touchButtonLocationHelper)) - 1:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchButtonCellPositionFactory__uset_BOTTOM_SECOND_FROM_RIGHT this (jm_getInstanceColRow_2__hII (deref l_cellPositionFactory) (ji ((jm_getTotalColumns_0 (deref l_touchButtonLocationHelper)) - 2:i64)) (ji ((jm_getTotalRows_0 (deref l_touchButtonLocationHelper)) - 1:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchButtonCellPositionFactory__uset_SECOND_FROM_BOTTOM_RIGHT this (jm_getInstanceColRow_2__hII (deref l_cellPositionFactory) (ji ((jm_getTotalColumns_0 (deref l_touchButtonLocationHelper)) - 1:i64)) (ji ((jm_getTotalRows_0 (deref l_touchButtonLocationHelper)) - 2:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchButtonCellPositionFactory__uset_SECOND_FROM_BOTTOM_SECOND_FROM_RIGHT this (jm_getInstanceColRow_2__hII (deref l_cellPositionFactory) (ji ((jm_getTotalColumns_0 (deref l_touchButtonLocationHelper)) - 2:i64)) (ji ((jm_getTotalRows_0 (deref l_touchButtonLocationHelper)) - 2:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchButtonCellPositionFactory__uset_BOTTOM_SECOND_FROM_LEFT this (jm_getInstanceColRow_2__hII (deref l_cellPositionFactory) 1:i64 (ji ((jm_getTotalRows_0 (deref l_touchButtonLocationHelper)) - 1:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchButtonCellPositionFactory__uset_SECOND_FROM_BOTTOM_LEFT this (jm_getInstanceColRow_2__hII (deref l_cellPositionFactory) 0:i64 (ji ((jm_getTotalRows_0 (deref l_touchButtonLocationHelper)) - 2:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicTouchButtonCellPositionFactory__uset_SECOND_FROM_BOTTOM_SECOND_FROM_LEFT this (jm_getInstanceColRow_2__hII (deref l_cellPositionFactory) 1:i64 (ji ((jm_getTotalRows_0 (deref l_touchButtonLocationHelper)) - 2:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getTotalRows_0 (deref l_touchButtonLocationHelper)) > 2:i64)))
        (BasicTouchButtonCellPositionFactory__uset_SECOND_FROM_TOP_LEFT this (jm_getInstanceColRow_2__hII (deref l_cellPositionFactory) 0:i64 1:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (BasicTouchButtonCellPositionFactory__uset_SECOND_FROM_TOP_RIGHT this (jm_getInstanceColRow_2__hII (deref l_cellPositionFactory) (ji ((jm_getTotalColumns_0 (deref l_touchButtonLocationHelper)) - 1:i64)) 1:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (BasicTouchButtonCellPositionFactory__uset_SECOND_FROM_TOP_LEFT this (jgetf_NONE (deref l_cellPositionFactory)))
        (BasicTouchButtonCellPositionFactory__uset_SECOND_FROM_TOP_RIGHT this (jgetf_NONE (deref l_cellPositionFactory)))
        _;
    if (jt (jb ((jm_getTotalRows_0 (deref l_touchButtonLocationHelper)) >= 4:i64)))
        (BasicTouchButtonCellPositionFactory__uset_THIRD_FROM_BOTTOM_RIGHT this (jm_getInstanceColRow_2__hII (deref l_cellPositionFactory) (ji ((jm_getTotalColumns_0 (deref l_touchButtonLocationHelper)) - 1:i64)) (ji ((jm_getTotalRows_0 (deref l_touchButtonLocationHelper)) - 3:i64))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (BasicTouchButtonCellPositionFactory__uset_FOURTH_FROM_BOTTOM_RIGHT this (jm_getInstanceColRow_2__hII (deref l_cellPositionFactory) (ji ((jm_getTotalColumns_0 (deref l_touchButtonLocationHelper)) - 1:i64)) (ji ((jm_getTotalRows_0 (deref l_touchButtonLocationHelper)) - 4:i64))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (BasicTouchButtonCellPositionFactory__uset_THIRD_FROM_BOTTOM_LEFT this (jm_getInstanceColRow_2__hII (deref l_cellPositionFactory) 0:i64 (ji ((jm_getTotalRows_0 (deref l_touchButtonLocationHelper)) - 3:i64))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (BasicTouchButtonCellPositionFactory__uset_THIRD_FROM_BOTTOM_RIGHT this (jgetf_NONE (deref l_cellPositionFactory)))
        (BasicTouchButtonCellPositionFactory__uset_FOURTH_FROM_BOTTOM_RIGHT this (jgetf_NONE (deref l_cellPositionFactory)))
        (BasicTouchButtonCellPositionFactory__uset_THIRD_FROM_BOTTOM_LEFT this (jgetf_NONE (deref l_cellPositionFactory)))
        _;
    if (jt (jb ((jm_getTotalColumns_0 (deref l_touchButtonLocationHelper)) >= 4:i64)))
        (BasicTouchButtonCellPositionFactory__uset_SECOND_FROM_BOTTOM_THIRD_FROM_RIGHT this (jm_getInstanceColRow_2__hII (deref l_cellPositionFactory) (ji ((jm_getTotalColumns_0 (deref l_touchButtonLocationHelper)) - 3:i64)) (ji ((jm_getTotalRows_0 (deref l_touchButtonLocationHelper)) - 2:i64))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (BasicTouchButtonCellPositionFactory__uset_SECOND_FROM_BOTTOM_FOURTH_FROM_RIGHT this (jm_getInstanceColRow_2__hII (deref l_cellPositionFactory) (ji ((jm_getTotalColumns_0 (deref l_touchButtonLocationHelper)) - 4:i64)) (ji ((jm_getTotalRows_0 (deref l_touchButtonLocationHelper)) - 2:i64))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (BasicTouchButtonCellPositionFactory__uset_BOTTOM_THIRD_FROM_RIGHT this (jm_getInstanceColRow_2__hII (deref l_cellPositionFactory) (ji ((jm_getTotalColumns_0 (deref l_touchButtonLocationHelper)) - 3:i64)) (ji ((jm_getTotalRows_0 (deref l_touchButtonLocationHelper)) - 1:i64))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (BasicTouchButtonCellPositionFactory__uset_BOTTOM_FOURTH_FROM_RIGHT this (jm_getInstanceColRow_2__hII (deref l_cellPositionFactory) (ji ((jm_getTotalColumns_0 (deref l_touchButtonLocationHelper)) - 4:i64)) (ji ((jm_getTotalRows_0 (deref l_touchButtonLocationHelper)) - 1:i64))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (BasicTouchButtonCellPositionFactory__uset_TOP_SECOND_FROM_LEFT this (jm_getInstanceColRow_2__hII (deref l_cellPositionFactory) 1:i64 0:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (BasicTouchButtonCellPositionFactory__uset_TOP_SECOND_FROM_RIGHT this (jm_getInstanceColRow_2__hII (deref l_cellPositionFactory) (ji ((jm_getTotalColumns_0 (deref l_touchButtonLocationHelper)) - 2:i64)) 0:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (BasicTouchButtonCellPositionFactory__uset_SECOND_FROM_BOTTOM_THIRD_FROM_RIGHT this (jgetf_NONE (deref l_cellPositionFactory)))
        (BasicTouchButtonCellPositionFactory__uset_SECOND_FROM_BOTTOM_FOURTH_FROM_RIGHT this (jgetf_NONE (deref l_cellPositionFactory)))
        (BasicTouchButtonCellPositionFactory__uset_BOTTOM_THIRD_FROM_RIGHT this (jgetf_NONE (deref l_cellPositionFactory)))
        (BasicTouchButtonCellPositionFactory__uset_BOTTOM_FOURTH_FROM_RIGHT this (jgetf_NONE (deref l_cellPositionFactory)))
        (BasicTouchButtonCellPositionFactory__uset_TOP_SECOND_FROM_LEFT this (jgetf_NONE (deref l_cellPositionFactory)))
        (BasicTouchButtonCellPositionFactory__uset_TOP_SECOND_FROM_RIGHT this (jgetf_NONE (deref l_cellPositionFactory)))
        _;
    return 0:i64
# jsig BasicTouchButtonCellPositionFactory__new_0 -> i64
fn BasicTouchButtonCellPositionFactory__new_0 ()
    returning i64
    (BasicTouchButtonCellPositionFactory__clinit)
    local this : i64 = (jnew (deref jcid_BasicTouchButtonCellPositionFactory) (deref jsize_BasicTouchButtonCellPositionFactory))
    (BasicTouchButtonCellPositionFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

