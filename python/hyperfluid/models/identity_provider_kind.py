# this file is @generated
import typing as t

from ..serialization import StrEnum


class IdentityProviderKind(StrEnum):
    """Which external identity provider a broker federates to."""

    GITHUB = "github"
    GOOGLE = "google"
    OIDC = "oidc"


IdentityProviderKindLiteral: t.TypeAlias = t.Literal["github", "google", "oidc"]
"""The values of :class:`IdentityProviderKind`, which arguments take as plain strings too."""
