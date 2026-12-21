# Generated Code Do Not Modify
# jpackage org.allbinary.game.configuration.feature
# jclass MultiPlayerGameFeatureFactory extends Object
global MultiPlayerGameFeatureFactory__sinit = 0:i64
global MultiPlayerGameFeatureFactory__sv_instance = 0:i64
# jsig MultiPlayerGameFeatureFactory__sget_instance -> i64
fn MultiPlayerGameFeatureFactory__sget_instance ()
    returning i64
    (MultiPlayerGameFeatureFactory__clinit)
    return (deref MultiPlayerGameFeatureFactory__sv_instance)
# jsig MultiPlayerGameFeatureFactory__sset_instance i64 -> i64
fn MultiPlayerGameFeatureFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (MultiPlayerGameFeatureFactory__clinit)
    MultiPlayerGameFeatureFactory__sv_instance = v
    return v
# jsig MultiPlayerGameFeatureFactory__clinit -> i64
fn MultiPlayerGameFeatureFactory__clinit ()
    returning i64
    if ((deref MultiPlayerGameFeatureFactory__sinit) != 0:i64)
        return 0:i64
    MultiPlayerGameFeatureFactory__sinit = 1:i64
    (Object__clinit)
    MultiPlayerGameFeatureFactory__sv_instance = (MultiPlayerGameFeatureFactory__new_0)
    return 0:i64
# jsig MultiPlayerGameFeatureFactory__initFields i64 -> i64
fn MultiPlayerGameFeatureFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MultiPlayerGameFeatureFactory__s_getInstance_0 -> i64
fn MultiPlayerGameFeatureFactory__s_getInstance_0 ()
    returning i64
    (MultiPlayerGameFeatureFactory__clinit)
    return (MultiPlayerGameFeatureFactory__sget_instance)
# jsig MultiPlayerGameFeatureFactory__init_0 i64 -> i64
fn MultiPlayerGameFeatureFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultiPlayerGameFeatureFactory__initFields this)
    return 0:i64
# jsig MultiPlayerGameFeatureFactory__new_0 -> i64
fn MultiPlayerGameFeatureFactory__new_0 ()
    returning i64
    (MultiPlayerGameFeatureFactory__clinit)
    local this : i64 = (jnew (deref jcid_MultiPlayerGameFeatureFactory) (deref jsize_MultiPlayerGameFeatureFactory))
    (MultiPlayerGameFeatureFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MultiPlayerGameFeatureFactory__m_addCommands_1__pO__xAny i64 i64 -> i64
fn MultiPlayerGameFeatureFactory__m_addCommands_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    local l_gameCommandsFactory : i64 = (GameCommandsFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_canvas : i64 = (deref l_anyType)
    (jm_addCommand_1__hU (deref l_canvas) (jgetf_QUIT_COMMAND (deref l_gameCommandsFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

