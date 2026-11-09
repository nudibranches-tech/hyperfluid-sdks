# this file is @generated
import typing as t

from ..serialization import StrEnum


class EnforcementStatus(StrEnum):
    """The values of `EnforcementStatus`; others are kept as received."""

    PENDING_GRACE = "pending_grace"
    ACTIVE = "active"
    DRY_RUN = "dry_run"
    SUPPRESSED = "suppressed"
    RELEASED = "released"


EnforcementStatusLiteral: t.TypeAlias = t.Literal[
    "pending_grace", "active", "dry_run", "suppressed", "released"
]
"""The values of :class:`EnforcementStatus`, which arguments take as plain strings too."""
