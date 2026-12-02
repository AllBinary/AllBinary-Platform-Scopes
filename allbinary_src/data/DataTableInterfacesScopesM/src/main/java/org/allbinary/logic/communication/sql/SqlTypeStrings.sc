# Generated Code Do Not Modify
# jpackage org.allbinary.logic.communication.sql
# jclass SqlTypeStrings extends Object
# jfield SqlTypeStrings CHAR_COLUMN INT_COLUMN MAX_SIZE SIXTY_SIZE NOT_NULL ONE_SIZE TWO_SIZE THREE_SIZE SIX_SIZE ELEVEN_SIZE TWELVE_SIZE ONE_KB_CHAR_COLUMN MAX_CHAR_COLUMN MAX_CHAR_COLUMN_NOT_NULL SIXTY_CHAR_COLUMN_NOT_NULL ONE_CHAR_COLUMN_NOT_NULL SIX_CHAR_COLUMN_NOT_NULL TWELVE_CHAR_COLUMN_NOT_NULL TWO_INT_NOT_NULL THREE_INT_NOT_NULL FOUR_INT_NOT_NULL MAX_INT_NOT_NULL MAX_INT_UNSIGNED MAX_INT_UNSIGNED_NOT_NULL MAX_BIG_INT_NOT_NULL MAX_BIG_INT_UNSIGNED MAX_BIG_INT_UNSIGNED_NOT_NULL MAX_BIG_INT_UNSIGNED_AUTO_INCREMENT_NOT_NULL LONG_BLOB BLOB BLOB_NOT_NULL
global SqlTypeStrings__sinit = 0:i64
global SqlTypeStrings__sv_instance = 0:i64
# jsig SqlTypeStrings__sget_instance -> i64
fn SqlTypeStrings__sget_instance ()
    returning i64
    (SqlTypeStrings__clinit)
    return (deref SqlTypeStrings__sv_instance)
# jsig SqlTypeStrings__sset_instance i64 -> i64
fn SqlTypeStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (SqlTypeStrings__clinit)
    SqlTypeStrings__sv_instance = v
    return v
# jsig SqlTypeStrings__clinit -> i64
fn SqlTypeStrings__clinit ()
    returning i64
    if ((deref SqlTypeStrings__sinit) != 0:i64)
        return 0:i64
    SqlTypeStrings__sinit = 1:i64
    (Object__clinit)
    SqlTypeStrings__sv_instance = (SqlTypeStrings__new_0)
    return 0:i64
