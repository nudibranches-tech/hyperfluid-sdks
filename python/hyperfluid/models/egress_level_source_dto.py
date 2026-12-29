# this file is @generated
import typing as t

from ..serialization import StrEnum


class EgressLevelSourceDto(StrEnum):
    """The values of `EgressLevelSourceDto`; others are kept as received."""

    PLATFORM = "platform"
    PLATFORM_RULE_REFERENCE = "platform_rule_reference"
    ORGANIZATION_ENTRY = "organization_entry"
    ENVIRONMENT = "environment"


EgressLevelSourceDtoLiteral: t.TypeAlias = t.Literal[
    "platform", "platform_rule_reference", "organization_entry", "environment"
]
"""The values of :class:`EgressLevelSourceDto`, which arguments take as plain strings too."""
