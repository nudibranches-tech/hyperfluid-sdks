# this file is @generated
import typing as t

from ..serialization import StrEnum


class RedTeamScheduleRefusal(StrEnum):
    """Why a fire did not start a run: a closed code, stored as is and served."""

    OWNER_LOST_PERMISSION = "owner_lost_permission"
    FEATURE_DISABLED = "feature_disabled"
    RULE_REFUSED = "rule_refused"
    QUOTA_EXCEEDED = "quota_exceeded"
    CONCURRENCY_LIMIT = "concurrency_limit"
    RUN_IN_FLIGHT = "run_in_flight"
    INVALID_REQUEST = "invalid_request"
    REPOSITORY_MISSING = "repository_missing"
    INTERNAL_ERROR = "internal_error"
    ORGANIZATION_SUSPENDED = "organization_suspended"


RedTeamScheduleRefusalLiteral: t.TypeAlias = t.Literal[
    "owner_lost_permission",
    "feature_disabled",
    "rule_refused",
    "quota_exceeded",
    "concurrency_limit",
    "run_in_flight",
    "invalid_request",
    "repository_missing",
    "internal_error",
    "organization_suspended",
]
"""The values of :class:`RedTeamScheduleRefusal`, which arguments take as plain strings too."""
