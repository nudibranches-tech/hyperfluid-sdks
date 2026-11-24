# this file is @generated
import typing as t

from ..serialization import StrEnum


class ConfigAppliedState(StrEnum):
    """Where a bucket's settings stand on its backend."""

    APPLIED = "applied"
    PENDING = "pending"
    REFUSED = "refused"


ConfigAppliedStateLiteral: t.TypeAlias = t.Literal["applied", "pending", "refused"]
"""The values of :class:`ConfigAppliedState`, which arguments take as plain strings too."""
