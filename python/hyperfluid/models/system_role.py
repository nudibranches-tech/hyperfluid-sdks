# this file is @generated
import typing as t

from ..serialization import StrEnum


class SystemRole(StrEnum):
    """The three built-in role bundles. They are seeded as ordinary editable rows in
    `roles` (`is_system = true`); the ranking here is used **only** to compute the
    *initial* bundle contents at seed time (a higher tier inherits everything the
    tiers below it get by default). Enforcement never compares these literals."""

    VIEWER = "viewer"
    EDITOR = "editor"
    OWNER = "owner"


SystemRoleLiteral: t.TypeAlias = t.Literal["viewer", "editor", "owner"]
"""The values of :class:`SystemRole`, which arguments take as plain strings too."""
