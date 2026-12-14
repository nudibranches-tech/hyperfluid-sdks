# this file is @generated
import typing as t

from ..serialization import StrEnum


class SecretEnvironment(StrEnum):
    """Which place's value of a `secret` resource a person sets: Staging's, Production's, or the one
    every Preview of the product shares."""

    STAGING = "staging"
    PRODUCTION = "production"
    PREVIEW = "preview"


SecretEnvironmentLiteral: t.TypeAlias = t.Literal["staging", "production", "preview"]
"""The values of :class:`SecretEnvironment`, which arguments take as plain strings too."""
