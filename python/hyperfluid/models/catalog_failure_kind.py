# this file is @generated
import typing as t

from ..serialization import StrEnum


class CatalogFailureKind(StrEnum):
    """What class of failure hit a catalog."""

    CERTIFICATE_TRUST = "certificate_trust"
    TIMEOUT = "timeout"
    OTHER = "other"


CatalogFailureKindLiteral: t.TypeAlias = t.Literal[
    "certificate_trust", "timeout", "other"
]
"""The values of :class:`CatalogFailureKind`, which arguments take as plain strings too."""
