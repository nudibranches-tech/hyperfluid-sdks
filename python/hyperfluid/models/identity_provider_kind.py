# this file is @generated
import typing as t

from ..serialization import StrEnum


class IdentityProviderKind(StrEnum):
    """Which external identity provider a broker federates to."""

    GITHUB = "github"
    GOOGLE = "google"
    OIDC = "oidc"
    SAML = "saml"


IdentityProviderKindLiteral: t.TypeAlias = t.Literal["github", "google", "oidc", "saml"]
"""The values of :class:`IdentityProviderKind`, which arguments take as plain strings too."""
