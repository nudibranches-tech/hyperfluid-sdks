// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Every rule a bundle can fail. The serialized name is stored with a
/// rejected run and shown to users, so a variant is never renamed.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum RuleId {
    NotJson,
    DocumentTooLarge,
    TypeMismatch,
    MissingField,
    UnknownField,
    TooManyItems,
    StringTooLong,
    TitleTooLong,
    NestingTooDeep,
    InvalidEnum,
    TooShort,
    NoVisibleContent,
    InvalidFingerprint,
    BelowMinimum,
    TooFewItems,
    DuplicateItem,
    DuplicateFingerprint,
    FingerprintsUnsorted,
    UnsafePath,
    TraceOrder,
    SeverityExceedsImpact,
    ValidationPlanEmpty,
    InvalidText,
    InvalidCanonicalRef,
    CanonicalRefsFields,
    LifecycleMismatch,
    CoverageIdMismatch,
    DuplicateEntry,
    ExcludedBlockSelected,
    InvalidAgentId,
    CheckMethod,
    CheckArtifact,
    PathWithoutCheck,
    CheckPathNotInUnit,
    StatusRequiresEmpty,
    StatusRequiresEntries,
    UnitMustBeUnassigned,
    UnitRequiresOwner,
    AttemptWaveOrder,
    AttemptStatus,
    OwnerNotFresh,
    PriorOwnerEvidence,
    ArtifactReused,
    DuplicateCoverageId,
    SemanticTupleReused,
    CoverageIdsUnsorted,
    LocalCheckNotSource,
    LedgerFingerprintUnknown,
    SecretInIdentifier,
    NulCharacter,
    RunIdMismatch,
    SourceCommitMismatch,
    SourceDirty,
    ProfileMismatch,
    ScopeMismatch,
    RunStatusInvalid,
    IncompleteReasonInvalid,
    ExecutionPolicy,
    BundleVersionUnsupported,
    BundleFileMissing,
    InvalidCommit,
    InvalidToken,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl RuleId {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::NotJson => "not_json",
            Self::DocumentTooLarge => "document_too_large",
            Self::TypeMismatch => "type_mismatch",
            Self::MissingField => "missing_field",
            Self::UnknownField => "unknown_field",
            Self::TooManyItems => "too_many_items",
            Self::StringTooLong => "string_too_long",
            Self::TitleTooLong => "title_too_long",
            Self::NestingTooDeep => "nesting_too_deep",
            Self::InvalidEnum => "invalid_enum",
            Self::TooShort => "too_short",
            Self::NoVisibleContent => "no_visible_content",
            Self::InvalidFingerprint => "invalid_fingerprint",
            Self::BelowMinimum => "below_minimum",
            Self::TooFewItems => "too_few_items",
            Self::DuplicateItem => "duplicate_item",
            Self::DuplicateFingerprint => "duplicate_fingerprint",
            Self::FingerprintsUnsorted => "fingerprints_unsorted",
            Self::UnsafePath => "unsafe_path",
            Self::TraceOrder => "trace_order",
            Self::SeverityExceedsImpact => "severity_exceeds_impact",
            Self::ValidationPlanEmpty => "validation_plan_empty",
            Self::InvalidText => "invalid_text",
            Self::InvalidCanonicalRef => "invalid_canonical_ref",
            Self::CanonicalRefsFields => "canonical_refs_fields",
            Self::LifecycleMismatch => "lifecycle_mismatch",
            Self::CoverageIdMismatch => "coverage_id_mismatch",
            Self::DuplicateEntry => "duplicate_entry",
            Self::ExcludedBlockSelected => "excluded_block_selected",
            Self::InvalidAgentId => "invalid_agent_id",
            Self::CheckMethod => "check_method",
            Self::CheckArtifact => "check_artifact",
            Self::PathWithoutCheck => "path_without_check",
            Self::CheckPathNotInUnit => "check_path_not_in_unit",
            Self::StatusRequiresEmpty => "status_requires_empty",
            Self::StatusRequiresEntries => "status_requires_entries",
            Self::UnitMustBeUnassigned => "unit_must_be_unassigned",
            Self::UnitRequiresOwner => "unit_requires_owner",
            Self::AttemptWaveOrder => "attempt_wave_order",
            Self::AttemptStatus => "attempt_status",
            Self::OwnerNotFresh => "owner_not_fresh",
            Self::PriorOwnerEvidence => "prior_owner_evidence",
            Self::ArtifactReused => "artifact_reused",
            Self::DuplicateCoverageId => "duplicate_coverage_id",
            Self::SemanticTupleReused => "semantic_tuple_reused",
            Self::CoverageIdsUnsorted => "coverage_ids_unsorted",
            Self::LocalCheckNotSource => "local_check_not_source",
            Self::LedgerFingerprintUnknown => "ledger_fingerprint_unknown",
            Self::SecretInIdentifier => "secret_in_identifier",
            Self::NulCharacter => "nul_character",
            Self::RunIdMismatch => "run_id_mismatch",
            Self::SourceCommitMismatch => "source_commit_mismatch",
            Self::SourceDirty => "source_dirty",
            Self::ProfileMismatch => "profile_mismatch",
            Self::ScopeMismatch => "scope_mismatch",
            Self::RunStatusInvalid => "run_status_invalid",
            Self::IncompleteReasonInvalid => "incomplete_reason_invalid",
            Self::ExecutionPolicy => "execution_policy",
            Self::BundleVersionUnsupported => "bundle_version_unsupported",
            Self::BundleFileMissing => "bundle_file_missing",
            Self::InvalidCommit => "invalid_commit",
            Self::InvalidToken => "invalid_token",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for RuleId {
    fn from(value: &str) -> Self {
        match value {
            "not_json" => Self::NotJson,
            "document_too_large" => Self::DocumentTooLarge,
            "type_mismatch" => Self::TypeMismatch,
            "missing_field" => Self::MissingField,
            "unknown_field" => Self::UnknownField,
            "too_many_items" => Self::TooManyItems,
            "string_too_long" => Self::StringTooLong,
            "title_too_long" => Self::TitleTooLong,
            "nesting_too_deep" => Self::NestingTooDeep,
            "invalid_enum" => Self::InvalidEnum,
            "too_short" => Self::TooShort,
            "no_visible_content" => Self::NoVisibleContent,
            "invalid_fingerprint" => Self::InvalidFingerprint,
            "below_minimum" => Self::BelowMinimum,
            "too_few_items" => Self::TooFewItems,
            "duplicate_item" => Self::DuplicateItem,
            "duplicate_fingerprint" => Self::DuplicateFingerprint,
            "fingerprints_unsorted" => Self::FingerprintsUnsorted,
            "unsafe_path" => Self::UnsafePath,
            "trace_order" => Self::TraceOrder,
            "severity_exceeds_impact" => Self::SeverityExceedsImpact,
            "validation_plan_empty" => Self::ValidationPlanEmpty,
            "invalid_text" => Self::InvalidText,
            "invalid_canonical_ref" => Self::InvalidCanonicalRef,
            "canonical_refs_fields" => Self::CanonicalRefsFields,
            "lifecycle_mismatch" => Self::LifecycleMismatch,
            "coverage_id_mismatch" => Self::CoverageIdMismatch,
            "duplicate_entry" => Self::DuplicateEntry,
            "excluded_block_selected" => Self::ExcludedBlockSelected,
            "invalid_agent_id" => Self::InvalidAgentId,
            "check_method" => Self::CheckMethod,
            "check_artifact" => Self::CheckArtifact,
            "path_without_check" => Self::PathWithoutCheck,
            "check_path_not_in_unit" => Self::CheckPathNotInUnit,
            "status_requires_empty" => Self::StatusRequiresEmpty,
            "status_requires_entries" => Self::StatusRequiresEntries,
            "unit_must_be_unassigned" => Self::UnitMustBeUnassigned,
            "unit_requires_owner" => Self::UnitRequiresOwner,
            "attempt_wave_order" => Self::AttemptWaveOrder,
            "attempt_status" => Self::AttemptStatus,
            "owner_not_fresh" => Self::OwnerNotFresh,
            "prior_owner_evidence" => Self::PriorOwnerEvidence,
            "artifact_reused" => Self::ArtifactReused,
            "duplicate_coverage_id" => Self::DuplicateCoverageId,
            "semantic_tuple_reused" => Self::SemanticTupleReused,
            "coverage_ids_unsorted" => Self::CoverageIdsUnsorted,
            "local_check_not_source" => Self::LocalCheckNotSource,
            "ledger_fingerprint_unknown" => Self::LedgerFingerprintUnknown,
            "secret_in_identifier" => Self::SecretInIdentifier,
            "nul_character" => Self::NulCharacter,
            "run_id_mismatch" => Self::RunIdMismatch,
            "source_commit_mismatch" => Self::SourceCommitMismatch,
            "source_dirty" => Self::SourceDirty,
            "profile_mismatch" => Self::ProfileMismatch,
            "scope_mismatch" => Self::ScopeMismatch,
            "run_status_invalid" => Self::RunStatusInvalid,
            "incomplete_reason_invalid" => Self::IncompleteReasonInvalid,
            "execution_policy" => Self::ExecutionPolicy,
            "bundle_version_unsupported" => Self::BundleVersionUnsupported,
            "bundle_file_missing" => Self::BundleFileMissing,
            "invalid_commit" => Self::InvalidCommit,
            "invalid_token" => Self::InvalidToken,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for RuleId {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for RuleId {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for RuleId {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for RuleId {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for RuleId {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for RuleId {
    fn encode(&self) -> String {
        self.to_string()
    }
}
