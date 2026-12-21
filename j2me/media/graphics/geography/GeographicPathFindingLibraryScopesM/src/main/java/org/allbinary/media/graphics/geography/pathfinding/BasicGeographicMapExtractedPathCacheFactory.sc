# Generated Code Do Not Modify
# jpackage org.allbinary.media.graphics.geography.pathfinding
# jclass BasicGeographicMapExtractedPathCacheFactory extends BaseBasicArrayListCache
# jfield BasicGeographicMapExtractedPathCacheFactory maxConcurrentPaths maxPaths
global BasicGeographicMapExtractedPathCacheFactory__sinit = 0:i64
global BasicGeographicMapExtractedPathCacheFactory__sv_instance = 0:i64
# jsig BasicGeographicMapExtractedPathCacheFactory__sget_instance -> i64
fn BasicGeographicMapExtractedPathCacheFactory__sget_instance ()
    returning i64
    (BasicGeographicMapExtractedPathCacheFactory__clinit)
    return (deref BasicGeographicMapExtractedPathCacheFactory__sv_instance)
# jsig BasicGeographicMapExtractedPathCacheFactory__sset_instance i64 -> i64
fn BasicGeographicMapExtractedPathCacheFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (BasicGeographicMapExtractedPathCacheFactory__clinit)
    BasicGeographicMapExtractedPathCacheFactory__sv_instance = v
    return v
# jsig BasicGeographicMapExtractedPathCacheFactory__clinit -> i64
fn BasicGeographicMapExtractedPathCacheFactory__clinit ()
    returning i64
    if ((deref BasicGeographicMapExtractedPathCacheFactory__sinit) != 0:i64)
        return 0:i64
    BasicGeographicMapExtractedPathCacheFactory__sinit = 1:i64
    (BaseBasicArrayListCache__clinit)
    BasicGeographicMapExtractedPathCacheFactory__sv_instance = (BasicGeographicMapExtractedPathCacheFactory__new_0)
    return 0:i64
# jsig BasicGeographicMapExtractedPathCacheFactory__initFields i64 -> i64
fn BasicGeographicMapExtractedPathCacheFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicGeographicMapExtractedPathCacheFactory__s_getInstance_0 -> i64
fn BasicGeographicMapExtractedPathCacheFactory__s_getInstance_0 ()
    returning i64
    (BasicGeographicMapExtractedPathCacheFactory__clinit)
    return (BasicGeographicMapExtractedPathCacheFactory__sget_instance)
# jsig BasicGeographicMapExtractedPathCacheFactory__init_0 i64 -> i64
fn BasicGeographicMapExtractedPathCacheFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (BaseBasicArrayListCache__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGeographicMapExtractedPathCacheFactory__initFields this)
    return 0:i64
# jsig BasicGeographicMapExtractedPathCacheFactory__new_0 -> i64
fn BasicGeographicMapExtractedPathCacheFactory__new_0 ()
    returning i64
    (BasicGeographicMapExtractedPathCacheFactory__clinit)
    local this : i64 = (jnew (deref jcid_BasicGeographicMapExtractedPathCacheFactory) (deref jsize_BasicGeographicMapExtractedPathCacheFactory))
    (BasicGeographicMapExtractedPathCacheFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicGeographicMapExtractedPathCacheFactory__m_init_2__pII i64 i64 i64 -> i64
fn BasicGeographicMapExtractedPathCacheFactory__m_init_2__pII (this p_maxConcurrentPaths p_maxPaths)
    returning i64
    let this = (jI this)
    let p_maxConcurrentPaths = (jI p_maxConcurrentPaths)
    let p_maxPaths = (jI p_maxPaths)
    local l_maxConcurrentPaths : i64 = p_maxConcurrentPaths
    local l_maxPaths : i64 = p_maxPaths
    if (jt (jb ((deref l_maxConcurrentPaths) != (BasicGeographicMapExtractedPathCacheFactory__uget_maxConcurrentPaths this))))
        local l_index : i64 = (deref l_maxConcurrentPaths)
        local jfirst_N66590 : bool = true
        loop ()
            if (not (deref jfirst_N66590))
                l_index = (ji ((deref l_index) - 1:i64))
                _;
            jfirst_N66590 = false
            if (not (jt (jb ((deref l_index) >= (BasicGeographicMapExtractedPathCacheFactory__uget_maxConcurrentPaths this)))))
                break;
            (jm_add_1__hO__xBasicArrayListS (BasicGeographicMapExtractedPathCacheFactory__uget_list this) (BasicArrayListS__new_1 (deref l_maxPaths)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        (BasicGeographicMapExtractedPathCacheFactory__uset_maxConcurrentPaths this (deref l_maxConcurrentPaths))
        _;
    (BasicGeographicMapExtractedPathCacheFactory__uset_maxPaths this (deref l_maxPaths))
    return 0:i64
# jsig BasicGeographicMapExtractedPathCacheFactory__m_getPath_0 i64 -> i64
fn BasicGeographicMapExtractedPathCacheFactory__m_getPath_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_size_0 (BasicGeographicMapExtractedPathCacheFactory__uget_list this)) > 0:i64)))
        return (jm_removeAt_1__hI (BasicGeographicMapExtractedPathCacheFactory__uget_list this) 0:i64)
    else
        return (BasicArrayListS__new_1 (BasicGeographicMapExtractedPathCacheFactory__uget_maxPaths this))
# jsig BasicGeographicMapExtractedPathCacheFactory__m_release_1__pO__xBasicArrayList i64 i64 -> i64
fn BasicGeographicMapExtractedPathCacheFactory__m_release_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    (jm_clear_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xBasicArrayList (BasicGeographicMapExtractedPathCacheFactory__uget_list this) (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

