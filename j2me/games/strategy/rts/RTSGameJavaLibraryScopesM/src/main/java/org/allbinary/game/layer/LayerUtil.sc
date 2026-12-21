#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2003 AllBinary 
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
# jpackage org.allbinary.game.layer
# jclass LayerUtil extends Object
global LayerUtil__sinit = 0:i64
global LayerUtil__sv_HASHTABLE = 0:i64
# jsig LayerUtil__sget_HASHTABLE -> i64
fn LayerUtil__sget_HASHTABLE ()
    returning i64
    (LayerUtil__clinit)
    return (deref LayerUtil__sv_HASHTABLE)
# jsig LayerUtil__sset_HASHTABLE i64 -> i64
fn LayerUtil__sset_HASHTABLE (v)
    returning i64
    let v = (jI v)
    (LayerUtil__clinit)
    LayerUtil__sv_HASHTABLE = v
    return v
# jsig LayerUtil__clinit -> i64
fn LayerUtil__clinit ()
    returning i64
    if ((deref LayerUtil__sinit) != 0:i64)
        return 0:i64
    LayerUtil__sinit = 1:i64
    (Object__clinit)
    LayerUtil__sv_HASHTABLE = (jr_str "Hashtable: ")
    return 0:i64
# jsig LayerUtil__initFields i64 -> i64
fn LayerUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LayerUtil__init_0 i64 -> i64
fn LayerUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LayerUtil__initFields this)
# jsig LayerUtil__new_0 -> i64
fn LayerUtil__new_0 ()
    returning i64
    (LayerUtil__clinit)
    local this : i64 = (jnew (deref jcid_LayerUtil) (deref jsize_LayerUtil))
    (LayerUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LayerUtil__s_toString_4__pOIII i64 i64 i64 i64 -> i64
fn LayerUtil__s_toString_4__pOIII (p_hashtable p_x p_y p_z)
    returning i64
    let p_hashtable = (jI p_hashtable)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    (LayerUtil__clinit)
    local l_hashtable : i64 = p_hashtable
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_positionStrings : i64 = (PositionStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (LayerUtil__sget_HASHTABLE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO__xABHashtable (StringUtil__s_getInstance_0) (deref l_hashtable)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_X_LABEL (deref l_positionStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_x))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_Y_LABEL (deref l_positionStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_Z_LABEL (deref l_positionStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_z))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

