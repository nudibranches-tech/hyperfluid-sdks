# this file is @generated
import typing as t

from ..serialization import StrEnum


class SchedulingPolicy(StrEnum):
    """vLLM `--scheduling-policy` values."""

    FCFS = "fcfs"
    PRIORITY = "priority"


SchedulingPolicyLiteral: t.TypeAlias = t.Literal["fcfs", "priority"]
"""The values of :class:`SchedulingPolicy`, which arguments take as plain strings too."""
