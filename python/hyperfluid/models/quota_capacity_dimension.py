# this file is @generated
import typing as t

from ..serialization import StrEnum


class QuotaCapacityDimension(StrEnum):
    """The dimensions that can be capacity-constrained."""

    VCPU = "vcpu"
    RAM = "ram"
    STORAGE = "storage"
    GPU = "gpu"


QuotaCapacityDimensionLiteral: t.TypeAlias = t.Literal["vcpu", "ram", "storage", "gpu"]
"""The values of :class:`QuotaCapacityDimension`, which arguments take as plain strings too."""
