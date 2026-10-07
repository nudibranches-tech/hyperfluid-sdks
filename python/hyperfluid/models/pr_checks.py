# this file is @generated
import typing as t

from ..serialization import StrEnum


class PrChecks(StrEnum):
    """Rolled-up CI status for a PR, derived from GitHub's `statusCheckRollup`."""

    NONE = "none"
    PENDING = "pending"
    SUCCESS = "success"
    FAILURE = "failure"


PrChecksLiteral: t.TypeAlias = t.Literal["none", "pending", "success", "failure"]
"""The values of :class:`PrChecks`, which arguments take as plain strings too."""
