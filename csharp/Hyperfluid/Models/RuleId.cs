// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Every rule a bundle can fail. The serialized name is stored with a
/// rejected run and shown to users, so a variant is never renamed.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RuleId>))]
public readonly partial record struct RuleId(string Value) : IStringEnum<RuleId>
{
    /// <summary><c>not_json</c></summary>
    public static RuleId NotJson { get; } = new("not_json");

    /// <summary><c>document_too_large</c></summary>
    public static RuleId DocumentTooLarge { get; } = new("document_too_large");

    /// <summary><c>type_mismatch</c></summary>
    public static RuleId TypeMismatch { get; } = new("type_mismatch");

    /// <summary><c>missing_field</c></summary>
    public static RuleId MissingField { get; } = new("missing_field");

    /// <summary><c>unknown_field</c></summary>
    public static RuleId UnknownField { get; } = new("unknown_field");

    /// <summary><c>too_many_items</c></summary>
    public static RuleId TooManyItems { get; } = new("too_many_items");

    /// <summary><c>string_too_long</c></summary>
    public static RuleId StringTooLong { get; } = new("string_too_long");

    /// <summary><c>title_too_long</c></summary>
    public static RuleId TitleTooLong { get; } = new("title_too_long");

    /// <summary><c>nesting_too_deep</c></summary>
    public static RuleId NestingTooDeep { get; } = new("nesting_too_deep");

    /// <summary><c>invalid_enum</c></summary>
    public static RuleId InvalidEnum { get; } = new("invalid_enum");

    /// <summary><c>too_short</c></summary>
    public static RuleId TooShort { get; } = new("too_short");

    /// <summary><c>no_visible_content</c></summary>
    public static RuleId NoVisibleContent { get; } = new("no_visible_content");

    /// <summary><c>invalid_fingerprint</c></summary>
    public static RuleId InvalidFingerprint { get; } = new("invalid_fingerprint");

    /// <summary><c>below_minimum</c></summary>
    public static RuleId BelowMinimum { get; } = new("below_minimum");

    /// <summary><c>too_few_items</c></summary>
    public static RuleId TooFewItems { get; } = new("too_few_items");

    /// <summary><c>duplicate_item</c></summary>
    public static RuleId DuplicateItem { get; } = new("duplicate_item");

    /// <summary><c>duplicate_fingerprint</c></summary>
    public static RuleId DuplicateFingerprint { get; } = new("duplicate_fingerprint");

    /// <summary><c>fingerprints_unsorted</c></summary>
    public static RuleId FingerprintsUnsorted { get; } = new("fingerprints_unsorted");

    /// <summary><c>unsafe_path</c></summary>
    public static RuleId UnsafePath { get; } = new("unsafe_path");

    /// <summary><c>trace_order</c></summary>
    public static RuleId TraceOrder { get; } = new("trace_order");

    /// <summary><c>severity_exceeds_impact</c></summary>
    public static RuleId SeverityExceedsImpact { get; } = new("severity_exceeds_impact");

    /// <summary><c>validation_plan_empty</c></summary>
    public static RuleId ValidationPlanEmpty { get; } = new("validation_plan_empty");

    /// <summary><c>invalid_text</c></summary>
    public static RuleId InvalidText { get; } = new("invalid_text");

    /// <summary><c>invalid_canonical_ref</c></summary>
    public static RuleId InvalidCanonicalRef { get; } = new("invalid_canonical_ref");

    /// <summary><c>canonical_refs_fields</c></summary>
    public static RuleId CanonicalRefsFields { get; } = new("canonical_refs_fields");

    /// <summary><c>lifecycle_mismatch</c></summary>
    public static RuleId LifecycleMismatch { get; } = new("lifecycle_mismatch");

    /// <summary><c>coverage_id_mismatch</c></summary>
    public static RuleId CoverageIdMismatch { get; } = new("coverage_id_mismatch");

    /// <summary><c>duplicate_entry</c></summary>
    public static RuleId DuplicateEntry { get; } = new("duplicate_entry");

    /// <summary><c>excluded_block_selected</c></summary>
    public static RuleId ExcludedBlockSelected { get; } = new("excluded_block_selected");

    /// <summary><c>invalid_agent_id</c></summary>
    public static RuleId InvalidAgentId { get; } = new("invalid_agent_id");

    /// <summary><c>check_method</c></summary>
    public static RuleId CheckMethod { get; } = new("check_method");

    /// <summary><c>check_artifact</c></summary>
    public static RuleId CheckArtifact { get; } = new("check_artifact");

    /// <summary><c>path_without_check</c></summary>
    public static RuleId PathWithoutCheck { get; } = new("path_without_check");

    /// <summary><c>check_path_not_in_unit</c></summary>
    public static RuleId CheckPathNotInUnit { get; } = new("check_path_not_in_unit");

    /// <summary><c>status_requires_empty</c></summary>
    public static RuleId StatusRequiresEmpty { get; } = new("status_requires_empty");

    /// <summary><c>status_requires_entries</c></summary>
    public static RuleId StatusRequiresEntries { get; } = new("status_requires_entries");

    /// <summary><c>unit_must_be_unassigned</c></summary>
    public static RuleId UnitMustBeUnassigned { get; } = new("unit_must_be_unassigned");

    /// <summary><c>unit_requires_owner</c></summary>
    public static RuleId UnitRequiresOwner { get; } = new("unit_requires_owner");

    /// <summary><c>attempt_wave_order</c></summary>
    public static RuleId AttemptWaveOrder { get; } = new("attempt_wave_order");

    /// <summary><c>attempt_status</c></summary>
    public static RuleId AttemptStatus { get; } = new("attempt_status");

    /// <summary><c>owner_not_fresh</c></summary>
    public static RuleId OwnerNotFresh { get; } = new("owner_not_fresh");

    /// <summary><c>prior_owner_evidence</c></summary>
    public static RuleId PriorOwnerEvidence { get; } = new("prior_owner_evidence");

    /// <summary><c>artifact_reused</c></summary>
    public static RuleId ArtifactReused { get; } = new("artifact_reused");

    /// <summary><c>duplicate_coverage_id</c></summary>
    public static RuleId DuplicateCoverageId { get; } = new("duplicate_coverage_id");

    /// <summary><c>semantic_tuple_reused</c></summary>
    public static RuleId SemanticTupleReused { get; } = new("semantic_tuple_reused");

    /// <summary><c>coverage_ids_unsorted</c></summary>
    public static RuleId CoverageIdsUnsorted { get; } = new("coverage_ids_unsorted");

    /// <summary><c>local_check_not_source</c></summary>
    public static RuleId LocalCheckNotSource { get; } = new("local_check_not_source");

    /// <summary><c>ledger_fingerprint_unknown</c></summary>
    public static RuleId LedgerFingerprintUnknown { get; } = new("ledger_fingerprint_unknown");

    /// <summary><c>secret_in_identifier</c></summary>
    public static RuleId SecretInIdentifier { get; } = new("secret_in_identifier");

    /// <summary><c>nul_character</c></summary>
    public static RuleId NulCharacter { get; } = new("nul_character");

    /// <summary><c>run_id_mismatch</c></summary>
    public static RuleId RunIdMismatch { get; } = new("run_id_mismatch");

    /// <summary><c>source_commit_mismatch</c></summary>
    public static RuleId SourceCommitMismatch { get; } = new("source_commit_mismatch");

    /// <summary><c>source_dirty</c></summary>
    public static RuleId SourceDirty { get; } = new("source_dirty");

    /// <summary><c>profile_mismatch</c></summary>
    public static RuleId ProfileMismatch { get; } = new("profile_mismatch");

    /// <summary><c>scope_mismatch</c></summary>
    public static RuleId ScopeMismatch { get; } = new("scope_mismatch");

    /// <summary><c>run_status_invalid</c></summary>
    public static RuleId RunStatusInvalid { get; } = new("run_status_invalid");

    /// <summary><c>incomplete_reason_invalid</c></summary>
    public static RuleId IncompleteReasonInvalid { get; } = new("incomplete_reason_invalid");

    /// <summary><c>execution_policy</c></summary>
    public static RuleId ExecutionPolicy { get; } = new("execution_policy");

    /// <summary><c>bundle_version_unsupported</c></summary>
    public static RuleId BundleVersionUnsupported { get; } = new("bundle_version_unsupported");

    /// <summary><c>bundle_file_missing</c></summary>
    public static RuleId BundleFileMissing { get; } = new("bundle_file_missing");

    /// <summary><c>invalid_commit</c></summary>
    public static RuleId InvalidCommit { get; } = new("invalid_commit");

    /// <summary><c>invalid_token</c></summary>
    public static RuleId InvalidToken { get; } = new("invalid_token");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "not_json"
                or "document_too_large"
                or "type_mismatch"
                or "missing_field"
                or "unknown_field"
                or "too_many_items"
                or "string_too_long"
                or "title_too_long"
                or "nesting_too_deep"
                or "invalid_enum"
                or "too_short"
                or "no_visible_content"
                or "invalid_fingerprint"
                or "below_minimum"
                or "too_few_items"
                or "duplicate_item"
                or "duplicate_fingerprint"
                or "fingerprints_unsorted"
                or "unsafe_path"
                or "trace_order"
                or "severity_exceeds_impact"
                or "validation_plan_empty"
                or "invalid_text"
                or "invalid_canonical_ref"
                or "canonical_refs_fields"
                or "lifecycle_mismatch"
                or "coverage_id_mismatch"
                or "duplicate_entry"
                or "excluded_block_selected"
                or "invalid_agent_id"
                or "check_method"
                or "check_artifact"
                or "path_without_check"
                or "check_path_not_in_unit"
                or "status_requires_empty"
                or "status_requires_entries"
                or "unit_must_be_unassigned"
                or "unit_requires_owner"
                or "attempt_wave_order"
                or "attempt_status"
                or "owner_not_fresh"
                or "prior_owner_evidence"
                or "artifact_reused"
                or "duplicate_coverage_id"
                or "semantic_tuple_reused"
                or "coverage_ids_unsorted"
                or "local_check_not_source"
                or "ledger_fingerprint_unknown"
                or "secret_in_identifier"
                or "nul_character"
                or "run_id_mismatch"
                or "source_commit_mismatch"
                or "source_dirty"
                or "profile_mismatch"
                or "scope_mismatch"
                or "run_status_invalid"
                or "incomplete_reason_invalid"
                or "execution_policy"
                or "bundle_version_unsupported"
                or "bundle_file_missing"
                or "invalid_commit"
                or "invalid_token";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>not_json</c></summary>
        public const string NotJson = "not_json";

        /// <summary><c>document_too_large</c></summary>
        public const string DocumentTooLarge = "document_too_large";

        /// <summary><c>type_mismatch</c></summary>
        public const string TypeMismatch = "type_mismatch";

        /// <summary><c>missing_field</c></summary>
        public const string MissingField = "missing_field";

        /// <summary><c>unknown_field</c></summary>
        public const string UnknownField = "unknown_field";

        /// <summary><c>too_many_items</c></summary>
        public const string TooManyItems = "too_many_items";

        /// <summary><c>string_too_long</c></summary>
        public const string StringTooLong = "string_too_long";

        /// <summary><c>title_too_long</c></summary>
        public const string TitleTooLong = "title_too_long";

        /// <summary><c>nesting_too_deep</c></summary>
        public const string NestingTooDeep = "nesting_too_deep";

        /// <summary><c>invalid_enum</c></summary>
        public const string InvalidEnum = "invalid_enum";

        /// <summary><c>too_short</c></summary>
        public const string TooShort = "too_short";

        /// <summary><c>no_visible_content</c></summary>
        public const string NoVisibleContent = "no_visible_content";

        /// <summary><c>invalid_fingerprint</c></summary>
        public const string InvalidFingerprint = "invalid_fingerprint";

        /// <summary><c>below_minimum</c></summary>
        public const string BelowMinimum = "below_minimum";

        /// <summary><c>too_few_items</c></summary>
        public const string TooFewItems = "too_few_items";

        /// <summary><c>duplicate_item</c></summary>
        public const string DuplicateItem = "duplicate_item";

        /// <summary><c>duplicate_fingerprint</c></summary>
        public const string DuplicateFingerprint = "duplicate_fingerprint";

        /// <summary><c>fingerprints_unsorted</c></summary>
        public const string FingerprintsUnsorted = "fingerprints_unsorted";

        /// <summary><c>unsafe_path</c></summary>
        public const string UnsafePath = "unsafe_path";

        /// <summary><c>trace_order</c></summary>
        public const string TraceOrder = "trace_order";

        /// <summary><c>severity_exceeds_impact</c></summary>
        public const string SeverityExceedsImpact = "severity_exceeds_impact";

        /// <summary><c>validation_plan_empty</c></summary>
        public const string ValidationPlanEmpty = "validation_plan_empty";

        /// <summary><c>invalid_text</c></summary>
        public const string InvalidText = "invalid_text";

        /// <summary><c>invalid_canonical_ref</c></summary>
        public const string InvalidCanonicalRef = "invalid_canonical_ref";

        /// <summary><c>canonical_refs_fields</c></summary>
        public const string CanonicalRefsFields = "canonical_refs_fields";

        /// <summary><c>lifecycle_mismatch</c></summary>
        public const string LifecycleMismatch = "lifecycle_mismatch";

        /// <summary><c>coverage_id_mismatch</c></summary>
        public const string CoverageIdMismatch = "coverage_id_mismatch";

        /// <summary><c>duplicate_entry</c></summary>
        public const string DuplicateEntry = "duplicate_entry";

        /// <summary><c>excluded_block_selected</c></summary>
        public const string ExcludedBlockSelected = "excluded_block_selected";

        /// <summary><c>invalid_agent_id</c></summary>
        public const string InvalidAgentId = "invalid_agent_id";

        /// <summary><c>check_method</c></summary>
        public const string CheckMethod = "check_method";

        /// <summary><c>check_artifact</c></summary>
        public const string CheckArtifact = "check_artifact";

        /// <summary><c>path_without_check</c></summary>
        public const string PathWithoutCheck = "path_without_check";

        /// <summary><c>check_path_not_in_unit</c></summary>
        public const string CheckPathNotInUnit = "check_path_not_in_unit";

        /// <summary><c>status_requires_empty</c></summary>
        public const string StatusRequiresEmpty = "status_requires_empty";

        /// <summary><c>status_requires_entries</c></summary>
        public const string StatusRequiresEntries = "status_requires_entries";

        /// <summary><c>unit_must_be_unassigned</c></summary>
        public const string UnitMustBeUnassigned = "unit_must_be_unassigned";

        /// <summary><c>unit_requires_owner</c></summary>
        public const string UnitRequiresOwner = "unit_requires_owner";

        /// <summary><c>attempt_wave_order</c></summary>
        public const string AttemptWaveOrder = "attempt_wave_order";

        /// <summary><c>attempt_status</c></summary>
        public const string AttemptStatus = "attempt_status";

        /// <summary><c>owner_not_fresh</c></summary>
        public const string OwnerNotFresh = "owner_not_fresh";

        /// <summary><c>prior_owner_evidence</c></summary>
        public const string PriorOwnerEvidence = "prior_owner_evidence";

        /// <summary><c>artifact_reused</c></summary>
        public const string ArtifactReused = "artifact_reused";

        /// <summary><c>duplicate_coverage_id</c></summary>
        public const string DuplicateCoverageId = "duplicate_coverage_id";

        /// <summary><c>semantic_tuple_reused</c></summary>
        public const string SemanticTupleReused = "semantic_tuple_reused";

        /// <summary><c>coverage_ids_unsorted</c></summary>
        public const string CoverageIdsUnsorted = "coverage_ids_unsorted";

        /// <summary><c>local_check_not_source</c></summary>
        public const string LocalCheckNotSource = "local_check_not_source";

        /// <summary><c>ledger_fingerprint_unknown</c></summary>
        public const string LedgerFingerprintUnknown = "ledger_fingerprint_unknown";

        /// <summary><c>secret_in_identifier</c></summary>
        public const string SecretInIdentifier = "secret_in_identifier";

        /// <summary><c>nul_character</c></summary>
        public const string NulCharacter = "nul_character";

        /// <summary><c>run_id_mismatch</c></summary>
        public const string RunIdMismatch = "run_id_mismatch";

        /// <summary><c>source_commit_mismatch</c></summary>
        public const string SourceCommitMismatch = "source_commit_mismatch";

        /// <summary><c>source_dirty</c></summary>
        public const string SourceDirty = "source_dirty";

        /// <summary><c>profile_mismatch</c></summary>
        public const string ProfileMismatch = "profile_mismatch";

        /// <summary><c>scope_mismatch</c></summary>
        public const string ScopeMismatch = "scope_mismatch";

        /// <summary><c>run_status_invalid</c></summary>
        public const string RunStatusInvalid = "run_status_invalid";

        /// <summary><c>incomplete_reason_invalid</c></summary>
        public const string IncompleteReasonInvalid = "incomplete_reason_invalid";

        /// <summary><c>execution_policy</c></summary>
        public const string ExecutionPolicy = "execution_policy";

        /// <summary><c>bundle_version_unsupported</c></summary>
        public const string BundleVersionUnsupported = "bundle_version_unsupported";

        /// <summary><c>bundle_file_missing</c></summary>
        public const string BundleFileMissing = "bundle_file_missing";

        /// <summary><c>invalid_commit</c></summary>
        public const string InvalidCommit = "invalid_commit";

        /// <summary><c>invalid_token</c></summary>
        public const string InvalidToken = "invalid_token";
    }

    static RuleId IStringEnum<RuleId>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RuleId(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
