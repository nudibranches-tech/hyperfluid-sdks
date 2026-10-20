# this file is @generated
import typing as t

from ..serialization import StrEnum


class NodeTier(StrEnum):
    """Predefined resource tiers for managed PostgreSQL instances.
    Memory limits are always equal to memory requests."""

    NANO = "nano"
    MICRO = "micro"
    SMALL = "small"
    MEDIUM = "medium"
    LARGE = "large"
    XLARGE = "xlarge"


NodeTierLiteral: t.TypeAlias = t.Literal[
    "nano", "micro", "small", "medium", "large", "xlarge"
]
"""The values of :class:`NodeTier`, which arguments take as plain strings too."""
