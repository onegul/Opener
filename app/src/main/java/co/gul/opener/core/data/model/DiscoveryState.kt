package co.gul.opener.core.data.model

/**
 * Discovery state of the local device.
 */
enum class DiscoveryState {
    IDLE,
    STARTING,
    ACTIVE,
    STOPPING,
    ERROR
}