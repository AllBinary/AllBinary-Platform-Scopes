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
# jpackage org.allbinary.direction
# jclass DirectionFactory extends Object
# jfield DirectionFactory NAME LEFT RIGHT DOWN UP UP_LEFT UP_RIGHT DOWN_LEFT DOWN_RIGHT NOT_BORDERED_WITH NO_DIRECTION TOP BOTTOM ALL_DIRECTION
global DirectionFactory__sinit = 0:i64
global DirectionFactory__sv_instance = 0:i64
# jsig DirectionFactory__sget_instance -> i64
fn DirectionFactory__sget_instance ()
    returning i64
    (DirectionFactory__clinit)
    return (deref DirectionFactory__sv_instance)
# jsig DirectionFactory__sset_instance i64 -> i64
fn DirectionFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (DirectionFactory__clinit)
    DirectionFactory__sv_instance = v
    return v
# jsig DirectionFactory__clinit -> i64
fn DirectionFactory__clinit ()
    returning i64
    if ((deref DirectionFactory__sinit) != 0:i64)
        return 0:i64
    DirectionFactory__sinit = 1:i64
    (Object__clinit)
    DirectionFactory__sv_instance = (DirectionFactory__new_0)
    return 0:i64
# jsig DirectionFactory__initFields i64 -> i64
fn DirectionFactory__initFields (this)
    returning i64
    let this = (jI this)
    (DirectionFactory__uset_NAME this (jr_str "DIRECTION"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectionFactory__uset_LEFT this (Direction__new_4 (jgetf_LEFT (CommonPhoneStrings__s_getInstance_0)) (jr_str "WEST") 0:i64 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectionFactory__uset_RIGHT this (Direction__new_4 (jgetf_RIGHT (CommonPhoneStrings__s_getInstance_0)) (jr_str "EAST") 1:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectionFactory__uset_DOWN this (Direction__new_4 (jgetf_DOWN (CommonPhoneStrings__s_getInstance_0)) (jr_str "SOUTH") 2:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectionFactory__uset_UP this (Direction__new_4 (jgetf_UP (CommonPhoneStrings__s_getInstance_0)) (jr_str "NORTH") 3:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectionFactory__uset_NOT_BORDERED_WITH this (Direction__new_4 (jr_str "NOT_BORDERED_WITH") (jr_str "NOT_BORDERED_WITH") 8:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectionFactory__uset_NO_DIRECTION this (Direction__new_4 (jr_str "NO_DIRECTION") (jr_str "NO_DIRECTION") 9:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectionFactory__uset_TOP this (Direction__new_4 (jr_str "TOP") (jr_str "TOP") 10:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectionFactory__uset_BOTTOM this (Direction__new_4 (jr_str "BOTTOM") (jr_str "BOTTOM") 11:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectionFactory__uset_ALL_DIRECTION this (Direction__new_4 (jr_str "ALL_DIRECTION") (jr_str "ALL_DIRECTION") 12:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DirectionFactory__s_getInstance_0 -> i64
fn DirectionFactory__s_getInstance_0 ()
    returning i64
    (DirectionFactory__clinit)
    return (DirectionFactory__sget_instance)
# jsig DirectionFactory__init_0 i64 -> i64
fn DirectionFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectionFactory__initFields this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectionFactory__uset_UP_LEFT this (Direction__new_4 (jr_str "UP LEFT") (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jm_getOtherName_0 (DirectionFactory__uget_UP this))) (jgetf_SPACE (deref l_commonSeps))) (jm_getOtherName_0 (DirectionFactory__uget_LEFT this)))) 4:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectionFactory__uset_UP_RIGHT this (Direction__new_4 (jr_str "UP RIGHT") (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jm_getOtherName_0 (DirectionFactory__uget_UP this))) (jgetf_SPACE (deref l_commonSeps))) (jm_getOtherName_0 (DirectionFactory__uget_RIGHT this)))) 5:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectionFactory__uset_DOWN_LEFT this (Direction__new_4 (jr_str "DOWN LEFT") (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jm_getOtherName_0 (DirectionFactory__uget_DOWN this))) (jgetf_SPACE (deref l_commonSeps))) (jm_getOtherName_0 (DirectionFactory__uget_LEFT this)))) 6:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectionFactory__uset_DOWN_RIGHT this (Direction__new_4 (jr_str "DOWN RIGHT") (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jm_getOtherName_0 (DirectionFactory__uget_DOWN this))) (jgetf_SPACE (deref l_commonSeps))) (jm_getOtherName_0 (DirectionFactory__uget_RIGHT this)))) 7:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DirectionFactory__new_0 -> i64
fn DirectionFactory__new_0 ()
    returning i64
    (DirectionFactory__clinit)
    local this : i64 = (jnew (deref jcid_DirectionFactory) (deref jsize_DirectionFactory))
    (DirectionFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

