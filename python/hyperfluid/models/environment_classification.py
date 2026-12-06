# this file is @generated
import typing as t

from ..serialization import StrEnum


class EnvironmentClassification(StrEnum):
    """How an environment was labelled by the organization (D-C2-13). Production
    is a label, never a guess: until an organization labels it, an environment
    is `unlabelled`."""

    UNLABELLED = "unlabelled"
    PRODUCTION = "production"
    STAGING = "staging"
    DEVELOPMENT = "development"
    REGULATED = "regulated"


EnvironmentClassificationLiteral: t.TypeAlias = t.Literal[
    "unlabelled", "production", "staging", "development", "regulated"
]
"""The values of :class:`EnvironmentClassification`, which arguments take as plain strings too."""
