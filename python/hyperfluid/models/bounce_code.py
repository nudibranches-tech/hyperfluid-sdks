# this file is @generated
import typing as t

from ..serialization import StrEnum


class BounceCode(StrEnum):
    """Why an apply was sent back."""

    CODE_CONFLICT = "code_conflict"
    BUILD_FAILED = "build_failed"
    CHECKS_FAILED = "checks_failed"
    ITEM_CONFLICT = "item_conflict"
    APPROVALS_MOVED = "approvals_moved"
    NOT_APPLICABLE = "not_applicable"


BounceCodeLiteral: t.TypeAlias = t.Literal[
    "code_conflict",
    "build_failed",
    "checks_failed",
    "item_conflict",
    "approvals_moved",
    "not_applicable",
]
"""The values of :class:`BounceCode`, which arguments take as plain strings too."""
