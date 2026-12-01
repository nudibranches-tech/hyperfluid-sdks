# this file is @generated
import typing as t

from ..serialization import StrEnum


class RedTeamRunFailure(StrEnum):
    """Why a run failed: the operator's reason, or the console's own."""

    INVALID_REF = "invalid_ref"
    REPOSITORY_REFUSED = "repository_refused"
    CREDENTIAL_REFUSED = "credential_refused"
    CLONE_FAILED = "clone_failed"
    REPOSITORY_TOO_LARGE = "repository_too_large"
    POLICY_APPLY_FAILED = "policy_apply_failed"
    MODEL_UNRESOLVED = "model_unresolved"
    KEY_MINT_FAILED = "key_mint_failed"
    MODEL_REFUSED = "model_refused"
    PRIOR_CONTEXT_UNDELIVERED = "prior_context_undelivered"
    DEADLINE_EXCEEDED = "deadline_exceeded"
    POD_FAILED = "pod_failed"
    RUNNER_MISSING = "runner_missing"
    BUDGET_EXCEEDED = "budget_exceeded"
    BUNDLE_MISSING = "bundle_missing"
    BUNDLE_TOO_LARGE = "bundle_too_large"
    BUNDLE_REJECTED = "bundle_rejected"
    ORGANIZATION_SUSPENDED = "organization_suspended"
    CR_CREATE_FAILED = "cr_create_failed"
    RUN_LOST = "run_lost"


RedTeamRunFailureLiteral: t.TypeAlias = t.Literal[
    "invalid_ref",
    "repository_refused",
    "credential_refused",
    "clone_failed",
    "repository_too_large",
    "policy_apply_failed",
    "model_unresolved",
    "key_mint_failed",
    "model_refused",
    "prior_context_undelivered",
    "deadline_exceeded",
    "pod_failed",
    "runner_missing",
    "budget_exceeded",
    "bundle_missing",
    "bundle_too_large",
    "bundle_rejected",
    "organization_suspended",
    "cr_create_failed",
    "run_lost",
]
"""The values of :class:`RedTeamRunFailure`, which arguments take as plain strings too."""
