# this file is @generated
import typing as t

from ..serialization import StrEnum


class OidcClientKind(StrEnum):
    """OIDC client kind for a container app's auth integration."""

    CONFIDENTIAL = "Confidential"
    PUBLIC = "Public"


OidcClientKindLiteral: t.TypeAlias = t.Literal["Confidential", "Public"]
"""The values of :class:`OidcClientKind`, which arguments take as plain strings too."""
