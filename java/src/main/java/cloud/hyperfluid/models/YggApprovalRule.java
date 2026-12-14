// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A rule of a catalog, as stored. Named <code>YggApprovalRule</code> in the API: the access
 * requests' own <code>ApprovalRule</code> is another schema of the console.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class YggApprovalRule {
    @JsonProperty("approver")
    private Approver approver;

    @JsonProperty("basis_version")
    private Integer basisVersion;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("created_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> createdBy = JsonField.missing();

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("seeded")
    private Boolean seeded;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("updated_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> updatedBy = JsonField.missing();

    @JsonProperty("version")
    private Integer version;

    @JsonProperty("when")
    private YggRuleCondition when;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private YggApprovalRule() {}

    private YggApprovalRule(Builder builder) {
        this.approver = builder.approver;
        this.basisVersion = builder.basisVersion;
        this.createdAt = builder.createdAt;
        this.createdBy = builder.createdBy;
        this.enabled = builder.enabled;
        this.id = builder.id;
        this.reason = builder.reason;
        this.seeded = builder.seeded;
        this.updatedAt = builder.updatedAt;
        this.updatedBy = builder.updatedBy;
        this.version = builder.version;
        this.when = builder.when;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code YggApprovalRule}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.approver = approver;
        builder.basisVersion = basisVersion;
        builder.createdAt = createdAt;
        builder.createdBy = createdBy;
        builder.enabled = enabled;
        builder.id = id;
        builder.reason = reason;
        builder.seeded = seeded;
        builder.updatedAt = updatedAt;
        builder.updatedBy = updatedBy;
        builder.version = version;
        builder.when = when;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code approver} property.
     *
     * @return the value, never null
     */
    public Approver approver() {
        return Utils.required(approver, "approver");
    }

    /**
     * The oldest version of the rule with its current condition and approver: an approval given
     * under any version from it on still counts (switching a rule off and on voids nothing).
     *
     * @return the value, never null
     */
    public Integer basisVersion() {
        return Utils.required(basisVersion, "basis_version");
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code created_by} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> createdBy() {
        return createdBy.asOptional();
    }

    /**
     * The {@code enabled} property.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * One sentence the requester and the approver read ("Apps reachable from outside are checked by
     * IT").
     *
     * @return the value, never null
     */
    public String reason() {
        return Utils.required(reason, "reason");
    }

    /**
     * Seeded by the platform with the catalog's defaults, not written by a person.
     *
     * @return the value, never null
     */
    public Boolean seeded() {
        return Utils.required(seeded, "seeded");
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
    }

    /**
     * The {@code updated_by} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> updatedBy() {
        return updatedBy.asOptional();
    }

    /**
     * Starts at 1, one more on every save that changes when it fires, who approves or whether it is
     * on (a new reason moves no version): an approval records the version of the rule that asked
     * for it.
     *
     * @return the value, never null
     */
    public Integer version() {
        return Utils.required(version, "version");
    }

    /**
     * The {@code when} property.
     *
     * @return the value, never null
     */
    public YggRuleCondition when() {
        return Utils.required(when, "when");
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        YggApprovalRule that = (YggApprovalRule) o;
        return Objects.equals(approver, that.approver)
                && Objects.equals(basisVersion, that.basisVersion)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(createdBy, that.createdBy)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(id, that.id)
                && Objects.equals(reason, that.reason)
                && Objects.equals(seeded, that.seeded)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(updatedBy, that.updatedBy)
                && Objects.equals(version, that.version)
                && Objects.equals(when, that.when)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                approver,
                basisVersion,
                createdAt,
                createdBy,
                enabled,
                id,
                reason,
                seeded,
                updatedAt,
                updatedBy,
                version,
                when,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "YggApprovalRule{"
                + "approver="
                + approver
                + ", basisVersion="
                + basisVersion
                + ", createdAt="
                + createdAt
                + ", createdBy="
                + createdBy
                + ", enabled="
                + enabled
                + ", id="
                + id
                + ", reason="
                + reason
                + ", seeded="
                + seeded
                + ", updatedAt="
                + updatedAt
                + ", updatedBy="
                + updatedBy
                + ", version="
                + version
                + ", when="
                + when
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link YggApprovalRule}. */
    public static final class Builder {
        private Approver approver;
        private Integer basisVersion;
        private OffsetDateTime createdAt;
        private JsonField<UUID> createdBy = JsonField.missing();
        private Boolean enabled;
        private UUID id;
        private String reason;
        private Boolean seeded;
        private OffsetDateTime updatedAt;
        private JsonField<UUID> updatedBy = JsonField.missing();
        private Integer version;
        private YggRuleCondition when;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code approver} property.
         *
         * @param approver the value
         * @return this builder
         */
        public Builder approver(Approver approver) {
            this.approver = approver;
            return this;
        }

        /**
         * The oldest version of the rule with its current condition and approver: an approval given
         * under any version from it on still counts (switching a rule off and on voids nothing).
         *
         * @param basisVersion the value
         * @return this builder
         */
        public Builder basisVersion(Integer basisVersion) {
            this.basisVersion = basisVersion;
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code created_by} property.
         *
         * @param createdBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder createdBy(UUID createdBy) {
            this.createdBy = JsonField.ofNullable(createdBy);
            return this;
        }

        /**
         * The {@code enabled} property.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * One sentence the requester and the approver read ("Apps reachable from outside are
         * checked by IT").
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * Seeded by the platform with the catalog's defaults, not written by a person.
         *
         * @param seeded the value
         * @return this builder
         */
        public Builder seeded(Boolean seeded) {
            this.seeded = seeded;
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * The {@code updated_by} property.
         *
         * @param updatedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder updatedBy(UUID updatedBy) {
            this.updatedBy = JsonField.ofNullable(updatedBy);
            return this;
        }

        /**
         * Starts at 1, one more on every save that changes when it fires, who approves or whether
         * it is on (a new reason moves no version): an approval records the version of the rule
         * that asked for it.
         *
         * @param version the value
         * @return this builder
         */
        public Builder version(Integer version) {
            this.version = version;
            return this;
        }

        /**
         * The {@code when} property.
         *
         * @param when the value
         * @return this builder
         */
        public Builder when(YggRuleCondition when) {
            this.when = when;
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code YggApprovalRule}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public YggApprovalRule build() {
            Utils.checkRequired(approver, "approver");
            Utils.checkRequired(basisVersion, "basis_version");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(reason, "reason");
            Utils.checkRequired(seeded, "seeded");
            Utils.checkRequired(updatedAt, "updated_at");
            Utils.checkRequired(version, "version");
            Utils.checkRequired(when, "when");
            return new YggApprovalRule(this);
        }
    }

    /**
     * Parse {@code json} as {@code YggApprovalRule}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static YggApprovalRule fromJson(String json) {
        return Utils.parse(json, YggApprovalRule.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
