# this file is @generated
import typing as t

from ..serialization import StrEnum


class PlatformUplinkAction(StrEnum):
    """What a [`PlatformUplinkEventLog`] records. Closed: each writer accepts
    one subset ([`Self::subset`]) and refuses the others."""

    UPLINK_READ = "uplink_read"
    CREATED = "created"
    UPDATED = "updated"
    PAUSED = "paused"
    RESUMED = "resumed"
    DELETED = "deleted"
    KEY_ROTATION_REQUESTED = "key_rotation_requested"
    KEY_PROMOTION_REQUESTED = "key_promotion_requested"
    SPEC_OBSERVED = "spec_observed"
    KEY_CREATED = "key_created"
    KEY_STAGED = "key_staged"
    KEY_ROTATION_IGNORED_PENDING = "key_rotation_ignored_pending"
    KEY_PROMOTED = "key_promoted"
    KEY_PROMOTION_ROLLED_BACK = "key_promotion_rolled_back"
    KEY_PROMOTION_IGNORED = "key_promotion_ignored"
    KEY_DELETED = "key_deleted"
    CONNECTED = "connected"
    DISCONNECTED = "disconnected"
    REJECTED = "rejected"
    PAIRED = "paired"
    CLASSES_ACCEPTED = "classes_accepted"
    RESYNC_RECEIVED = "resync_received"
    PROTOCOL_VIOLATION = "protocol_violation"
    DAY_SENT = "day_sent"
    QUOTAS_SENT = "quotas_sent"
    ORGANIZATIONS_SENT = "organizations_sent"
    CAPACITY_SENT = "capacity_sent"


PlatformUplinkActionLiteral: t.TypeAlias = t.Literal[
    "uplink_read",
    "created",
    "updated",
    "paused",
    "resumed",
    "deleted",
    "key_rotation_requested",
    "key_promotion_requested",
    "spec_observed",
    "key_created",
    "key_staged",
    "key_rotation_ignored_pending",
    "key_promoted",
    "key_promotion_rolled_back",
    "key_promotion_ignored",
    "key_deleted",
    "connected",
    "disconnected",
    "rejected",
    "paired",
    "classes_accepted",
    "resync_received",
    "protocol_violation",
    "day_sent",
    "quotas_sent",
    "organizations_sent",
    "capacity_sent",
]
"""The values of :class:`PlatformUplinkAction`, which arguments take as plain strings too."""
