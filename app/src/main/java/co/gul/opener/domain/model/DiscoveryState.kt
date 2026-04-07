package co.gul.opener.domain.model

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