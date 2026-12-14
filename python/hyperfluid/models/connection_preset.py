# this file is @generated
import typing as t

from ..serialization import StrEnum


class ConnectionPreset(StrEnum):
    """The values of `ConnectionPreset`; others are kept as received."""

    GOOGLE = "Google"
    MICROSOFT = "Microsoft"
    APPLE = "Apple"
    GIT_HUB = "GitHub"
    HYPERFLUID_ORGANIZATION = "HyperfluidOrganization"
    OIDC = "Oidc"


ConnectionPresetLiteral: t.TypeAlias = t.Literal[
    "Google", "Microsoft", "Apple", "GitHub", "HyperfluidOrganization", "Oidc"
]
"""The values of :class:`ConnectionPreset`, which arguments take as plain strings too."""
