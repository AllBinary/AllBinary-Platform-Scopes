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
# jpackage org.allbinary.layer
# jclass LayerInterfaceFactory extends Object
# jfield LayerInterfaceFactory logUtil list HASHTABLE_LABEL
global LayerInterfaceFactory__sinit = 0:i64
global LayerInterfaceFactory__sv_SINGLETON = 0:i64
# jsig LayerInterfaceFactory__sget_SINGLETON -> i64
fn LayerInterfaceFactory__sget_SINGLETON ()
    returning i64
    (LayerInterfaceFactory__clinit)
    return (deref LayerInterfaceFactory__sv_SINGLETON)
# jsig LayerInterfaceFactory__sset_SINGLETON i64 -> i64
fn LayerInterfaceFactory__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (LayerInterfaceFactory__clinit)
    LayerInterfaceFactory__sv_SINGLETON = v
    return v
# jsig LayerInterfaceFactory__clinit -> i64
fn LayerInterfaceFactory__clinit ()
    returning i64
    if ((deref LayerInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    LayerInterfaceFactory__sinit = 1:i64
    (Object__clinit)
    LayerInterfaceFactory__sv_SINGLETON = (LayerInterfaceFactory__new_0)
    return 0:i64
# jsig LayerInterfaceFactory__initFields i64 -> i64
fn LayerInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    (LayerInterfaceFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerInterfaceFactory__uset_list this (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerInterfaceFactory__uset_HASHTABLE_LABEL this (jr_str "Hashtable: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerInterfaceFactory__init_0 i64 -> i64
fn LayerInterfaceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LayerInterfaceFactory__initFields this)
# jsig LayerInterfaceFactory__new_0 -> i64
fn LayerInterfaceFactory__new_0 ()
    returning i64
    (LayerInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_LayerInterfaceFactory) (deref jsize_LayerInterfaceFactory))
    (LayerInterfaceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LayerInterfaceFactory__s_getInstance_0 -> i64
fn LayerInterfaceFactory__s_getInstance_0 ()
    returning i64
    (LayerInterfaceFactory__clinit)
    return (LayerInterfaceFactory__sget_SINGLETON)
# jsig LayerInterfaceFactory__m_init_0 i64 -> i64
fn LayerInterfaceFactory__m_init_0 (this)
    returning i64
    let this = (jI this)
    (LayerInterfaceFactory__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerInterfaceFactory__m_getNexInstance_4__pOIII__xABHashtable_int_int_int i64 i64 i64 i64 i64 -> i64
fn LayerInterfaceFactory__m_getNexInstance_4__pOIII__xABHashtable_int_int_int (this p_hashtable p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_hashtable : i64 = p_hashtable
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (LayerInterfaceFactory__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (LayerInterfaceFactory__uget_HASHTABLE_LABEL this)) (jm_toString_1__hO__xABHashtable (StringUtil__s_getInstance_0) (deref l_hashtable)))) this (jgetf_GET_INSTANCE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_typeInteger : i64 = (jm_get_1__hO__xAny (deref l_hashtable) (Layer__sget_ID))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layerInterfaceFactoryInterface : i64 = (jr_aget (jgetf_objectArray (LayerInterfaceFactory__uget_list this)) (ji ((jm_intValue_0 (deref l_typeInteger)) - 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getNextInstance_4__hOIII__xABHashtable_int_int_int (deref l_layerInterfaceFactoryInterface) (deref l_hashtable) (deref l_x) (deref l_y) (deref l_z))
# jsig LayerInterfaceFactory__m_add_1__pO__xLayerInterfaceFactoryInterface i64 i64 -> i64
fn LayerInterfaceFactory__m_add_1__pO__xLayerInterfaceFactoryInterface (this p_layerInterfaceFactoryInterface)
    returning i64
    let this = (jI this)
    let p_layerInterfaceFactoryInterface = (jI p_layerInterfaceFactoryInterface)
    local l_layerInterfaceFactoryInterface : i64 = p_layerInterfaceFactoryInterface
    (jm_add_1__hO__xLayerInterfaceFactoryInterface (LayerInterfaceFactory__uget_list this) (deref l_layerInterfaceFactoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

