# Generated Code Do Not Modify
# jpackage org.allbinary.media.graphics.geography.pathfinding
# jclass BasicGeographicMapExtractedPathsCacheFactory extends BaseBasicArrayListCache
# jfield BasicGeographicMapExtractedPathsCacheFactory maxConcurrentPaths maxPaths
global BasicGeographicMapExtractedPathsCacheFactory__sinit = 0:i64
global BasicGeographicMapExtractedPathsCacheFactory__sv_instance = 0:i64
# jsig BasicGeographicMapExtractedPathsCacheFactory__sget_instance -> i64
fn BasicGeographicMapExtractedPathsCacheFactory__sget_instance ()
    returning i64
    (BasicGeographicMapExtractedPathsCacheFactory__clinit)
    return (deref BasicGeographicMapExtractedPathsCacheFactory__sv_instance)
# jsig BasicGeographicMapExtractedPathsCacheFactory__sset_instance i64 -> i64
fn BasicGeographicMapExtractedPathsCacheFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (BasicGeographicMapExtractedPathsCacheFactory__clinit)
    BasicGeographicMapExtractedPathsCacheFactory__sv_instance = v
    return v
# jsig BasicGeographicMapExtractedPathsCacheFactory__clinit -> i64
fn BasicGeographicMapExtractedPathsCacheFactory__clinit ()
    returning i64
    if ((deref BasicGeographicMapExtractedPathsCacheFactory__sinit) != 0:i64)
        return 0:i64
    BasicGeographicMapExtractedPathsCacheFactory__sinit = 1:i64
    (BaseBasicArrayListCache__clinit)
    BasicGeographicMapExtractedPathsCacheFactory__sv_instance = (BasicGeographicMapExtractedPathsCacheFactory__new_0)
    return 0:i64
# jsig BasicGeographicMapExtractedPathsCacheFactory__initFields i64 -> i64
fn BasicGeographicMapExtractedPathsCacheFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicGeographicMapExtractedPathsCacheFactory__s_getInstance_0 -> i64
fn BasicGeographicMapExtractedPathsCacheFactory__s_getInstance_0 ()
    returning i64
    (BasicGeographicMapExtractedPathsCacheFactory__clinit)
    return (BasicGeographicMapExtractedPathsCacheFactory__sget_instance)
# jsig BasicGeographicMapExtractedPathsCacheFactory__init_0 i64 -> i64
fn BasicGeographicMapExtractedPathsCacheFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (BaseBasicArrayListCache__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGeographicMapExtractedPathsCacheFactory__initFields this)
    return 0:i64
# jsig BasicGeographicMapExtractedPathsCacheFactory__new_0 -> i64
fn BasicGeographicMapExtractedPathsCacheFactory__new_0 ()
    returning i64
    (BasicGeographicMapExtractedPathsCacheFactory__clinit)
    local this : i64 = (jnew (deref jcid_BasicGeographicMapExtractedPathsCacheFactory) (deref jsize_BasicGeographicMapExtractedPathsCacheFactory))
    (BasicGeographicMapExtractedPathsCacheFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicGeographicMapExtractedPathsCacheFactory__m_init_2__pII i64 i64 i64 -> i64
fn BasicGeographicMapExtractedPathsCacheFactory__m_init_2__pII (this p_maxConcurrentPaths p_maxPaths)
    returning i64
    let this = (jI this)
    let p_maxConcurrentPaths = (jI p_maxConcurrentPaths)
    let p_maxPaths = (jI p_maxPaths)
    local l_maxConcurrentPaths : i64 = p_maxConcurrentPaths
    local l_maxPaths : i64 = p_maxPaths
    if (jt (jb ((deref l_maxConcurrentPaths) != (BasicGeographicMapExtractedPathsCacheFactory__uget_maxConcurrentPaths this))))
        local l_index : i64 = (deref l_maxConcurrentPaths)
        local jfirst_N66640 : bool = true
        loop ()
            if (not (deref jfirst_N66640))
                l_index = (ji ((deref l_index) - 1:i64))
                _;
            jfirst_N66640 = false
            if (not (jt (jb ((deref l_index) >= (BasicGeographicMapExtractedPathsCacheFactory__uget_maxConcurrentPaths this)))))
                break;
            (jm_add_1__hO__xBasicArrayListS (BasicGeographicMapExtractedPathsCacheFactory__uget_list this) (BasicArrayListS__new_1 (deref l_maxPaths)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        (BasicGeographicMapExtractedPathsCacheFactory__uset_maxConcurrentPaths this (deref l_maxConcurrentPaths))
        _;
    (BasicGeographicMapExtractedPathsCacheFactory__uset_maxPaths this (deref l_maxPaths))
    return 0:i64
# jsig BasicGeographicMapExtractedPathsCacheFactory__m_getPaths_0 i64 -> i64
fn BasicGeographicMapExtractedPathsCacheFactory__m_getPaths_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_size_0 (BasicGeographicMapExtractedPathsCacheFactory__uget_list this)) > 0:i64)))
        return (jm_removeAt_1__hI (BasicGeographicMapExtractedPathsCacheFactory__uget_list this) 0:i64)
    else
        return (BasicArrayListS__new_1 (BasicGeographicMapExtractedPathsCacheFactory__uget_maxPaths this))
# jsig BasicGeographicMapExtractedPathsCacheFactory__m_release_1__pO__xBasicArrayList i64 i64 -> i64
fn BasicGeographicMapExtractedPathsCacheFactory__m_release_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    local l_index : i64 = (ji ((jm_size_0 (deref l_list)) - 1:i64))
    local jfirst_N67035 : bool = true
    loop ()
        if (not (deref jfirst_N67035))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N67035 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        (jm_release_1__hO__xBasicArrayList (BasicGeographicMapExtractedPathCacheFactory__s_getInstance_0) (jm_get_1__hI (deref l_list) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xBasicArrayList (BasicGeographicMapExtractedPathsCacheFactory__uget_list this) (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

