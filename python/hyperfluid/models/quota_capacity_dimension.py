# this file is @generated
import typing as t

from ..serialization import StrEnum


class QuotaCapacityDimension(StrEnum):
    """The dimensions that can be capacity-constrained.

    Profile limits use integer columns (`max_vcpu` cores, `max_ram_gb` GiB,
    `max_storage_gb` GiB, `max_gpus` devices). [`QuotaProfile::capacity_limit`]
    converts them to the canonical units used throughout the enforcement path.

    Not every dimension is measured the same way, and that difference is
    load-bearing — see [`QuotaCapacityDimension::COMPUTE`]."""

    VCPU = "vcpu"
    RAM = "ram"
    STORAGE = "storage"
    GPU = "gpu"


QuotaCapacityDimensionLiteral: t.TypeAlias = t.Literal["vcpu", "ram", "storage", "gpu"]
"""The values of :class:`QuotaCapacityDimension`, which arguments take as plain strings too."""
