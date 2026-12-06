# this file is @generated
import typing as t

from ..serialization import StrEnum


class InventoryFilter(StrEnum):
    """A question put to the inventory. A line answers it or does not."""

    DIRECT_OUTSIDE_GROUPS = "direct_outside_groups"
    SENSITIVE_HOLDERS = "sensitive_holders"
    ENDING_IN_7_DAYS = "ending_in_7_days"
    CHANGED_WITHOUT_REQUEST = "changed_without_request"
    ROLES_CHANGED_SINCE_REQUEST = "roles_changed_since_request"


InventoryFilterLiteral: t.TypeAlias = t.Literal[
    "direct_outside_groups",
    "sensitive_holders",
    "ending_in_7_days",
    "changed_without_request",
    "roles_changed_since_request",
]
"""The values of :class:`InventoryFilter`, which arguments take as plain strings too."""
