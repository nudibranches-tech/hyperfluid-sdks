# this file is @generated
import typing as t

from ..serialization import StrEnum


class ResourceTier(StrEnum):
    """Predefined resource tiers for container apps."""

    NANO = "nano"
    MICRO = "micro"
    SMALL = "small"
    MEDIUM = "medium"
    LARGE = "large"
    XLARGE = "xlarge"
    VALUE_2XLARGE = "2xlarge"
    VALUE_4XLARGE = "4xlarge"


ResourceTierLiteral: t.TypeAlias = t.Literal[
    "nano", "micro", "small", "medium", "large", "xlarge", "2xlarge", "4xlarge"
]
"""The values of :class:`ResourceTier`, which arguments take as plain strings too."""
