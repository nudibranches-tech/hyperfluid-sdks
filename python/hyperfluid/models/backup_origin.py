# this file is @generated
import typing as t

from ..serialization import StrEnum


class BackupOrigin(StrEnum):
    """Whether the backup was user-initiated or produced by a scheduled run that
    the operator adopted. Mirrored into the DB column `origin` (VARCHAR(16)
    with a CHECK constraint on the same vocabulary) and into the OpenAPI spec
    as an `enum`, so every consumer (operator via progenitor, frontend via
    hey-api, SDK users) sees the same closed set."""

    MANUAL = "manual"
    SCHEDULED = "scheduled"


BackupOriginLiteral: t.TypeAlias = t.Literal["manual", "scheduled"]
"""The values of :class:`BackupOrigin`, which arguments take as plain strings too."""
