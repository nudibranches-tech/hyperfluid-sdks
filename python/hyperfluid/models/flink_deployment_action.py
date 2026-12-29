# this file is @generated
import typing as t

from ..serialization import StrEnum


class FlinkDeploymentAction(StrEnum):
    """The values of `FlinkDeploymentAction`; others are kept as received."""

    SUSPEND = "suspend"
    RESUME = "resume"
    RESTART = "restart"
    UPGRADE_VERSION = "upgrade_version"


FlinkDeploymentActionLiteral: t.TypeAlias = t.Literal[
    "suspend", "resume", "restart", "upgrade_version"
]
"""The values of :class:`FlinkDeploymentAction`, which arguments take as plain strings too."""
