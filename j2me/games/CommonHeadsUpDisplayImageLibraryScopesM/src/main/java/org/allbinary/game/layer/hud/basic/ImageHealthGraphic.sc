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
# jpackage org.allbinary.game.layer.hud.basic
# jclass ImageHealthGraphic extends HealthGraphic
# jfield ImageHealthGraphic image
global ImageHealthGraphic__sinit = 0:i64
# jsig ImageHealthGraphic__clinit -> i64
fn ImageHealthGraphic__clinit ()
    returning i64
    if ((deref ImageHealthGraphic__sinit) != 0:i64)
        return 0:i64
    ImageHealthGraphic__sinit = 1:i64
    (HealthGraphic__clinit)
    return 0:i64
# jsig ImageHealthGraphic__initFields i64 -> i64
fn ImageHealthGraphic__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageHealthGraphic__init_4 i64 i64 i64 i64 i64 -> i64
fn ImageHealthGraphic__init_4 (this p_animationInterface p_healthInterface p_location p_direction)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    let p_healthInterface = (jI p_healthInterface)
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    local l_animationInterface : i64 = p_animationInterface
    local l_healthInterface : i64 = p_healthInterface
    local l_location : i64 = p_location
    local l_direction : i64 = p_direction
    (HealthGraphic__init_4 this (deref l_animationInterface) (deref l_healthInterface) (deref l_location) (deref l_direction))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageHealthGraphic__initFields this)
    (ImageHealthGraphic__uset_image this (jr_newArray (jm_getMaxHealth_0 (ImageHealthGraphic__uget_healthInterface this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageCacheFactory : i64 = (ImageCacheFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_numOfHealth : i64 = 0:i64
    local jfirst_N71206 : bool = true
    loop ()
        if (not (deref jfirst_N71206))
            l_numOfHealth = (ji ((deref l_numOfHealth) + 1:i64))
            _;
        jfirst_N71206 = false
        if (not (jt (jb ((deref l_numOfHealth) <= (ImageHealthGraphic__uget_max this)))))
            break;
        (jr_aset (ImageHealthGraphic__uget_image this) (deref l_numOfHealth) (jm_get_3__hOII (deref l_imageCacheFactory) this (ji ((deref l_numOfHealth) + (ji (1:i64 * 10:i64)))) 10:i64))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_numOfHealth : i64 = 0:i64
    local jfirst_N71364 : bool = true
    loop ()
        if (not (deref jfirst_N71364))
            l_numOfHealth = (ji ((deref l_numOfHealth) + 1:i64))
            _;
        jfirst_N71364 = false
        if (not (jt (jb ((deref l_numOfHealth) <= (ImageHealthGraphic__uget_max this)))))
            break;
        local l_index : i64 = 0:i64
        local jfirst_N71372 : bool = true
        loop ()
            if (not (deref jfirst_N71372))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N71372 = false
            if (not (jt (jb ((deref l_index) < (deref l_numOfHealth)))))
                break;
            (jm_paint_3__hUII (ImageHealthGraphic__uget_animationInterface this) (jm_getGraphics_0 (jr_aget (ImageHealthGraphic__uget_image this) (deref l_numOfHealth))) (ji ((deref l_numOfHealth) * 10:i64)) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageHealthGraphic__new_4 i64 i64 i64 i64 -> i64
fn ImageHealthGraphic__new_4 (p_animationInterface p_healthInterface p_location p_direction)
    returning i64
    let p_animationInterface = (jI p_animationInterface)
    let p_healthInterface = (jI p_healthInterface)
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    (ImageHealthGraphic__clinit)
    local this : i64 = (jnew (deref jcid_ImageHealthGraphic) (deref jsize_ImageHealthGraphic))
    (ImageHealthGraphic__init_4 (deref this) p_animationInterface p_healthInterface p_location p_direction)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageHealthGraphic__m_paint_1__pO__xGraphics i64 i64 -> i64
fn ImageHealthGraphic__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_drawImage_4__hOUUI (deref l_graphics) (jr_aget (ImageHealthGraphic__uget_image this) (ImageHealthGraphic__uget_max this)) (ImageHealthGraphic__uget_x this) (ImageHealthGraphic__uget_y this) (Anchor__sget_TOP_LEFT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

