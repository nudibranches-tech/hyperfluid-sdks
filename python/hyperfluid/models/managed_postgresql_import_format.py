# this file is @generated
import typing as t

from ..serialization import StrEnum


class ManagedPostgresqlImportFormat(StrEnum):
    """Dump format. Declared by the caller rather than sniffed server-side; the
    Job's pre-flight still checks the magic bytes and fails fast on a mismatch."""

    PLAIN = "plain"
    CUSTOM = "custom"
    TAR = "tar"


ManagedPostgresqlImportFormatLiteral: t.TypeAlias = t.Literal["plain", "custom", "tar"]
"""The values of :class:`ManagedPostgresqlImportFormat`, which arguments take as plain strings too."""
