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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * An approval a version needs: the rule that asks for it (at the version it was in), who, and why.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class NeededApproval {
    @JsonProperty("approver")
    private Approver approver;

    @JsonProperty("basis_version")
    private Integer basisVersion;

    @JsonProperty("fact")
    private FactHeld fact;

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("resolved")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ResolvedApprover> resolved = JsonField.missing();

    @JsonProperty("rule_id")
    private UUID ruleId;

    @JsonProperty("rule_version")
    private Integer ruleVersion;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private NeededApproval() {}

    private NeededApproval(Builder builder) {
        this.approver = builder.approver;
        this.basisVersion = builder.basisVersion;
        this.fact = builder.fact;
        this.reason = builder.reason;
        this.resolved = builder.resolved;
        this.ruleId = builder.ruleId;
        this.ruleVersion = builder.ruleVersion;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code NeededApproval}.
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
        builder.fact = fact;
        builder.reason = reason;
        builder.resolved = resolved;
        builder.ruleId = ruleId;
        builder.ruleVersion = ruleVersion;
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
     * The oldest version of the rule an approval may have been given under and still count: the
     * rule's condition and approver have not changed since.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> basisVersion() {
        return Optional.ofNullable(basisVersion);
    }

    /**
     * The {@code fact} property.
     *
     * @return the value, never null
     */
    public FactHeld fact() {
        return Utils.required(fact, "fact");
    }

    /**
     * The {@code reason} property.
     *
     * @return the value, never null
     */
    public String reason() {
        return Utils.required(reason, "reason");
    }

    /**
     * The {@code resolved} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ResolvedApprover> resolved() {
        return resolved.asOptional();
    }

    /**
     * The {@code rule_id} property.
     *
     * @return the value, never null
     */
    public UUID ruleId() {
        return Utils.required(ruleId, "rule_id");
    }

    /**
     * The {@code rule_version} property.
     *
     * @return the value, never null
     */
    public Integer ruleVersion() {
        return Utils.required(ruleVersion, "rule_version");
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
        NeededApproval that = (NeededApproval) o;
        return Objects.equals(approver, that.approver)
                && Objects.equals(basisVersion, that.basisVersion)
                && Objects.equals(fact, that.fact)
                && Objects.equals(reason, that.reason)
                && Objects.equals(resolved, that.resolved)
                && Objects.equals(ruleId, that.ruleId)
                && Objects.equals(ruleVersion, that.ruleVersion)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                approver,
                basisVersion,
                fact,
                reason,
                resolved,
                ruleId,
                ruleVersion,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "NeededApproval{"
                + "approver="
                + approver
                + ", basisVersion="
                + basisVersion
                + ", fact="
                + fact
                + ", reason="
                + reason
                + ", resolved="
                + resolved
                + ", ruleId="
                + ruleId
                + ", ruleVersion="
                + ruleVersion
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link NeededApproval}. */
    public static final class Builder {
        private Approver approver;
        private Integer basisVersion;
        private FactHeld fact;
        private String reason;
        private JsonField<ResolvedApprover> resolved = JsonField.missing();
        private UUID ruleId;
        private Integer ruleVersion;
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
         * The oldest version of the rule an approval may have been given under and still count: the
         * rule's condition and approver have not changed since.
         *
         * @param basisVersion the value
         * @return this builder
         */
        public Builder basisVersion(Integer basisVersion) {
            this.basisVersion = basisVersion;
            return this;
        }

        /**
         * The {@code fact} property.
         *
         * @param fact the value
         * @return this builder
         */
        public Builder fact(FactHeld fact) {
            this.fact = fact;
            return this;
        }

        /**
         * The {@code reason} property.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * The {@code resolved} property.
         *
         * @param resolved the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resolved(ResolvedApprover resolved) {
            this.resolved = JsonField.ofNullable(resolved);
            return this;
        }

        /**
         * The {@code rule_id} property.
         *
         * @param ruleId the value
         * @return this builder
         */
        public Builder ruleId(UUID ruleId) {
            this.ruleId = ruleId;
            return this;
        }

        /**
         * The {@code rule_version} property.
         *
         * @param ruleVersion the value
         * @return this builder
         */
        public Builder ruleVersion(Integer ruleVersion) {
            this.ruleVersion = ruleVersion;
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
         * The {@code NeededApproval}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public NeededApproval build() {
            Utils.checkRequired(approver, "approver");
            Utils.checkRequired(fact, "fact");
            Utils.checkRequired(reason, "reason");
            Utils.checkRequired(ruleId, "rule_id");
            Utils.checkRequired(ruleVersion, "rule_version");
            return new NeededApproval(this);
        }
    }

    /**
     * Parse {@code json} as {@code NeededApproval}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static NeededApproval fromJson(String json) {
        return Utils.parse(json, NeededApproval.class);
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