# jsig SqlTypeStrings__initFields i64 -> i64
fn SqlTypeStrings__initFields (this)
    returning i64
    let this = (jI this)
    (SqlTypeStrings__uset_CHAR_COLUMN this (jr_str "VARCHAR"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_INT_COLUMN this (jr_str "VARCHAR"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_MAX_SIZE this (jr_str "(255)"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_SIXTY_SIZE this (jr_str "(60)"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_NOT_NULL this (jr_str "NOT NULL"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_ONE_SIZE this (jr_str "(1)"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_TWO_SIZE this (jr_str "(2)"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_THREE_SIZE this (jr_str "(3)"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_SIX_SIZE this (jr_str "(6)"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_ELEVEN_SIZE this (jr_str "(11)"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_TWELVE_SIZE this (jr_str "(12)"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_ONE_KB_CHAR_COLUMN this (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_SPACE (CommonSeps__s_getInstance_0))) (SqlTypeStrings__uget_CHAR_COLUMN this)) (jr_str "(1024)")) (jgetf_COMMA_SEP (CommonSeps__s_getInstance_0)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_MAX_CHAR_COLUMN this (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_SPACE (CommonSeps__s_getInstance_0))) (SqlTypeStrings__uget_CHAR_COLUMN this)) (SqlTypeStrings__uget_MAX_SIZE this)) (jgetf_COMMA_SEP (CommonSeps__s_getInstance_0)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_MAX_CHAR_COLUMN_NOT_NULL this (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_SPACE (CommonSeps__s_getInstance_0))) (SqlTypeStrings__uget_CHAR_COLUMN this)) (SqlTypeStrings__uget_MAX_SIZE this)) (jgetf_SPACE (CommonSeps__s_getInstance_0))) (SqlTypeStrings__uget_NOT_NULL this)) (jgetf_COMMA_SEP (CommonSeps__s_getInstance_0)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_SIXTY_CHAR_COLUMN_NOT_NULL this (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_SPACE (CommonSeps__s_getInstance_0))) (SqlTypeStrings__uget_CHAR_COLUMN this)) (SqlTypeStrings__uget_SIXTY_SIZE this)) (SqlTypeStrings__uget_NOT_NULL this)) (jgetf_COMMA_SEP (CommonSeps__s_getInstance_0)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_ONE_CHAR_COLUMN_NOT_NULL this (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_SPACE (CommonSeps__s_getInstance_0))) (SqlTypeStrings__uget_CHAR_COLUMN this)) (SqlTypeStrings__uget_ONE_SIZE this)) (SqlTypeStrings__uget_NOT_NULL this)) (jgetf_COMMA_SEP (CommonSeps__s_getInstance_0)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_SIX_CHAR_COLUMN_NOT_NULL this (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_SPACE (CommonSeps__s_getInstance_0))) (SqlTypeStrings__uget_CHAR_COLUMN this)) (SqlTypeStrings__uget_SIX_SIZE this)) (SqlTypeStrings__uget_NOT_NULL this)) (jgetf_COMMA_SEP (CommonSeps__s_getInstance_0)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_TWELVE_CHAR_COLUMN_NOT_NULL this (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_SPACE (CommonSeps__s_getInstance_0))) (SqlTypeStrings__uget_CHAR_COLUMN this)) (SqlTypeStrings__uget_TWELVE_SIZE this)) (SqlTypeStrings__uget_NOT_NULL this)) (jgetf_COMMA_SEP (CommonSeps__s_getInstance_0)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_TWO_INT_NOT_NULL this (jr_str " INT(2) NOT NULL, "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_THREE_INT_NOT_NULL this (jr_str " INT(3) NOT NULL, "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_FOUR_INT_NOT_NULL this (jr_str " INT(4) NOT NULL, "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_MAX_INT_NOT_NULL this (jr_str " INT(11) NOT NULL, "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_MAX_INT_UNSIGNED this (jr_str " INT(11) UNSIGNED, "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_MAX_INT_UNSIGNED_NOT_NULL this (jr_str " INT(11) UNSIGNED NOT NULL, "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_MAX_BIG_INT_NOT_NULL this (jr_str " BIGINT(19) NOT NULL, "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_MAX_BIG_INT_UNSIGNED this (jr_str " BIGINT(19) UNSIGNED, "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_MAX_BIG_INT_UNSIGNED_NOT_NULL this (jr_str " BIGINT(19) UNSIGNED NOT NULL, "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_MAX_BIG_INT_UNSIGNED_AUTO_INCREMENT_NOT_NULL this (jr_str " BIGINT(19) UNSIGNED AUTO_INCREMENT NOT NULL,"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_LONG_BLOB this (jr_str " LONGBLOB, "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_BLOB this (jr_str " BLOB, "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlTypeStrings__uset_BLOB_NOT_NULL this (jr_str " BLOB NOT NULL, "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SqlTypeStrings__init_0 i64 -> i64
fn SqlTypeStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SqlTypeStrings__initFields this)
# jsig SqlTypeStrings__new_0 -> i64
fn SqlTypeStrings__new_0 ()
    returning i64
    (SqlTypeStrings__clinit)
    local this : i64 = (jnew (deref jcid_SqlTypeStrings) (deref jsize_SqlTypeStrings))
    (SqlTypeStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SqlTypeStrings__s_getInstance_0 -> i64
fn SqlTypeStrings__s_getInstance_0 ()
    returning i64
    (SqlTypeStrings__clinit)
    return (SqlTypeStrings__sget_instance)

