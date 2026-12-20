# this file is @generated
import typing as t

from ..serialization import StrEnum


class LlmAsyncJobKind(StrEnum):
    """A batch or one async request."""

    BATCH = "batch"
    REQUEST = "request"


LlmAsyncJobKindLiteral: t.TypeAlias = t.Literal["batch", "request"]
"""The values of :class:`LlmAsyncJobKind`, which arguments take as plain strings too."""
