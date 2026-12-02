# Generated Code Do Not Modify
# jpackage org.allbinary.logic.visual.media
# jclass MediaIOUtil extends Object
global MediaIOUtil__sinit = 0:i64
global MediaIOUtil__sv_instance = 0:i64
# jsig MediaIOUtil__sget_instance -> i64
fn MediaIOUtil__sget_instance ()
    returning i64
    (MediaIOUtil__clinit)
    return (deref MediaIOUtil__sv_instance)
# jsig MediaIOUtil__sset_instance i64 -> i64
fn MediaIOUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (MediaIOUtil__clinit)
    MediaIOUtil__sv_instance = v
    return v
# jsig MediaIOUtil__clinit -> i64
fn MediaIOUtil__clinit ()
    returning i64
    if ((deref MediaIOUtil__sinit) != 0:i64)
        return 0:i64
    MediaIOUtil__sinit = 1:i64
    (Object__clinit)
    MediaIOUtil__sv_instance = (MediaIOUtil__new_0)
    return 0:i64
# jsig MediaIOUtil__initFields i64 -> i64
fn MediaIOUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MediaIOUtil__init_0 i64 -> i64
fn MediaIOUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MediaIOUtil__initFields this)
# jsig MediaIOUtil__new_0 -> i64
fn MediaIOUtil__new_0 ()
    returning i64
    (MediaIOUtil__clinit)
    local this : i64 = (jnew (deref jcid_MediaIOUtil) (deref jsize_MediaIOUtil))
    (MediaIOUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MediaIOUtil__s_getInstance_0 -> i64
fn MediaIOUtil__s_getInstance_0 ()
    returning i64
    (MediaIOUtil__clinit)
    return (MediaIOUtil__sget_instance)
# jsig MediaIOUtil__m_getReaderFormatNames_0 i64 -> i64
fn MediaIOUtil__m_getReaderFormatNames_0 (this)
    returning i64
    let this = (jI this)
    return (ImageIO__s_getReaderFormatNames_0)
# jsig MediaIOUtil__m_getWriterFormatNames_0 i64 -> i64
fn MediaIOUtil__m_getWriterFormatNames_0 (this)
    returning i64
    let this = (jI this)
    return (ImageIO__s_getWriterFormatNames_0)

