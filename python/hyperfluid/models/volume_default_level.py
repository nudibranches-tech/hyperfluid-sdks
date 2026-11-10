# this file is @generated
import typing as t

from ..serialization import StrEnum


class VolumeDefaultLevel(StrEnum):
    """The catalogue level a default comes from (ADR-0056 D5 levels 2-4). Levels
    5-6 (Helm fallback, cluster default) are reported as no default: the
    platform chooses."""

    HARBOR = "Harbor"
    ORGANIZATION = "Organization"
    PLATFORM = "Platform"


VolumeDefaultLevelLiteral: t.TypeAlias = t.Literal["Harbor", "Organization", "Platform"]
"""The values of :class:`VolumeDefaultLevel`, which arguments take as plain strings too."""
