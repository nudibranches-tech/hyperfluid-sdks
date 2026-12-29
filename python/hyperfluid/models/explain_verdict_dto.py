# this file is @generated
import typing as t

from ..serialization import StrEnum


class ExplainVerdictDto(StrEnum):
    """The values of `ExplainVerdictDto`; others are kept as received."""

    ALLOWED = "allowed"
    NOT_IN_ENVIRONMENT = "not_in_environment"
    NOT_ALLOWED_BY_ORGANIZATION = "not_allowed_by_organization"
    NOT_OFFERED_BY_PLATFORM = "not_offered_by_platform"


ExplainVerdictDtoLiteral: t.TypeAlias = t.Literal[
    "allowed",
    "not_in_environment",
    "not_allowed_by_organization",
    "not_offered_by_platform",
]
"""The values of :class:`ExplainVerdictDto`, which arguments take as plain strings too."""
