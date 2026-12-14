# this file is @generated
import typing as t

from ..serialization import StrEnum


class ItemKind(StrEnum):
    """The values of `ItemKind`; others are kept as received."""

    PURPOSE = "purpose"
    NEED = "need"
    EXAMPLE = "example"
    RULE = "rule"
    ACCESS = "access"
    SCREEN = "screen"
    ENTITY = "entity"
    STATE_MACHINE = "state_machine"
    HOOK = "hook"
    INTERFACE = "interface"
    DECISION = "decision"
    PROVIDES = "provides"
    USES = "uses"
    RESOURCE = "resource"
    STORES_IN = "stores_in"
    ROLE = "role"
    JOURNEY = "journey"
    TERM = "term"


ItemKindLiteral: t.TypeAlias = t.Literal[
    "purpose",
    "need",
    "example",
    "rule",
    "access",
    "screen",
    "entity",
    "state_machine",
    "hook",
    "interface",
    "decision",
    "provides",
    "uses",
    "resource",
    "stores_in",
    "role",
    "journey",
    "term",
]
"""The values of :class:`ItemKind`, which arguments take as plain strings too."""
