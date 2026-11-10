# this file is @generated
import typing as t

from ..serialization import StrEnum


class StorageLimitScope(StrEnum):
    """The level a cell sits at."""

    BACKEND = "backend"
    PRODUCT = "product"
    BACKEND_PRODUCT = "backend_product"
    MAX_VOLUME_GB = "max_volume_gb"
    MAX_VOLUMES = "max_volumes"
    TOTAL = "total"


StorageLimitScopeLiteral: t.TypeAlias = t.Literal[
    "backend", "product", "backend_product", "max_volume_gb", "max_volumes", "total"
]
"""The values of :class:`StorageLimitScope`, which arguments take as plain strings too."""
