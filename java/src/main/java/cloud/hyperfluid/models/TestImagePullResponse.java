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

/**
 * Result of an interactive image-pull credential test.
 *
 * <p>The endpoint always returns <code>200 OK</code> on a completed test — <code>ok</code>
 * discriminates between a successful manifest probe and a structured registry-side failure.
 * Surfacing failures as part of a single response shape (rather than a 4xx with a different body)
 * keeps the generated OpenAPI client typed and lets the UI branch on <code>reason</code> without
 * piggy-backing on HTTP status codes.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TestImagePullResponse {
    @JsonProperty("failure")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<TestImagePullFailure> failure = JsonField.missing();

    @JsonProperty("ok")
    private Boolean ok;

    @JsonProperty("resolved_digest")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resolvedDigest = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TestImagePullResponse() {}

    private TestImagePullResponse(Builder builder) {
        this.failure = builder.failure;
        this.ok = builder.ok;
        this.resolvedDigest = builder.resolvedDigest;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TestImagePullResponse}.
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
        builder.failure = failure;
        builder.ok = ok;
        builder.resolvedDigest = resolvedDigest;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code failure} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<TestImagePullFailure> failure() {
        return failure.asOptional();
    }

    /**
     * <code>true</code> when the registry returned a manifest, <code>false</code> for any
     * structured pull failure (auth, not found, tag not found, network, …).
     *
     * @return the value, never null
     */
    public Boolean ok() {
        return Utils.required(ok, "ok");
    }

    /**
     * Manifest digest reported by the registry, e.g. <code>sha256:…</code>. Present when <code>ok
     * </code> is <code>true</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> resolvedDigest() {
        return resolvedDigest.asOptional();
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
        TestImagePullResponse that = (TestImagePullResponse) o;
        return Objects.equals(failure, that.failure)
                && Objects.equals(ok, that.ok)
                && Objects.equals(resolvedDigest, that.resolvedDigest)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(failure, ok, resolvedDigest, additionalProperties);
    }

    @Override
    public String toString() {
        return "TestImagePullResponse{"
                + "failure="
                + failure
                + ", ok="
                + ok
                + ", resolvedDigest="
                + resolvedDigest
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TestImagePullResponse}. */
    public static final class Builder {
        private JsonField<TestImagePullFailure> failure = JsonField.missing();
        private Boolean ok;
        private JsonField<String> resolvedDigest = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code failure} property.
         *
         * @param failure the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder failure(TestImagePullFailure failure) {
            this.failure = JsonField.ofNullable(failure);
            return this;
        }

        /**
         * <code>true</code> when the registry returned a manifest, <code>false</code> for any
         * structured pull failure (auth, not found, tag not found, network, …).
         *
         * @param ok the value
         * @return this builder
         */
        public Builder ok(Boolean ok) {
            this.ok = ok;
            return this;
        }

        /**
         * Manifest digest reported by the registry, e.g. <code>sha256:…</code>. Present when <code>
         * ok</code> is <code>true</code>.
         *
         * @param resolvedDigest the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resolvedDigest(String resolvedDigest) {
            this.resolvedDigest = JsonField.ofNullable(resolvedDigest);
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
         * The {@code TestImagePullResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TestImagePullResponse build() {
            Utils.checkRequired(ok, "ok");
            return new TestImagePullResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code TestImagePullResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TestImagePullResponse fromJson(String json) {
        return Utils.parse(json, TestImagePullResponse.class);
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
