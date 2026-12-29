# this file is @generated
import typing as t

from ..serialization import StrEnum


class NextflowPodRole(StrEnum):
    """Role of a pod in a Nextflow environment, to read the logs of one role only."""

    HEAD = "head"
    TASK = "task"
    CLEANUP = "cleanup"


NextflowPodRoleLiteral: t.TypeAlias = t.Literal["head", "task", "cleanup"]
"""The values of :class:`NextflowPodRole`, which arguments take as plain strings too."""
