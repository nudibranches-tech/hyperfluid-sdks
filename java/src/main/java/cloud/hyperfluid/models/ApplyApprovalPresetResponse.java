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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ApplyApprovalPresetResponse {
    @JsonProperty("requests")
    private List<AccessRequestResponse> requests;

    @JsonProperty("unchanged")
    private List<ApprovalRuleKey> unchanged;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ApplyApprovalPresetResponse() {}

    private ApplyApprovalPresetResponse(Builder builder) {
        this.requests = Utils.copyList(builder.requests);
        this.unchanged = Utils.copyList(builder.unchanged);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ApplyApprovalPresetResponse}.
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
        builder.requests = Utils.mutableList(requests);
        builder.unchanged = Utils.mutableList(unchanged);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * One <code>approval_rule_change</code> request per rule whose count differs from the preset.
     *
     * @return the value, never null
     */
    public List<AccessRequestResponse> requests() {
        return Utils.required(requests, "requests");
    }

    /**
     * The rules already at the preset's count.
     *
     * @return the value, never null
     */
    public List<ApprovalRuleKey> unchanged() {
        return Utils.required(unchanged, "unchanged");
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
        ApplyApprovalPresetResponse that = (ApplyApprovalPresetResponse) o;
        return Objects.equals(requests, that.requests)
                && Objects.equals(unchanged, that.unchanged)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(requests, unchanged, additionalProperties);
    }

    @Override
    public String toString() {
        return "ApplyApprovalPresetResponse{"
                + "requests="
                + requests
                + ", unchanged="
                + unchanged
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ApplyApprovalPresetResponse}. */
    public static final class Builder {
        private List<AccessRequestResponse> requests;
        private List<ApprovalRuleKey> unchanged;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * One <code>approval_rule_change</code> request per rule whose count differs from the
         * preset.
         *
         * @param requests the value
         * @return this builder
         */
        public Builder requests(List<AccessRequestResponse> requests) {
            this.requests = Utils.mutableList(requests);
            return this;
        }

        /**
         * Adds an item to {@code requests}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRequestsItem(AccessRequestResponse item) {
            if (this.requests == null) {
                this.requests = new ArrayList<>();
            }
            this.requests.add(item);
            return this;
        }

        /**
         * The rules already at the preset's count.
         *
         * @param unchanged the value
         * @return this builder
         */
        public Builder unchanged(List<ApprovalRuleKey> unchanged) {
            this.unchanged = Utils.mutableList(unchanged);
            return this;
        }

        /**
         * Adds an item to {@code unchanged}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addUnchangedItem(ApprovalRuleKey item) {
            if (this.unchanged == null) {
                this.unchanged = new ArrayList<>();
            }
            this.unchanged.add(item);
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
         * The {@code ApplyApprovalPresetResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ApplyApprovalPresetResponse build() {
            Utils.checkRequired(requests, "requests");
            Utils.checkRequired(unchanged, "unchanged");
            return new ApplyApprovalPresetResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ApplyApprovalPresetResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ApplyApprovalPresetResponse fromJson(String json) {
        return Utils.parse(json, ApplyApprovalPresetResponse.class);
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
