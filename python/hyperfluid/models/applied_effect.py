# this file is @generated
import typing as t

from ..serialization import StrEnum


class AppliedEffect(StrEnum):
    """What applying an approved permission or role request did to the access of
    the requester (ADR-0077 cycle 2, B6). Stored in `requests.result` as
    `applied_effect`, so the response tells the truth instead of the console
    recomputing it from the clock."""

    CREATED = "created"
    EXTENDED = "extended"
    MADE_PERMANENT = "made_permanent"
    ALREADY_HELD = "already_held"
    ORG_WIDE_ROLE = "org_wide_role"


AppliedEffectLiteral: t.TypeAlias = t.Literal[
    "created", "extended", "made_permanent", "already_held", "org_wide_role"
]
"""The values of :class:`AppliedEffect`, which arguments take as plain strings too."""
