# this file is @generated
import typing as t

from ..serialization import StrEnum


class DeploymentPlace(StrEnum):
    """The values of `DeploymentPlace`; others are kept as received."""

    PREVIEW = "preview"
    STAGING = "staging"
    PRODUCTION = "production"


DeploymentPlaceLiteral: t.TypeAlias = t.Literal["preview", "staging", "production"]
"""The values of :class:`DeploymentPlace`, which arguments take as plain strings too."""
