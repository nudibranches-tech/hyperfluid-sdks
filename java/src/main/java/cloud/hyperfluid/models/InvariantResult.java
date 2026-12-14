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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InvariantResult {
    @JsonProperty("findings")
    private List<InvariantFinding> findings;

    @JsonProperty("id")
    private InvariantId id;

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SkipReason> reason = JsonField.missing();

    @JsonProperty("status")
    private InvariantStatus status;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InvariantResult() {}

    private InvariantResult(Builder builder) {
        this.findings = Utils.copyList(builder.findings);
        this.id = builder.id;
        this.reason = builder.reason;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InvariantResult}.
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
        builder.findings = Utils.mutableList(findings);
        builder.id = id;
        builder.reason = reason;
        builder.status = status;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code findings} property.
     *
     * @return the value, never null
     */
    public List<InvariantFinding> findings() {
        return Utils.required(findings, "findings");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public InvariantId id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SkipReason> reason() {
        return reason.asOptional();
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public InvariantStatus status() {
        return Utils.required(status, "status");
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
        InvariantResult that = (InvariantResult) o;
        return Objects.equals(findings, that.findings)
                && Objects.equals(id, that.id)
                && Objects.equals(reason, that.reason)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(findings, id, reason, status, additionalProperties);
    }

    @Override
    public String toString() {
        return "InvariantResult{"
                + "findings="
                + findings
                + ", id="
                + id
                + ", reason="
                + reason
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InvariantResult}. */
    public static final class Builder {
        private List<InvariantFinding> findings;
        private InvariantId id;
        private JsonField<SkipReason> reason = JsonField.missing();
        private InvariantStatus status;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code findings} property.
         *
         * @param findings the value
         * @return this builder
         */
        public Builder findings(List<InvariantFinding> findings) {
            this.findings = Utils.mutableList(findings);
            return this;
        }

        /**
         * Adds an item to {@code findings}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFindingsItem(InvariantFinding item) {
            if (this.findings == null) {
                this.findings = new ArrayList<>();
            }
            this.findings.add(item);
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(InvariantId id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code reason} property.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(SkipReason reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(InvariantStatus status) {
            this.status = status;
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
         * The {@code InvariantResult}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InvariantResult build() {
            Utils.checkRequired(findings, "findings");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(status, "status");
            return new InvariantResult(this);
        }
    }

    /**
     * Parse {@code json} as {@code InvariantResult}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InvariantResult fromJson(String json) {
        return Utils.parse(json, InvariantResult.class);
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
