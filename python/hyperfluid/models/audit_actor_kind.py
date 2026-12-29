# this file is @generated
import typing as t

from ..serialization import StrEnum


class AuditActorKind(StrEnum):
    """Which kind of principal an audited `oauth_id` belongs to. `Platform` is a client the platform
    created for its own components. `Unknown` is an id that matches no known principal, such as a
    person the console has not recorded yet."""

    USER = "user"
    SERVICE_ACCOUNT = "service_account"
    PLATFORM = "platform"
    UNKNOWN = "unknown"


AuditActorKindLiteral: t.TypeAlias = t.Literal[
    "user", "service_account", "platform", "unknown"
]
"""The values of :class:`AuditActorKind`, which arguments take as plain strings too."""
