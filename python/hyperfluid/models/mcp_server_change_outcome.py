# this file is @generated
import typing as t

from ..serialization import StrEnum


class McpServerChangeOutcome(StrEnum):
    """Which of the two records of a change this is."""

    ATTEMPTED = "attempted"
    FAILED = "failed"


McpServerChangeOutcomeLiteral: t.TypeAlias = t.Literal["attempted", "failed"]
"""The values of :class:`McpServerChangeOutcome`, which arguments take as plain strings too."""
