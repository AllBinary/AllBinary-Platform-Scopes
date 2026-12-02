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
# jpackage org.allbinary.input
# jclass KeySingletonFactory extends Object
# jfield KeySingletonFactory logUtil
global KeySingletonFactory__sinit = 0:i64
global KeySingletonFactory__sv_keyStringHashtable = 0:i64
# jsig KeySingletonFactory__sget_keyStringHashtable -> i64
fn KeySingletonFactory__sget_keyStringHashtable ()
    returning i64
    (KeySingletonFactory__clinit)
    return (deref KeySingletonFactory__sv_keyStringHashtable)
# jsig KeySingletonFactory__sset_keyStringHashtable i64 -> i64
fn KeySingletonFactory__sset_keyStringHashtable (v)
    returning i64
    let v = (jI v)
    (KeySingletonFactory__clinit)
    KeySingletonFactory__sv_keyStringHashtable = v
    return v
global KeySingletonFactory__sv_keyArray = 0:i64
# jsig KeySingletonFactory__sget_keyArray -> i64
fn KeySingletonFactory__sget_keyArray ()
    returning i64
    (KeySingletonFactory__clinit)
    return (deref KeySingletonFactory__sv_keyArray)
# jsig KeySingletonFactory__sset_keyArray i64 -> i64
fn KeySingletonFactory__sset_keyArray (v)
    returning i64
    let v = (jI v)
    (KeySingletonFactory__clinit)
    KeySingletonFactory__sv_keyArray = v
    return v
