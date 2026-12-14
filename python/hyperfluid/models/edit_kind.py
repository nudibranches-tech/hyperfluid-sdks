# this file is @generated
import typing as t

from ..serialization import StrEnum


class EditKind(StrEnum):
    """The kinds an in-place edit writes: the functional items the drafted Spec carries, and on the
    technical half the entities (with their fields) and the decisions (UX revision W3-E)."""

    NEED = "need"
    RULE = "rule"
    EXAMPLE = "example"
    ACCESS = "access"
    ENTITY = "entity"
    DECISION = "decision"
    SCREEN = "screen"
    ROLE = "role"
    JOURNEY = "journey"
    TERM = "term"
    RESOURCE = "resource"


EditKindLiteral: t.TypeAlias = t.Literal[
    "need",
    "rule",
    "example",
    "access",
    "entity",
    "decision",
    "screen",
    "role",
    "journey",
    "term",
    "resource",
]
"""The values of :class:`EditKind`, which arguments take as plain strings too."""
