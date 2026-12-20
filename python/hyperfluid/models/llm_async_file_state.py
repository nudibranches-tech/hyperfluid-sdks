# this file is @generated
import typing as t

from ..serialization import StrEnum


class LlmAsyncFileState(StrEnum):
    """State of a file row."""

    UPLOADING = "uploading"
    UPLOADED = "uploaded"
    DELETED = "deleted"


LlmAsyncFileStateLiteral: t.TypeAlias = t.Literal["uploading", "uploaded", "deleted"]
"""The values of :class:`LlmAsyncFileState`, which arguments take as plain strings too."""
