# this file is @generated
import typing as t

from ..serialization import StrEnum


class RuleId(StrEnum):
    """Every rule a bundle can fail. The serialized name is stored with a
    rejected run and shown to users, so a variant is never renamed."""

    NOT_JSON = "not_json"
    DOCUMENT_TOO_LARGE = "document_too_large"
    TYPE_MISMATCH = "type_mismatch"
    MISSING_FIELD = "missing_field"
    UNKNOWN_FIELD = "unknown_field"
    TOO_MANY_ITEMS = "too_many_items"
    STRING_TOO_LONG = "string_too_long"
    TITLE_TOO_LONG = "title_too_long"
    NESTING_TOO_DEEP = "nesting_too_deep"
    INVALID_ENUM = "invalid_enum"
    TOO_SHORT = "too_short"
    NO_VISIBLE_CONTENT = "no_visible_content"
    INVALID_FINGERPRINT = "invalid_fingerprint"
    BELOW_MINIMUM = "below_minimum"
    TOO_FEW_ITEMS = "too_few_items"
    DUPLICATE_ITEM = "duplicate_item"
    DUPLICATE_FINGERPRINT = "duplicate_fingerprint"
    FINGERPRINTS_UNSORTED = "fingerprints_unsorted"
    UNSAFE_PATH = "unsafe_path"
    TRACE_ORDER = "trace_order"
    SEVERITY_EXCEEDS_IMPACT = "severity_exceeds_impact"
    VALIDATION_PLAN_EMPTY = "validation_plan_empty"
    INVALID_TEXT = "invalid_text"
    INVALID_CANONICAL_REF = "invalid_canonical_ref"
    CANONICAL_REFS_FIELDS = "canonical_refs_fields"
    LIFECYCLE_MISMATCH = "lifecycle_mismatch"
    COVERAGE_ID_MISMATCH = "coverage_id_mismatch"
    DUPLICATE_ENTRY = "duplicate_entry"
    EXCLUDED_BLOCK_SELECTED = "excluded_block_selected"
    INVALID_AGENT_ID = "invalid_agent_id"
    CHECK_METHOD = "check_method"
    CHECK_ARTIFACT = "check_artifact"
    PATH_WITHOUT_CHECK = "path_without_check"
    CHECK_PATH_NOT_IN_UNIT = "check_path_not_in_unit"
    STATUS_REQUIRES_EMPTY = "status_requires_empty"
    STATUS_REQUIRES_ENTRIES = "status_requires_entries"
    UNIT_MUST_BE_UNASSIGNED = "unit_must_be_unassigned"
    UNIT_REQUIRES_OWNER = "unit_requires_owner"
    ATTEMPT_WAVE_ORDER = "attempt_wave_order"
    ATTEMPT_STATUS = "attempt_status"
    OWNER_NOT_FRESH = "owner_not_fresh"
    PRIOR_OWNER_EVIDENCE = "prior_owner_evidence"
    ARTIFACT_REUSED = "artifact_reused"
    DUPLICATE_COVERAGE_ID = "duplicate_coverage_id"
    SEMANTIC_TUPLE_REUSED = "semantic_tuple_reused"
    COVERAGE_IDS_UNSORTED = "coverage_ids_unsorted"
    LOCAL_CHECK_NOT_SOURCE = "local_check_not_source"
    LEDGER_FINGERPRINT_UNKNOWN = "ledger_fingerprint_unknown"
    SECRET_IN_IDENTIFIER = "secret_in_identifier"
    NUL_CHARACTER = "nul_character"
    RUN_ID_MISMATCH = "run_id_mismatch"
    SOURCE_COMMIT_MISMATCH = "source_commit_mismatch"
    SOURCE_DIRTY = "source_dirty"
    PROFILE_MISMATCH = "profile_mismatch"
    SCOPE_MISMATCH = "scope_mismatch"
    RUN_STATUS_INVALID = "run_status_invalid"
    INCOMPLETE_REASON_INVALID = "incomplete_reason_invalid"
    EXECUTION_POLICY = "execution_policy"
    BUNDLE_VERSION_UNSUPPORTED = "bundle_version_unsupported"
    BUNDLE_FILE_MISSING = "bundle_file_missing"
    INVALID_COMMIT = "invalid_commit"
    INVALID_TOKEN = "invalid_token"


RuleIdLiteral: t.TypeAlias = t.Literal[
    "not_json",
    "document_too_large",
    "type_mismatch",
    "missing_field",
    "unknown_field",
    "too_many_items",
    "string_too_long",
    "title_too_long",
    "nesting_too_deep",
    "invalid_enum",
    "too_short",
    "no_visible_content",
    "invalid_fingerprint",
    "below_minimum",
    "too_few_items",
    "duplicate_item",
    "duplicate_fingerprint",
    "fingerprints_unsorted",
    "unsafe_path",
    "trace_order",
    "severity_exceeds_impact",
    "validation_plan_empty",
    "invalid_text",
    "invalid_canonical_ref",
    "canonical_refs_fields",
    "lifecycle_mismatch",
    "coverage_id_mismatch",
    "duplicate_entry",
    "excluded_block_selected",
    "invalid_agent_id",
    "check_method",
    "check_artifact",
    "path_without_check",
    "check_path_not_in_unit",
    "status_requires_empty",
    "status_requires_entries",
    "unit_must_be_unassigned",
    "unit_requires_owner",
    "attempt_wave_order",
    "attempt_status",
    "owner_not_fresh",
    "prior_owner_evidence",
    "artifact_reused",
    "duplicate_coverage_id",
    "semantic_tuple_reused",
    "coverage_ids_unsorted",
    "local_check_not_source",
    "ledger_fingerprint_unknown",
    "secret_in_identifier",
    "nul_character",
    "run_id_mismatch",
    "source_commit_mismatch",
    "source_dirty",
    "profile_mismatch",
    "scope_mismatch",
    "run_status_invalid",
    "incomplete_reason_invalid",
    "execution_policy",
    "bundle_version_unsupported",
    "bundle_file_missing",
    "invalid_commit",
    "invalid_token",
]
"""The values of :class:`RuleId`, which arguments take as plain strings too."""
