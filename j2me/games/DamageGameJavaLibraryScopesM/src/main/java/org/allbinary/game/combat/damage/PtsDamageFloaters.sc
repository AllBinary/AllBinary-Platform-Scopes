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
# jpackage org.allbinary.game.combat.damage
# jclass PtsDamageFloaters extends DamageFloaters
# jfield PtsDamageFloaters basicSetColorUtil layerInterface lastDamage lastDamageString lastDamageStringSizeArray circularIndexUtil primitiveLongUtil myRandomFactory
global PtsDamageFloaters__sinit = 0:i64
global PtsDamageFloaters__sv_basicColorArrayIndexer = 0:i64
# jsig PtsDamageFloaters__sget_basicColorArrayIndexer -> i64
fn PtsDamageFloaters__sget_basicColorArrayIndexer ()
    returning i64
    (PtsDamageFloaters__clinit)
    return (deref PtsDamageFloaters__sv_basicColorArrayIndexer)
# jsig PtsDamageFloaters__sset_basicColorArrayIndexer i64 -> i64
fn PtsDamageFloaters__sset_basicColorArrayIndexer (v)
    returning i64
    let v = (jI v)
    (PtsDamageFloaters__clinit)
    PtsDamageFloaters__sv_basicColorArrayIndexer = v
    return v
# jsig PtsDamageFloaters__clinit -> i64
fn PtsDamageFloaters__clinit ()
    returning i64
    if ((deref PtsDamageFloaters__sinit) != 0:i64)
        return 0:i64
    PtsDamageFloaters__sinit = 1:i64
    (DamageFloaters__clinit)
    PtsDamageFloaters__sv_basicColorArrayIndexer = (BasicColorArrayIndexer__new_1 (do (let ja1 = (jr_newArray 4:i64)) (jr_aput ja1 0:i64 (jgetf_WHITE (BasicColorFactory__s_getInstance_0))) (jr_aput ja1 1:i64 (jgetf_RED (BasicColorFactory__s_getInstance_0))) (jr_aput ja1 2:i64 (jgetf_YELLOW (BasicColorFactory__s_getInstance_0))) (jr_aput ja1 3:i64 (jgetf_BLUE (BasicColorFactory__s_getInstance_0))) ja1))
    return 0:i64
# jsig PtsDamageFloaters__initFields i64 -> i64
fn PtsDamageFloaters__initFields (this)
    returning i64
    let this = (jI this)
    (PtsDamageFloaters__uset_basicSetColorUtil this (BasicColorSetUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PtsDamageFloaters__uset_lastDamage this (jr_newArray 5:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PtsDamageFloaters__uset_lastDamageString this (jr_newArray2 5:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PtsDamageFloaters__uset_lastDamageStringSizeArray this (jr_newArray 5:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PtsDamageFloaters__uset_circularIndexUtil this (CircularIndexUtil__s_createInstance_1__hI 5:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PtsDamageFloaters__uset_myRandomFactory this (MyRandomFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PtsDamageFloaters__init_1 i64 i64 -> i64
fn PtsDamageFloaters__init_1 (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    (DamageFloaters__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PtsDamageFloaters__initFields this)
    (PtsDamageFloaters__uset_primitiveLongUtil this (PrimitiveLongUtil__s_createPowerOfTen_1__hI 100000:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PtsDamageFloaters__uset_layerInterface this (deref l_layerInterface))
    local l_CHAR_ARRAY : i64 = (jm_getZeroCharArray_0 (CharArrayFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((jr_alen (PtsDamageFloaters__uget_lastDamageString this)) - 1:i64))
    local jfirst_N70677 : bool = true
    loop ()
        if (not (deref jfirst_N70677))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N70677 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        (jr_aset (PtsDamageFloaters__uget_lastDamageString this) (deref l_index) (deref l_CHAR_ARRAY))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PtsDamageFloaters__new_1 i64 -> i64
fn PtsDamageFloaters__new_1 (p_layerInterface)
    returning i64
    let p_layerInterface = (jI p_layerInterface)
    (PtsDamageFloaters__clinit)
    local this : i64 = (jnew (deref jcid_PtsDamageFloaters) (deref jsize_PtsDamageFloaters))
    (PtsDamageFloaters__init_1 (deref this) p_layerInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PtsDamageFloaters__m_add_1__pI i64 i64 -> i64
fn PtsDamageFloaters__m_add_1__pI (this p_damage)
    returning i64
    let this = (jI this)
    let p_damage = (jI p_damage)
    local l_damage : i64 = p_damage
    local l_index : i64 = (jm_getIndex_0 (PtsDamageFloaters__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (PtsDamageFloaters__uget_lastDamage this) (deref l_index) (deref l_damage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (PtsDamageFloaters__uget_lastDamageString this) (deref l_index) (jm_getCharArray_1__hI (PtsDamageFloaters__uget_primitiveLongUtil this) (jr_aget (PtsDamageFloaters__uget_lastDamage this) (deref l_index))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (PtsDamageFloaters__uget_lastDamageStringSizeArray this) (deref l_index) (jm_getCurrentTotalDigits_0 (PtsDamageFloaters__uget_primitiveLongUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_next_0 (PtsDamageFloaters__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PtsDamageFloaters__m_paint_1__pO__xGraphics i64 i64 -> i64
fn PtsDamageFloaters__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_viewPosition : i64 = (jm_getViewPosition_0 (PtsDamageFloaters__uget_layerInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_x : i64 = (jm_getX_0 (deref l_viewPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_y : i64 = (jm_getY_0 (deref l_viewPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((jr_alen (PtsDamageFloaters__uget_lastDamage this)) - 1:i64))
    local jfirst_N71337 : bool = true
    loop ()
        if (not (deref jfirst_N71337))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N71337 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        if (jt (jb ((jr_aget (PtsDamageFloaters__uget_lastDamage this) (deref l_index)) != 0:i64)))
            local l_delta : i64 = (ji (10:i64 * (ji ((deref l_index) + 2:i64))))
            (jm_setBasicColorP_2__hOU (PtsDamageFloaters__uget_basicSetColorUtil this) (deref l_graphics) (jm_get_0 (PtsDamageFloaters__sget_basicColorArrayIndexer)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_drawChars_6__hAIIIII (deref l_graphics) (jr_aget (PtsDamageFloaters__uget_lastDamageString this) (deref l_index)) 0:i64 (jr_aget (PtsDamageFloaters__uget_lastDamageStringSizeArray this) (deref l_index)) (ji ((deref l_x) - (jm_getNextInt_1__hI (PtsDamageFloaters__uget_myRandomFactory this) (deref l_delta)))) (ji ((deref l_y) - (deref l_delta))) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            (jm_next_0 (PtsDamageFloaters__sget_basicColorArrayIndexer))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jr_aset (PtsDamageFloaters__uget_lastDamage this) (deref l_index) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

