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

/**
 * How many flows were dropped for one reason.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DropReasonCount {
    @JsonProperty("flows")
    private Long flows;

    @JsonProperty("last_seen")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lastSeen = JsonField.missing();

    @JsonProperty("policy_denied")
    private Boolean policyDenied;

    @JsonProperty("reason")
    private String reason;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DropReasonCount() {}

    private DropReasonCount(Builder builder) {
        this.flows = builder.flows;
        this.lastSeen = builder.lastSeen;
        this.policyDenied = builder.policyDenied;
        this.reason = builder.reason;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DropReasonCount}.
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
        builder.flows = flows;
        builder.lastSeen = lastSeen;
        builder.policyDenied = policyDenied;
        builder.reason = reason;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code flows} property.
     *
     * @return the value, never null
     */
    public Long flows() {
        return Utils.required(flows, "flows");
    }

    /**
     * The end of the last window with a drop of this reason.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> lastSeen() {
        return lastSeen.asOptional();
    }

    /**
     * The reason is a policy denial: the drop a missing link causes.
     *
     * @return the value, never null
     */
    public Boolean policyDenied() {
        return Utils.required(policyDenied, "policy_denied");
    }

    /**
     * The reason as the network layer names it. A client translates the ones it knows and shows the
     * raw value otherwise.
     *
     * @return the value, never null
     */
    public String reason() {
        return Utils.required(reason, "reason");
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
        DropReasonCount that = (DropReasonCount) o;
        return Objects.equals(flows, that.flows)
                && Objects.equals(lastSeen, that.lastSeen)
                && Objects.equals(policyDenied, that.policyDenied)
                && Objects.equals(reason, that.reason)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(flows, lastSeen, policyDenied, reason, additionalProperties);
    }

    @Override
    public String toString() {
        return "DropReasonCount{"
                + "flows="
                + flows
                + ", lastSeen="
                + lastSeen
                + ", policyDenied="
                + policyDenied
                + ", reason="
                + reason
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DropReasonCount}. */
    public static final class Builder {
        private Long flows;
        private JsonField<OffsetDateTime> lastSeen = JsonField.missing();
        private Boolean policyDenied;
        private String reason;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code flows} property.
         *
         * @param flows the value
         * @return this builder
         */
        public Builder flows(Long flows) {
            this.flows = flows;
            return this;
        }

        /**
         * The end of the last window with a drop of this reason.
         *
         * @param lastSeen the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastSeen(OffsetDateTime lastSeen) {
            this.lastSeen = JsonField.ofNullable(lastSeen);
            return this;
        }

        /**
         * The reason is a policy denial: the drop a missing link causes.
         *
         * @param policyDenied the value
         * @return this builder
         */
        public Builder policyDenied(Boolean policyDenied) {
            this.policyDenied = policyDenied;
            return this;
        }

        /**
         * The reason as the network layer names it. A client translates the ones it knows and shows
         * the raw value otherwise.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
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
         * The {@code DropReasonCount}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DropReasonCount build() {
            Utils.checkRequired(flows, "flows");
            Utils.checkRequired(policyDenied, "policy_denied");
            Utils.checkRequired(reason, "reason");
            return new DropReasonCount(this);
        }
    }

    /**
     * Parse {@code json} as {@code DropReasonCount}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DropReasonCount fromJson(String json) {
        return Utils.parse(json, DropReasonCount.class);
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
