# this file is @generated
import typing as t

from ..serialization import StrEnum


class InstructionKind(StrEnum):
    """What the model read the instruction as."""

    CODE = "code"
    SPEC = "spec"
    SCREEN = "screen"
    QUESTION = "question"


InstructionKindLiteral: t.TypeAlias = t.Literal["code", "spec", "screen", "question"]
"""The values of :class:`InstructionKind`, which arguments take as plain strings too."""
