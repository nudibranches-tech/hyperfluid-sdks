# this file is @generated
import typing as t

from ..serialization import StrEnum


class QuestionKind(StrEnum):
    """The values of `QuestionKind`; others are kept as received."""

    CHOICE = "choice"
    NOUL = "noul"
    SCORE = "score"


QuestionKindLiteral: t.TypeAlias = t.Literal["choice", "noul", "score"]
"""The values of :class:`QuestionKind`, which arguments take as plain strings too."""
