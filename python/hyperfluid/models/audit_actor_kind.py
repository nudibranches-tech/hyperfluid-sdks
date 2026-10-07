# this file is @generated
import typing as t

from ..serialization import StrEnum


class AuditActorKind(StrEnum):
    """Which kind of principal an audited `oauth_id` resolved to. `Platform` is a
    client the operator provisioned for the platform's own components in the
    org's realm (Bifrost, the dock's Trino OAuth client, object-storage STS —
    see `platform_identities`). `Unknown` covers both a human with no
    `user_identities` row yet and a subject nobody owns."""

    USER = "user"
    SERVICE_ACCOUNT = "service_account"
    PLATFORM = "platform"
    UNKNOWN = "unknown"


AuditActorKindLiteral: t.TypeAlias = t.Literal[
    "user", "service_account", "platform", "unknown"
]
"""The values of :class:`AuditActorKind`, which arguments take as plain strings too."""
