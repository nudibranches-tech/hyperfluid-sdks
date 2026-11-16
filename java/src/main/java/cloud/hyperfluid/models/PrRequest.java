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
public final class PrRequest {
    @JsonProperty("allow_origin_mismatch")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> allowOriginMismatch = JsonField.missing();

    @JsonProperty("body")
    private String body;

    @JsonProperty("title")
    private String title;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PrRequest() {}

    private PrRequest(Builder builder) {
        this.allowOriginMismatch = builder.allowOriginMismatch;
        this.body = builder.body;
        this.title = builder.title;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PrRequest}.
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
        builder.allowOriginMismatch = allowOriginMismatch;
        builder.body = body;
        builder.title = title;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Push even though the clone's <code>origin</code> is not the repository registered for this
     * directory (a reused folder, or a deliberate repoint such as a fork). Without it such a push
     * answers 409 <code>origin_mismatch</code>, with the real origin in <code>fields[1]</code>;
     * resend with <code>true</code> only after the user confirmed that origin. Local commits never
     * need it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> allowOriginMismatch() {
        return allowOriginMismatch.asOptional();
    }

    /**
     * The {@code body} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> body() {
        return Optional.ofNullable(body);
    }

    /**
     * The {@code title} property.
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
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
        PrRequest that = (PrRequest) o;
        return Objects.equals(allowOriginMismatch, that.allowOriginMismatch)
                && Objects.equals(body, that.body)
                && Objects.equals(title, that.title)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(allowOriginMismatch, body, title, additionalProperties);
    }

    @Override
    public String toString() {
        return "PrRequest{"
                + "allowOriginMismatch="
                + allowOriginMismatch
                + ", body="
                + body
                + ", title="
                + title
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PrRequest}. */
    public static final class Builder {
        private JsonField<Boolean> allowOriginMismatch = JsonField.missing();
        private String body;
        private String title;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Push even though the clone's <code>origin</code> is not the repository registered for
         * this directory (a reused folder, or a deliberate repoint such as a fork). Without it such
         * a push answers 409 <code>origin_mismatch</code>, with the real origin in <code>fields[1]
         * </code>; resend with <code>true</code> only after the user confirmed that origin. Local
         * commits never need it.
         *
         * @param allowOriginMismatch the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder allowOriginMismatch(Boolean allowOriginMismatch) {
            this.allowOriginMismatch = JsonField.ofNullable(allowOriginMismatch);
            return this;
        }

        /**
         * The {@code body} property.
         *
         * @param body the value
         * @return this builder
         */
        public Builder body(String body) {
            this.body = body;
            return this;
        }

        /**
         * The {@code title} property.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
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
         * The {@code PrRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PrRequest build() {
            Utils.checkRequired(title, "title");
            return new PrRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code PrRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PrRequest fromJson(String json) {
        return Utils.parse(json, PrRequest.class);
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
