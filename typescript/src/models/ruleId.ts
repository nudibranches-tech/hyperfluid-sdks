// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Every rule a bundle can fail. The serialized name is stored with a
 * rejected run and shown to users, so a variant is never renamed.
 */
export const RuleId = {
  NotJson: "not_json",
  DocumentTooLarge: "document_too_large",
  TypeMismatch: "type_mismatch",
  MissingField: "missing_field",
  UnknownField: "unknown_field",
  TooManyItems: "too_many_items",
  StringTooLong: "string_too_long",
  TitleTooLong: "title_too_long",
  NestingTooDeep: "nesting_too_deep",
  InvalidEnum: "invalid_enum",
  TooShort: "too_short",
  NoVisibleContent: "no_visible_content",
  InvalidFingerprint: "invalid_fingerprint",
  BelowMinimum: "below_minimum",
  TooFewItems: "too_few_items",
  DuplicateItem: "duplicate_item",
  DuplicateFingerprint: "duplicate_fingerprint",
  FingerprintsUnsorted: "fingerprints_unsorted",
  UnsafePath: "unsafe_path",
  TraceOrder: "trace_order",
  SeverityExceedsImpact: "severity_exceeds_impact",
  ValidationPlanEmpty: "validation_plan_empty",
  InvalidText: "invalid_text",
  InvalidCanonicalRef: "invalid_canonical_ref",
  CanonicalRefsFields: "canonical_refs_fields",
  LifecycleMismatch: "lifecycle_mismatch",
  CoverageIdMismatch: "coverage_id_mismatch",
  DuplicateEntry: "duplicate_entry",
  ExcludedBlockSelected: "excluded_block_selected",
  InvalidAgentId: "invalid_agent_id",
  CheckMethod: "check_method",
  CheckArtifact: "check_artifact",
  PathWithoutCheck: "path_without_check",
  CheckPathNotInUnit: "check_path_not_in_unit",
  StatusRequiresEmpty: "status_requires_empty",
  StatusRequiresEntries: "status_requires_entries",
  UnitMustBeUnassigned: "unit_must_be_unassigned",
  UnitRequiresOwner: "unit_requires_owner",
  AttemptWaveOrder: "attempt_wave_order",
  AttemptStatus: "attempt_status",
  OwnerNotFresh: "owner_not_fresh",
  PriorOwnerEvidence: "prior_owner_evidence",
  ArtifactReused: "artifact_reused",
  DuplicateCoverageId: "duplicate_coverage_id",
  SemanticTupleReused: "semantic_tuple_reused",
  CoverageIdsUnsorted: "coverage_ids_unsorted",
  LocalCheckNotSource: "local_check_not_source",
  LedgerFingerprintUnknown: "ledger_fingerprint_unknown",
  SecretInIdentifier: "secret_in_identifier",
  NulCharacter: "nul_character",
  RunIdMismatch: "run_id_mismatch",
  SourceCommitMismatch: "source_commit_mismatch",
  SourceDirty: "source_dirty",
  ProfileMismatch: "profile_mismatch",
  ScopeMismatch: "scope_mismatch",
  RunStatusInvalid: "run_status_invalid",
  IncompleteReasonInvalid: "incomplete_reason_invalid",
  ExecutionPolicy: "execution_policy",
  BundleVersionUnsupported: "bundle_version_unsupported",
  BundleFileMissing: "bundle_file_missing",
  InvalidCommit: "invalid_commit",
  InvalidToken: "invalid_token",
} as const;
export type RuleId = (typeof RuleId)[keyof typeof RuleId];

/** Converts `RuleId` values from (`parse`) and to (`serialize`) their JSON form. */
export const RuleIdSerializer = {
  parse(json: any, path = "$"): RuleId {
    return decodeString(json, path) as RuleId;
  },

  serialize(value: RuleId | (string & {})): any {
    return value;
  },
};
