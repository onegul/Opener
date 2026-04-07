package co.gul.opener.core.common.network

import javax.inject.Qualifier

@Qualifier
@Retention(AnnotationRetention.RUNTIME)
annotation class Dispatcher(val openerDispatcher: OpenerDispatchers)

enum class OpenerDispatchers {
    Default,
    IO
}