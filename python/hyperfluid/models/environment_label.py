# this file is @generated
import typing as t

from ..serialization import StrEnum


class EnvironmentLabel(StrEnum):
    """How an organization labelled an environment. The wire value is the TEXT
    stored under the CHECK of `harbor_governance.classification`."""

    PRODUCTION = "production"
    STAGING = "staging"
    DEVELOPMENT = "development"
    REGULATED = "regulated"


EnvironmentLabelLiteral: t.TypeAlias = t.Literal[
    "production", "staging", "development", "regulated"
]
"""The values of :class:`EnvironmentLabel`, which arguments take as plain strings too."""
