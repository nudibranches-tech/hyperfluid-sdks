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
public final class TestImagePullRequestBody {
    @JsonProperty("image_pull_secret")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> imagePullSecret = JsonField.missing();

    @JsonProperty("image_repository")
    private String imageRepository;

    @JsonProperty("image_tag")
    private String imageTag;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TestImagePullRequestBody() {}

    private TestImagePullRequestBody(Builder builder) {
        this.imagePullSecret = builder.imagePullSecret;
        this.imageRepository = builder.imageRepository;
        this.imageTag = builder.imageTag;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TestImagePullRequestBody}.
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
        builder.imagePullSecret = imagePullSecret;
        builder.imageRepository = imageRepository;
        builder.imageTag = imageTag;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Optional secret-manager entry name with OCI credentials. Omit for public images.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> imagePullSecret() {
        return imagePullSecret.asOptional();
    }

    /**
     * Image repository, e.g. <code>ghcr.io/my-org/my-app</code>.
     *
     * @return the value, never null
     */
    public String imageRepository() {
        return Utils.required(imageRepository, "image_repository");
    }

    /**
     * Image tag, e.g. <code>1.2.3</code> or <code>latest</code>.
     *
     * @return the value, never null
     */
    public String imageTag() {
        return Utils.required(imageTag, "image_tag");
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
        TestImagePullRequestBody that = (TestImagePullRequestBody) o;
        return Objects.equals(imagePullSecret, that.imagePullSecret)
                && Objects.equals(imageRepository, that.imageRepository)
                && Objects.equals(imageTag, that.imageTag)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(imagePullSecret, imageRepository, imageTag, additionalProperties);
    }

    @Override
    public String toString() {
        return "TestImagePullRequestBody{"
                + "imagePullSecret="
                + imagePullSecret
                + ", imageRepository="
                + imageRepository
                + ", imageTag="
                + imageTag
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TestImagePullRequestBody}. */
    public static final class Builder {
        private JsonField<String> imagePullSecret = JsonField.missing();
        private String imageRepository;
        private String imageTag;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Optional secret-manager entry name with OCI credentials. Omit for public images.
         *
         * @param imagePullSecret the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder imagePullSecret(String imagePullSecret) {
            this.imagePullSecret = JsonField.ofNullable(imagePullSecret);
            return this;
        }

        /**
         * Image repository, e.g. <code>ghcr.io/my-org/my-app</code>.
         *
         * @param imageRepository the value
         * @return this builder
         */
        public Builder imageRepository(String imageRepository) {
            this.imageRepository = imageRepository;
            return this;
        }

        /**
         * Image tag, e.g. <code>1.2.3</code> or <code>latest</code>.
         *
         * @param imageTag the value
         * @return this builder
         */
        public Builder imageTag(String imageTag) {
            this.imageTag = imageTag;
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
         * The {@code TestImagePullRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TestImagePullRequestBody build() {
            Utils.checkRequired(imageRepository, "image_repository");
            Utils.checkRequired(imageTag, "image_tag");
            return new TestImagePullRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code TestImagePullRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TestImagePullRequestBody fromJson(String json) {
        return Utils.parse(json, TestImagePullRequestBody.class);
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
