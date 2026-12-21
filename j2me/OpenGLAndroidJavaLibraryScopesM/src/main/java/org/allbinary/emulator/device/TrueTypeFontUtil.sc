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
# jpackage org.allbinary.emulator.device
# jclass TrueTypeFontUtil extends TrueTypeFontUtilBase
# jfield TrueTypeFontUtil logUtil preResourceImageUtil realFontSize fontImage
global TrueTypeFontUtil__sinit = 0:i64
global TrueTypeFontUtil__sv_instance = 0:i64
# jsig TrueTypeFontUtil__sget_instance -> i64
fn TrueTypeFontUtil__sget_instance ()
    returning i64
    (TrueTypeFontUtil__clinit)
    return (deref TrueTypeFontUtil__sv_instance)
# jsig TrueTypeFontUtil__sset_instance i64 -> i64
fn TrueTypeFontUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (TrueTypeFontUtil__clinit)
    TrueTypeFontUtil__sv_instance = v
    return v
# jsig TrueTypeFontUtil__clinit -> i64
fn TrueTypeFontUtil__clinit ()
    returning i64
    if ((deref TrueTypeFontUtil__sinit) != 0:i64)
        return 0:i64
    TrueTypeFontUtil__sinit = 1:i64
    (TrueTypeFontUtilBase__clinit)
    TrueTypeFontUtil__sv_instance = (TrueTypeFontUtil__new_0)
    return 0:i64
