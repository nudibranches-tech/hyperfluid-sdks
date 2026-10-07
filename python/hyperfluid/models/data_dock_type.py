# this file is @generated
import typing as t

from ..serialization import StrEnum


class DataDockType(StrEnum):
    """The values of `DataDockType`; others are kept as received."""

    TRINO = "trino"
    OBJECT_STORAGE = "object_storage"
    S3_GATEWAY = "s3_gateway"


DataDockTypeLiteral: t.TypeAlias = t.Literal["trino", "object_storage", "s3_gateway"]
"""The values of :class:`DataDockType`, which arguments take as plain strings too."""