# jsig KeySingletonFactory__clinit -> i64
fn KeySingletonFactory__clinit ()
    returning i64
    if ((deref KeySingletonFactory__sinit) != 0:i64)
        return 0:i64
    KeySingletonFactory__sinit = 1:i64
    (Object__clinit)
    KeySingletonFactory__sv_keyStringHashtable = (jm_createHashtable_0 (StdUtil__s_getInstance_0))
    KeySingletonFactory__sv_keyArray = (do (let ja1 = (jr_newArray 187:i64)) (jr_aput ja1 0:i64 (AwtKeyEvent__sget_VK_0)) (jr_aput ja1 1:i64 (AwtKeyEvent__sget_VK_1)) (jr_aput ja1 2:i64 (AwtKeyEvent__sget_VK_2)) (jr_aput ja1 3:i64 (AwtKeyEvent__sget_VK_3)) (jr_aput ja1 4:i64 (AwtKeyEvent__sget_VK_4)) (jr_aput ja1 5:i64 (AwtKeyEvent__sget_VK_5)) (jr_aput ja1 6:i64 (AwtKeyEvent__sget_VK_6)) (jr_aput ja1 7:i64 (AwtKeyEvent__sget_VK_7)) (jr_aput ja1 8:i64 (AwtKeyEvent__sget_VK_8)) (jr_aput ja1 9:i64 (AwtKeyEvent__sget_VK_9)) (jr_aput ja1 10:i64 (AwtKeyEvent__sget_VK_A)) (jr_aput ja1 11:i64 (AwtKeyEvent__sget_VK_B)) (jr_aput ja1 12:i64 (AwtKeyEvent__sget_VK_C)) (jr_aput ja1 13:i64 (AwtKeyEvent__sget_VK_D)) (jr_aput ja1 14:i64 (AwtKeyEvent__sget_VK_E)) (jr_aput ja1 15:i64 (AwtKeyEvent__sget_VK_F)) (jr_aput ja1 16:i64 (AwtKeyEvent__sget_VK_G)) (jr_aput ja1 17:i64 (AwtKeyEvent__sget_VK_H)) (jr_aput ja1 18:i64 (AwtKeyEvent__sget_VK_I)) (jr_aput ja1 19:i64 (AwtKeyEvent__sget_VK_J)) (jr_aput ja1 20:i64 (AwtKeyEvent__sget_VK_K)) (jr_aput ja1 21:i64 (AwtKeyEvent__sget_VK_L)) (jr_aput ja1 22:i64 (AwtKeyEvent__sget_VK_M)) (jr_aput ja1 23:i64 (AwtKeyEvent__sget_VK_N)) (jr_aput ja1 24:i64 (AwtKeyEvent__sget_VK_O)) (jr_aput ja1 25:i64 (AwtKeyEvent__sget_VK_Q)) (jr_aput ja1 26:i64 (AwtKeyEvent__sget_VK_R)) (jr_aput ja1 27:i64 (AwtKeyEvent__sget_VK_S)) (jr_aput ja1 28:i64 (AwtKeyEvent__sget_VK_T)) (jr_aput ja1 29:i64 (AwtKeyEvent__sget_VK_U)) (jr_aput ja1 30:i64 (AwtKeyEvent__sget_VK_V)) (jr_aput ja1 31:i64 (AwtKeyEvent__sget_VK_W)) (jr_aput ja1 32:i64 (AwtKeyEvent__sget_VK_X)) (jr_aput ja1 33:i64 (AwtKeyEvent__sget_VK_Y)) (jr_aput ja1 34:i64 (AwtKeyEvent__sget_VK_Z)) (jr_aput ja1 35:i64 (AwtKeyEvent__sget_VK_NUMPAD0)) (jr_aput ja1 36:i64 (AwtKeyEvent__sget_VK_NUMPAD1)) (jr_aput ja1 37:i64 (AwtKeyEvent__sget_VK_NUMPAD2)) (jr_aput ja1 38:i64 (AwtKeyEvent__sget_VK_NUMPAD3)) (jr_aput ja1 39:i64 (AwtKeyEvent__sget_VK_NUMPAD4)) (jr_aput ja1 40:i64 (AwtKeyEvent__sget_VK_NUMPAD5)) (jr_aput ja1 41:i64 (AwtKeyEvent__sget_VK_NUMPAD6)) (jr_aput ja1 42:i64 (AwtKeyEvent__sget_VK_NUMPAD7)) (jr_aput ja1 43:i64 (AwtKeyEvent__sget_VK_NUMPAD8)) (jr_aput ja1 44:i64 (AwtKeyEvent__sget_VK_NUMPAD9)) (jr_aput ja1 45:i64 (AwtKeyEvent__sget_VK_NUM_LOCK)) (jr_aput ja1 46:i64 (AwtKeyEvent__sget_VK_F1)) (jr_aput ja1 47:i64 (AwtKeyEvent__sget_VK_F2)) (jr_aput ja1 48:i64 (AwtKeyEvent__sget_VK_F3)) (jr_aput ja1 49:i64 (AwtKeyEvent__sget_VK_F4)) (jr_aput ja1 50:i64 (AwtKeyEvent__sget_VK_F5)) (jr_aput ja1 51:i64 (AwtKeyEvent__sget_VK_F6)) (jr_aput ja1 52:i64 (AwtKeyEvent__sget_VK_F7)) (jr_aput ja1 53:i64 (AwtKeyEvent__sget_VK_F8)) (jr_aput ja1 54:i64 (AwtKeyEvent__sget_VK_F9)) (jr_aput ja1 55:i64 (AwtKeyEvent__sget_VK_F10)) (jr_aput ja1 56:i64 (AwtKeyEvent__sget_VK_F11)) (jr_aput ja1 57:i64 (AwtKeyEvent__sget_VK_F12)) (jr_aput ja1 58:i64 (AwtKeyEvent__sget_VK_F13)) (jr_aput ja1 59:i64 (AwtKeyEvent__sget_VK_F14)) (jr_aput ja1 60:i64 (AwtKeyEvent__sget_VK_F15)) (jr_aput ja1 61:i64 (AwtKeyEvent__sget_VK_F16)) (jr_aput ja1 62:i64 (AwtKeyEvent__sget_VK_F17)) (jr_aput ja1 63:i64 (AwtKeyEvent__sget_VK_F18)) (jr_aput ja1 64:i64 (AwtKeyEvent__sget_VK_F19)) (jr_aput ja1 65:i64 (AwtKeyEvent__sget_VK_F20)) (jr_aput ja1 66:i64 (AwtKeyEvent__sget_VK_F21)) (jr_aput ja1 67:i64 (AwtKeyEvent__sget_VK_F22)) (jr_aput ja1 68:i64 (AwtKeyEvent__sget_VK_F23)) (jr_aput ja1 69:i64 (AwtKeyEvent__sget_VK_F24)) (jr_aput ja1 70:i64 (AwtKeyEvent__sget_VK_ACCEPT)) (jr_aput ja1 71:i64 (AwtKeyEvent__sget_VK_ADD)) (jr_aput ja1 72:i64 (AwtKeyEvent__sget_VK_AGAIN)) (jr_aput ja1 73:i64 (AwtKeyEvent__sget_VK_ALL_CANDIDATES)) (jr_aput ja1 74:i64 (AwtKeyEvent__sget_VK_ALPHANUMERIC)) (jr_aput ja1 75:i64 (AwtKeyEvent__sget_VK_ALT)) (jr_aput ja1 76:i64 (AwtKeyEvent__sget_VK_ALT_GRAPH)) (jr_aput ja1 77:i64 (AwtKeyEvent__sget_VK_AMPERSAND)) (jr_aput ja1 78:i64 (AwtKeyEvent__sget_VK_ASTERISK)) (jr_aput ja1 79:i64 (AwtKeyEvent__sget_VK_AT)) (jr_aput ja1 80:i64 (AwtKeyEvent__sget_VK_BACK_QUOTE)) (jr_aput ja1 81:i64 (AwtKeyEvent__sget_VK_BACK_SLASH)) (jr_aput ja1 82:i64 (AwtKeyEvent__sget_VK_BACK_SPACE)) (jr_aput ja1 83:i64 (AwtKeyEvent__sget_VK_BEGIN)) (jr_aput ja1 84:i64 (AwtKeyEvent__sget_VK_BRACELEFT)) (jr_aput ja1 85:i64 (AwtKeyEvent__sget_VK_BRACERIGHT)) (jr_aput ja1 86:i64 (AwtKeyEvent__sget_VK_CANCEL)) (jr_aput ja1 87:i64 (AwtKeyEvent__sget_VK_CAPS_LOCK)) (jr_aput ja1 88:i64 (AwtKeyEvent__sget_VK_CIRCUMFLEX)) (jr_aput ja1 89:i64 (AwtKeyEvent__sget_VK_CLEAR)) (jr_aput ja1 90:i64 (AwtKeyEvent__sget_VK_CLOSE_BRACKET)) (jr_aput ja1 91:i64 (AwtKeyEvent__sget_VK_CODE_INPUT)) (jr_aput ja1 92:i64 (AwtKeyEvent__sget_VK_COLON)) (jr_aput ja1 93:i64 (AwtKeyEvent__sget_VK_COMMA)) (jr_aput ja1 94:i64 (AwtKeyEvent__sget_VK_COMPOSE)) (jr_aput ja1 95:i64 (AwtKeyEvent__sget_VK_CONTEXT_MENU)) (jr_aput ja1 96:i64 (AwtKeyEvent__sget_VK_CONTROL)) (jr_aput ja1 97:i64 (AwtKeyEvent__sget_VK_CONVERT)) (jr_aput ja1 98:i64 (AwtKeyEvent__sget_VK_COPY)) (jr_aput ja1 99:i64 (AwtKeyEvent__sget_VK_CUT)) (jr_aput ja1 100:i64 (AwtKeyEvent__sget_VK_DEAD_ABOVEDOT)) (jr_aput ja1 101:i64 (AwtKeyEvent__sget_VK_DEAD_ABOVERING)) (jr_aput ja1 102:i64 (AwtKeyEvent__sget_VK_DEAD_ACUTE)) (jr_aput ja1 103:i64 (AwtKeyEvent__sget_VK_DEAD_BREVE)) (jr_aput ja1 104:i64 (AwtKeyEvent__sget_VK_DEAD_CARON)) (jr_aput ja1 105:i64 (AwtKeyEvent__sget_VK_DEAD_CEDILLA)) (jr_aput ja1 106:i64 (AwtKeyEvent__sget_VK_DEAD_CIRCUMFLEX)) (jr_aput ja1 107:i64 (AwtKeyEvent__sget_VK_DEAD_DIAERESIS)) (jr_aput ja1 108:i64 (AwtKeyEvent__sget_VK_DEAD_DOUBLEACUTE)) (jr_aput ja1 109:i64 (AwtKeyEvent__sget_VK_DEAD_GRAVE)) (jr_aput ja1 110:i64 (AwtKeyEvent__sget_VK_DEAD_IOTA)) (jr_aput ja1 111:i64 (AwtKeyEvent__sget_VK_DEAD_MACRON)) (jr_aput ja1 112:i64 (AwtKeyEvent__sget_VK_DEAD_OGONEK)) (jr_aput ja1 113:i64 (AwtKeyEvent__sget_VK_DEAD_SEMIVOICED_SOUND)) (jr_aput ja1 114:i64 (AwtKeyEvent__sget_VK_DEAD_TILDE)) (jr_aput ja1 115:i64 (AwtKeyEvent__sget_VK_DEAD_VOICED_SOUND)) (jr_aput ja1 116:i64 (AwtKeyEvent__sget_VK_DECIMAL)) (jr_aput ja1 117:i64 (AwtKeyEvent__sget_VK_DELETE)) (jr_aput ja1 118:i64 (AwtKeyEvent__sget_VK_DIVIDE)) (jr_aput ja1 119:i64 (AwtKeyEvent__sget_VK_DOLLAR)) (jr_aput ja1 120:i64 (AwtKeyEvent__sget_VK_DOWN)) (jr_aput ja1 121:i64 (AwtKeyEvent__sget_VK_END)) (jr_aput ja1 122:i64 (AwtKeyEvent__sget_VK_ENTER)) (jr_aput ja1 123:i64 (AwtKeyEvent__sget_VK_EQUALS)) (jr_aput ja1 124:i64 (AwtKeyEvent__sget_VK_ESCAPE)) (jr_aput ja1 125:i64 (AwtKeyEvent__sget_VK_EURO_SIGN)) (jr_aput ja1 126:i64 (AwtKeyEvent__sget_VK_EXCLAMATION_MARK)) (jr_aput ja1 127:i64 (AwtKeyEvent__sget_VK_FINAL)) (jr_aput ja1 128:i64 (AwtKeyEvent__sget_VK_FIND)) (jr_aput ja1 129:i64 (AwtKeyEvent__sget_VK_FULL_WIDTH)) (jr_aput ja1 130:i64 (AwtKeyEvent__sget_VK_GREATER)) (jr_aput ja1 131:i64 (AwtKeyEvent__sget_VK_HALF_WIDTH)) (jr_aput ja1 132:i64 (AwtKeyEvent__sget_VK_HELP)) (jr_aput ja1 133:i64 (AwtKeyEvent__sget_VK_HIRAGANA)) (jr_aput ja1 134:i64 (AwtKeyEvent__sget_VK_HOME)) (jr_aput ja1 135:i64 (AwtKeyEvent__sget_VK_INPUT_METHOD_ON_OFF)) (jr_aput ja1 136:i64 (AwtKeyEvent__sget_VK_INSERT)) (jr_aput ja1 137:i64 (AwtKeyEvent__sget_VK_INVERTED_EXCLAMATION_MARK)) (jr_aput ja1 138:i64 (AwtKeyEvent__sget_VK_JAPANESE_HIRAGANA)) (jr_aput ja1 139:i64 (AwtKeyEvent__sget_VK_JAPANESE_KATAKANA)) (jr_aput ja1 140:i64 (AwtKeyEvent__sget_VK_JAPANESE_ROMAN)) (jr_aput ja1 141:i64 (AwtKeyEvent__sget_VK_KANA)) (jr_aput ja1 142:i64 (AwtKeyEvent__sget_VK_KANA_LOCK)) (jr_aput ja1 143:i64 (AwtKeyEvent__sget_VK_KANJI)) (jr_aput ja1 144:i64 (AwtKeyEvent__sget_VK_KATAKANA)) (jr_aput ja1 145:i64 (AwtKeyEvent__sget_VK_KP_DOWN)) (jr_aput ja1 146:i64 (AwtKeyEvent__sget_VK_KP_LEFT)) (jr_aput ja1 147:i64 (AwtKeyEvent__sget_VK_KP_RIGHT)) (jr_aput ja1 148:i64 (AwtKeyEvent__sget_VK_KP_UP)) (jr_aput ja1 149:i64 (AwtKeyEvent__sget_VK_LEFT)) (jr_aput ja1 150:i64 (AwtKeyEvent__sget_VK_LEFT_PARENTHESIS)) (jr_aput ja1 151:i64 (AwtKeyEvent__sget_VK_LESS)) (jr_aput ja1 152:i64 (AwtKeyEvent__sget_VK_META)) (jr_aput ja1 153:i64 (AwtKeyEvent__sget_VK_MINUS)) (jr_aput ja1 154:i64 (AwtKeyEvent__sget_VK_MODECHANGE)) (jr_aput ja1 155:i64 (AwtKeyEvent__sget_VK_MULTIPLY)) (jr_aput ja1 156:i64 (AwtKeyEvent__sget_VK_NONCONVERT)) (jr_aput ja1 157:i64 (AwtKeyEvent__sget_VK_NUMBER_SIGN)) (jr_aput ja1 158:i64 (AwtKeyEvent__sget_VK_OPEN_BRACKET)) (jr_aput ja1 159:i64 (AwtKeyEvent__sget_VK_PAGE_DOWN)) (jr_aput ja1 160:i64 (AwtKeyEvent__sget_VK_PAGE_UP)) (jr_aput ja1 161:i64 (AwtKeyEvent__sget_VK_PASTE)) (jr_aput ja1 162:i64 (AwtKeyEvent__sget_VK_PAUSE)) (jr_aput ja1 163:i64 (AwtKeyEvent__sget_VK_PERIOD)) (jr_aput ja1 164:i64 (AwtKeyEvent__sget_VK_PLUS)) (jr_aput ja1 165:i64 (AwtKeyEvent__sget_VK_PREVIOUS_CANDIDATE)) (jr_aput ja1 166:i64 (AwtKeyEvent__sget_VK_PRINTSCREEN)) (jr_aput ja1 167:i64 (AwtKeyEvent__sget_VK_PROPS)) (jr_aput ja1 168:i64 (AwtKeyEvent__sget_VK_QUOTE)) (jr_aput ja1 169:i64 (AwtKeyEvent__sget_VK_QUOTEDBL)) (jr_aput ja1 170:i64 (AwtKeyEvent__sget_VK_RIGHT)) (jr_aput ja1 171:i64 (AwtKeyEvent__sget_VK_RIGHT_PARENTHESIS)) (jr_aput ja1 172:i64 (AwtKeyEvent__sget_VK_SCROLL_LOCK)) (jr_aput ja1 173:i64 (AwtKeyEvent__sget_VK_SEMICOLON)) (jr_aput ja1 174:i64 (AwtKeyEvent__sget_VK_SEPARATER)) (jr_aput ja1 175:i64 (AwtKeyEvent__sget_VK_SEPARATOR)) (jr_aput ja1 176:i64 (AwtKeyEvent__sget_VK_SHIFT)) (jr_aput ja1 177:i64 (AwtKeyEvent__sget_VK_SLASH)) (jr_aput ja1 178:i64 (AwtKeyEvent__sget_VK_SPACE)) (jr_aput ja1 179:i64 (AwtKeyEvent__sget_VK_STOP)) (jr_aput ja1 180:i64 (AwtKeyEvent__sget_VK_SUBTRACT)) (jr_aput ja1 181:i64 (AwtKeyEvent__sget_VK_TAB)) (jr_aput ja1 182:i64 (AwtKeyEvent__sget_VK_UNDEFINED)) (jr_aput ja1 183:i64 (AwtKeyEvent__sget_VK_UNDERSCORE)) (jr_aput ja1 184:i64 (AwtKeyEvent__sget_VK_UNDO)) (jr_aput ja1 185:i64 (AwtKeyEvent__sget_VK_UP)) (jr_aput ja1 186:i64 (AwtKeyEvent__sget_VK_WINDOWS)) ja1)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_STATIC_BLOCK : i64 = (jr_str "Static Block")
    loop ()
        local l_index : i64 = 0:i64
        local jfirst_N72130 : bool = true
        loop ()
            if (not (deref jfirst_N72130))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N72130 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (KeySingletonFactory__uget_keyArray 0:i64))))))
                break;
            local l_keyAsString : i64 = (AwtKeyEvent__s_getKeyText_1__hO (jr_aget (KeySingletonFactory__uget_keyArray 0:i64) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_put_2__hSO (KeySingletonFactory__sget_keyStringHashtable) (deref l_keyAsString) (jr_aget (KeySingletonFactory__uget_keyArray 0:i64) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSSSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) (jr_str "KeySingleFactory") (deref l_STATIC_BLOCK) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig KeySingletonFactory__initFields i64 -> i64
fn KeySingletonFactory__initFields (this)
    returning i64
    let this = (jI this)
    (KeySingletonFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig KeySingletonFactory__init_0 i64 -> i64
fn KeySingletonFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (KeySingletonFactory__initFields this)
    return 0:i64
# jsig KeySingletonFactory__new_0 -> i64
fn KeySingletonFactory__new_0 ()
    returning i64
    (KeySingletonFactory__clinit)
    local this : i64 = (jnew (deref jcid_KeySingletonFactory) (deref jsize_KeySingletonFactory))
    (KeySingletonFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig KeySingletonFactory__s_getHashtable_0 -> i64
fn KeySingletonFactory__s_getHashtable_0 ()
    returning i64
    (KeySingletonFactory__clinit)
    return (KeySingletonFactory__sget_keyStringHashtable)
# jsig KeySingletonFactory__s_getInstance_1__pI i64 -> i64
fn KeySingletonFactory__s_getInstance_1__pI (p_index)
    returning i64
    let p_index = (jI p_index)
    (KeySingletonFactory__clinit)
    local l_index : i64 = p_index
    return (Integer__s_valueOf_1__hI (deref l_index))
# jsig KeySingletonFactory__s_getArray_0 -> i64
fn KeySingletonFactory__s_getArray_0 ()
    returning i64
    (KeySingletonFactory__clinit)
    return (KeySingletonFactory__sget_keyArray)

