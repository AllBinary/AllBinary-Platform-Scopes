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
# jpackage org.allbinary.logic.visual.media
# jclass MediaDataFactory extends Object
# jfield MediaDataFactory AVI BMP CEL FITS FLI GBR GIF GIH JPG PIX PNG PNM PSD PSP PS SGI SWF TGA TIFF WMF
global MediaDataFactory__sinit = 0:i64
global MediaDataFactory__sv_instance = 0:i64
# jsig MediaDataFactory__sget_instance -> i64
fn MediaDataFactory__sget_instance ()
    returning i64
    (MediaDataFactory__clinit)
    return (deref MediaDataFactory__sv_instance)
# jsig MediaDataFactory__sset_instance i64 -> i64
fn MediaDataFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (MediaDataFactory__clinit)
    MediaDataFactory__sv_instance = v
    return v
# jsig MediaDataFactory__clinit -> i64
fn MediaDataFactory__clinit ()
    returning i64
    if ((deref MediaDataFactory__sinit) != 0:i64)
        return 0:i64
    MediaDataFactory__sinit = 1:i64
    (Object__clinit)
    MediaDataFactory__sv_instance = (MediaDataFactory__new_0)
    return 0:i64
# jsig MediaDataFactory__initFields i64 -> i64
fn MediaDataFactory__initFields (this)
    returning i64
    let this = (jI this)
    (MediaDataFactory__uset_AVI this (MediaData__new_1 (jr_str "avi")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MediaDataFactory__uset_BMP this (MediaData__new_1 (jr_str "bmp")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MediaDataFactory__uset_CEL this (MediaData__new_1 (jr_str "cel")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MediaDataFactory__uset_FITS this (MediaData__new_1 (jr_str "fits")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MediaDataFactory__uset_FLI this (MediaData__new_1 (jr_str "fli")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MediaDataFactory__uset_GBR this (MediaData__new_1 (jr_str "gbr")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MediaDataFactory__uset_GIF this (MediaData__new_1 (jr_str "gif")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MediaDataFactory__uset_GIH this (MediaData__new_1 (jr_str "gih")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MediaDataFactory__uset_JPG this (MediaData__new_1 (jr_str "jpg")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MediaDataFactory__uset_PIX this (MediaData__new_1 (jr_str "pix")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MediaDataFactory__uset_PNG this (MediaData__new_1 (jr_str "png")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MediaDataFactory__uset_PNM this (MediaData__new_1 (jr_str "pnm")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MediaDataFactory__uset_PSD this (MediaData__new_1 (jr_str "psd")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MediaDataFactory__uset_PSP this (MediaData__new_1 (jr_str "psp")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MediaDataFactory__uset_PS this (MediaData__new_1 (jr_str "ps")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MediaDataFactory__uset_SGI this (MediaData__new_1 (jr_str "SGI")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MediaDataFactory__uset_SWF this (MediaData__new_1 (jr_str "swf")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MediaDataFactory__uset_TGA this (MediaData__new_1 (jr_str "tga")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MediaDataFactory__uset_TIFF this (MediaData__new_1 (jr_str "tiff")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MediaDataFactory__uset_WMF this (MediaData__new_1 (jr_str "wmf")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MediaDataFactory__init_0 i64 -> i64
fn MediaDataFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MediaDataFactory__initFields this)
# jsig MediaDataFactory__new_0 -> i64
fn MediaDataFactory__new_0 ()
    returning i64
    (MediaDataFactory__clinit)
    local this : i64 = (jnew (deref jcid_MediaDataFactory) (deref jsize_MediaDataFactory))
    (MediaDataFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MediaDataFactory__s_getInstance_0 -> i64
fn MediaDataFactory__s_getInstance_0 ()
    returning i64
    (MediaDataFactory__clinit)
    return (MediaDataFactory__sget_instance)

