# this file is @generated
import typing as t

from ..serialization import StrEnum


class VirtualMachineUserSort(StrEnum):
    """Sortable columns of a virtual machine's guest user list. A closed
    vocabulary: the repository maps each variant to a fixed `ORDER BY`
    fragment, so caller input never reaches the SQL."""

    USERNAME = "username"
    PHASE = "phase"
    HAS_PASSWORD = "has_password"
    CREATED_AT = "created_at"


VirtualMachineUserSortLiteral: t.TypeAlias = t.Literal[
    "username", "phase", "has_password", "created_at"
]
"""The values of :class:`VirtualMachineUserSort`, which arguments take as plain strings too."""
