# this file is @generated
import typing as t

from ..serialization import StrEnum


class McpCredentialMode(StrEnum):
    """Which credential a call uses."""

    NONE = "none"
    ORGANIZATION = "organization"
    PLATFORM = "platform"


McpCredentialModeLiteral: t.TypeAlias = t.Literal["none", "organization", "platform"]
"""The values of :class:`McpCredentialMode`, which arguments take as plain strings too."""
