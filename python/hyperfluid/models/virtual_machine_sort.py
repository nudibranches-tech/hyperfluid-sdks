# this file is @generated
import typing as t

from ..serialization import StrEnum


class VirtualMachineSort(StrEnum):
    """Sortable columns of an environment's virtual machine list. A closed
    vocabulary: the repository maps each variant to a fixed `ORDER BY`
    fragment, so caller input never reaches the SQL."""

    NAME = "name"
    PHASE = "phase"
    CPU = "cpu"
    MEMORY = "memory"
    IMAGE_KEY = "image_key"
    IP_ADDRESS = "ip_address"
    CREATED_AT = "created_at"


VirtualMachineSortLiteral: t.TypeAlias = t.Literal[
    "name", "phase", "cpu", "memory", "image_key", "ip_address", "created_at"
]
"""The values of :class:`VirtualMachineSort`, which arguments take as plain strings too."""
