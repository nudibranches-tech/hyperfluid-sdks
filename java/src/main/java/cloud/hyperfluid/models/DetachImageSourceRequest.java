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
public final class DetachImageSourceRequest {
    @JsonProperty("image_digest")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> imageDigest = JsonField.missing();

    @JsonProperty("image_pull_secret")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> imagePullSecret = JsonField.missing();

    @JsonProperty("image_repository")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> imageRepository = JsonField.missing();

    @JsonProperty("image_tag")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> imageTag = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DetachImageSourceRequest() {}

    private DetachImageSourceRequest(Builder builder) {
        this.imageDigest = builder.imageDigest;
        this.imagePullSecret = builder.imagePullSecret;
        this.imageRepository = builder.imageRepository;
        this.imageTag = builder.imageTag;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DetachImageSourceRequest}.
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
        builder.imageDigest = imageDigest;
        builder.imagePullSecret = imagePullSecret;
        builder.imageRepository = imageRepository;
        builder.imageTag = imageTag;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>sha256:</code> digest of the image, pulled in preference to the tag.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> imageDigest() {
        return imageDigest.asOptional();
    }

    /**
     * Organization OCI registry secret to pull <code>image_repository</code> with.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> imagePullSecret() {
        return imagePullSecret.asOptional();
    }

    /**
     * Image to run instead of the one the source last resolved, sent with <code>image_tag</code>
     * and/or <code>image_digest</code>. Required when the source has not resolved an image yet.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> imageRepository() {
        return imageRepository.asOptional();
    }

    /**
     * Tag of <code>image_repository</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> imageTag() {
        return imageTag.asOptional();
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
        DetachImageSourceRequest that = (DetachImageSourceRequest) o;
        return Objects.equals(imageDigest, that.imageDigest)
                && Objects.equals(imagePullSecret, that.imagePullSecret)
                && Objects.equals(imageRepository, that.imageRepository)
                && Objects.equals(imageTag, that.imageTag)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                imageDigest, imagePullSecret, imageRepository, imageTag, additionalProperties);
    }

    @Override
    public String toString() {
        return "DetachImageSourceRequest{"
                + "imageDigest="
                + imageDigest
                + ", imagePullSecret="
                + imagePullSecret
                + ", imageRepository="
                + imageRepository
                + ", imageTag="
                + imageTag
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DetachImageSourceRequest}. */
    public static final class Builder {
        private JsonField<String> imageDigest = JsonField.missing();
        private JsonField<String> imagePullSecret = JsonField.missing();
        private JsonField<String> imageRepository = JsonField.missing();
        private JsonField<String> imageTag = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>sha256:</code> digest of the image, pulled in preference to the tag.
         *
         * @param imageDigest the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder imageDigest(String imageDigest) {
            this.imageDigest = JsonField.ofNullable(imageDigest);
            return this;
        }

        /**
         * Organization OCI registry secret to pull <code>image_repository</code> with.
         *
         * @param imagePullSecret the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder imagePullSecret(String imagePullSecret) {
            this.imagePullSecret = JsonField.ofNullable(imagePullSecret);
            return this;
        }

        /**
         * Image to run instead of the one the source last resolved, sent with <code>image_tag
         * </code> and/or <code>image_digest</code>. Required when the source has not resolved an
         * image yet.
         *
         * @param imageRepository the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder imageRepository(String imageRepository) {
            this.imageRepository = JsonField.ofNullable(imageRepository);
            return this;
        }

        /**
         * Tag of <code>image_repository</code>.
         *
         * @param imageTag the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder imageTag(String imageTag) {
            this.imageTag = JsonField.ofNullable(imageTag);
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
         * The {@code DetachImageSourceRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DetachImageSourceRequest build() {
            return new DetachImageSourceRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code DetachImageSourceRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DetachImageSourceRequest fromJson(String json) {
        return Utils.parse(json, DetachImageSourceRequest.class);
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
