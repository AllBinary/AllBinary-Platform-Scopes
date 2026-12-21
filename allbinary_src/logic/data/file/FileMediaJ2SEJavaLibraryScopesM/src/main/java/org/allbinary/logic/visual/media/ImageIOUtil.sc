# Generated Code Do Not Modify
# jpackage org.allbinary.logic.visual.media
# jclass ImageIOUtil extends Object
global ImageIOUtil__sinit = 0:i64
# jsig ImageIOUtil__clinit -> i64
fn ImageIOUtil__clinit ()
    returning i64
    if ((deref ImageIOUtil__sinit) != 0:i64)
        return 0:i64
    ImageIOUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ImageIOUtil__initFields i64 -> i64
fn ImageIOUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageIOUtil__init_0 i64 -> i64
fn ImageIOUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ImageIOUtil__initFields this)
# jsig ImageIOUtil__new_0 -> i64
fn ImageIOUtil__new_0 ()
    returning i64
    (ImageIOUtil__clinit)
    local this : i64 = (jnew (deref jcid_ImageIOUtil) (deref jsize_ImageIOUtil))
    (ImageIOUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageIOUtil__s_read_1__pO i64 -> i64
fn ImageIOUtil__s_read_1__pO (p_file)
    returning i64
    let p_file = (jI p_file)
    (ImageIOUtil__clinit)
    local l_file : i64 = p_file
    return (ImageIO__s_read_1__hU (AbFileNativeUtil__s_get_1__hO__xAbFile (deref l_file)))
# jsig ImageIOUtil__s_write_3__pOSO i64 i64 i64 -> i64
fn ImageIOUtil__s_write_3__pOSO (p_renderedImage p_name p_file)
    returning i64
    let p_renderedImage = (jI p_renderedImage)
    let p_name = (jI p_name)
    let p_file = (jI p_file)
    (ImageIOUtil__clinit)
    local l_renderedImage : i64 = p_renderedImage
    local l_name : i64 = p_name
    local l_file : i64 = p_file
    return (ImageIO__s_write_3__hOSU (deref l_renderedImage) (deref l_name) (AbFileNativeUtil__s_get_1__hO__xAbFile (deref l_file)))

