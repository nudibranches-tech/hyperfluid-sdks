# this file is @generated
import typing as t

from ..serialization import StrEnum


class BackendDriver(StrEnum):
    """The values of `BackendDriver`; others are kept as received."""

    CEPH_RGW = "cephRgw"
    S3 = "s3"


BackendDriverLiteral: t.TypeAlias = t.Literal["cephRgw", "s3"]
"""The values of :class:`BackendDriver`, which arguments take as plain strings too."""
