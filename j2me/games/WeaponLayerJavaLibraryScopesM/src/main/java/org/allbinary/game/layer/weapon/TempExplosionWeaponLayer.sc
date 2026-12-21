# Generated Code Do Not Modify
# jpackage org.allbinary.game.layer.weapon
# jclass TempExplosionWeaponLayer extends SimpleWeaponLayer
# jfield TempExplosionWeaponLayer weaponProperties timeDelayHelper
global TempExplosionWeaponLayer__sinit = 0:i64
# jsig TempExplosionWeaponLayer__clinit -> i64
fn TempExplosionWeaponLayer__clinit ()
    returning i64
    if ((deref TempExplosionWeaponLayer__sinit) != 0:i64)
        return 0:i64
    TempExplosionWeaponLayer__sinit = 1:i64
    (SimpleWeaponLayer__clinit)
    return 0:i64
# jsig TempExplosionWeaponLayer__initFields i64 -> i64
fn TempExplosionWeaponLayer__initFields (this)
    returning i64
    let this = (jI this)
    (TempExplosionWeaponLayer__uset_weaponProperties this (WeaponProperties__new_5 -1:i64 -1:i64 0:i64 1000:i64 (jr_i16 0:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TempExplosionWeaponLayer__uset_timeDelayHelper this (TimeDelayHelper__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TempExplosionWeaponLayer__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn TempExplosionWeaponLayer__init_6 (this p_name p_movement p_animationInterface p_rectangle p_viewPosition p_timeDelay)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_movement = (jI p_movement)
    let p_animationInterface = (jI p_animationInterface)
    let p_rectangle = (jI p_rectangle)
    let p_viewPosition = (jI p_viewPosition)
    let p_timeDelay = (jI p_timeDelay)
    local l_name : i64 = p_name
    local l_movement : i64 = p_movement
    local l_animationInterface : i64 = p_animationInterface
    local l_rectangle : i64 = p_rectangle
    local l_viewPosition : i64 = p_viewPosition
    local l_timeDelay : i64 = p_timeDelay
    (SimpleWeaponLayer__init_8 this (deref l_name) (RemoteInfo__sget_REMOTE_INFO) -1:i64 (deref l_movement) (deref l_animationInterface) (SimpleWeaponLayer__s_createDestroyed_0) (deref l_rectangle) (deref l_viewPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TempExplosionWeaponLayer__initFields this)
    (jsetf_delay (TempExplosionWeaponLayer__uget_timeDelayHelper this) (deref l_timeDelay))
    return 0:i64
# jsig TempExplosionWeaponLayer__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn TempExplosionWeaponLayer__new_6 (p_name p_movement p_animationInterface p_rectangle p_viewPosition p_timeDelay)
    returning i64
    let p_name = (jI p_name)
    let p_movement = (jI p_movement)
    let p_animationInterface = (jI p_animationInterface)
    let p_rectangle = (jI p_rectangle)
    let p_viewPosition = (jI p_viewPosition)
    let p_timeDelay = (jI p_timeDelay)
    (TempExplosionWeaponLayer__clinit)
    local this : i64 = (jnew (deref jcid_TempExplosionWeaponLayer) (deref jsize_TempExplosionWeaponLayer))
    (TempExplosionWeaponLayer__init_6 (deref this) p_name p_movement p_animationInterface p_rectangle p_viewPosition p_timeDelay)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TempExplosionWeaponLayer__m_processTick_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn TempExplosionWeaponLayer__m_processTick_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    if (jt (jm_isTime_1__hL (TempExplosionWeaponLayer__uget_timeDelayHelper this) (jgetf_startTime (GameTickTimeDelayHelperFactory__s_getInstance_0))))
        (jm_collide_2__hOO (jm_getCollidableInferface_0 this) this this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (TempExplosionWeaponLayer__uset_totalDamage this (ji ((jm_getInitDamage_0 this) + 1:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (SimpleWeaponLayer__m_processTick_1__hO__xAllBinaryLayerManager this (deref l_allBinaryLayerManager))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

