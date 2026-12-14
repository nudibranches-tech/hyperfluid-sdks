# this file is @generated
import typing as t

from ..serialization import StrEnum


class SeedFrom(StrEnum):
    """The Spec a new product starts from, written to its repository as the first commit."""

    EMPTY = "empty"
    EXAMPLE = "example"


SeedFromLiteral: t.TypeAlias = t.Literal["empty", "example"]
"""The values of :class:`SeedFrom`, which arguments take as plain strings too."""