# jsig TrueTypeFontUtil__initFields i64 -> i64
fn TrueTypeFontUtil__initFields (this)
    returning i64
    let this = (jI this)
    (TrueTypeFontUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrueTypeFontUtil__uset_preResourceImageUtil this (PreResourceImageUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrueTypeFontUtil__uset_realFontSize this 18:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrueTypeFontUtil__uset_fontImage this (OpenGLESImage__sget_NULL_OPENGL_IMAGE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TrueTypeFontUtil__s_getInstance_0 -> i64
fn TrueTypeFontUtil__s_getInstance_0 ()
    returning i64
    (TrueTypeFontUtil__clinit)
    return (TrueTypeFontUtil__sget_instance)
# jsig TrueTypeFontUtil__init_0 i64 -> i64
fn TrueTypeFontUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (TrueTypeFontUtilBase__init_1 this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrueTypeFontUtil__initFields this)
    return 0:i64
# jsig TrueTypeFontUtil__new_0 -> i64
fn TrueTypeFontUtil__new_0 ()
    returning i64
    (TrueTypeFontUtil__clinit)
    local this : i64 = (jnew (deref jcid_TrueTypeFontUtil) (deref jsize_TrueTypeFontUtil))
    (TrueTypeFontUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TrueTypeFontUtil__m_saveFontAtlasAsFile_0 i64 -> i64
fn TrueTypeFontUtil__m_saveFontAtlasAsFile_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_file : i64 = (jm_getFilesDir_0 (jm_getContext_0 (ResourceUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_path : i64 = (jr_concat (jr_strOf (jm_getAbsolutePath_0 (deref l_file))) (jgetf_FONT_ATLAS (CanvasStrings__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (TrueTypeFontUtil__uget_logUtil this) (deref l_path) this (jgetf_CONSTRUCTOR (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            break;
        local l_fos : i64 = (FileOutputStream__new_1 (deref l_path))
        if ((deref jexc) != 0:i64)
            break;
        local l_bitmap : i64 = (jm_getBitmap_0 (jm_getImage_0 (jgetf_openGLBitmap (TrueTypeFontUtil__uget_fontImage this))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_compress_3__hUIO (deref l_bitmap) (jgetf_PNG (Bitmap__sget_CompressFormat)) 100:i64 (deref l_fos))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (PreLogUtil__s_putOE_4__hSOSU (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_EXCEPTION (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TrueTypeFontUtil__m_getFontBitmapGL_4__pOSIO__xGL10_String_int_BasicColor i64 i64 i64 i64 i64 -> i64
fn TrueTypeFontUtil__m_getFontBitmapGL_4__pOSIO__xGL10_String_int_BasicColor (this p_gl p_filename p_cellSize p_basicColor)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_filename = (jI p_filename)
    let p_cellSize = (jI p_cellSize)
    let p_basicColor = (jI p_basicColor)
    local l_gl : i64 = p_gl
    local l_filename : i64 = p_filename
    local l_cellSize : i64 = p_cellSize
    local l_basicColor : i64 = p_basicColor
    if (jt (jb ((TrueTypeFontUtil__uget_fontImage this) == (OpenGLESImage__sget_NULL_OPENGL_IMAGE))))
        local l_cellsPerRow2 : i64 = (ji ((TrueTypeFontUtil__uget_CELLS_PER_ROW this) * 2:i64))
        local l_cellsPerRow3 : i64 = (ji ((TrueTypeFontUtil__uget_CELLS_PER_ROW this) * 3:i64))
        local l_cellsPerRow4 : i64 = (ji ((TrueTypeFontUtil__uget_CELLS_PER_ROW this) * 4:i64))
        local l_cellsPerRow5 : i64 = (ji ((TrueTypeFontUtil__uget_CELLS_PER_ROW this) * 5:i64))
        local l_cellsPerRow6 : i64 = (ji ((TrueTypeFontUtil__uget_CELLS_PER_ROW this) * 6:i64))
        local l_cellsPerRow7 : i64 = (ji ((TrueTypeFontUtil__uget_CELLS_PER_ROW this) * 7:i64))
        local l_typeface : i64 = (Typeface__sget_DEFAULT)
        local l_textureSize : i64 = (jm_getAsTextureSize_1__hU this (ji ((TrueTypeFontUtil__uget_CELLS_PER_ROW this) * (deref l_cellSize))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_bitmap : i64 = (Bitmap__s_createBitmap_3__hIIU (deref l_textureSize) (deref l_textureSize) (jgetf_ARGB_8888 (Bitmap__sget_Config)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_canvas : i64 = (Canvas__new_1 (deref l_bitmap))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_paint : i64 = (Paint__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setTypeface_1__hO__xTypeface (deref l_paint) (deref l_typeface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setTextSize_1__hD (deref l_paint) (jd2f (jl2d (TrueTypeFontUtil__uget_realFontSize this))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setAlpha_1__hI (deref l_paint) (jgetf_alpha (deref l_basicColor)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setColor_1__hI (deref l_paint) (jm_intValue_0 (deref l_basicColor)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_biggestHeight : i64 = 0:i64
        local l_bounds : i64 = (Rect__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_x : i64 = 0:i64
        local l_y : i64 = 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N84697 : bool = true
        loop ()
            if (not (deref jfirst_N84697))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N84697 = false
            if (not (jt (jb ((deref l_index) < (TrueTypeFontUtil__uget_size this)))))
                break;
            (jr_aset (TrueTypeFontUtil__uget_characterArray this) 0:i64 (jm_charAt_1__hI (TrueTypeFontUtil__uget_pattern this) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_getTextBounds_4__hUIIO (deref l_paint) (TrueTypeFontUtil__uget_characterArray this) 0:i64 1:i64 (deref l_bounds))
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (TrueTypeFontUtil__uget__characterWidth this) (deref l_index) (jgetf_right (deref l_bounds)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jlsub (jgetf_bottom (deref l_bounds)) (jgetf_top (deref l_bounds))) > (deref l_biggestHeight))))
                l_biggestHeight = (jlsub (jgetf_bottom (deref l_bounds)) (jgetf_top (deref l_bounds)))
                _;
            l_x = (ji ((jirem (deref l_index) (TrueTypeFontUtil__uget_CELLS_PER_ROW this)) * (deref l_cellSize)))
            l_x = (ji ((deref l_x) + (jishr (deref l_cellSize) 1:i64)))
            l_x = (ji ((deref l_x) - (jishr (jr_aget (TrueTypeFontUtil__uget__characterWidth this) (deref l_index)) 1:i64)))
            if ((deref jexc) != 0:i64)
                break;
            l_y = 0:i64
            if (jt (jb ((deref l_index) >= (TrueTypeFontUtil__uget_CELLS_PER_ROW this))))
                l_y = (ji ((deref l_y) + (deref l_cellSize)))
                _;
            if (jt (jb ((deref l_index) >= (deref l_cellsPerRow2))))
                l_y = (ji ((deref l_y) + (deref l_cellSize)))
                _;
            if (jt (jb ((deref l_index) >= (deref l_cellsPerRow3))))
                l_y = (ji ((deref l_y) + (deref l_cellSize)))
                _;
            if (jt (jb ((deref l_index) >= (deref l_cellsPerRow4))))
                l_y = (ji ((deref l_y) + (deref l_cellSize)))
                _;
            if (jt (jb ((deref l_index) >= (deref l_cellsPerRow5))))
                l_y = (ji ((deref l_y) + (deref l_cellSize)))
                _;
            if (jt (jb ((deref l_index) >= (deref l_cellsPerRow6))))
                l_y = (ji ((deref l_y) + (deref l_cellSize)))
                _;
            if (jt (jb ((deref l_index) >= (deref l_cellsPerRow7))))
                l_y = (ji ((deref l_y) + (deref l_cellSize)))
                _;
            l_y = (ji ((deref l_y) + (deref l_cellSize)))
            l_y = (ji ((deref l_y) - (jishr (deref l_cellSize) 2:i64)))
            (jm_drawText_6__hUIIDDO (deref l_canvas) (TrueTypeFontUtil__uget_characterArray this) 0:i64 1:i64 (jd2f (jd ((jf (jd2f (jl2d (deref l_x)))) - (jf (jd 3.0:f64))))) (jd2f (jd ((jf (jd2f (jl2d (deref l_y)))) - (jf (jd 6.0:f64))))) (deref l_paint))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_save_0 (deref l_canvas))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_image : i64 = (AndroidImmutableImage__s_create_1__hO__xBitmap (deref l_bitmap))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (TrueTypeFontUtil__uset_fontImage this (jm_encapsulate_1__hO__xImage (TrueTypeFontUtil__uget_preResourceImageUtil this) (deref l_image)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (TrueTypeFontUtil__uget_fontImage this)
    else
        return (TrueTypeFontUtil__uget_fontImage this)
# jsig TrueTypeFontUtil__m_getFontWidths_2__pSI i64 i64 i64 -> i64
fn TrueTypeFontUtil__m_getFontWidths_2__pSI (this p_filename p_fontSize)
    returning i64
    let this = (jI this)
    let p_filename = (jI p_filename)
    let p_fontSize = (jI p_fontSize)
    local l_filename : i64 = p_filename
    local l_fontSize : i64 = p_fontSize
    local l_typeface : i64 = (Typeface__sget_DEFAULT)
    local l_paint : i64 = (Paint__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTypeface_1__hO__xTypeface (deref l_paint) (deref l_typeface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTextSize_1__hD (deref l_paint) (jd2f (jl2d (deref l_fontSize))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setARGB_4__hIIII (deref l_paint) 255:i64 255:i64 255:i64 255:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bounds : i64 = (Rect__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N86325 : bool = true
    loop ()
        if (not (deref jfirst_N86325))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N86325 = false
        if (not (jt (jb ((deref l_index) < (TrueTypeFontUtil__uget_size this)))))
            break;
        (jr_aset (TrueTypeFontUtil__uget_characterArray this) 0:i64 (jm_charAt_1__hI (TrueTypeFontUtil__uget_pattern this) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_getTextBounds_4__hUIIO (deref l_paint) (TrueTypeFontUtil__uget_characterArray this) 0:i64 1:i64 (deref l_bounds))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_index) < (TrueTypeFontUtil__uget_lastCapIndex this))))
            if (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 49:i64)))
                (jr_aset (TrueTypeFontUtil__uget__characterWidth this) (deref l_index) (ji ((jgetf_right (deref l_bounds)) + 3:i64)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 74:i64))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 86:i64)))))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 50:i64)))))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 57:i64)))))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 73:i64)))))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 78:i64)))))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 85:i64))))))
                    (jr_aset (TrueTypeFontUtil__uget__characterWidth this) (deref l_index) (ji ((jgetf_right (deref l_bounds)) + 1:i64)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 52:i64))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 67:i64)))))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 69:i64)))))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 79:i64))))))
                        (jr_aset (TrueTypeFontUtil__uget__characterWidth this) (deref l_index) (ji ((jgetf_right (deref l_bounds)) - 2:i64)))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 66:i64))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 68:i64)))))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 71:i64)))))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 72:i64)))))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 84:i64)))))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 87:i64))))))
                            (jr_aset (TrueTypeFontUtil__uget__characterWidth this) (deref l_index) (ji ((jgetf_right (deref l_bounds)) - 3:i64)))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        else
                            if (jt (jb ((jt (jb ((jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 65:i64))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 81:i64)))))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 82:i64))))))
                                (jr_aset (TrueTypeFontUtil__uget__characterWidth this) (deref l_index) (ji ((jgetf_right (deref l_bounds)) - 5:i64)))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            else
                                if (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 77:i64)))
                                    (jr_aset (TrueTypeFontUtil__uget__characterWidth this) (deref l_index) (ji ((jgetf_right (deref l_bounds)) - 6:i64)))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    _;
                                else
                                    if (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 109:i64)))
                                        (jr_aset (TrueTypeFontUtil__uget__characterWidth this) (deref l_index) (ji ((jgetf_right (deref l_bounds)) - 8:i64)))
                                        if ((deref jexc) != 0:i64)
                                            break;
                                        _;
                                    else
                                        (jr_aset (TrueTypeFontUtil__uget__characterWidth this) (deref l_index) (jgetf_right (deref l_bounds)))
                                        if ((deref jexc) != 0:i64)
                                            break;
                                        _;
                                    _;
                                _;
                            _;
                        _;
                    _;
                _;
            _;
        else
            if (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 32:i64)))
                (jr_aset (TrueTypeFontUtil__uget__characterWidth this) (deref l_index) (ji ((jgetf_right (deref l_bounds)) + 10:i64)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 108:i64))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 105:i64)))))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 106:i64)))))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 46:i64)))))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 33:i64)))))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 124:i64))))))
                    (jr_aset (TrueTypeFontUtil__uget__characterWidth this) (deref l_index) (ji ((jgetf_right (deref l_bounds)) + 6:i64)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 102:i64))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 116:i64)))))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 117:i64)))))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 118:i64))))))
                        (jr_aset (TrueTypeFontUtil__uget__characterWidth this) (deref l_index) (ji ((jgetf_right (deref l_bounds)) + 1:i64)))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        if (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 114:i64)))
                            (jr_aset (TrueTypeFontUtil__uget__characterWidth this) (deref l_index) (ji ((jgetf_right (deref l_bounds)) + 2:i64)))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        else
                            if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 97:i64))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 98:i64)))))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 103:i64)))))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 117:i64))))))
                                (jr_aset (TrueTypeFontUtil__uget__characterWidth this) (deref l_index) (ji ((jgetf_right (deref l_bounds)) - 1:i64)))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            else
                                if (jt (jb ((jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 111:i64))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 101:i64))))))
                                    (jr_aset (TrueTypeFontUtil__uget__characterWidth this) (deref l_index) (ji ((jgetf_right (deref l_bounds)) - 2:i64)))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    _;
                                else
                                    if (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 109:i64)))
                                        (jr_aset (TrueTypeFontUtil__uget__characterWidth this) (deref l_index) (ji ((jgetf_right (deref l_bounds)) - 7:i64)))
                                        if ((deref jexc) != 0:i64)
                                            break;
                                        _;
                                    else
                                        (jr_aset (TrueTypeFontUtil__uget__characterWidth this) (deref l_index) (jgetf_right (deref l_bounds)))
                                        if ((deref jexc) != 0:i64)
                                            break;
                                        _;
                                    _;
                                _;
                            _;
                        _;
                    _;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (TrueTypeFontUtil__uget__characterWidth this) 0:i64 (ji ((jishr (deref l_fontSize) 1:i64) - 2:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TrueTypeFontUtil__uget__characterWidth this)

