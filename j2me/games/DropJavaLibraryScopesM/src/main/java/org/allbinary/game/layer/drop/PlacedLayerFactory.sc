# Generated Code Do Not Modify
# jpackage org.allbinary.game.layer.drop
# jclass PlacedLayerFactory extends Object
# jfield PlacedLayerFactory list basicArrayListUtil
global PlacedLayerFactory__sinit = 0:i64
global PlacedLayerFactory__sv_instance = 0:i64
# jsig PlacedLayerFactory__sget_instance -> i64
fn PlacedLayerFactory__sget_instance ()
    returning i64
    (PlacedLayerFactory__clinit)
    return (deref PlacedLayerFactory__sv_instance)
# jsig PlacedLayerFactory__sset_instance i64 -> i64
fn PlacedLayerFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (PlacedLayerFactory__clinit)
    PlacedLayerFactory__sv_instance = v
    return v
# jsig PlacedLayerFactory__clinit -> i64
fn PlacedLayerFactory__clinit ()
    returning i64
    if ((deref PlacedLayerFactory__sinit) != 0:i64)
        return 0:i64
    PlacedLayerFactory__sinit = 1:i64
    (Object__clinit)
    PlacedLayerFactory__sv_instance = (PlacedLayerFactory__new_0)
    return 0:i64
# jsig PlacedLayerFactory__initFields i64 -> i64
fn PlacedLayerFactory__initFields (this)
    returning i64
    let this = (jI this)
    (PlacedLayerFactory__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlacedLayerFactory__uset_basicArrayListUtil this (BasicArrayListUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlacedLayerFactory__init_0 i64 -> i64
fn PlacedLayerFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlacedLayerFactory__initFields this)
    return 0:i64
# jsig PlacedLayerFactory__new_0 -> i64
fn PlacedLayerFactory__new_0 ()
    returning i64
    (PlacedLayerFactory__clinit)
    local this : i64 = (jnew (deref jcid_PlacedLayerFactory) (deref jsize_PlacedLayerFactory))
    (PlacedLayerFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PlacedLayerFactory__m_clear_0 i64 -> i64
fn PlacedLayerFactory__m_clear_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (PlacedLayerFactory__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlacedLayerFactory__s_getInstance_0 -> i64
fn PlacedLayerFactory__s_getInstance_0 ()
    returning i64
    (PlacedLayerFactory__clinit)
    return (PlacedLayerFactory__sget_instance)
# jsig PlacedLayerFactory__m_getSize_0 i64 -> i64
fn PlacedLayerFactory__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_size_0 (PlacedLayerFactory__uget_list this))
# jsig PlacedLayerFactory__m_getRandomInstance_0 i64 -> i64
fn PlacedLayerFactory__m_getRandomInstance_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getRandom_1__hO (PlacedLayerFactory__uget_basicArrayListUtil this) (PlacedLayerFactory__uget_list this))
# jsig PlacedLayerFactory__m_add_1__pO__xAllBinaryLayerFactoryInterface i64 i64 -> i64
fn PlacedLayerFactory__m_add_1__pO__xAllBinaryLayerFactoryInterface (this p_layerInterfaceFactoryInterface)
    returning i64
    let this = (jI this)
    let p_layerInterfaceFactoryInterface = (jI p_layerInterfaceFactoryInterface)
    local l_layerInterfaceFactoryInterface : i64 = p_layerInterfaceFactoryInterface
    (jm_add_1__hO__xAllBinaryLayerFactoryInterface (PlacedLayerFactory__uget_list this) (deref l_layerInterfaceFactoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

