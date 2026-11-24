// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Every rule a bundle can fail. The serialized name is stored with a rejected run and shown to
 * users, so a variant is never renamed.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RuleId implements ToQueryParam {
    /** The value {@code "not_json"}. */
    public static final RuleId NOT_JSON = new RuleId("not_json", Value.NOT_JSON);

    /** The value {@code "document_too_large"}. */
    public static final RuleId DOCUMENT_TOO_LARGE =
            new RuleId("document_too_large", Value.DOCUMENT_TOO_LARGE);

    /** The value {@code "type_mismatch"}. */
    public static final RuleId TYPE_MISMATCH = new RuleId("type_mismatch", Value.TYPE_MISMATCH);

    /** The value {@code "missing_field"}. */
    public static final RuleId MISSING_FIELD = new RuleId("missing_field", Value.MISSING_FIELD);

    /** The value {@code "unknown_field"}. */
    public static final RuleId UNKNOWN_FIELD = new RuleId("unknown_field", Value.UNKNOWN_FIELD);

    /** The value {@code "too_many_items"}. */
    public static final RuleId TOO_MANY_ITEMS = new RuleId("too_many_items", Value.TOO_MANY_ITEMS);

    /** The value {@code "string_too_long"}. */
    public static final RuleId STRING_TOO_LONG =
            new RuleId("string_too_long", Value.STRING_TOO_LONG);

    /** The value {@code "title_too_long"}. */
    public static final RuleId TITLE_TOO_LONG = new RuleId("title_too_long", Value.TITLE_TOO_LONG);

    /** The value {@code "nesting_too_deep"}. */
    public static final RuleId NESTING_TOO_DEEP =
            new RuleId("nesting_too_deep", Value.NESTING_TOO_DEEP);

    /** The value {@code "invalid_enum"}. */
    public static final RuleId INVALID_ENUM = new RuleId("invalid_enum", Value.INVALID_ENUM);

    /** The value {@code "too_short"}. */
    public static final RuleId TOO_SHORT = new RuleId("too_short", Value.TOO_SHORT);

    /** The value {@code "no_visible_content"}. */
    public static final RuleId NO_VISIBLE_CONTENT =
            new RuleId("no_visible_content", Value.NO_VISIBLE_CONTENT);

    /** The value {@code "invalid_fingerprint"}. */
    public static final RuleId INVALID_FINGERPRINT =
            new RuleId("invalid_fingerprint", Value.INVALID_FINGERPRINT);

    /** The value {@code "below_minimum"}. */
    public static final RuleId BELOW_MINIMUM = new RuleId("below_minimum", Value.BELOW_MINIMUM);

    /** The value {@code "too_few_items"}. */
    public static final RuleId TOO_FEW_ITEMS = new RuleId("too_few_items", Value.TOO_FEW_ITEMS);

    /** The value {@code "duplicate_item"}. */
    public static final RuleId DUPLICATE_ITEM = new RuleId("duplicate_item", Value.DUPLICATE_ITEM);

    /** The value {@code "duplicate_fingerprint"}. */
    public static final RuleId DUPLICATE_FINGERPRINT =
            new RuleId("duplicate_fingerprint", Value.DUPLICATE_FINGERPRINT);

    /** The value {@code "fingerprints_unsorted"}. */
    public static final RuleId FINGERPRINTS_UNSORTED =
            new RuleId("fingerprints_unsorted", Value.FINGERPRINTS_UNSORTED);

    /** The value {@code "unsafe_path"}. */
    public static final RuleId UNSAFE_PATH = new RuleId("unsafe_path", Value.UNSAFE_PATH);

    /** The value {@code "trace_order"}. */
    public static final RuleId TRACE_ORDER = new RuleId("trace_order", Value.TRACE_ORDER);

    /** The value {@code "severity_exceeds_impact"}. */
    public static final RuleId SEVERITY_EXCEEDS_IMPACT =
            new RuleId("severity_exceeds_impact", Value.SEVERITY_EXCEEDS_IMPACT);

    /** The value {@code "validation_plan_empty"}. */
    public static final RuleId VALIDATION_PLAN_EMPTY =
            new RuleId("validation_plan_empty", Value.VALIDATION_PLAN_EMPTY);

    /** The value {@code "invalid_text"}. */
    public static final RuleId INVALID_TEXT = new RuleId("invalid_text", Value.INVALID_TEXT);

    /** The value {@code "invalid_canonical_ref"}. */
    public static final RuleId INVALID_CANONICAL_REF =
            new RuleId("invalid_canonical_ref", Value.INVALID_CANONICAL_REF);

    /** The value {@code "canonical_refs_fields"}. */
    public static final RuleId CANONICAL_REFS_FIELDS =
            new RuleId("canonical_refs_fields", Value.CANONICAL_REFS_FIELDS);

    /** The value {@code "lifecycle_mismatch"}. */
    public static final RuleId LIFECYCLE_MISMATCH =
            new RuleId("lifecycle_mismatch", Value.LIFECYCLE_MISMATCH);

    /** The value {@code "coverage_id_mismatch"}. */
    public static final RuleId COVERAGE_ID_MISMATCH =
            new RuleId("coverage_id_mismatch", Value.COVERAGE_ID_MISMATCH);

    /** The value {@code "duplicate_entry"}. */
    public static final RuleId DUPLICATE_ENTRY =
            new RuleId("duplicate_entry", Value.DUPLICATE_ENTRY);

    /** The value {@code "excluded_block_selected"}. */
    public static final RuleId EXCLUDED_BLOCK_SELECTED =
            new RuleId("excluded_block_selected", Value.EXCLUDED_BLOCK_SELECTED);

    /** The value {@code "invalid_agent_id"}. */
    public static final RuleId INVALID_AGENT_ID =
            new RuleId("invalid_agent_id", Value.INVALID_AGENT_ID);

    /** The value {@code "check_method"}. */
    public static final RuleId CHECK_METHOD = new RuleId("check_method", Value.CHECK_METHOD);

    /** The value {@code "check_artifact"}. */
    public static final RuleId CHECK_ARTIFACT = new RuleId("check_artifact", Value.CHECK_ARTIFACT);

    /** The value {@code "path_without_check"}. */
    public static final RuleId PATH_WITHOUT_CHECK =
            new RuleId("path_without_check", Value.PATH_WITHOUT_CHECK);

    /** The value {@code "check_path_not_in_unit"}. */
    public static final RuleId CHECK_PATH_NOT_IN_UNIT =
            new RuleId("check_path_not_in_unit", Value.CHECK_PATH_NOT_IN_UNIT);

    /** The value {@code "status_requires_empty"}. */
    public static final RuleId STATUS_REQUIRES_EMPTY =
            new RuleId("status_requires_empty", Value.STATUS_REQUIRES_EMPTY);

    /** The value {@code "status_requires_entries"}. */
    public static final RuleId STATUS_REQUIRES_ENTRIES =
            new RuleId("status_requires_entries", Value.STATUS_REQUIRES_ENTRIES);

    /** The value {@code "unit_must_be_unassigned"}. */
    public static final RuleId UNIT_MUST_BE_UNASSIGNED =
            new RuleId("unit_must_be_unassigned", Value.UNIT_MUST_BE_UNASSIGNED);

    /** The value {@code "unit_requires_owner"}. */
    public static final RuleId UNIT_REQUIRES_OWNER =
            new RuleId("unit_requires_owner", Value.UNIT_REQUIRES_OWNER);

    /** The value {@code "attempt_wave_order"}. */
    public static final RuleId ATTEMPT_WAVE_ORDER =
            new RuleId("attempt_wave_order", Value.ATTEMPT_WAVE_ORDER);

    /** The value {@code "attempt_status"}. */
    public static final RuleId ATTEMPT_STATUS = new RuleId("attempt_status", Value.ATTEMPT_STATUS);

    /** The value {@code "owner_not_fresh"}. */
    public static final RuleId OWNER_NOT_FRESH =
            new RuleId("owner_not_fresh", Value.OWNER_NOT_FRESH);

    /** The value {@code "prior_owner_evidence"}. */
    public static final RuleId PRIOR_OWNER_EVIDENCE =
            new RuleId("prior_owner_evidence", Value.PRIOR_OWNER_EVIDENCE);

    /** The value {@code "artifact_reused"}. */
    public static final RuleId ARTIFACT_REUSED =
            new RuleId("artifact_reused", Value.ARTIFACT_REUSED);

    /** The value {@code "duplicate_coverage_id"}. */
    public static final RuleId DUPLICATE_COVERAGE_ID =
            new RuleId("duplicate_coverage_id", Value.DUPLICATE_COVERAGE_ID);

    /** The value {@code "semantic_tuple_reused"}. */
    public static final RuleId SEMANTIC_TUPLE_REUSED =
            new RuleId("semantic_tuple_reused", Value.SEMANTIC_TUPLE_REUSED);

    /** The value {@code "coverage_ids_unsorted"}. */
    public static final RuleId COVERAGE_IDS_UNSORTED =
            new RuleId("coverage_ids_unsorted", Value.COVERAGE_IDS_UNSORTED);

    /** The value {@code "local_check_not_source"}. */
    public static final RuleId LOCAL_CHECK_NOT_SOURCE =
            new RuleId("local_check_not_source", Value.LOCAL_CHECK_NOT_SOURCE);

    /** The value {@code "ledger_fingerprint_unknown"}. */
    public static final RuleId LEDGER_FINGERPRINT_UNKNOWN =
            new RuleId("ledger_fingerprint_unknown", Value.LEDGER_FINGERPRINT_UNKNOWN);

    /** The value {@code "secret_in_identifier"}. */
    public static final RuleId SECRET_IN_IDENTIFIER =
            new RuleId("secret_in_identifier", Value.SECRET_IN_IDENTIFIER);

    /** The value {@code "nul_character"}. */
    public static final RuleId NUL_CHARACTER = new RuleId("nul_character", Value.NUL_CHARACTER);

    /** The value {@code "run_id_mismatch"}. */
    public static final RuleId RUN_ID_MISMATCH =
            new RuleId("run_id_mismatch", Value.RUN_ID_MISMATCH);

    /** The value {@code "source_commit_mismatch"}. */
    public static final RuleId SOURCE_COMMIT_MISMATCH =
            new RuleId("source_commit_mismatch", Value.SOURCE_COMMIT_MISMATCH);

    /** The value {@code "source_dirty"}. */
    public static final RuleId SOURCE_DIRTY = new RuleId("source_dirty", Value.SOURCE_DIRTY);

    /** The value {@code "profile_mismatch"}. */
    public static final RuleId PROFILE_MISMATCH =
            new RuleId("profile_mismatch", Value.PROFILE_MISMATCH);

    /** The value {@code "scope_mismatch"}. */
    public static final RuleId SCOPE_MISMATCH = new RuleId("scope_mismatch", Value.SCOPE_MISMATCH);

    /** The value {@code "run_status_invalid"}. */
    public static final RuleId RUN_STATUS_INVALID =
            new RuleId("run_status_invalid", Value.RUN_STATUS_INVALID);

    /** The value {@code "incomplete_reason_invalid"}. */
    public static final RuleId INCOMPLETE_REASON_INVALID =
            new RuleId("incomplete_reason_invalid", Value.INCOMPLETE_REASON_INVALID);

    /** The value {@code "execution_policy"}. */
    public static final RuleId EXECUTION_POLICY =
            new RuleId("execution_policy", Value.EXECUTION_POLICY);

    /** The value {@code "bundle_version_unsupported"}. */
    public static final RuleId BUNDLE_VERSION_UNSUPPORTED =
            new RuleId("bundle_version_unsupported", Value.BUNDLE_VERSION_UNSUPPORTED);

    /** The value {@code "bundle_file_missing"}. */
    public static final RuleId BUNDLE_FILE_MISSING =
            new RuleId("bundle_file_missing", Value.BUNDLE_FILE_MISSING);

    /** The value {@code "invalid_commit"}. */
    public static final RuleId INVALID_COMMIT = new RuleId("invalid_commit", Value.INVALID_COMMIT);

    /** The value {@code "invalid_token"}. */
    public static final RuleId INVALID_TOKEN = new RuleId("invalid_token", Value.INVALID_TOKEN);

    private static final Map<String, RuleId> constants =
            Map.ofEntries(
                    Map.entry("not_json", NOT_JSON),
                    Map.entry("document_too_large", DOCUMENT_TOO_LARGE),
                    Map.entry("type_mismatch", TYPE_MISMATCH),
                    Map.entry("missing_field", MISSING_FIELD),
                    Map.entry("unknown_field", UNKNOWN_FIELD),
                    Map.entry("too_many_items", TOO_MANY_ITEMS),
                    Map.entry("string_too_long", STRING_TOO_LONG),
                    Map.entry("title_too_long", TITLE_TOO_LONG),
                    Map.entry("nesting_too_deep", NESTING_TOO_DEEP),
                    Map.entry("invalid_enum", INVALID_ENUM),
                    Map.entry("too_short", TOO_SHORT),
                    Map.entry("no_visible_content", NO_VISIBLE_CONTENT),
                    Map.entry("invalid_fingerprint", INVALID_FINGERPRINT),
                    Map.entry("below_minimum", BELOW_MINIMUM),
                    Map.entry("too_few_items", TOO_FEW_ITEMS),
                    Map.entry("duplicate_item", DUPLICATE_ITEM),
                    Map.entry("duplicate_fingerprint", DUPLICATE_FINGERPRINT),
                    Map.entry("fingerprints_unsorted", FINGERPRINTS_UNSORTED),
                    Map.entry("unsafe_path", UNSAFE_PATH),
                    Map.entry("trace_order", TRACE_ORDER),
                    Map.entry("severity_exceeds_impact", SEVERITY_EXCEEDS_IMPACT),
                    Map.entry("validation_plan_empty", VALIDATION_PLAN_EMPTY),
                    Map.entry("invalid_text", INVALID_TEXT),
                    Map.entry("invalid_canonical_ref", INVALID_CANONICAL_REF),
                    Map.entry("canonical_refs_fields", CANONICAL_REFS_FIELDS),
                    Map.entry("lifecycle_mismatch", LIFECYCLE_MISMATCH),
                    Map.entry("coverage_id_mismatch", COVERAGE_ID_MISMATCH),
                    Map.entry("duplicate_entry", DUPLICATE_ENTRY),
                    Map.entry("excluded_block_selected", EXCLUDED_BLOCK_SELECTED),
                    Map.entry("invalid_agent_id", INVALID_AGENT_ID),
                    Map.entry("check_method", CHECK_METHOD),
                    Map.entry("check_artifact", CHECK_ARTIFACT),
                    Map.entry("path_without_check", PATH_WITHOUT_CHECK),
                    Map.entry("check_path_not_in_unit", CHECK_PATH_NOT_IN_UNIT),
                    Map.entry("status_requires_empty", STATUS_REQUIRES_EMPTY),
                    Map.entry("status_requires_entries", STATUS_REQUIRES_ENTRIES),
                    Map.entry("unit_must_be_unassigned", UNIT_MUST_BE_UNASSIGNED),
                    Map.entry("unit_requires_owner", UNIT_REQUIRES_OWNER),
                    Map.entry("attempt_wave_order", ATTEMPT_WAVE_ORDER),
                    Map.entry("attempt_status", ATTEMPT_STATUS),
                    Map.entry("owner_not_fresh", OWNER_NOT_FRESH),
                    Map.entry("prior_owner_evidence", PRIOR_OWNER_EVIDENCE),
                    Map.entry("artifact_reused", ARTIFACT_REUSED),
                    Map.entry("duplicate_coverage_id", DUPLICATE_COVERAGE_ID),
                    Map.entry("semantic_tuple_reused", SEMANTIC_TUPLE_REUSED),
                    Map.entry("coverage_ids_unsorted", COVERAGE_IDS_UNSORTED),
                    Map.entry("local_check_not_source", LOCAL_CHECK_NOT_SOURCE),
                    Map.entry("ledger_fingerprint_unknown", LEDGER_FINGERPRINT_UNKNOWN),
                    Map.entry("secret_in_identifier", SECRET_IN_IDENTIFIER),
                    Map.entry("nul_character", NUL_CHARACTER),
                    Map.entry("run_id_mismatch", RUN_ID_MISMATCH),
                    Map.entry("source_commit_mismatch", SOURCE_COMMIT_MISMATCH),
                    Map.entry("source_dirty", SOURCE_DIRTY),
                    Map.entry("profile_mismatch", PROFILE_MISMATCH),
                    Map.entry("scope_mismatch", SCOPE_MISMATCH),
                    Map.entry("run_status_invalid", RUN_STATUS_INVALID),
                    Map.entry("incomplete_reason_invalid", INCOMPLETE_REASON_INVALID),
                    Map.entry("execution_policy", EXECUTION_POLICY),
                    Map.entry("bundle_version_unsupported", BUNDLE_VERSION_UNSUPPORTED),
                    Map.entry("bundle_file_missing", BUNDLE_FILE_MISSING),
                    Map.entry("invalid_commit", INVALID_COMMIT),
                    Map.entry("invalid_token", INVALID_TOKEN));

    private final String value;
    private final Value variant;

    private RuleId(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RuleId holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RuleId of(String value) {
        RuleId constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RuleId(value, Value._UNKNOWN);
    }

    /**
     * The value as sent.
     *
     * @return the value
     */
    @JsonValue
    public String asString() {
        return value;
    }

    /**
     * Whether this version of the SDK knows the value.
     *
     * @return whether it is known
     */
    public boolean isKnown() {
        return variant != Value._UNKNOWN;
    }

    /**
     * The value as an enum to switch on, unknown values included.
     *
     * @return the enum, {@code _UNKNOWN} when unknown
     */
    public Value value() {
        return variant;
    }

    /**
     * The value as an enum of the known values only.
     *
     * @return the enum
     * @throws cloud.hyperfluid.exceptions.InvalidDataException when this version of the SDK does
     *     not know the value
     */
    public Known known() {
        if (!isKnown()) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException("unknown RuleId: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RuleId && Objects.equals(value, ((RuleId) o).value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }

    /** The values this version of the SDK knows. */
    public enum Known {
        /** The {@code NOT_JSON} constant. */
        NOT_JSON,
        /** The {@code DOCUMENT_TOO_LARGE} constant. */
        DOCUMENT_TOO_LARGE,
        /** The {@code TYPE_MISMATCH} constant. */
        TYPE_MISMATCH,
        /** The {@code MISSING_FIELD} constant. */
        MISSING_FIELD,
        /** The {@code UNKNOWN_FIELD} constant. */
        UNKNOWN_FIELD,
        /** The {@code TOO_MANY_ITEMS} constant. */
        TOO_MANY_ITEMS,
        /** The {@code STRING_TOO_LONG} constant. */
        STRING_TOO_LONG,
        /** The {@code TITLE_TOO_LONG} constant. */
        TITLE_TOO_LONG,
        /** The {@code NESTING_TOO_DEEP} constant. */
        NESTING_TOO_DEEP,
        /** The {@code INVALID_ENUM} constant. */
        INVALID_ENUM,
        /** The {@code TOO_SHORT} constant. */
        TOO_SHORT,
        /** The {@code NO_VISIBLE_CONTENT} constant. */
        NO_VISIBLE_CONTENT,
        /** The {@code INVALID_FINGERPRINT} constant. */
        INVALID_FINGERPRINT,
        /** The {@code BELOW_MINIMUM} constant. */
        BELOW_MINIMUM,
        /** The {@code TOO_FEW_ITEMS} constant. */
        TOO_FEW_ITEMS,
        /** The {@code DUPLICATE_ITEM} constant. */
        DUPLICATE_ITEM,
        /** The {@code DUPLICATE_FINGERPRINT} constant. */
        DUPLICATE_FINGERPRINT,
        /** The {@code FINGERPRINTS_UNSORTED} constant. */
        FINGERPRINTS_UNSORTED,
        /** The {@code UNSAFE_PATH} constant. */
        UNSAFE_PATH,
        /** The {@code TRACE_ORDER} constant. */
        TRACE_ORDER,
        /** The {@code SEVERITY_EXCEEDS_IMPACT} constant. */
        SEVERITY_EXCEEDS_IMPACT,
        /** The {@code VALIDATION_PLAN_EMPTY} constant. */
        VALIDATION_PLAN_EMPTY,
        /** The {@code INVALID_TEXT} constant. */
        INVALID_TEXT,
        /** The {@code INVALID_CANONICAL_REF} constant. */
        INVALID_CANONICAL_REF,
        /** The {@code CANONICAL_REFS_FIELDS} constant. */
        CANONICAL_REFS_FIELDS,
        /** The {@code LIFECYCLE_MISMATCH} constant. */
        LIFECYCLE_MISMATCH,
        /** The {@code COVERAGE_ID_MISMATCH} constant. */
        COVERAGE_ID_MISMATCH,
        /** The {@code DUPLICATE_ENTRY} constant. */
        DUPLICATE_ENTRY,
        /** The {@code EXCLUDED_BLOCK_SELECTED} constant. */
        EXCLUDED_BLOCK_SELECTED,
        /** The {@code INVALID_AGENT_ID} constant. */
        INVALID_AGENT_ID,
        /** The {@code CHECK_METHOD} constant. */
        CHECK_METHOD,
        /** The {@code CHECK_ARTIFACT} constant. */
        CHECK_ARTIFACT,
        /** The {@code PATH_WITHOUT_CHECK} constant. */
        PATH_WITHOUT_CHECK,
        /** The {@code CHECK_PATH_NOT_IN_UNIT} constant. */
        CHECK_PATH_NOT_IN_UNIT,
        /** The {@code STATUS_REQUIRES_EMPTY} constant. */
        STATUS_REQUIRES_EMPTY,
        /** The {@code STATUS_REQUIRES_ENTRIES} constant. */
        STATUS_REQUIRES_ENTRIES,
        /** The {@code UNIT_MUST_BE_UNASSIGNED} constant. */
        UNIT_MUST_BE_UNASSIGNED,
        /** The {@code UNIT_REQUIRES_OWNER} constant. */
        UNIT_REQUIRES_OWNER,
        /** The {@code ATTEMPT_WAVE_ORDER} constant. */
        ATTEMPT_WAVE_ORDER,
        /** The {@code ATTEMPT_STATUS} constant. */
        ATTEMPT_STATUS,
        /** The {@code OWNER_NOT_FRESH} constant. */
        OWNER_NOT_FRESH,
        /** The {@code PRIOR_OWNER_EVIDENCE} constant. */
        PRIOR_OWNER_EVIDENCE,
        /** The {@code ARTIFACT_REUSED} constant. */
        ARTIFACT_REUSED,
        /** The {@code DUPLICATE_COVERAGE_ID} constant. */
        DUPLICATE_COVERAGE_ID,
        /** The {@code SEMANTIC_TUPLE_REUSED} constant. */
        SEMANTIC_TUPLE_REUSED,
        /** The {@code COVERAGE_IDS_UNSORTED} constant. */
        COVERAGE_IDS_UNSORTED,
        /** The {@code LOCAL_CHECK_NOT_SOURCE} constant. */
        LOCAL_CHECK_NOT_SOURCE,
        /** The {@code LEDGER_FINGERPRINT_UNKNOWN} constant. */
        LEDGER_FINGERPRINT_UNKNOWN,
        /** The {@code SECRET_IN_IDENTIFIER} constant. */
        SECRET_IN_IDENTIFIER,
        /** The {@code NUL_CHARACTER} constant. */
        NUL_CHARACTER,
        /** The {@code RUN_ID_MISMATCH} constant. */
        RUN_ID_MISMATCH,
        /** The {@code SOURCE_COMMIT_MISMATCH} constant. */
        SOURCE_COMMIT_MISMATCH,
        /** The {@code SOURCE_DIRTY} constant. */
        SOURCE_DIRTY,
        /** The {@code PROFILE_MISMATCH} constant. */
        PROFILE_MISMATCH,
        /** The {@code SCOPE_MISMATCH} constant. */
        SCOPE_MISMATCH,
        /** The {@code RUN_STATUS_INVALID} constant. */
        RUN_STATUS_INVALID,
        /** The {@code INCOMPLETE_REASON_INVALID} constant. */
        INCOMPLETE_REASON_INVALID,
        /** The {@code EXECUTION_POLICY} constant. */
        EXECUTION_POLICY,
        /** The {@code BUNDLE_VERSION_UNSUPPORTED} constant. */
        BUNDLE_VERSION_UNSUPPORTED,
        /** The {@code BUNDLE_FILE_MISSING} constant. */
        BUNDLE_FILE_MISSING,
        /** The {@code INVALID_COMMIT} constant. */
        INVALID_COMMIT,
        /** The {@code INVALID_TOKEN} constant. */
        INVALID_TOKEN
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NOT_JSON} constant. */
        NOT_JSON,
        /** The {@code DOCUMENT_TOO_LARGE} constant. */
        DOCUMENT_TOO_LARGE,
        /** The {@code TYPE_MISMATCH} constant. */
        TYPE_MISMATCH,
        /** The {@code MISSING_FIELD} constant. */
        MISSING_FIELD,
        /** The {@code UNKNOWN_FIELD} constant. */
        UNKNOWN_FIELD,
        /** The {@code TOO_MANY_ITEMS} constant. */
        TOO_MANY_ITEMS,
        /** The {@code STRING_TOO_LONG} constant. */
        STRING_TOO_LONG,
        /** The {@code TITLE_TOO_LONG} constant. */
        TITLE_TOO_LONG,
        /** The {@code NESTING_TOO_DEEP} constant. */
        NESTING_TOO_DEEP,
        /** The {@code INVALID_ENUM} constant. */
        INVALID_ENUM,
        /** The {@code TOO_SHORT} constant. */
        TOO_SHORT,
        /** The {@code NO_VISIBLE_CONTENT} constant. */
        NO_VISIBLE_CONTENT,
        /** The {@code INVALID_FINGERPRINT} constant. */
        INVALID_FINGERPRINT,
        /** The {@code BELOW_MINIMUM} constant. */
        BELOW_MINIMUM,
        /** The {@code TOO_FEW_ITEMS} constant. */
        TOO_FEW_ITEMS,
        /** The {@code DUPLICATE_ITEM} constant. */
        DUPLICATE_ITEM,
        /** The {@code DUPLICATE_FINGERPRINT} constant. */
        DUPLICATE_FINGERPRINT,
        /** The {@code FINGERPRINTS_UNSORTED} constant. */
        FINGERPRINTS_UNSORTED,
        /** The {@code UNSAFE_PATH} constant. */
        UNSAFE_PATH,
        /** The {@code TRACE_ORDER} constant. */
        TRACE_ORDER,
        /** The {@code SEVERITY_EXCEEDS_IMPACT} constant. */
        SEVERITY_EXCEEDS_IMPACT,
        /** The {@code VALIDATION_PLAN_EMPTY} constant. */
        VALIDATION_PLAN_EMPTY,
        /** The {@code INVALID_TEXT} constant. */
        INVALID_TEXT,
        /** The {@code INVALID_CANONICAL_REF} constant. */
        INVALID_CANONICAL_REF,
        /** The {@code CANONICAL_REFS_FIELDS} constant. */
        CANONICAL_REFS_FIELDS,
        /** The {@code LIFECYCLE_MISMATCH} constant. */
        LIFECYCLE_MISMATCH,
        /** The {@code COVERAGE_ID_MISMATCH} constant. */
        COVERAGE_ID_MISMATCH,
        /** The {@code DUPLICATE_ENTRY} constant. */
        DUPLICATE_ENTRY,
        /** The {@code EXCLUDED_BLOCK_SELECTED} constant. */
        EXCLUDED_BLOCK_SELECTED,
        /** The {@code INVALID_AGENT_ID} constant. */
        INVALID_AGENT_ID,
        /** The {@code CHECK_METHOD} constant. */
        CHECK_METHOD,
        /** The {@code CHECK_ARTIFACT} constant. */
        CHECK_ARTIFACT,
        /** The {@code PATH_WITHOUT_CHECK} constant. */
        PATH_WITHOUT_CHECK,
        /** The {@code CHECK_PATH_NOT_IN_UNIT} constant. */
        CHECK_PATH_NOT_IN_UNIT,
        /** The {@code STATUS_REQUIRES_EMPTY} constant. */
        STATUS_REQUIRES_EMPTY,
        /** The {@code STATUS_REQUIRES_ENTRIES} constant. */
        STATUS_REQUIRES_ENTRIES,
        /** The {@code UNIT_MUST_BE_UNASSIGNED} constant. */
        UNIT_MUST_BE_UNASSIGNED,
        /** The {@code UNIT_REQUIRES_OWNER} constant. */
        UNIT_REQUIRES_OWNER,
        /** The {@code ATTEMPT_WAVE_ORDER} constant. */
        ATTEMPT_WAVE_ORDER,
        /** The {@code ATTEMPT_STATUS} constant. */
        ATTEMPT_STATUS,
        /** The {@code OWNER_NOT_FRESH} constant. */
        OWNER_NOT_FRESH,
        /** The {@code PRIOR_OWNER_EVIDENCE} constant. */
        PRIOR_OWNER_EVIDENCE,
        /** The {@code ARTIFACT_REUSED} constant. */
        ARTIFACT_REUSED,
        /** The {@code DUPLICATE_COVERAGE_ID} constant. */
        DUPLICATE_COVERAGE_ID,
        /** The {@code SEMANTIC_TUPLE_REUSED} constant. */
        SEMANTIC_TUPLE_REUSED,
        /** The {@code COVERAGE_IDS_UNSORTED} constant. */
        COVERAGE_IDS_UNSORTED,
        /** The {@code LOCAL_CHECK_NOT_SOURCE} constant. */
        LOCAL_CHECK_NOT_SOURCE,
        /** The {@code LEDGER_FINGERPRINT_UNKNOWN} constant. */
        LEDGER_FINGERPRINT_UNKNOWN,
        /** The {@code SECRET_IN_IDENTIFIER} constant. */
        SECRET_IN_IDENTIFIER,
        /** The {@code NUL_CHARACTER} constant. */
        NUL_CHARACTER,
        /** The {@code RUN_ID_MISMATCH} constant. */
        RUN_ID_MISMATCH,
        /** The {@code SOURCE_COMMIT_MISMATCH} constant. */
        SOURCE_COMMIT_MISMATCH,
        /** The {@code SOURCE_DIRTY} constant. */
        SOURCE_DIRTY,
        /** The {@code PROFILE_MISMATCH} constant. */
        PROFILE_MISMATCH,
        /** The {@code SCOPE_MISMATCH} constant. */
        SCOPE_MISMATCH,
        /** The {@code RUN_STATUS_INVALID} constant. */
        RUN_STATUS_INVALID,
        /** The {@code INCOMPLETE_REASON_INVALID} constant. */
        INCOMPLETE_REASON_INVALID,
        /** The {@code EXECUTION_POLICY} constant. */
        EXECUTION_POLICY,
        /** The {@code BUNDLE_VERSION_UNSUPPORTED} constant. */
        BUNDLE_VERSION_UNSUPPORTED,
        /** The {@code BUNDLE_FILE_MISSING} constant. */
        BUNDLE_FILE_MISSING,
        /** The {@code INVALID_COMMIT} constant. */
        INVALID_COMMIT,
        /** The {@code INVALID_TOKEN} constant. */
        INVALID_TOKEN,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
