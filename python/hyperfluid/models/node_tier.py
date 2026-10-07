# this file is @generated
import typing as t

from ..serialization import StrEnum


class NodeTier(StrEnum):
    """Predefined resource tiers for the Dagster webserver/daemon pods.
    Memory request and limit are always equal."""

    NANO = "nano"
    MICRO = "micro"
    SMALL = "small"
    MEDIUM = "medium"
    LARGE = "large"


NodeTierLiteral: t.TypeAlias = t.Literal["nano", "micro", "small", "medium", "large"]
"""The values of :class:`NodeTier`, which arguments take as plain strings too."""
