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
# jfield TrueTypeFontUtil preResourceImageUtil widthFloatArray fontImage widthScale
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
    (TrueTypeFontUtil__uset_preResourceImageUtil this (PreResourceImageUtil__s_getInstance_0))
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
    (TrueTypeFontUtilBase__init_1 this 2:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrueTypeFontUtil__initFields this)
    if (jt (AvianUtil__s_isAvian_0))
        (TrueTypeFontUtil__uset_widthFloatArray this (do (let ja1 = (jr_newArray 111:i64)) (jr_aput ja1 0:i64 (jd 1504.0:f64)) (jr_aput ja1 1:i64 (jd 967.0:f64)) (jr_aput ja1 2:i64 (jd 527.0:f64)) (jr_aput ja1 3:i64 (jd 961.0:f64)) (jr_aput ja1 4:i64 (jd 957.0:f64)) (jr_aput ja1 5:i64 (jd 1087.0:f64)) (jr_aput ja1 6:i64 (jd 920.0:f64)) (jr_aput ja1 7:i64 (jd 954.0:f64)) (jr_aput ja1 8:i64 (jd 973.0:f64)) (jr_aput ja1 9:i64 (jd 961.0:f64)) (jr_aput ja1 10:i64 (jd 955.0:f64)) (jr_aput ja1 11:i64 (jd 1296.0:f64)) (jr_aput ja1 12:i64 (jd 1013.0:f64)) (jr_aput ja1 13:i64 (jd 1106.0:f64)) (jr_aput ja1 14:i64 (jd 1167.0:f64)) (jr_aput ja1 15:i64 (jd 815.0:f64)) (jr_aput ja1 16:i64 (jd 815.0:f64)) (jr_aput ja1 17:i64 (jd 1216.0:f64)) (jr_aput ja1 18:i64 (jd 1110.0:f64)) (jr_aput ja1 19:i64 (jd 170.0:f64)) (jr_aput ja1 20:i64 (jd 520.0:f64)) (jr_aput ja1 21:i64 (jd 1056.0:f64)) (jr_aput ja1 22:i64 (jd 815.0:f64)) (jr_aput ja1 23:i64 (jd 1448.0:f64)) (jr_aput ja1 24:i64 (jd 1142.0:f64)) (jr_aput ja1 25:i64 (jd 1345.0:f64)) (jr_aput ja1 26:i64 (jd 927.0:f64)) (jr_aput ja1 27:i64 (jd 1345.0:f64)) (jr_aput ja1 28:i64 (jd 1030.0:f64)) (jr_aput ja1 29:i64 (jd 920.0:f64)) (jr_aput ja1 30:i64 (jd 1096.0:f64)) (jr_aput ja1 31:i64 (jd 1119.0:f64)) (jr_aput ja1 32:i64 (jd 1219.0:f64)) (jr_aput ja1 33:i64 (jd 1841.0:f64)) (jr_aput ja1 34:i64 (jd 1166.0:f64)) (jr_aput ja1 35:i64 (jd 1147.0:f64)) (jr_aput ja1 36:i64 (jd 1005.0:f64)) (jr_aput ja1 37:i64 (jd 879.0:f64)) (jr_aput ja1 38:i64 (jd 965.0:f64)) (jr_aput ja1 39:i64 (jd 792.0:f64)) (jr_aput ja1 40:i64 (jd 964.0:f64)) (jr_aput ja1 41:i64 (jd 927.0:f64)) (jr_aput ja1 42:i64 (jd 753.0:f64)) (jr_aput ja1 43:i64 (jd 1034.0:f64)) (jr_aput ja1 44:i64 (jd 916.0:f64)) (jr_aput ja1 45:i64 (jd 196.0:f64)) (jr_aput ja1 46:i64 (jd 469.0:f64)) (jr_aput ja1 47:i64 (jd 877.0:f64)) (jr_aput ja1 48:i64 (jd 166.0:f64)) (jr_aput ja1 49:i64 (jd 1563.0:f64)) (jr_aput ja1 50:i64 (jd 916.0:f64)) (jr_aput ja1 51:i64 (jd 1007.0:f64)) (jr_aput ja1 52:i64 (jd 965.0:f64)) (jr_aput ja1 53:i64 (jd 964.0:f64)) (jr_aput ja1 54:i64 (jd 631.0:f64)) (jr_aput ja1 55:i64 (jd 777.0:f64)) (jr_aput ja1 56:i64 (jd 649.0:f64)) (jr_aput ja1 57:i64 (jd 917.0:f64)) (jr_aput ja1 58:i64 (jd 1026.0:f64)) (jr_aput ja1 59:i64 (jd 1548.0:f64)) (jr_aput ja1 60:i64 (jd 993.0:f64)) (jr_aput ja1 61:i64 (jd 1028.0:f64)) (jr_aput ja1 62:i64 (jd 795.0:f64)) (jr_aput ja1 63:i64 (jd 241.0:f64)) (jr_aput ja1 64:i64 (jd 798.0:f64)) (jr_aput ja1 65:i64 (jd 241.0:f64)) (jr_aput ja1 66:i64 (jd 905.0:f64)) (jr_aput ja1 67:i64 (jd 1477.0:f64)) (jr_aput ja1 68:i64 (jd 393.0:f64)) (jr_aput ja1 69:i64 (jd 961.0:f64)) (jr_aput ja1 70:i64 (jd 961.0:f64)) (jr_aput ja1 71:i64 (jd 961.0:f64)) (jr_aput ja1 72:i64 (jd 961.0:f64)) (jr_aput ja1 73:i64 (jd 555.0:f64)) (jr_aput ja1 74:i64 (jd 1029.0:f64)) (jr_aput ja1 75:i64 (jd 1010.0:f64)) (jr_aput ja1 76:i64 (jd 1378.0:f64)) (jr_aput ja1 77:i64 (jd 952.0:f64)) (jr_aput ja1 78:i64 (jd 952.0:f64)) (jr_aput ja1 79:i64 (jd 952.0:f64)) (jr_aput ja1 80:i64 (jd 952.0:f64)) (jr_aput ja1 81:i64 (jd 463.0:f64)) (jr_aput ja1 82:i64 (jd 463.0:f64)) (jr_aput ja1 83:i64 (jd 926.0:f64)) (jr_aput ja1 84:i64 (jd 961.0:f64)) (jr_aput ja1 85:i64 (jd 491.0:f64)) (jr_aput ja1 86:i64 (jd 930.0:f64)) (jr_aput ja1 87:i64 (jd 457.0:f64)) (jr_aput ja1 88:i64 (jd 457.0:f64)) (jr_aput ja1 89:i64 (jd 644.0:f64)) (jr_aput ja1 90:i64 (jd 643.0:f64)) (jr_aput ja1 91:i64 (jd 326.0:f64)) (jr_aput ja1 92:i64 (jd 186.0:f64)) (jr_aput ja1 93:i64 (jd 1219.0:f64)) (jr_aput ja1 94:i64 (jd 241.0:f64)) (jr_aput ja1 95:i64 (jd 1599.0:f64)) (jr_aput ja1 96:i64 (jd 961.0:f64)) (jr_aput ja1 97:i64 (jd 302.0:f64)) (jr_aput ja1 98:i64 (jd 711.0:f64)) (jr_aput ja1 99:i64 (jd 961.0:f64)) (jr_aput ja1 100:i64 (jd 961.0:f64)) (jr_aput ja1 101:i64 (jd 710.0:f64)) (jr_aput ja1 102:i64 (jd 141.0:f64)) (jr_aput ja1 103:i64 (jd 1504.0:f64)) (jr_aput ja1 104:i64 (jd 1504.0:f64)) (jr_aput ja1 105:i64 (jd 1504.0:f64)) (jr_aput ja1 106:i64 (jd 1504.0:f64)) (jr_aput ja1 107:i64 (jd 1504.0:f64)) (jr_aput ja1 108:i64 (jd 1504.0:f64)) (jr_aput ja1 109:i64 (jd 1504.0:f64)) (jr_aput ja1 110:i64 (jd 1504.0:f64)) ja1))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (TrueTypeFontUtil__uset_widthFloatArray this (do (let ja2 = (jr_newArray 99:i64)) (jr_aput ja2 0:i64 (jd 1504.0:f64)) (jr_aput ja2 1:i64 (jd 967.0:f64)) (jr_aput ja2 2:i64 (jd 527.0:f64)) (jr_aput ja2 3:i64 (jd 961.0:f64)) (jr_aput ja2 4:i64 (jd 957.0:f64)) (jr_aput ja2 5:i64 (jd 1087.0:f64)) (jr_aput ja2 6:i64 (jd 920.0:f64)) (jr_aput ja2 7:i64 (jd 954.0:f64)) (jr_aput ja2 8:i64 (jd 973.0:f64)) (jr_aput ja2 9:i64 (jd 961.0:f64)) (jr_aput ja2 10:i64 (jd 955.0:f64)) (jr_aput ja2 11:i64 (jd 1296.0:f64)) (jr_aput ja2 12:i64 (jd 1013.0:f64)) (jr_aput ja2 13:i64 (jd 1106.0:f64)) (jr_aput ja2 14:i64 (jd 1167.0:f64)) (jr_aput ja2 15:i64 (jd 815.0:f64)) (jr_aput ja2 16:i64 (jd 815.0:f64)) (jr_aput ja2 17:i64 (jd 1216.0:f64)) (jr_aput ja2 18:i64 (jd 1110.0:f64)) (jr_aput ja2 19:i64 (jd 170.0:f64)) (jr_aput ja2 20:i64 (jd 520.0:f64)) (jr_aput ja2 21:i64 (jd 1056.0:f64)) (jr_aput ja2 22:i64 (jd 815.0:f64)) (jr_aput ja2 23:i64 (jd 1448.0:f64)) (jr_aput ja2 24:i64 (jd 1142.0:f64)) (jr_aput ja2 25:i64 (jd 1345.0:f64)) (jr_aput ja2 26:i64 (jd 927.0:f64)) (jr_aput ja2 27:i64 (jd 1345.0:f64)) (jr_aput ja2 28:i64 (jd 1030.0:f64)) (jr_aput ja2 29:i64 (jd 920.0:f64)) (jr_aput ja2 30:i64 (jd 1096.0:f64)) (jr_aput ja2 31:i64 (jd 1119.0:f64)) (jr_aput ja2 32:i64 (jd 1219.0:f64)) (jr_aput ja2 33:i64 (jd 1841.0:f64)) (jr_aput ja2 34:i64 (jd 1166.0:f64)) (jr_aput ja2 35:i64 (jd 1147.0:f64)) (jr_aput ja2 36:i64 (jd 1005.0:f64)) (jr_aput ja2 37:i64 (jd 879.0:f64)) (jr_aput ja2 38:i64 (jd 965.0:f64)) (jr_aput ja2 39:i64 (jd 792.0:f64)) (jr_aput ja2 40:i64 (jd 964.0:f64)) (jr_aput ja2 41:i64 (jd 927.0:f64)) (jr_aput ja2 42:i64 (jd 753.0:f64)) (jr_aput ja2 43:i64 (jd 1034.0:f64)) (jr_aput ja2 44:i64 (jd 916.0:f64)) (jr_aput ja2 45:i64 (jd 196.0:f64)) (jr_aput ja2 46:i64 (jd 469.0:f64)) (jr_aput ja2 47:i64 (jd 877.0:f64)) (jr_aput ja2 48:i64 (jd 166.0:f64)) (jr_aput ja2 49:i64 (jd 1563.0:f64)) (jr_aput ja2 50:i64 (jd 916.0:f64)) (jr_aput ja2 51:i64 (jd 1007.0:f64)) (jr_aput ja2 52:i64 (jd 965.0:f64)) (jr_aput ja2 53:i64 (jd 964.0:f64)) (jr_aput ja2 54:i64 (jd 631.0:f64)) (jr_aput ja2 55:i64 (jd 777.0:f64)) (jr_aput ja2 56:i64 (jd 649.0:f64)) (jr_aput ja2 57:i64 (jd 917.0:f64)) (jr_aput ja2 58:i64 (jd 1026.0:f64)) (jr_aput ja2 59:i64 (jd 1548.0:f64)) (jr_aput ja2 60:i64 (jd 993.0:f64)) (jr_aput ja2 61:i64 (jd 1028.0:f64)) (jr_aput ja2 62:i64 (jd 795.0:f64)) (jr_aput ja2 63:i64 (jd 241.0:f64)) (jr_aput ja2 64:i64 (jd 798.0:f64)) (jr_aput ja2 65:i64 (jd 241.0:f64)) (jr_aput ja2 66:i64 (jd 905.0:f64)) (jr_aput ja2 67:i64 (jd 1477.0:f64)) (jr_aput ja2 68:i64 (jd 393.0:f64)) (jr_aput ja2 69:i64 (jd 961.0:f64)) (jr_aput ja2 70:i64 (jd 555.0:f64)) (jr_aput ja2 71:i64 (jd 1029.0:f64)) (jr_aput ja2 72:i64 (jd 1010.0:f64)) (jr_aput ja2 73:i64 (jd 1378.0:f64)) (jr_aput ja2 74:i64 (jd 952.0:f64)) (jr_aput ja2 75:i64 (jd 463.0:f64)) (jr_aput ja2 76:i64 (jd 463.0:f64)) (jr_aput ja2 77:i64 (jd 926.0:f64)) (jr_aput ja2 78:i64 (jd 961.0:f64)) (jr_aput ja2 79:i64 (jd 491.0:f64)) (jr_aput ja2 80:i64 (jd 930.0:f64)) (jr_aput ja2 81:i64 (jd 457.0:f64)) (jr_aput ja2 82:i64 (jd 457.0:f64)) (jr_aput ja2 83:i64 (jd 644.0:f64)) (jr_aput ja2 84:i64 (jd 643.0:f64)) (jr_aput ja2 85:i64 (jd 326.0:f64)) (jr_aput ja2 86:i64 (jd 186.0:f64)) (jr_aput ja2 87:i64 (jd 1219.0:f64)) (jr_aput ja2 88:i64 (jd 241.0:f64)) (jr_aput ja2 89:i64 (jd 1599.0:f64)) (jr_aput ja2 90:i64 (jd 961.0:f64)) (jr_aput ja2 91:i64 (jd 302.0:f64)) (jr_aput ja2 92:i64 (jd 711.0:f64)) (jr_aput ja2 93:i64 (jd 961.0:f64)) (jr_aput ja2 94:i64 (jd 961.0:f64)) (jr_aput ja2 95:i64 (jd 710.0:f64)) (jr_aput ja2 96:i64 (jd 141.0:f64)) (jr_aput ja2 97:i64 (jd 1504.0:f64)) (jr_aput ja2 98:i64 (jd 1504.0:f64)) ja2))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (TrueTypeFontUtil__uset_widthScale this (do (if (jt (jb ((TrueTypeFontUtil__uget_scale this) == 2:i64))) (jd (bitcast 4608083138725491507:i64 f64))) (else (jd 1.0:f64))))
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
    loop ()
        if (jt (jb ((TrueTypeFontUtil__uget_fontImage this) == (OpenGLESImage__sget_NULL_OPENGL_IMAGE))))
            local l_canvasStrings : i64 = (CanvasStrings__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                break;
            local l_openGLCapabilities : i64 = (OpenGLCapabilities__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jt (jm_isTextureSizeValid_1__hI (deref l_openGLCapabilities) 1024:i64)) and (jt (jb ((TrueTypeFontUtil__uget_scale this) == 2:i64))))))
                local l_FONT_ATLAS_1024 : i64 = (jr_str "/font_1024.png")
                local l_image : i64 = (Image__s_createImageFromInputStream_1__hU (jm_getResourceAsStream_1__hS (ResourceUtil__s_getInstance_0) (deref l_FONT_ATLAS_1024)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setName_1__hS (deref l_image) (jgetf_FONT_ATLAS (deref l_canvasStrings)))
                if ((deref jexc) != 0:i64)
                    break;
                (TrueTypeFontUtil__uset_fontImage this (jm_encapsulate_1__hO__xImage (TrueTypeFontUtil__uget_preResourceImageUtil this) (deref l_image)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jm_isTextureSizeValid_1__hI (deref l_openGLCapabilities) 512:i64))
                    local l_FONT_ATLAS_512 : i64 = (jr_str "/font_512.png")
                    local l_image : i64 = (Image__s_createImageFromInputStream_1__hU (jm_getResourceAsStream_1__hS (ResourceUtil__s_getInstance_0) (deref l_FONT_ATLAS_512)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_setName_1__hS (deref l_image) (jgetf_FONT_ATLAS (deref l_canvasStrings)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (TrueTypeFontUtil__uset_fontImage this (jm_encapsulate_1__hO__xImage (TrueTypeFontUtil__uget_preResourceImageUtil this) (deref l_image)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    local l_FONT_ATLAS_512 : i64 = (jr_str "/font_512.png")
                    local l_image : i64 = (Image__s_createImageFromInputStream_1__hU (jm_getResourceAsStream_1__hS (ResourceUtil__s_getInstance_0) (deref l_FONT_ATLAS_512)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_setName_1__hS (deref l_image) (jgetf_FONT_ATLAS (deref l_canvasStrings)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (TrueTypeFontUtil__uset_fontImage this (jm_encapsulate_1__hO__xImage (TrueTypeFontUtil__uget_preResourceImageUtil this) (deref l_image)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            return (TrueTypeFontUtil__uget_fontImage this)
        else
            return (TrueTypeFontUtil__uget_fontImage this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (PreLogUtil__s_putOE_4__hSOSU (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_EXCEPTION (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (RuntimeException__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TrueTypeFontUtil__m_saveFontAtlasAsFile_0 i64 -> i64
fn TrueTypeFontUtil__m_saveFontAtlasAsFile_0 (this)
    returning i64
    let this = (jI this)
    local l_image : i64 = (jm_getFontBitmap_3__hNUU this 0:i64 (TrueTypeFontUtil__uget_cellSize this) (jgetf_WHITE (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageLoader : i64 = (ImageLoader__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_width : i64 = (jm_getWidth_0 (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_height : i64 = (jm_getHeight_0 (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pixels : i64 = (jr_newArray (ji ((deref l_width) * (deref l_height))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getRGB_7__hAIIIIII__xintA_int_int_int_int_int_int (deref l_image) (deref l_pixels) 0:i64 (deref l_width) 0:i64 0:i64 (deref l_width) (deref l_height))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageData : i64 = (ImageData__new_4 (deref l_width) (deref l_height) 32:i64 (PaletteData__new_3 16711680:i64 65280:i64 255:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N81920 : bool = true
    loop ()
        if (not (deref jfirst_N81920))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N81920 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_pixels))))))
            break;
        (jr_aset (deref l_pixels) (deref l_index) ((jr_aget (deref l_pixels) (deref l_index)) & 16777215:i64))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_row : i64 = 0:i64
    local jfirst_N82035 : bool = true
    loop ()
        if (not (deref jfirst_N82035))
            l_row = (ji ((deref l_row) + 1:i64))
            _;
        jfirst_N82035 = false
        if (not (jt (jb ((deref l_row) < (deref l_height)))))
            break;
        (jm_setPixels_5__hIIIAI__xint_int_int_intA_int (deref l_imageData) 0:i64 (deref l_row) (deref l_width) (deref l_pixels) (ji ((deref l_row) * (deref l_width))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_transparentPixel (deref l_imageData) (jm_getPixel_2__hII (deref l_imageData) 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_data (deref l_imageLoader) (do (let ja1 = (jr_newArray 1:i64)) (jr_aput ja1 0:i64 (deref l_imageData)) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_save_2__hSI (deref l_imageLoader) (jr_concat (jgetf_PERIOD (CommonSeps__s_getInstance_0)) (jgetf_FONT_ATLAS (CanvasStrings__s_getInstance_0))) (SWT__sget_IMAGE_PNG))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TrueTypeFontUtil__m_getFontBitmap_3__pSIO__xString_int_BasicColor i64 i64 i64 i64 -> i64
fn TrueTypeFontUtil__m_getFontBitmap_3__pSIO__xString_int_BasicColor (this p_filename p_cellSize p_basicColor)
    returning i64
    let this = (jI this)
    let p_filename = (jI p_filename)
    let p_cellSize = (jI p_cellSize)
    let p_basicColor = (jI p_basicColor)
    local l_filename : i64 = p_filename
    local l_cellSize : i64 = p_cellSize
    local l_basicColor : i64 = p_basicColor
    local l_cellsPerRow2 : i64 = (ji ((TrueTypeFontUtil__uget_CELLS_PER_ROW this) * 2:i64))
    local l_cellsPerRow3 : i64 = (ji ((TrueTypeFontUtil__uget_CELLS_PER_ROW this) * 3:i64))
    local l_cellsPerRow4 : i64 = (ji ((TrueTypeFontUtil__uget_CELLS_PER_ROW this) * 4:i64))
    local l_cellsPerRow5 : i64 = (ji ((TrueTypeFontUtil__uget_CELLS_PER_ROW this) * 5:i64))
    local l_cellsPerRow6 : i64 = (ji ((TrueTypeFontUtil__uget_CELLS_PER_ROW this) * 6:i64))
    local l_cellsPerRow7 : i64 = (ji ((TrueTypeFontUtil__uget_CELLS_PER_ROW this) * 7:i64))
    local l_image : i64 = (Image__s_createImageWH_2 (TrueTypeFontUtil__uget_textureSize this) (TrueTypeFontUtil__uget_textureSize this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_graphics : i64 = (jm_getGraphics_0 (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setColor_1__hI (deref l_graphics) (jm_intValue_0 (deref l_basicColor)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_biggestHeight : i64 = 0:i64
    local l_bounds : i64 = (Rectangle__new_3 (jm_createXY_2__hII (PointFactory__s_getInstance_0) 0:i64 0:i64) (deref l_cellSize) (deref l_cellSize))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_x : i64 = 0:i64
    local l_y : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N83055 : bool = true
    loop ()
        if (not (deref jfirst_N83055))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N83055 = false
        if (not (jt (jb ((deref l_index) < (TrueTypeFontUtil__uget_size this)))))
            break;
        (jr_aset (TrueTypeFontUtil__uget_characterArray this) 0:i64 (jm_charAt_1__hI (TrueTypeFontUtil__uget_pattern this) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (TrueTypeFontUtil__uget__characterWidth this) (deref l_index) (jm_getMaxX_0 (deref l_bounds)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((ji ((jm_getMaxY_0 (deref l_bounds)) - (jm_getX_0 (jm_getPoint_0 (deref l_bounds))))) > (deref l_biggestHeight))))
            l_biggestHeight = (ji ((jm_getMaxY_0 (deref l_bounds)) - (jm_getX_0 (jm_getPoint_0 (deref l_bounds)))))
            if ((deref jexc) != 0:i64)
                break;
            _;
        l_x = (ji ((jirem (deref l_index) (TrueTypeFontUtil__uget_CELLS_PER_ROW this)) * (deref l_cellSize)))
        l_x = (ji ((deref l_x) + (jishr (deref l_cellSize) 1:i64)))
        l_x = (ji ((deref l_x) - (jishr (jr_aget (TrueTypeFontUtil__uget__characterWidth this) (deref l_index)) 1:i64)))
        if ((deref jexc) != 0:i64)
            break;
        l_y = (ji (0:i64 - (jishr (deref l_cellSize) 1:i64)))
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
        (jm_drawChar_4__hUIII (deref l_graphics) (jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) (deref l_x) (deref l_y) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_image)
# jsig TrueTypeFontUtil__m_getFontWidths_2__pSI i64 i64 i64 -> i64
fn TrueTypeFontUtil__m_getFontWidths_2__pSI (this p_filename p_fontSize)
    returning i64
    let this = (jI this)
    let p_filename = (jI p_filename)
    let p_fontSize = (jI p_fontSize)
    local l_filename : i64 = p_filename
    local l_fontSize : i64 = p_fontSize
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N84203 : bool = true
    loop ()
        if (not (deref jfirst_N84203))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N84203 = false
        if (not (jt (jb ((deref l_index) < (TrueTypeFontUtil__uget_size this)))))
            break;
        (jr_aset (TrueTypeFontUtil__uget_characterArray this) 0:i64 (jm_charAt_1__hI (TrueTypeFontUtil__uget_pattern this) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 32:i64)))
            (jr_aset (TrueTypeFontUtil__uget__characterWidth this) (deref l_index) (jidiv (deref l_fontSize) 4:i64))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            local l_shortPatternIndex : i64 = (jm_indexOf_1__hU (TrueTypeFontUtil__uget_shortPattern this) (jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64))
            if ((deref jexc) != 0:i64)
                break;
            local l_w : i64 = (ji ((jr_d2i (jd2f (jd ((jf (jr_aget (TrueTypeFontUtil__uget_widthFloatArray this) (deref l_shortPatternIndex))) / (jf (jd 75.0:f64)))))) + 19:i64))
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (TrueTypeFontUtil__uget__characterWidth this) (deref l_index) (deref l_w))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 46:i64))) or (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 49:i64))))))
                (jr_aset (TrueTypeFontUtil__uget__characterWidth this) (deref l_index) (jladd (jr_aget (TrueTypeFontUtil__uget__characterWidth this) (deref l_index)) 4:i64))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if (jt (jb ((jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) >= 97:i64))) and (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) < 107:i64))))))
                (jr_aset (TrueTypeFontUtil__uget__characterWidth this) (deref l_index) (jlsub (jr_aget (TrueTypeFontUtil__uget__characterWidth this) (deref l_index)) 2:i64))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if (jt (jb ((jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) >= 107:i64))) and (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) < 118:i64))))))
                (jr_aset (TrueTypeFontUtil__uget__characterWidth this) (deref l_index) (jlsub (jr_aget (TrueTypeFontUtil__uget__characterWidth this) (deref l_index)) 4:i64))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if (jt (jb ((jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) >= 118:i64))) and (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) < 122:i64))))))
                (jr_aset (TrueTypeFontUtil__uget__characterWidth this) (deref l_index) (jlsub (jr_aget (TrueTypeFontUtil__uget__characterWidth this) (deref l_index)) 8:i64))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) == 68:i64)))
                (jr_aset (TrueTypeFontUtil__uget__characterWidth this) (deref l_index) (jlsub (jr_aget (TrueTypeFontUtil__uget__characterWidth this) (deref l_index)) 4:i64))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if (jt (jb ((jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) >= 65:i64))) and (jt (jb ((jr_aget (TrueTypeFontUtil__uget_characterArray this) 0:i64) <= 90:i64))))))
                (jr_aset (TrueTypeFontUtil__uget__characterWidth this) (deref l_index) (jlsub (jr_aget (TrueTypeFontUtil__uget__characterWidth this) (deref l_index)) 2:i64))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        (jr_aset (TrueTypeFontUtil__uget__characterWidth this) (deref l_index) (ji (jd2f (jd ((jf (jr_aget (TrueTypeFontUtil__uget__characterWidth this) (deref l_index))) * (jf (TrueTypeFontUtil__uget_widthScale this)))))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TrueTypeFontUtil__uget__characterWidth this)

