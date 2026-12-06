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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RejectAccessRequestBody {
    @JsonProperty("impact_hash")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> impactHash = JsonField.missing();

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("suggestion")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PermissionRequest> suggestion = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RejectAccessRequestBody() {}

    private RejectAccessRequestBody(Builder builder) {
        this.impactHash = builder.impactHash;
        this.reason = builder.reason;
        this.suggestion = builder.suggestion;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RejectAccessRequestBody}.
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
        builder.impactHash = impactHash;
        builder.reason = reason;
        builder.suggestion = suggestion;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The <code>impact_hash</code> of the impact you read for this request (<code>GET .../impact
     * </code>). The decision is refused with <code>IMPACT_CHANGED</code> when the request, or what
     * approving it would do, is no longer what it was. Optional: rejecting is safe on a changed
     * request, but a digest that is sent is checked.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> impactHash() {
        return impactHash.asOptional();
    }

    /**
     * Why it is rejected, 1 to 2000 characters. Shown to the requester.
     *
     * @return the value, never null
     */
    public String reason() {
        return Utils.required(reason, "reason");
    }

    /**
     * The {@code suggestion} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PermissionRequest> suggestion() {
        return suggestion.asOptional();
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
        RejectAccessRequestBody that = (RejectAccessRequestBody) o;
        return Objects.equals(impactHash, that.impactHash)
                && Objects.equals(reason, that.reason)
                && Objects.equals(suggestion, that.suggestion)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(impactHash, reason, suggestion, additionalProperties);
    }

    @Override
    public String toString() {
        return "RejectAccessRequestBody{"
                + "impactHash="
                + impactHash
                + ", reason="
                + reason
                + ", suggestion="
                + suggestion
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RejectAccessRequestBody}. */
    public static final class Builder {
        private JsonField<String> impactHash = JsonField.missing();
        private String reason;
        private JsonField<PermissionRequest> suggestion = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The <code>impact_hash</code> of the impact you read for this request (<code>
         * GET .../impact</code>). The decision is refused with <code>IMPACT_CHANGED</code> when the
         * request, or what approving it would do, is no longer what it was. Optional: rejecting is
         * safe on a changed request, but a digest that is sent is checked.
         *
         * @param impactHash the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder impactHash(String impactHash) {
            this.impactHash = JsonField.ofNullable(impactHash);
            return this;
        }

        /**
         * Why it is rejected, 1 to 2000 characters. Shown to the requester.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * The {@code suggestion} property.
         *
         * @param suggestion the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder suggestion(PermissionRequest suggestion) {
            this.suggestion = JsonField.ofNullable(suggestion);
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
         * The {@code RejectAccessRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RejectAccessRequestBody build() {
            Utils.checkRequired(reason, "reason");
            return new RejectAccessRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code RejectAccessRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RejectAccessRequestBody fromJson(String json) {
        return Utils.parse(json, RejectAccessRequestBody.class);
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
