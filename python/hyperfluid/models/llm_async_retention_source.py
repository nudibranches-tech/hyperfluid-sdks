# this file is @generated
import typing as t

from ..serialization import StrEnum


class LlmAsyncRetentionSource(StrEnum):
    """Where the value in force comes from."""

    BUILT_IN = "built_in"
    PLATFORM = "platform"
    ORGANIZATION = "organization"


LlmAsyncRetentionSourceLiteral: t.TypeAlias = t.Literal[
    "built_in", "platform", "organization"
]
"""The values of :class:`LlmAsyncRetentionSource`, which arguments take as plain strings too."""
