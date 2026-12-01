# this file is @generated
import typing as t

from ..serialization import StrEnum


class PlacementSource(StrEnum):
    """The level of the D5 chain that chose the group."""

    EXPLICIT = "Explicit"
    HARBOR_DEFAULT = "HarborDefault"
    ORGANIZATION_DEFAULT = "OrganizationDefault"
    PLATFORM_DEFAULT = "PlatformDefault"
    NO_DEFAULT = "NoDefault"


PlacementSourceLiteral: t.TypeAlias = t.Literal[
    "Explicit", "HarborDefault", "OrganizationDefault", "PlatformDefault", "NoDefault"
]
"""The values of :class:`PlacementSource`, which arguments take as plain strings too."""
