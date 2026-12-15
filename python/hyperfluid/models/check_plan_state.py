# this file is @generated
import typing as t

from ..serialization import StrEnum


class CheckPlanState(StrEnum):
    """Whether a release carries the check of an Example."""

    WRITTEN = "written"
    UNWRITTEN = "unwritten"
    ABSENT = "absent"


CheckPlanStateLiteral: t.TypeAlias = t.Literal["written", "unwritten", "absent"]
"""The values of :class:`CheckPlanState`, which arguments take as plain strings too."""
