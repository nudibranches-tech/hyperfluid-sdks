# this file is @generated
import typing as t

from ..serialization import StrEnum


class RequesterKind(StrEnum):
    """Who is requesting a trial (public signup form). Stored as the matching
    lowercase/snake_case string in `signup_requests.requester_kind` (see the
    table's CHECK constraint) — `as_str`/`parse_str` are the single source of
    truth for that mapping."""

    PERSONAL = "personal"
    COMPANY = "company"
    PUBLIC_INSTITUTION = "public_institution"


RequesterKindLiteral: t.TypeAlias = t.Literal[
    "personal", "company", "public_institution"
]
"""The values of :class:`RequesterKind`, which arguments take as plain strings too."""
