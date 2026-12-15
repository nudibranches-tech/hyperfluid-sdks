// This file is @generated
package cloud.hyperfluid.models;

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

/**
 * A rule as one history row keeps it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RuleSnapshot {
    @JsonProperty("approver")
    private Approver approver;

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("version")
    private Integer version;

    @JsonProperty("when")
    private YggRuleCondition when;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RuleSnapshot() {}

    private RuleSnapshot(Builder builder) {
        this.approver = builder.approver;
        this.enabled = builder.enabled;
        this.reason = builder.reason;
        this.version = builder.version;
        this.when = builder.when;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RuleSnapshot}.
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
        builder.enabled = enabled;
        builder.reason = reason;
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
     * The {@code enabled} property.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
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
     * The {@code version} property.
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
        RuleSnapshot that = (RuleSnapshot) o;
        return Objects.equals(approver, that.approver)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(reason, that.reason)
                && Objects.equals(version, that.version)
                && Objects.equals(when, that.when)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(approver, enabled, reason, version, when, additionalProperties);
    }

    @Override
    public String toString() {
        return "RuleSnapshot{"
                + "approver="
                + approver
                + ", enabled="
                + enabled
                + ", reason="
                + reason
                + ", version="
                + version
                + ", when="
                + when
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RuleSnapshot}. */
    public static final class Builder {
        private Approver approver;
        private Boolean enabled;
        private String reason;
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
         * The {@code version} property.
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
         * The {@code RuleSnapshot}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RuleSnapshot build() {
            Utils.checkRequired(approver, "approver");
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(reason, "reason");
            Utils.checkRequired(version, "version");
            Utils.checkRequired(when, "when");
            return new RuleSnapshot(this);
        }
    }

    /**
     * Parse {@code json} as {@code RuleSnapshot}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RuleSnapshot fromJson(String json) {
        return Utils.parse(json, RuleSnapshot.class);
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
