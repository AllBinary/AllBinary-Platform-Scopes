# Generated Code Do Not Modify
# jpackage org.allbinary.game
# jclass BasicGameInfoFactory extends Object
# jfield BasicGameInfoFactory currentReleaseIndex currentDestroyIndex total
global BasicGameInfoFactory__sinit = 0:i64
global BasicGameInfoFactory__sv_SINGLETON = 0:i64
# jsig BasicGameInfoFactory__sget_SINGLETON -> i64
fn BasicGameInfoFactory__sget_SINGLETON ()
    returning i64
    (BasicGameInfoFactory__clinit)
    return (deref BasicGameInfoFactory__sv_SINGLETON)
# jsig BasicGameInfoFactory__sset_SINGLETON i64 -> i64
fn BasicGameInfoFactory__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (BasicGameInfoFactory__clinit)
    BasicGameInfoFactory__sv_SINGLETON = v
    return v
# jsig BasicGameInfoFactory__clinit -> i64
fn BasicGameInfoFactory__clinit ()
    returning i64
    if ((deref BasicGameInfoFactory__sinit) != 0:i64)
        return 0:i64
    BasicGameInfoFactory__sinit = 1:i64
    (Object__clinit)
    BasicGameInfoFactory__sv_SINGLETON = (BasicGameInfoFactory__new_0)
    return 0:i64
# jsig BasicGameInfoFactory__initFields i64 -> i64
fn BasicGameInfoFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicGameInfoFactory__s_getInstance_0 -> i64
fn BasicGameInfoFactory__s_getInstance_0 ()
    returning i64
    (BasicGameInfoFactory__clinit)
    return (BasicGameInfoFactory__sget_SINGLETON)
# jsig BasicGameInfoFactory__init_0 i64 -> i64
fn BasicGameInfoFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGameInfoFactory__initFields this)
    return 0:i64
# jsig BasicGameInfoFactory__new_0 -> i64
fn BasicGameInfoFactory__new_0 ()
    returning i64
    (BasicGameInfoFactory__clinit)
    local this : i64 = (jnew (deref jcid_BasicGameInfoFactory) (deref jsize_BasicGameInfoFactory))
    (BasicGameInfoFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicGameInfoFactory__m_init_1__pI i64 i64 -> i64
fn BasicGameInfoFactory__m_init_1__pI (this p_total)
    returning i64
    let this = (jI this)
    let p_total = (jI p_total)
    local l_total : i64 = p_total
    (BasicGameInfoFactory__uset_currentReleaseIndex this 0:i64)
    (BasicGameInfoFactory__uset_currentDestroyIndex this 0:i64)
    (BasicGameInfoFactory__uset_total this (deref l_total))
    return 0:i64
# jsig BasicGameInfoFactory__m_isPeaked_0 i64 -> i64
fn BasicGameInfoFactory__m_isPeaked_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((BasicGameInfoFactory__uget_currentDestroyIndex this) >= (BasicGameInfoFactory__uget_total this))))
        return 1:i64
    else
        return 0:i64
# jsig BasicGameInfoFactory__m_howManyLeft_0 i64 -> i64
fn BasicGameInfoFactory__m_howManyLeft_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((BasicGameInfoFactory__uget_total this) - (BasicGameInfoFactory__uget_currentDestroyIndex this)))

