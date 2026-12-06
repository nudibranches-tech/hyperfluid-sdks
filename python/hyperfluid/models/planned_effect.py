# this file is @generated
import typing as t

from ..serialization import StrEnum


class PlannedEffect(StrEnum):
    """What approving would do to one grant slot of the requester."""

    NEW_GRANT = "new_grant"
    EXTENDS_GRANT = "extends_grant"
    MAKES_PERMANENT = "makes_permanent"
    ALREADY_HELD = "already_held"
    NEW_ROLE_BINDING = "new_role_binding"
    EXTENDS_ROLE_BINDING = "extends_role_binding"
    ORG_WIDE_ROLE = "org_wide_role"
    EXTENDS_WIDER_GRANT = "extends_wider_grant"
    SLOT_HELD_WIDER = "slot_held_wider"
    ROLE_CHANGE = "role_change"


PlannedEffectLiteral: t.TypeAlias = t.Literal[
    "new_grant",
    "extends_grant",
    "makes_permanent",
    "already_held",
    "new_role_binding",
    "extends_role_binding",
    "org_wide_role",
    "extends_wider_grant",
    "slot_held_wider",
    "role_change",
]
"""The values of :class:`PlannedEffect`, which arguments take as plain strings too."""
