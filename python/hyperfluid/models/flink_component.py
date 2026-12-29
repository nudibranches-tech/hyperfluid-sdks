# this file is @generated
import typing as t

from ..serialization import StrEnum


class FlinkComponent(StrEnum):
    """The two kinds of pod of a Flink deployment, for narrowing its logs."""

    JOBMANAGER = "jobmanager"
    TASKMANAGER = "taskmanager"


FlinkComponentLiteral: t.TypeAlias = t.Literal["jobmanager", "taskmanager"]
"""The values of :class:`FlinkComponent`, which arguments take as plain strings too."""
