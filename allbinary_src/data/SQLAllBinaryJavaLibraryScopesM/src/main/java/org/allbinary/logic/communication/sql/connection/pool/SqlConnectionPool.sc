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
# jpackage org.allbinary.logic.communication.sql.connection.pool
# jclass SqlConnectionPool extends Object
# jfield SqlConnectionPool logUtil stdUtil connectionHashMap FIRST_NEW_CONNECTION_CREATED FIRST NEW_CONNECTION_FOR CREATED NUMBER_OF_SQL_CONNECTIONS_FOR NUMBER_OF_SQL_CONNECTION_VECTORS IS CONNECTION_ALLREADY_CLOSED METHOD_GET METHOD_ADD
global SqlConnectionPool__sinit = 0:i64
global SqlConnectionPool__sv_instance = 0:i64
# jsig SqlConnectionPool__sget_instance -> i64
fn SqlConnectionPool__sget_instance ()
    returning i64
    (SqlConnectionPool__clinit)
    return (deref SqlConnectionPool__sv_instance)
# jsig SqlConnectionPool__sset_instance i64 -> i64
fn SqlConnectionPool__sset_instance (v)
    returning i64
    let v = (jI v)
    (SqlConnectionPool__clinit)
    SqlConnectionPool__sv_instance = v
    return v
# jsig SqlConnectionPool__clinit -> i64
fn SqlConnectionPool__clinit ()
    returning i64
    if ((deref SqlConnectionPool__sinit) != 0:i64)
        return 0:i64
    SqlConnectionPool__sinit = 1:i64
    (Object__clinit)
    SqlConnectionPool__sv_instance = (SqlConnectionPool__new_0)
    return 0:i64
