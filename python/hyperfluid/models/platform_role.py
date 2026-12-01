# this file is @generated
import typing as t

from ..serialization import StrEnum


class PlatformRole(StrEnum):
    """What a platform component does for the environment (ADR-0080). Clients
    decode it tolerantly: a later release may add a value."""

    MONITORING = "monitoring"
    HEALTH_CHECK = "health_check"
    DATABASE_OPERATOR = "database_operator"
    KUBERNETES_API = "kubernetes_api"
    HYPERFLUID_CORE = "hyperfluid_core"
    DNS = "dns"
    OTHER = "other"


PlatformRoleLiteral: t.TypeAlias = t.Literal[
    "monitoring",
    "health_check",
    "database_operator",
    "kubernetes_api",
    "hyperfluid_core",
    "dns",
    "other",
]
"""The values of :class:`PlatformRole`, which arguments take as plain strings too."""
