# this file is @generated
import typing as t

from ..serialization import StrEnum


class BluewarpClientKind(StrEnum):
    """`client` of the mint body."""

    WEB = "web"
    NATIVE = "native"


BluewarpClientKindLiteral: t.TypeAlias = t.Literal["web", "native"]
"""The values of :class:`BluewarpClientKind`, which arguments take as plain strings too."""
