# this file is @generated
import typing as t

from ..serialization import StrEnum


class TransferOperation(StrEnum):
    """The values of `TransferOperation`; others are kept as received."""

    COPY = "copy"
    MOVE = "move"


TransferOperationLiteral: t.TypeAlias = t.Literal["copy", "move"]
"""The values of :class:`TransferOperation`, which arguments take as plain strings too."""
