# this file is @generated
import typing as t

from ..serialization import StrEnum


class ManagedPostgresqlImportCompression(StrEnum):
    """Compression wrapped around the dump. Absent means `none`."""

    NONE = "none"
    GZIP = "gzip"


ManagedPostgresqlImportCompressionLiteral: t.TypeAlias = t.Literal["none", "gzip"]
"""The values of :class:`ManagedPostgresqlImportCompression`, which arguments take as plain strings too."""