# jsig SqlConnectionPool__initFields i64 -> i64
fn SqlConnectionPool__initFields (this)
    returning i64
    let this = (jI this)
    (SqlConnectionPool__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlConnectionPool__uset_stdUtil this (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlConnectionPool__uset_connectionHashMap this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlConnectionPool__uset_FIRST_NEW_CONNECTION_CREATED this (jr_str "First New Connection Created: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlConnectionPool__uset_FIRST this (jr_str "First "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlConnectionPool__uset_NEW_CONNECTION_FOR this (jr_str "New Connection For "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlConnectionPool__uset_CREATED this (jr_str " Created"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlConnectionPool__uset_NUMBER_OF_SQL_CONNECTIONS_FOR this (jr_str "Number Of Sql Connections for: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlConnectionPool__uset_NUMBER_OF_SQL_CONNECTION_VECTORS this (jr_str "Number Of Sql Connection Vectors: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlConnectionPool__uset_IS this (jr_str " is "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlConnectionPool__uset_CONNECTION_ALLREADY_CLOSED this (jr_str "Connection AllReady Closed"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlConnectionPool__uset_METHOD_GET this (jr_str "get()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlConnectionPool__uset_METHOD_ADD this (jr_str "add()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SqlConnectionPool__s_getInstance_0 -> i64
fn SqlConnectionPool__s_getInstance_0 ()
    returning i64
    (SqlConnectionPool__clinit)
    return (SqlConnectionPool__sget_instance)
# jsig SqlConnectionPool__init_0 i64 -> i64
fn SqlConnectionPool__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SqlConnectionPool__initFields this)
    return 0:i64
# jsig SqlConnectionPool__new_0 -> i64
fn SqlConnectionPool__new_0 ()
    returning i64
    (SqlConnectionPool__clinit)
    local this : i64 = (jnew (deref jcid_SqlConnectionPool) (deref jsize_SqlConnectionPool))
    (SqlConnectionPool__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SqlConnectionPool__m_get_1__pS i64 i64 -> i64
fn SqlConnectionPool__m_get_1__pS (this p_url)
    returning i64
    let this = (jI this)
    let p_url = (jI p_url)
    local l_url : i64 = p_url
    if (jt (jb ((SqlConnectionPool__uget_connectionHashMap this) == 0:i64)))
        (SqlConnectionPool__uset_connectionHashMap this (jm_createHashMap_0 (SqlConnectionPool__uget_stdUtil this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGPOOL (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (SqlConnectionPool__uget_logUtil this) (jr_concat (SqlConnectionPool__uget_FIRST_NEW_CONNECTION_CREATED this) (deref l_url)) this (SqlConnectionPool__uget_METHOD_GET this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (DriverManager__s_getConnection_1__hS (deref l_url))
    else
        local l_connectionVector : i64 = (jm_get_1__hS (SqlConnectionPool__uget_connectionHashMap this) (deref l_url))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_connectionVector) == 0:i64)))
            l_connectionVector = (BasicArrayListD__new_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGPOOL (LogConfigTypeFactory__s_getInstance_0))))
                local l_stringBuffer : i64 = (StringMaker__new_0)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (SqlConnectionPool__uget_FIRST this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (SqlConnectionPool__uget_NEW_CONNECTION_FOR this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (deref l_url))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (SqlConnectionPool__uget_CREATED this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_putF_3__hSOS (SqlConnectionPool__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (SqlConnectionPool__uget_METHOD_GET this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return (DriverManager__s_getConnection_1__hS (deref l_url))
        else
            if (jt (jb ((jm_size_0 (deref l_connectionVector)) == 0:i64)))
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGPOOL (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (SqlConnectionPool__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (SqlConnectionPool__uget_NEW_CONNECTION_FOR this)) (deref l_url)) (SqlConnectionPool__uget_CREATED this))) this (SqlConnectionPool__uget_METHOD_GET this))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                return (DriverManager__s_getConnection_1__hS (deref l_url))
            else
                local l_stringBuffer : i64 = (StringMaker__new_0)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                local l_size : i64 = (jm_size_0 (deref l_connectionVector))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                local l_i : i64 = 0:i64
                local jfirst_N74146 : bool = true
                loop ()
                    if (not (deref jfirst_N74146))
                        l_i = (ji ((deref l_i) + 1:i64))
                        _;
                    jfirst_N74146 = false
                    if (not (jt (jb ((deref l_i) < (deref l_size)))))
                        break;
                    local l_sqlConnection : i64 = (jm_get_1__hI (deref l_connectionVector) (deref l_i))
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jnot (jm_isClosed_0 (deref l_sqlConnection))))
                        (jm_remove_1__hO__xConnection (deref l_connectionVector) (deref l_sqlConnection))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_put_2__hSO__xString_BasicArrayList (SqlConnectionPool__uget_connectionHashMap this) (deref l_url) (deref l_connectionVector))
                        if ((deref jexc) != 0:i64)
                            break;
                        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGPOOL (LogConfigTypeFactory__s_getInstance_0))))
                            (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_append_1__hS (deref l_stringBuffer) (SqlConnectionPool__uget_NUMBER_OF_SQL_CONNECTIONS_FOR this))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_append_1__hS (deref l_stringBuffer) (deref l_url))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_append_1__hS (deref l_stringBuffer) (SqlConnectionPool__uget_IS this))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (deref l_connectionVector)))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_putF_3__hSOS (SqlConnectionPool__uget_logUtil this) (jr_concat (SqlConnectionPool__uget_NUMBER_OF_SQL_CONNECTION_VECTORS this) (jr_strOfLong (jm_size_0 (SqlConnectionPool__uget_connectionHashMap this)))) this (SqlConnectionPool__uget_METHOD_GET this))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_putF_3__hSOS (SqlConnectionPool__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (SqlConnectionPool__uget_METHOD_GET this))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        return (deref l_sqlConnection)
                    repeat;
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGPOOL (LogConfigTypeFactory__s_getInstance_0))))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (SqlConnectionPool__uget_NEW_CONNECTION_FOR this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (deref l_url))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (SqlConnectionPool__uget_CREATED this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (SqlConnectionPool__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (SqlConnectionPool__uget_METHOD_GET this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (DriverManager__s_getConnection_1__hS (deref l_url))
# jsig SqlConnectionPool__m_add_2__pSO__xString_Connection i64 i64 i64 -> i64
fn SqlConnectionPool__m_add_2__pSO__xString_Connection (this p_url p_sqlConnection)
    returning i64
    let this = (jI this)
    let p_url = (jI p_url)
    let p_sqlConnection = (jI p_sqlConnection)
    local l_url : i64 = p_url
    local l_sqlConnection : i64 = p_sqlConnection
    if (jt (jnot (jm_isClosed_0 (deref l_sqlConnection))))
        local l_connectionVector : i64 = 0:i64
        if (jt (jb ((SqlConnectionPool__uget_connectionHashMap this) == 0:i64)))
            (SqlConnectionPool__uset_connectionHashMap this (jm_createHashMap_0 (SqlConnectionPool__uget_stdUtil this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            l_connectionVector = (BasicArrayListD__new_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_add_1__hO__xConnection (deref l_connectionVector) (deref l_sqlConnection))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            l_connectionVector = (jm_get_1__hS (SqlConnectionPool__uget_connectionHashMap this) (deref l_url))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jb ((deref l_connectionVector) == 0:i64)))
                l_connectionVector = (BasicArrayListD__new_0)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            (jm_add_1__hO__xConnection (deref l_connectionVector) (deref l_sqlConnection))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_2__hSO__xString_BasicArrayList (SqlConnectionPool__uget_connectionHashMap this) (deref l_url) (deref l_connectionVector))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGPOOL (LogConfigTypeFactory__s_getInstance_0))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (SqlConnectionPool__uget_NUMBER_OF_SQL_CONNECTIONS_FOR this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (deref l_url))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (SqlConnectionPool__uget_IS this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (deref l_connectionVector)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (SqlConnectionPool__uget_logUtil this) (jr_concat (SqlConnectionPool__uget_NUMBER_OF_SQL_CONNECTION_VECTORS this) (jr_strOfLong (jm_size_0 (SqlConnectionPool__uget_connectionHashMap this)))) this (SqlConnectionPool__uget_METHOD_ADD this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (SqlConnectionPool__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (SqlConnectionPool__uget_METHOD_ADD this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGPOOL (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (SqlConnectionPool__uget_logUtil this) (SqlConnectionPool__uget_CONNECTION_ALLREADY_CLOSED this) this (SqlConnectionPool__uget_METHOD_ADD this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

