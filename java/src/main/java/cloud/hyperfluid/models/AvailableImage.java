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
 * A changed entry a check found and did not roll out, because the source syncs manually or the
 * organization turned automatic sync off.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AvailableImage {
    @JsonProperty("commitAuthor")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> commitAuthor = JsonField.missing();

    @JsonProperty("commitMessage")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> commitMessage = JsonField.missing();

    @JsonProperty("entryHash")
    private String entryHash;

    @JsonProperty("foundAt")
    private String foundAt;

    @JsonProperty("image")
    private ResolvedImage image;

    @JsonProperty("resolvedRef")
    private String resolvedRef;

    @JsonProperty("revision")
    private String revision;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AvailableImage() {}

    private AvailableImage(Builder builder) {
        this.commitAuthor = builder.commitAuthor;
        this.commitMessage = builder.commitMessage;
        this.entryHash = builder.entryHash;
        this.foundAt = builder.foundAt;
        this.image = builder.image;
        this.resolvedRef = builder.resolvedRef;
        this.revision = builder.revision;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AvailableImage}.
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
        builder.commitAuthor = commitAuthor;
        builder.commitMessage = commitMessage;
        builder.entryHash = entryHash;
        builder.foundAt = foundAt;
        builder.image = image;
        builder.resolvedRef = resolvedRef;
        builder.revision = revision;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code commitAuthor} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> commitAuthor() {
        return commitAuthor.asOptional();
    }

    /**
     * The {@code commitMessage} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> commitMessage() {
        return commitMessage.asOptional();
    }

    /**
     * sha256 of the entry, as in <code>entryHash</code>.
     *
     * @return the value, never null
     */
    public String entryHash() {
        return Utils.required(entryHash, "entryHash");
    }

    /**
     * First check that found this entry (RFC 3339).
     *
     * @return the value, never null
     */
    public String foundAt() {
        return Utils.required(foundAt, "foundAt");
    }

    /**
     * The {@code image} property.
     *
     * @return the value, never null
     */
    public ResolvedImage image() {
        return Utils.required(image, "image");
    }

    /**
     * Branch name, or the tag the pattern selected.
     *
     * @return the value, never null
     */
    public String resolvedRef() {
        return Utils.required(resolvedRef, "resolvedRef");
    }

    /**
     * Commit the entry was read at.
     *
     * @return the value, never null
     */
    public String revision() {
        return Utils.required(revision, "revision");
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
        AvailableImage that = (AvailableImage) o;
        return Objects.equals(commitAuthor, that.commitAuthor)
                && Objects.equals(commitMessage, that.commitMessage)
                && Objects.equals(entryHash, that.entryHash)
                && Objects.equals(foundAt, that.foundAt)
                && Objects.equals(image, that.image)
                && Objects.equals(resolvedRef, that.resolvedRef)
                && Objects.equals(revision, that.revision)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                commitAuthor,
                commitMessage,
                entryHash,
                foundAt,
                image,
                resolvedRef,
                revision,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AvailableImage{"
                + "commitAuthor="
                + commitAuthor
                + ", commitMessage="
                + commitMessage
                + ", entryHash="
                + entryHash
                + ", foundAt="
                + foundAt
                + ", image="
                + image
                + ", resolvedRef="
                + resolvedRef
                + ", revision="
                + revision
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AvailableImage}. */
    public static final class Builder {
        private JsonField<String> commitAuthor = JsonField.missing();
        private JsonField<String> commitMessage = JsonField.missing();
        private String entryHash;
        private String foundAt;
        private ResolvedImage image;
        private String resolvedRef;
        private String revision;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code commitAuthor} property.
         *
         * @param commitAuthor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder commitAuthor(String commitAuthor) {
            this.commitAuthor = JsonField.ofNullable(commitAuthor);
            return this;
        }

        /**
         * The {@code commitMessage} property.
         *
         * @param commitMessage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder commitMessage(String commitMessage) {
            this.commitMessage = JsonField.ofNullable(commitMessage);
            return this;
        }

        /**
         * sha256 of the entry, as in <code>entryHash</code>.
         *
         * @param entryHash the value
         * @return this builder
         */
        public Builder entryHash(String entryHash) {
            this.entryHash = entryHash;
            return this;
        }

        /**
         * First check that found this entry (RFC 3339).
         *
         * @param foundAt the value
         * @return this builder
         */
        public Builder foundAt(String foundAt) {
            this.foundAt = foundAt;
            return this;
        }

        /**
         * The {@code image} property.
         *
         * @param image the value
         * @return this builder
         */
        public Builder image(ResolvedImage image) {
            this.image = image;
            return this;
        }

        /**
         * Branch name, or the tag the pattern selected.
         *
         * @param resolvedRef the value
         * @return this builder
         */
        public Builder resolvedRef(String resolvedRef) {
            this.resolvedRef = resolvedRef;
            return this;
        }

        /**
         * Commit the entry was read at.
         *
         * @param revision the value
         * @return this builder
         */
        public Builder revision(String revision) {
            this.revision = revision;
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
         * The {@code AvailableImage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AvailableImage build() {
            Utils.checkRequired(entryHash, "entryHash");
            Utils.checkRequired(foundAt, "foundAt");
            Utils.checkRequired(image, "image");
            Utils.checkRequired(resolvedRef, "resolvedRef");
            Utils.checkRequired(revision, "revision");
            return new AvailableImage(this);
        }
    }

    /**
     * Parse {@code json} as {@code AvailableImage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AvailableImage fromJson(String json) {
        return Utils.parse(json, AvailableImage.class);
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
