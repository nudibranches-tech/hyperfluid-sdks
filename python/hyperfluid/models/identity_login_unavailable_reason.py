# this file is @generated
import typing as t

from ..serialization import StrEnum


class IdentityLoginUnavailableReason(StrEnum):
    """Why a database cannot offer the feature now."""

    UNSUPPORTED_VERSION = "unsupported_version"
    UNSUPPORTED_ENGINE = "unsupported_engine"
    KILL_SWITCH_OFF = "kill_switch_off"
    RULE_FORBIDS = "rule_forbids"
    ROLE_CONFLICT = "role_conflict"
    PREFLIGHT_FAILED = "preflight_failed"
    CLIENT_ID_TAKEN = "client_id_taken"
    UNSUPPORTED_DATABASE_NAME = "unsupported_database_name"
    SCOPE_NOT_READY = "scope_not_ready"
    SETTING_NOT_APPLIED = "setting_not_applied"


IdentityLoginUnavailableReasonLiteral: t.TypeAlias = t.Literal[
    "unsupported_version",
    "unsupported_engine",
    "kill_switch_off",
    "rule_forbids",
    "role_conflict",
    "preflight_failed",
    "client_id_taken",
    "unsupported_database_name",
    "scope_not_ready",
    "setting_not_applied",
]
"""The values of :class:`IdentityLoginUnavailableReason`, which arguments take as plain strings too."""
