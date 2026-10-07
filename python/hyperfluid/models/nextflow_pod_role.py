# this file is @generated
import typing as t

from ..serialization import StrEnum


class NextflowPodRole(StrEnum):
    """Role of a pod inside a Nextflow environment's task namespace (ADR-0050 §3),
    the value of the `hyperfluid.nudibranches.tech/nextflow-role` pod label the
    operator (head, cleanup) and the platform `k8s.pod` config (tasks) stamp.
    A closed enum mapped to a static label value, so narrowing a Nextflow run's
    logs to one role adds no user text to the LogsQL filter."""

    HEAD = "head"
    TASK = "task"
    CLEANUP = "cleanup"


NextflowPodRoleLiteral: t.TypeAlias = t.Literal["head", "task", "cleanup"]
"""The values of :class:`NextflowPodRole`, which arguments take as plain strings too."""
