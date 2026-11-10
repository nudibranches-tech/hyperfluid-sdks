# this file is @generated
import typing as t

from ..serialization import StrEnum


class RuleOrigin(StrEnum):
    """Where a rule comes from."""

    PRESET = "preset"
    PLATFORM = "platform"
    ORGANIZATION = "organization"


RuleOriginLiteral: t.TypeAlias = t.Literal["preset", "platform", "organization"]
"""The values of :class:`RuleOrigin`, which arguments take as plain strings too."""
