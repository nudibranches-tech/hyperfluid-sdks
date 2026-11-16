# this file is @generated
import typing as t

from ..serialization import StrEnum


class WorkstationFileOp(StrEnum):
    """Which IDE file operation a [`WorkstationFileAccessLog`] records."""

    READ = "read"
    WRITE = "write"
    UPLOAD = "upload"
    DOWNLOAD = "download"
    MOVE = "move"
    DELETE = "delete"
    SEARCH = "search"


WorkstationFileOpLiteral: t.TypeAlias = t.Literal[
    "read", "write", "upload", "download", "move", "delete", "search"
]
"""The values of :class:`WorkstationFileOp`, which arguments take as plain strings too."""
