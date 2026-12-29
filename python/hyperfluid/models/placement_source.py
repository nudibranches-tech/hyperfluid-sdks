# this file is @generated
import typing as t

from ..serialization import StrEnum


class PlacementSource(StrEnum):
    """What chose the group: the workload's own spec, or one of the defaults."""

    EXPLICIT = "Explicit"
    HARBOR_DEFAULT = "HarborDefault"
    ORGANIZATION_DEFAULT = "OrganizationDefault"
    PLATFORM_DEFAULT = "PlatformDefault"
    NO_DEFAULT = "NoDefault"


PlacementSourceLiteral: t.TypeAlias = t.Literal[
    "Explicit", "HarborDefault", "OrganizationDefault", "PlatformDefault", "NoDefault"
]
"""The values of :class:`PlacementSource`, which arguments take as plain strings too."""
