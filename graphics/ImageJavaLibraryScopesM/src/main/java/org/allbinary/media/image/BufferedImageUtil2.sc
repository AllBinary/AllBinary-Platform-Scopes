# Generated Code Do Not Modify
# jpackage org.allbinary.media.image
# jclass BufferedImageUtil2 extends Object
# jfield BufferedImageUtil2 imageUtil
global BufferedImageUtil2__sinit = 0:i64
global BufferedImageUtil2__sv_instance = 0:i64
# jsig BufferedImageUtil2__sget_instance -> i64
fn BufferedImageUtil2__sget_instance ()
    returning i64
    (BufferedImageUtil2__clinit)
    return (deref BufferedImageUtil2__sv_instance)
# jsig BufferedImageUtil2__sset_instance i64 -> i64
fn BufferedImageUtil2__sset_instance (v)
    returning i64
    let v = (jI v)
    (BufferedImageUtil2__clinit)
    BufferedImageUtil2__sv_instance = v
    return v
# jsig BufferedImageUtil2__clinit -> i64
fn BufferedImageUtil2__clinit ()
    returning i64
    if ((deref BufferedImageUtil2__sinit) != 0:i64)
        return 0:i64
    BufferedImageUtil2__sinit = 1:i64
    (Object__clinit)
    BufferedImageUtil2__sv_instance = (BufferedImageUtil2__new_0)
    return 0:i64
# jsig BufferedImageUtil2__initFields i64 -> i64
fn BufferedImageUtil2__initFields (this)
    returning i64
    let this = (jI this)
    (BufferedImageUtil2__uset_imageUtil this (ImageUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BufferedImageUtil2__init_0 i64 -> i64
fn BufferedImageUtil2__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BufferedImageUtil2__initFields this)
# jsig BufferedImageUtil2__new_0 -> i64
fn BufferedImageUtil2__new_0 ()
    returning i64
    (BufferedImageUtil2__clinit)
    local this : i64 = (jnew (deref jcid_BufferedImageUtil2) (deref jsize_BufferedImageUtil2))
    (BufferedImageUtil2__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BufferedImageUtil2__s_getInstance_0 -> i64
fn BufferedImageUtil2__s_getInstance_0 ()
    returning i64
    (BufferedImageUtil2__clinit)
    return (BufferedImageUtil2__sget_instance)
# jsig BufferedImageUtil2__m_createSpriteImage_1__pA__xBufferedImageA i64 i64 -> i64
fn BufferedImageUtil2__m_createSpriteImage_1__pA__xBufferedImageA (this p_bufferedImageArray)
    returning i64
    let this = (jI this)
    let p_bufferedImageArray = (jI p_bufferedImageArray)
    local l_bufferedImageArray : i64 = p_bufferedImageArray
    local l_columns : i64 = (jr_alen (deref l_bufferedImageArray))
    local l_max : i64 = (deref l_columns)
    local l_rows : i64 = 0:i64
    if (jt (jb ((jr_alen (deref l_bufferedImageArray)) < (deref l_columns))))
        l_columns = (jr_alen (deref l_bufferedImageArray))
        _;
    l_rows = (jidiv (jr_alen (deref l_bufferedImageArray)) (deref l_columns))
    if (jt (jb ((jirem (jr_alen (deref l_bufferedImageArray)) (deref l_columns)) != 0:i64)))
        l_rows = (ji ((deref l_rows) + 1:i64))
        _;
    local l_bufferedImage : i64 = (jm_create_2__hUU (BufferedImageUtil2__uget_imageUtil this) (ji ((jm_getWidth_1__hN (jr_aget (deref l_bufferedImageArray) 0:i64) 0:i64) * (deref l_columns))) (ji ((jm_getHeight_1__hN (jr_aget (deref l_bufferedImageArray) 0:i64) 0:i64) * (deref l_rows))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_g : i64 = (jm_createGraphics_0 (deref l_bufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_columnIndex : i64 = 0:i64
    local l_rowIndex : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N68820 : bool = true
    loop ()
        if (not (deref jfirst_N68820))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68820 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_bufferedImageArray))))))
            break;
        if (jt (jb ((jt (jb ((jidiv (deref l_index) (deref l_max)) != 0:i64))) and (jt (jb ((jirem (deref l_index) (deref l_max)) == 0:i64))))))
            l_rowIndex = (ji ((deref l_rowIndex) + 1:i64))
            l_columnIndex = 0:i64
            _;
        (jm_drawImage_6__hOUUUUN (deref l_g) (jr_aget (deref l_bufferedImageArray) (deref l_index)) (ji ((jm_getWidth_1__hN (jr_aget (deref l_bufferedImageArray) (deref l_index)) 0:i64) * (deref l_columnIndex))) (ji ((jm_getHeight_1__hN (jr_aget (deref l_bufferedImageArray) (deref l_index)) 0:i64) * (deref l_rowIndex))) (jm_getWidth_1__hN (jr_aget (deref l_bufferedImageArray) (deref l_index)) 0:i64) (jm_getHeight_1__hN (jr_aget (deref l_bufferedImageArray) (deref l_index)) 0:i64) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        l_columnIndex = (ji ((deref l_columnIndex) + 1:i64))
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_dispose_0 (deref l_g))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_bufferedImage)

