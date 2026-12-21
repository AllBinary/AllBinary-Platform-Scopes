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
# jclass AnimationDamageFloaters extends DamageFloaters
# jfield AnimationDamageFloaters logUtil layerInterface animationInterfaceArray circularIndexUtil dx dy
global AnimationDamageFloaters__sinit = 0:i64
# jsig AnimationDamageFloaters__clinit -> i64
fn AnimationDamageFloaters__clinit ()
    returning i64
    if ((deref AnimationDamageFloaters__sinit) != 0:i64)
        return 0:i64
    AnimationDamageFloaters__sinit = 1:i64
    (DamageFloaters__clinit)
    return 0:i64
# jsig AnimationDamageFloaters__initFields i64 -> i64
fn AnimationDamageFloaters__initFields (this)
    returning i64
    let this = (jI this)
    (AnimationDamageFloaters__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AnimationDamageFloaters__init_4 i64 i64 i64 i64 i64 -> i64
fn AnimationDamageFloaters__init_4 (this p_layerInterface p_animationInterfaceArray p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    let p_animationInterfaceArray = (jI p_animationInterfaceArray)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_layerInterface : i64 = p_layerInterface
    local l_animationInterfaceArray : i64 = p_animationInterfaceArray
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    (DamageFloaters__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AnimationDamageFloaters__initFields this)
    (AnimationDamageFloaters__uset_animationInterfaceArray this (deref l_animationInterfaceArray))
    local l_index : i64 = (ji ((jr_alen (AnimationDamageFloaters__uget_animationInterfaceArray this)) - 1:i64))
    local jfirst_N71441 : bool = true
    loop ()
        if (not (deref jfirst_N71441))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N71441 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        (jm_setFrame_1__hI (jr_aget (AnimationDamageFloaters__uget_animationInterfaceArray this) (deref l_index)) (ji ((jm_getSize_0 (jr_aget (AnimationDamageFloaters__uget_animationInterfaceArray this) (deref l_index))) - 1:i64)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AnimationDamageFloaters__uset_layerInterface this (deref l_layerInterface))
    (AnimationDamageFloaters__uset_circularIndexUtil this (CircularIndexUtil__s_createInstance_1__hI (jr_alen (AnimationDamageFloaters__uget_animationInterfaceArray this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AnimationDamageFloaters__uset_dx this (deref l_dx))
    (AnimationDamageFloaters__uset_dy this (deref l_dy))
    return 0:i64
# jsig AnimationDamageFloaters__new_4 i64 i64 i64 i64 -> i64
fn AnimationDamageFloaters__new_4 (p_layerInterface p_animationInterfaceArray p_dx p_dy)
    returning i64
    let p_layerInterface = (jI p_layerInterface)
    let p_animationInterfaceArray = (jI p_animationInterfaceArray)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    (AnimationDamageFloaters__clinit)
    local this : i64 = (jnew (deref jcid_AnimationDamageFloaters) (deref jsize_AnimationDamageFloaters))
    (AnimationDamageFloaters__init_4 (deref this) p_layerInterface p_animationInterfaceArray p_dx p_dy)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AnimationDamageFloaters__m_add_1__pI i64 i64 -> i64
fn AnimationDamageFloaters__m_add_1__pI (this p_damage)
    returning i64
    let this = (jI this)
    let p_damage = (jI p_damage)
    local l_damage : i64 = p_damage
    local l_i : i64 = (jm_getIndex_0 (AnimationDamageFloaters__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFrame_1__hI (jr_aget (AnimationDamageFloaters__uget_animationInterfaceArray this) (deref l_i)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_next_0 (AnimationDamageFloaters__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AnimationDamageFloaters__m_paint_1__pO__xGraphics i64 i64 -> i64
fn AnimationDamageFloaters__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    loop ()
        local l_viewPosition : i64 = (jm_getViewPosition_0 (AnimationDamageFloaters__uget_layerInterface this))
        if ((deref jexc) != 0:i64)
            break;
        local l_x : i64 = (jm_getX_0 (deref l_viewPosition))
        if ((deref jexc) != 0:i64)
            break;
        local l_y : i64 = (jm_getY_0 (deref l_viewPosition))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N72169 : bool = true
        loop ()
            if (not (deref jfirst_N72169))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N72169 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (AnimationDamageFloaters__uget_animationInterfaceArray this))))))
                break;
            local l_animationInterface : i64 = (jr_aget (AnimationDamageFloaters__uget_animationInterfaceArray this) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_getFrame_0 (deref l_animationInterface)) < (ji ((jm_getAnimationSize_0 (deref l_animationInterface)) - 1:i64)))))
                local l_delta : i64 = (ji ((jm_getFrame_0 (deref l_animationInterface)) * 20:i64))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_paintXY_3__hOII__xGraphics_int_int (deref l_animationInterface) (deref l_graphics) (ji ((deref l_x) + (AnimationDamageFloaters__uget_dx this))) (ji ((ji ((deref l_y) - (deref l_delta))) + (AnimationDamageFloaters__uget_dy this))))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_nextFrame_0 (deref l_animationInterface))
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
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_canvasStrings : i64 = (CanvasStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (AnimationDamageFloaters__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_PAINT (deref l_canvasStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

