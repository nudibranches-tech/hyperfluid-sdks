# this file is @generated
import typing as t

from ..serialization import StrEnum


class EgressWaitingForDto(StrEnum):
    """The values of `EgressWaitingForDto`; others are kept as received."""

    ORGANIZATION_REVIEWERS = "organization_reviewers"
    COCKPIT = "cockpit"


EgressWaitingForDtoLiteral: t.TypeAlias = t.Literal["organization_reviewers", "cockpit"]
"""The values of :class:`EgressWaitingForDto`, which arguments take as plain strings too."""
