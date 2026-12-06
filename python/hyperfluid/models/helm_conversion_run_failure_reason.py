# this file is @generated
import typing as t

from ..serialization import StrEnum


class HelmConversionRunFailureReason(StrEnum):
    """Why a run ended `Failed` (§1.9). Stored on the console row as
    `failure_reason`, and the key of the console's `failure.<reason>` copy."""

    INVALID_REF = "invalid_ref"
    INVALID_CHART_PATH = "invalid_chart_path"
    CLONE_FAILED = "clone_failed"
    CLONE_AUTH_FAILED = "clone_auth_failed"
    REPOSITORY_TOO_LARGE = "repository_too_large"
    CHART_NOT_FOUND = "chart_not_found"
    CHART_DEPENDENCIES_MISSING = "chart_dependencies_missing"
    RENDER_FAILED = "render_failed"
    MODEL_UNRESOLVED = "model_unresolved"
    MODEL_REFUSED = "model_refused"
    INFERENCE_KEY_UNREADABLE = "inference_key_unreadable"
    KEY_MINT_FAILED = "key_mint_failed"
    POLICY_APPLY_FAILED = "policy_apply_failed"
    ENGINE_FAILED = "engine_failed"
    TOKEN_BUDGET_EXHAUSTED = "token_budget_exhausted"
    DEADLINE_EXCEEDED = "deadline_exceeded"
    BUNDLE_MISSING = "bundle_missing"
    BUNDLE_INVALID = "bundle_invalid"
    VALIDATION_FAILED = "validation_failed"
    CONSENT_WITHDRAWN = "consent_withdrawn"
    SWEPT = "swept"
    ORGANIZATION_SUSPENDED = "organization_suspended"


HelmConversionRunFailureReasonLiteral: t.TypeAlias = t.Literal[
    "invalid_ref",
    "invalid_chart_path",
    "clone_failed",
    "clone_auth_failed",
    "repository_too_large",
    "chart_not_found",
    "chart_dependencies_missing",
    "render_failed",
    "model_unresolved",
    "model_refused",
    "inference_key_unreadable",
    "key_mint_failed",
    "policy_apply_failed",
    "engine_failed",
    "token_budget_exhausted",
    "deadline_exceeded",
    "bundle_missing",
    "bundle_invalid",
    "validation_failed",
    "consent_withdrawn",
    "swept",
    "organization_suspended",
]
"""The values of :class:`HelmConversionRunFailureReason`, which arguments take as plain strings too."""
