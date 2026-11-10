# this file is @generated
import typing as t

from ..serialization import StrEnum


class ResolutionSource(StrEnum):
    """The level that answered."""

    EXPLICIT = "Explicit"
    HARBOR_DEFAULT = "HarborDefault"
    ORGANIZATION_DEFAULT = "OrganizationDefault"
    PLATFORM_DEFAULT = "PlatformDefault"
    HELM_FALLBACK = "HelmFallback"
    CLUSTER_DEFAULT = "ClusterDefault"


ResolutionSourceLiteral: t.TypeAlias = t.Literal[
    "Explicit",
    "HarborDefault",
    "OrganizationDefault",
    "PlatformDefault",
    "HelmFallback",
    "ClusterDefault",
]
"""The values of :class:`ResolutionSource`, which arguments take as plain strings too."""
