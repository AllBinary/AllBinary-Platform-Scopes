#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jclass TrueTypeFontUtilBase extends Object
# jfield TrueTypeFontUtilBase shortPattern patternAsBytes pattern charArray _characterWidth characterArray size lastCapIndex currentFont scale CELLS_PER_ROW fontSize baseCharWidth cellSize textureSize actualCellsPerRow
global TrueTypeFontUtilBase__sinit = 0:i64
# jsig TrueTypeFontUtilBase__clinit -> i64
fn TrueTypeFontUtilBase__clinit ()
    returning i64
    if ((deref TrueTypeFontUtilBase__sinit) != 0:i64)
        return 0:i64
    TrueTypeFontUtilBase__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TrueTypeFontUtilBase__initFields i64 -> i64
fn TrueTypeFontUtilBase__initFields (this)
    returning i64
    let this = (jI this)
    (TrueTypeFontUtilBase__uset_patternAsBytes this (do (let ja1 = (jr_newArray 132:i64)) (jr_aput ja1 0:i64 32:i64) (jr_aput ja1 1:i64 48:i64) (jr_aput ja1 2:i64 49:i64) (jr_aput ja1 3:i64 50:i64) (jr_aput ja1 4:i64 51:i64) (jr_aput ja1 5:i64 52:i64) (jr_aput ja1 6:i64 53:i64) (jr_aput ja1 7:i64 54:i64) (jr_aput ja1 8:i64 55:i64) (jr_aput ja1 9:i64 56:i64) (jr_aput ja1 10:i64 57:i64) (jr_aput ja1 11:i64 65:i64) (jr_aput ja1 12:i64 66:i64) (jr_aput ja1 13:i64 32:i64) (jr_aput ja1 14:i64 32:i64) (jr_aput ja1 15:i64 32:i64) (jr_aput ja1 16:i64 67:i64) (jr_aput ja1 17:i64 68:i64) (jr_aput ja1 18:i64 69:i64) (jr_aput ja1 19:i64 70:i64) (jr_aput ja1 20:i64 71:i64) (jr_aput ja1 21:i64 72:i64) (jr_aput ja1 22:i64 73:i64) (jr_aput ja1 23:i64 74:i64) (jr_aput ja1 24:i64 75:i64) (jr_aput ja1 25:i64 76:i64) (jr_aput ja1 26:i64 77:i64) (jr_aput ja1 27:i64 78:i64) (jr_aput ja1 28:i64 79:i64) (jr_aput ja1 29:i64 32:i64) (jr_aput ja1 30:i64 32:i64) (jr_aput ja1 31:i64 32:i64) (jr_aput ja1 32:i64 80:i64) (jr_aput ja1 33:i64 81:i64) (jr_aput ja1 34:i64 82:i64) (jr_aput ja1 35:i64 83:i64) (jr_aput ja1 36:i64 84:i64) (jr_aput ja1 37:i64 85:i64) (jr_aput ja1 38:i64 86:i64) (jr_aput ja1 39:i64 87:i64) (jr_aput ja1 40:i64 88:i64) (jr_aput ja1 41:i64 89:i64) (jr_aput ja1 42:i64 90:i64) (jr_aput ja1 43:i64 97:i64) (jr_aput ja1 44:i64 98:i64) (jr_aput ja1 45:i64 32:i64) (jr_aput ja1 46:i64 32:i64) (jr_aput ja1 47:i64 32:i64) (jr_aput ja1 48:i64 99:i64) (jr_aput ja1 49:i64 100:i64) (jr_aput ja1 50:i64 101:i64) (jr_aput ja1 51:i64 102:i64) (jr_aput ja1 52:i64 103:i64) (jr_aput ja1 53:i64 104:i64) (jr_aput ja1 54:i64 105:i64) (jr_aput ja1 55:i64 106:i64) (jr_aput ja1 56:i64 107:i64) (jr_aput ja1 57:i64 108:i64) (jr_aput ja1 58:i64 109:i64) (jr_aput ja1 59:i64 110:i64) (jr_aput ja1 60:i64 111:i64) (jr_aput ja1 61:i64 32:i64) (jr_aput ja1 62:i64 32:i64) (jr_aput ja1 63:i64 32:i64) (jr_aput ja1 64:i64 112:i64) (jr_aput ja1 65:i64 113:i64) (jr_aput ja1 66:i64 114:i64) (jr_aput ja1 67:i64 115:i64) (jr_aput ja1 68:i64 116:i64) (jr_aput ja1 69:i64 117:i64) (jr_aput ja1 70:i64 118:i64) (jr_aput ja1 71:i64 119:i64) (jr_aput ja1 72:i64 120:i64) (jr_aput ja1 73:i64 121:i64) (jr_aput ja1 74:i64 122:i64) (jr_aput ja1 75:i64 46:i64) (jr_aput ja1 76:i64 63:i64) (jr_aput ja1 77:i64 32:i64) (jr_aput ja1 78:i64 32:i64) (jr_aput ja1 79:i64 32:i64) (jr_aput ja1 80:i64 33:i64) (jr_aput ja1 81:i64 36:i64) (jr_aput ja1 82:i64 37:i64) (jr_aput ja1 83:i64 96:i64) (jr_aput ja1 84:i64 (jr_i8 -62:i64)) (jr_aput ja1 85:i64 (jr_i8 -84:i64)) (jr_aput ja1 86:i64 (jr_i8 -62:i64)) (jr_aput ja1 87:i64 (jr_i8 -84:i64)) (jr_aput ja1 88:i64 34:i64) (jr_aput ja1 89:i64 (jr_i8 -62:i64)) (jr_aput ja1 90:i64 (jr_i8 -93:i64)) (jr_aput ja1 91:i64 (jr_i8 -62:i64)) (jr_aput ja1 92:i64 (jr_i8 -93:i64)) (jr_aput ja1 93:i64 94:i64) (jr_aput ja1 94:i64 38:i64) (jr_aput ja1 95:i64 42:i64) (jr_aput ja1 96:i64 40:i64) (jr_aput ja1 97:i64 32:i64) (jr_aput ja1 98:i64 32:i64) (jr_aput ja1 99:i64 32:i64) (jr_aput ja1 100:i64 41:i64) (jr_aput ja1 101:i64 95:i64) (jr_aput ja1 102:i64 43:i64) (jr_aput ja1 103:i64 45:i64) (jr_aput ja1 104:i64 61:i64) (jr_aput ja1 105:i64 91:i64) (jr_aput ja1 106:i64 93:i64) (jr_aput ja1 107:i64 123:i64) (jr_aput ja1 108:i64 125:i64) (jr_aput ja1 109:i64 59:i64) (jr_aput ja1 110:i64 39:i64) (jr_aput ja1 111:i64 35:i64) (jr_aput ja1 112:i64 58:i64) (jr_aput ja1 113:i64 32:i64) (jr_aput ja1 114:i64 32:i64) (jr_aput ja1 115:i64 32:i64) (jr_aput ja1 116:i64 64:i64) (jr_aput ja1 117:i64 126:i64) (jr_aput ja1 118:i64 44:i64) (jr_aput ja1 119:i64 47:i64) (jr_aput ja1 120:i64 60:i64) (jr_aput ja1 121:i64 62:i64) (jr_aput ja1 122:i64 92:i64) (jr_aput ja1 123:i64 124:i64) (jr_aput ja1 124:i64 (jr_i8 -62:i64)) (jr_aput ja1 125:i64 (jr_i8 -82:i64)) (jr_aput ja1 126:i64 (jr_i8 -62:i64)) (jr_aput ja1 127:i64 (jr_i8 -82:i64)) (jr_aput ja1 128:i64 (jr_i8 -62:i64)) (jr_aput ja1 129:i64 (jr_i8 -87:i64)) (jr_aput ja1 130:i64 (jr_i8 -62:i64)) (jr_aput ja1 131:i64 (jr_i8 -87:i64)) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrueTypeFontUtilBase__uset_pattern this (jr_newString1 (TrueTypeFontUtilBase__uget_patternAsBytes this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrueTypeFontUtilBase__uset_charArray this (do (let ja2 = (jr_newArray 255:i64)) (jr_aput ja2 0:i64 0:i64) (jr_aput ja2 1:i64 0:i64) (jr_aput ja2 2:i64 0:i64) (jr_aput ja2 3:i64 0:i64) (jr_aput ja2 4:i64 0:i64) (jr_aput ja2 5:i64 0:i64) (jr_aput ja2 6:i64 0:i64) (jr_aput ja2 7:i64 0:i64) (jr_aput ja2 8:i64 0:i64) (jr_aput ja2 9:i64 0:i64) (jr_aput ja2 10:i64 0:i64) (jr_aput ja2 11:i64 0:i64) (jr_aput ja2 12:i64 0:i64) (jr_aput ja2 13:i64 0:i64) (jr_aput ja2 14:i64 0:i64) (jr_aput ja2 15:i64 0:i64) (jr_aput ja2 16:i64 0:i64) (jr_aput ja2 17:i64 0:i64) (jr_aput ja2 18:i64 0:i64) (jr_aput ja2 19:i64 0:i64) (jr_aput ja2 20:i64 0:i64) (jr_aput ja2 21:i64 0:i64) (jr_aput ja2 22:i64 0:i64) (jr_aput ja2 23:i64 0:i64) (jr_aput ja2 24:i64 0:i64) (jr_aput ja2 25:i64 0:i64) (jr_aput ja2 26:i64 0:i64) (jr_aput ja2 27:i64 0:i64) (jr_aput ja2 28:i64 0:i64) (jr_aput ja2 29:i64 0:i64) (jr_aput ja2 30:i64 0:i64) (jr_aput ja2 31:i64 0:i64) (jr_aput ja2 32:i64 111:i64) (jr_aput ja2 33:i64 80:i64) (jr_aput ja2 34:i64 86:i64) (jr_aput ja2 35:i64 107:i64) (jr_aput ja2 36:i64 81:i64) (jr_aput ja2 37:i64 82:i64) (jr_aput ja2 38:i64 90:i64) (jr_aput ja2 39:i64 106:i64) (jr_aput ja2 40:i64 92:i64) (jr_aput ja2 41:i64 96:i64) (jr_aput ja2 42:i64 91:i64) (jr_aput ja2 43:i64 98:i64) (jr_aput ja2 44:i64 114:i64) (jr_aput ja2 45:i64 99:i64) (jr_aput ja2 46:i64 75:i64) (jr_aput ja2 47:i64 115:i64) (jr_aput ja2 48:i64 1:i64) (jr_aput ja2 49:i64 2:i64) (jr_aput ja2 50:i64 3:i64) (jr_aput ja2 51:i64 4:i64) (jr_aput ja2 52:i64 5:i64) (jr_aput ja2 53:i64 6:i64) (jr_aput ja2 54:i64 7:i64) (jr_aput ja2 55:i64 8:i64) (jr_aput ja2 56:i64 9:i64) (jr_aput ja2 57:i64 10:i64) (jr_aput ja2 58:i64 108:i64) (jr_aput ja2 59:i64 105:i64) (jr_aput ja2 60:i64 116:i64) (jr_aput ja2 61:i64 100:i64) (jr_aput ja2 62:i64 117:i64) (jr_aput ja2 63:i64 76:i64) (jr_aput ja2 64:i64 112:i64) (jr_aput ja2 65:i64 11:i64) (jr_aput ja2 66:i64 12:i64) (jr_aput ja2 67:i64 16:i64) (jr_aput ja2 68:i64 17:i64) (jr_aput ja2 69:i64 18:i64) (jr_aput ja2 70:i64 19:i64) (jr_aput ja2 71:i64 20:i64) (jr_aput ja2 72:i64 21:i64) (jr_aput ja2 73:i64 22:i64) (jr_aput ja2 74:i64 23:i64) (jr_aput ja2 75:i64 24:i64) (jr_aput ja2 76:i64 25:i64) (jr_aput ja2 77:i64 26:i64) (jr_aput ja2 78:i64 27:i64) (jr_aput ja2 79:i64 28:i64) (jr_aput ja2 80:i64 32:i64) (jr_aput ja2 81:i64 33:i64) (jr_aput ja2 82:i64 34:i64) (jr_aput ja2 83:i64 35:i64) (jr_aput ja2 84:i64 36:i64) (jr_aput ja2 85:i64 37:i64) (jr_aput ja2 86:i64 38:i64) (jr_aput ja2 87:i64 39:i64) (jr_aput ja2 88:i64 40:i64) (jr_aput ja2 89:i64 41:i64) (jr_aput ja2 90:i64 42:i64) (jr_aput ja2 91:i64 101:i64) (jr_aput ja2 92:i64 118:i64) (jr_aput ja2 93:i64 102:i64) (jr_aput ja2 94:i64 89:i64) (jr_aput ja2 95:i64 97:i64) (jr_aput ja2 96:i64 83:i64) (jr_aput ja2 97:i64 43:i64) (jr_aput ja2 98:i64 44:i64) (jr_aput ja2 99:i64 48:i64) (jr_aput ja2 100:i64 49:i64) (jr_aput ja2 101:i64 50:i64) (jr_aput ja2 102:i64 51:i64) (jr_aput ja2 103:i64 52:i64) (jr_aput ja2 104:i64 53:i64) (jr_aput ja2 105:i64 54:i64) (jr_aput ja2 106:i64 55:i64) (jr_aput ja2 107:i64 56:i64) (jr_aput ja2 108:i64 57:i64) (jr_aput ja2 109:i64 58:i64) (jr_aput ja2 110:i64 59:i64) (jr_aput ja2 111:i64 60:i64) (jr_aput ja2 112:i64 64:i64) (jr_aput ja2 113:i64 65:i64) (jr_aput ja2 114:i64 66:i64) (jr_aput ja2 115:i64 67:i64) (jr_aput ja2 116:i64 68:i64) (jr_aput ja2 117:i64 69:i64) (jr_aput ja2 118:i64 70:i64) (jr_aput ja2 119:i64 71:i64) (jr_aput ja2 120:i64 72:i64) (jr_aput ja2 121:i64 73:i64) (jr_aput ja2 122:i64 74:i64) (jr_aput ja2 123:i64 103:i64) (jr_aput ja2 124:i64 119:i64) (jr_aput ja2 125:i64 104:i64) (jr_aput ja2 126:i64 113:i64) (jr_aput ja2 127:i64 0:i64) (jr_aput ja2 128:i64 0:i64) (jr_aput ja2 129:i64 0:i64) (jr_aput ja2 130:i64 0:i64) (jr_aput ja2 131:i64 0:i64) (jr_aput ja2 132:i64 0:i64) (jr_aput ja2 133:i64 0:i64) (jr_aput ja2 134:i64 0:i64) (jr_aput ja2 135:i64 0:i64) (jr_aput ja2 136:i64 0:i64) (jr_aput ja2 137:i64 0:i64) (jr_aput ja2 138:i64 0:i64) (jr_aput ja2 139:i64 0:i64) (jr_aput ja2 140:i64 0:i64) (jr_aput ja2 141:i64 0:i64) (jr_aput ja2 142:i64 0:i64) (jr_aput ja2 143:i64 0:i64) (jr_aput ja2 144:i64 0:i64) (jr_aput ja2 145:i64 0:i64) (jr_aput ja2 146:i64 0:i64) (jr_aput ja2 147:i64 0:i64) (jr_aput ja2 148:i64 0:i64) (jr_aput ja2 149:i64 0:i64) (jr_aput ja2 150:i64 0:i64) (jr_aput ja2 151:i64 0:i64) (jr_aput ja2 152:i64 0:i64) (jr_aput ja2 153:i64 0:i64) (jr_aput ja2 154:i64 0:i64) (jr_aput ja2 155:i64 0:i64) (jr_aput ja2 156:i64 0:i64) (jr_aput ja2 157:i64 0:i64) (jr_aput ja2 158:i64 0:i64) (jr_aput ja2 159:i64 0:i64) (jr_aput ja2 160:i64 0:i64) (jr_aput ja2 161:i64 0:i64) (jr_aput ja2 162:i64 0:i64) (jr_aput ja2 163:i64 88:i64) (jr_aput ja2 164:i64 0:i64) (jr_aput ja2 165:i64 0:i64) (jr_aput ja2 166:i64 0:i64) (jr_aput ja2 167:i64 0:i64) (jr_aput ja2 168:i64 0:i64) (jr_aput ja2 169:i64 123:i64) (jr_aput ja2 170:i64 0:i64) (jr_aput ja2 171:i64 0:i64) (jr_aput ja2 172:i64 85:i64) (jr_aput ja2 173:i64 0:i64) (jr_aput ja2 174:i64 121:i64) (jr_aput ja2 175:i64 0:i64) (jr_aput ja2 176:i64 0:i64) (jr_aput ja2 177:i64 0:i64) (jr_aput ja2 178:i64 0:i64) (jr_aput ja2 179:i64 0:i64) (jr_aput ja2 180:i64 0:i64) (jr_aput ja2 181:i64 0:i64) (jr_aput ja2 182:i64 0:i64) (jr_aput ja2 183:i64 0:i64) (jr_aput ja2 184:i64 0:i64) (jr_aput ja2 185:i64 0:i64) (jr_aput ja2 186:i64 0:i64) (jr_aput ja2 187:i64 0:i64) (jr_aput ja2 188:i64 0:i64) (jr_aput ja2 189:i64 0:i64) (jr_aput ja2 190:i64 0:i64) (jr_aput ja2 191:i64 0:i64) (jr_aput ja2 192:i64 0:i64) (jr_aput ja2 193:i64 0:i64) (jr_aput ja2 194:i64 0:i64) (jr_aput ja2 195:i64 0:i64) (jr_aput ja2 196:i64 0:i64) (jr_aput ja2 197:i64 0:i64) (jr_aput ja2 198:i64 0:i64) (jr_aput ja2 199:i64 0:i64) (jr_aput ja2 200:i64 0:i64) (jr_aput ja2 201:i64 0:i64) (jr_aput ja2 202:i64 0:i64) (jr_aput ja2 203:i64 0:i64) (jr_aput ja2 204:i64 0:i64) (jr_aput ja2 205:i64 0:i64) (jr_aput ja2 206:i64 0:i64) (jr_aput ja2 207:i64 0:i64) (jr_aput ja2 208:i64 0:i64) (jr_aput ja2 209:i64 0:i64) (jr_aput ja2 210:i64 0:i64) (jr_aput ja2 211:i64 0:i64) (jr_aput ja2 212:i64 0:i64) (jr_aput ja2 213:i64 0:i64) (jr_aput ja2 214:i64 0:i64) (jr_aput ja2 215:i64 0:i64) (jr_aput ja2 216:i64 0:i64) (jr_aput ja2 217:i64 0:i64) (jr_aput ja2 218:i64 0:i64) (jr_aput ja2 219:i64 0:i64) (jr_aput ja2 220:i64 0:i64) (jr_aput ja2 221:i64 0:i64) (jr_aput ja2 222:i64 0:i64) (jr_aput ja2 223:i64 0:i64) (jr_aput ja2 224:i64 0:i64) (jr_aput ja2 225:i64 0:i64) (jr_aput ja2 226:i64 0:i64) (jr_aput ja2 227:i64 0:i64) (jr_aput ja2 228:i64 0:i64) (jr_aput ja2 229:i64 0:i64) (jr_aput ja2 230:i64 0:i64) (jr_aput ja2 231:i64 0:i64) (jr_aput ja2 232:i64 0:i64) (jr_aput ja2 233:i64 0:i64) (jr_aput ja2 234:i64 0:i64) (jr_aput ja2 235:i64 0:i64) (jr_aput ja2 236:i64 0:i64) (jr_aput ja2 237:i64 0:i64) (jr_aput ja2 238:i64 0:i64) (jr_aput ja2 239:i64 0:i64) (jr_aput ja2 240:i64 0:i64) (jr_aput ja2 241:i64 0:i64) (jr_aput ja2 242:i64 0:i64) (jr_aput ja2 243:i64 0:i64) (jr_aput ja2 244:i64 0:i64) (jr_aput ja2 245:i64 0:i64) (jr_aput ja2 246:i64 0:i64) (jr_aput ja2 247:i64 0:i64) (jr_aput ja2 248:i64 0:i64) (jr_aput ja2 249:i64 0:i64) (jr_aput ja2 250:i64 0:i64) (jr_aput ja2 251:i64 0:i64) (jr_aput ja2 252:i64 0:i64) (jr_aput ja2 253:i64 0:i64) (jr_aput ja2 254:i64 0:i64) ja2))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrueTypeFontUtilBase__uset__characterWidth this (jr_newArray (jm_length_0 (TrueTypeFontUtilBase__uget_pattern this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrueTypeFontUtilBase__uset_characterArray this (jr_newArray 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrueTypeFontUtilBase__uset_size this (jm_length_0 (TrueTypeFontUtilBase__uget_pattern this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrueTypeFontUtilBase__uset_lastCapIndex this (String__m_indexOfChar_1 (TrueTypeFontUtilBase__uget_pattern this) 90:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrueTypeFontUtilBase__uset_currentFont this (Font__s_getDefaultFont_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TrueTypeFontUtilBase__init_1 i64 i64 -> i64
fn TrueTypeFontUtilBase__init_1 (this p_scale)
    returning i64
    let this = (jI this)
    let p_scale = (jI p_scale)
    local l_scale : i64 = p_scale
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrueTypeFontUtilBase__initFields this)
    local l_shortPattern : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (AvianUtil__s_isAvian_0))
        local l_shortPatterAsByteArray : i64 = (do (let ja1 = (jr_newArray 111:i64)) (jr_aput ja1 0:i64 32:i64) (jr_aput ja1 1:i64 48:i64) (jr_aput ja1 2:i64 49:i64) (jr_aput ja1 3:i64 50:i64) (jr_aput ja1 4:i64 51:i64) (jr_aput ja1 5:i64 52:i64) (jr_aput ja1 6:i64 53:i64) (jr_aput ja1 7:i64 54:i64) (jr_aput ja1 8:i64 55:i64) (jr_aput ja1 9:i64 56:i64) (jr_aput ja1 10:i64 57:i64) (jr_aput ja1 11:i64 65:i64) (jr_aput ja1 12:i64 66:i64) (jr_aput ja1 13:i64 67:i64) (jr_aput ja1 14:i64 68:i64) (jr_aput ja1 15:i64 69:i64) (jr_aput ja1 16:i64 70:i64) (jr_aput ja1 17:i64 71:i64) (jr_aput ja1 18:i64 72:i64) (jr_aput ja1 19:i64 73:i64) (jr_aput ja1 20:i64 74:i64) (jr_aput ja1 21:i64 75:i64) (jr_aput ja1 22:i64 76:i64) (jr_aput ja1 23:i64 77:i64) (jr_aput ja1 24:i64 78:i64) (jr_aput ja1 25:i64 79:i64) (jr_aput ja1 26:i64 80:i64) (jr_aput ja1 27:i64 81:i64) (jr_aput ja1 28:i64 82:i64) (jr_aput ja1 29:i64 83:i64) (jr_aput ja1 30:i64 84:i64) (jr_aput ja1 31:i64 85:i64) (jr_aput ja1 32:i64 86:i64) (jr_aput ja1 33:i64 87:i64) (jr_aput ja1 34:i64 88:i64) (jr_aput ja1 35:i64 89:i64) (jr_aput ja1 36:i64 90:i64) (jr_aput ja1 37:i64 97:i64) (jr_aput ja1 38:i64 98:i64) (jr_aput ja1 39:i64 99:i64) (jr_aput ja1 40:i64 100:i64) (jr_aput ja1 41:i64 101:i64) (jr_aput ja1 42:i64 102:i64) (jr_aput ja1 43:i64 103:i64) (jr_aput ja1 44:i64 104:i64) (jr_aput ja1 45:i64 105:i64) (jr_aput ja1 46:i64 106:i64) (jr_aput ja1 47:i64 107:i64) (jr_aput ja1 48:i64 108:i64) (jr_aput ja1 49:i64 109:i64) (jr_aput ja1 50:i64 110:i64) (jr_aput ja1 51:i64 111:i64) (jr_aput ja1 52:i64 112:i64) (jr_aput ja1 53:i64 113:i64) (jr_aput ja1 54:i64 114:i64) (jr_aput ja1 55:i64 115:i64) (jr_aput ja1 56:i64 116:i64) (jr_aput ja1 57:i64 117:i64) (jr_aput ja1 58:i64 118:i64) (jr_aput ja1 59:i64 119:i64) (jr_aput ja1 60:i64 120:i64) (jr_aput ja1 61:i64 121:i64) (jr_aput ja1 62:i64 122:i64) (jr_aput ja1 63:i64 46:i64) (jr_aput ja1 64:i64 63:i64) (jr_aput ja1 65:i64 33:i64) (jr_aput ja1 66:i64 36:i64) (jr_aput ja1 67:i64 37:i64) (jr_aput ja1 68:i64 96:i64) (jr_aput ja1 69:i64 (jr_i8 -62:i64)) (jr_aput ja1 70:i64 (jr_i8 -84:i64)) (jr_aput ja1 71:i64 (jr_i8 -62:i64)) (jr_aput ja1 72:i64 (jr_i8 -84:i64)) (jr_aput ja1 73:i64 34:i64) (jr_aput ja1 74:i64 (jr_i8 -62:i64)) (jr_aput ja1 75:i64 (jr_i8 -93:i64)) (jr_aput ja1 76:i64 (jr_i8 -62:i64)) (jr_aput ja1 77:i64 (jr_i8 -93:i64)) (jr_aput ja1 78:i64 94:i64) (jr_aput ja1 79:i64 38:i64) (jr_aput ja1 80:i64 42:i64) (jr_aput ja1 81:i64 40:i64) (jr_aput ja1 82:i64 41:i64) (jr_aput ja1 83:i64 95:i64) (jr_aput ja1 84:i64 43:i64) (jr_aput ja1 85:i64 45:i64) (jr_aput ja1 86:i64 61:i64) (jr_aput ja1 87:i64 91:i64) (jr_aput ja1 88:i64 93:i64) (jr_aput ja1 89:i64 123:i64) (jr_aput ja1 90:i64 125:i64) (jr_aput ja1 91:i64 59:i64) (jr_aput ja1 92:i64 39:i64) (jr_aput ja1 93:i64 35:i64) (jr_aput ja1 94:i64 58:i64) (jr_aput ja1 95:i64 64:i64) (jr_aput ja1 96:i64 126:i64) (jr_aput ja1 97:i64 44:i64) (jr_aput ja1 98:i64 47:i64) (jr_aput ja1 99:i64 60:i64) (jr_aput ja1 100:i64 62:i64) (jr_aput ja1 101:i64 92:i64) (jr_aput ja1 102:i64 124:i64) (jr_aput ja1 103:i64 (jr_i8 -62:i64)) (jr_aput ja1 104:i64 (jr_i8 -82:i64)) (jr_aput ja1 105:i64 (jr_i8 -62:i64)) (jr_aput ja1 106:i64 (jr_i8 -82:i64)) (jr_aput ja1 107:i64 (jr_i8 -62:i64)) (jr_aput ja1 108:i64 (jr_i8 -87:i64)) (jr_aput ja1 109:i64 (jr_i8 -62:i64)) (jr_aput ja1 110:i64 (jr_i8 -87:i64)) ja1)
        l_shortPattern = (jr_newString1 (deref l_shortPatterAsByteArray))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_shortPatterAsByteArray : i64 = (do (let ja2 = (jr_newArray 103:i64)) (jr_aput ja2 0:i64 32:i64) (jr_aput ja2 1:i64 48:i64) (jr_aput ja2 2:i64 49:i64) (jr_aput ja2 3:i64 50:i64) (jr_aput ja2 4:i64 51:i64) (jr_aput ja2 5:i64 52:i64) (jr_aput ja2 6:i64 53:i64) (jr_aput ja2 7:i64 54:i64) (jr_aput ja2 8:i64 55:i64) (jr_aput ja2 9:i64 56:i64) (jr_aput ja2 10:i64 57:i64) (jr_aput ja2 11:i64 65:i64) (jr_aput ja2 12:i64 66:i64) (jr_aput ja2 13:i64 67:i64) (jr_aput ja2 14:i64 68:i64) (jr_aput ja2 15:i64 69:i64) (jr_aput ja2 16:i64 70:i64) (jr_aput ja2 17:i64 71:i64) (jr_aput ja2 18:i64 72:i64) (jr_aput ja2 19:i64 73:i64) (jr_aput ja2 20:i64 74:i64) (jr_aput ja2 21:i64 75:i64) (jr_aput ja2 22:i64 76:i64) (jr_aput ja2 23:i64 77:i64) (jr_aput ja2 24:i64 78:i64) (jr_aput ja2 25:i64 79:i64) (jr_aput ja2 26:i64 80:i64) (jr_aput ja2 27:i64 81:i64) (jr_aput ja2 28:i64 82:i64) (jr_aput ja2 29:i64 83:i64) (jr_aput ja2 30:i64 84:i64) (jr_aput ja2 31:i64 85:i64) (jr_aput ja2 32:i64 86:i64) (jr_aput ja2 33:i64 87:i64) (jr_aput ja2 34:i64 88:i64) (jr_aput ja2 35:i64 89:i64) (jr_aput ja2 36:i64 90:i64) (jr_aput ja2 37:i64 97:i64) (jr_aput ja2 38:i64 98:i64) (jr_aput ja2 39:i64 99:i64) (jr_aput ja2 40:i64 100:i64) (jr_aput ja2 41:i64 101:i64) (jr_aput ja2 42:i64 102:i64) (jr_aput ja2 43:i64 103:i64) (jr_aput ja2 44:i64 104:i64) (jr_aput ja2 45:i64 105:i64) (jr_aput ja2 46:i64 106:i64) (jr_aput ja2 47:i64 107:i64) (jr_aput ja2 48:i64 108:i64) (jr_aput ja2 49:i64 109:i64) (jr_aput ja2 50:i64 110:i64) (jr_aput ja2 51:i64 111:i64) (jr_aput ja2 52:i64 112:i64) (jr_aput ja2 53:i64 113:i64) (jr_aput ja2 54:i64 114:i64) (jr_aput ja2 55:i64 115:i64) (jr_aput ja2 56:i64 116:i64) (jr_aput ja2 57:i64 117:i64) (jr_aput ja2 58:i64 118:i64) (jr_aput ja2 59:i64 119:i64) (jr_aput ja2 60:i64 120:i64) (jr_aput ja2 61:i64 121:i64) (jr_aput ja2 62:i64 122:i64) (jr_aput ja2 63:i64 46:i64) (jr_aput ja2 64:i64 63:i64) (jr_aput ja2 65:i64 33:i64) (jr_aput ja2 66:i64 36:i64) (jr_aput ja2 67:i64 37:i64) (jr_aput ja2 68:i64 96:i64) (jr_aput ja2 69:i64 (jr_i8 -62:i64)) (jr_aput ja2 70:i64 (jr_i8 -84:i64)) (jr_aput ja2 71:i64 34:i64) (jr_aput ja2 72:i64 (jr_i8 -62:i64)) (jr_aput ja2 73:i64 (jr_i8 -93:i64)) (jr_aput ja2 74:i64 94:i64) (jr_aput ja2 75:i64 38:i64) (jr_aput ja2 76:i64 42:i64) (jr_aput ja2 77:i64 40:i64) (jr_aput ja2 78:i64 41:i64) (jr_aput ja2 79:i64 95:i64) (jr_aput ja2 80:i64 43:i64) (jr_aput ja2 81:i64 45:i64) (jr_aput ja2 82:i64 61:i64) (jr_aput ja2 83:i64 91:i64) (jr_aput ja2 84:i64 93:i64) (jr_aput ja2 85:i64 123:i64) (jr_aput ja2 86:i64 125:i64) (jr_aput ja2 87:i64 59:i64) (jr_aput ja2 88:i64 39:i64) (jr_aput ja2 89:i64 35:i64) (jr_aput ja2 90:i64 58:i64) (jr_aput ja2 91:i64 64:i64) (jr_aput ja2 92:i64 126:i64) (jr_aput ja2 93:i64 44:i64) (jr_aput ja2 94:i64 47:i64) (jr_aput ja2 95:i64 60:i64) (jr_aput ja2 96:i64 62:i64) (jr_aput ja2 97:i64 92:i64) (jr_aput ja2 98:i64 124:i64) (jr_aput ja2 99:i64 (jr_i8 -62:i64)) (jr_aput ja2 100:i64 (jr_i8 -82:i64)) (jr_aput ja2 101:i64 (jr_i8 -62:i64)) (jr_aput ja2 102:i64 (jr_i8 -87:i64)) ja2)
        l_shortPattern = (jr_newString1 (deref l_shortPatterAsByteArray))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (TrueTypeFontUtilBase__uset_shortPattern this (deref l_shortPattern))
    (TrueTypeFontUtilBase__uset_scale this (deref l_scale))
    (TrueTypeFontUtilBase__uset_CELLS_PER_ROW this 16:i64)
    (TrueTypeFontUtilBase__uset_fontSize this (ji ((ji (20:i64 + 6:i64)) * (TrueTypeFontUtilBase__uget_scale this))))
    (TrueTypeFontUtilBase__uset_baseCharWidth this (ji ((TrueTypeFontUtilBase__uget_fontSize this) + (ji (6:i64 * (TrueTypeFontUtilBase__uget_scale this))))))
    (TrueTypeFontUtilBase__uset_cellSize this (ji ((TrueTypeFontUtilBase__uget_fontSize this) + (ji (6:i64 * (TrueTypeFontUtilBase__uget_scale this))))))
    (TrueTypeFontUtilBase__uset_textureSize this (jm_getAsTextureSize_1__hI this (ji ((TrueTypeFontUtilBase__uget_CELLS_PER_ROW this) * (TrueTypeFontUtilBase__uget_cellSize this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrueTypeFontUtilBase__uset_actualCellsPerRow this (jidiv (TrueTypeFontUtilBase__uget_textureSize this) (TrueTypeFontUtilBase__uget_cellSize this)))
    return 0:i64
# jsig TrueTypeFontUtilBase__new_1 i64 -> i64
fn TrueTypeFontUtilBase__new_1 (p_scale)
    returning i64
    let p_scale = (jI p_scale)
    (TrueTypeFontUtilBase__clinit)
    local this : i64 = (jnew (deref jcid_TrueTypeFontUtilBase) (deref jsize_TrueTypeFontUtilBase))
    (TrueTypeFontUtilBase__init_1 (deref this) p_scale)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TrueTypeFontUtilBase__m_getAsTextureSize_1__pI i64 i64 -> i64
fn TrueTypeFontUtilBase__m_getAsTextureSize_1__pI (this p_textureSize)
    returning i64
    let this = (jI this)
    let p_textureSize = (jI p_textureSize)
    local l_textureSize : i64 = p_textureSize
    if (jt (jb ((deref l_textureSize) <= 64:i64)))
        l_textureSize = 64:i64
        _;
    else
        if (jt (jb ((deref l_textureSize) <= 128:i64)))
            l_textureSize = 128:i64
            _;
        else
            if (jt (jb ((deref l_textureSize) <= 256:i64)))
                l_textureSize = 256:i64
                _;
            else
                if (jt (jb ((deref l_textureSize) <= 512:i64)))
                    l_textureSize = 512:i64
                    _;
                else
                    if (jt (jb ((deref l_textureSize) <= 1024:i64)))
                        l_textureSize = 1024:i64
                        _;
                    _;
                _;
            _;
        _;
    return (deref l_textureSize)
# jsig TrueTypeFontUtilBase__m_getCellSize_1__pI i64 i64 -> i64
fn TrueTypeFontUtilBase__m_getCellSize_1__pI (this p_cellSize)
    returning i64
    let this = (jI this)
    let p_cellSize = (jI p_cellSize)
    local l_cellSize : i64 = p_cellSize
    if (jt (jb ((deref l_cellSize) <= 16:i64)))
        l_cellSize = 16:i64
        _;
    else
        if (jt (jb ((deref l_cellSize) <= 32:i64)))
            l_cellSize = 32:i64
            _;
        else
            if (jt (jb ((deref l_cellSize) <= 64:i64)))
                l_cellSize = 64:i64
                _;
            else
                if (jt (jb ((deref l_cellSize) <= 128:i64)))
                    l_cellSize = 128:i64
                    _;
                else
                    if (jt (jb ((deref l_cellSize) <= 256:i64)))
                        l_cellSize = 256:i64
                        _;
                    _;
                _;
            _;
        _;
    return (deref l_cellSize)
# jsig TrueTypeFontUtilBase__m_getYOffset_0 i64 -> i64
fn TrueTypeFontUtilBase__m_getYOffset_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((ji ((TrueTypeFontUtilBase__uget_scale this) - 1:i64)) * (TrueTypeFontUtilBase__uget_cellSize this)))

