# this file is @generated
import typing as t

from ..serialization import StrEnum


class FlinkDeploymentModeDto(StrEnum):
    """`application` runs one job; `session` is a cluster that takes SQL."""

    APPLICATION = "application"
    SESSION = "session"


FlinkDeploymentModeDtoLiteral: t.TypeAlias = t.Literal["application", "session"]
"""The values of :class:`FlinkDeploymentModeDto`, which arguments take as plain strings too."""
