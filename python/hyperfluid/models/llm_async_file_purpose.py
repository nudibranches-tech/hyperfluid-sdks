# this file is @generated
import typing as t

from ..serialization import StrEnum


class LlmAsyncFilePurpose(StrEnum):
    """`batch` for an upload, `batch_output` for a batch's output and error files."""

    BATCH = "batch"
    BATCH_OUTPUT = "batch_output"


LlmAsyncFilePurposeLiteral: t.TypeAlias = t.Literal["batch", "batch_output"]
"""The values of :class:`LlmAsyncFilePurpose`, which arguments take as plain strings too."""
