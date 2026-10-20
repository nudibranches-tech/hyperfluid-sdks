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
import java.util.UUID;

/**
 * One row of the sync history.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SourceSyncEvent {
    @JsonProperty("attempts")
    private Integer attempts;

    @JsonProperty("commit_author")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> commitAuthor = JsonField.missing();

    @JsonProperty("commit_message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> commitMessage = JsonField.missing();

    @JsonProperty("entry_hash")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> entryHash = JsonField.missing();

    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> error = JsonField.missing();

    @JsonProperty("first_seen_at")
    private OffsetDateTime firstSeenAt;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> image = JsonField.missing();

    @JsonProperty("kind")
    private SourceSyncKind kind;

    @JsonProperty("last_seen_at")
    private OffsetDateTime lastSeenAt;

    @JsonProperty("previous_image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> previousImage = JsonField.missing();

    @JsonProperty("revision")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> revision = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SourceSyncEvent() {}

    private SourceSyncEvent(Builder builder) {
        this.attempts = builder.attempts;
        this.commitAuthor = builder.commitAuthor;
        this.commitMessage = builder.commitMessage;
        this.entryHash = builder.entryHash;
        this.error = builder.error;
        this.firstSeenAt = builder.firstSeenAt;
        this.id = builder.id;
        this.image = builder.image;
        this.kind = builder.kind;
        this.lastSeenAt = builder.lastSeenAt;
        this.previousImage = builder.previousImage;
        this.revision = builder.revision;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SourceSyncEvent}.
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
        builder.attempts = attempts;
        builder.commitAuthor = commitAuthor;
        builder.commitMessage = commitMessage;
        builder.entryHash = entryHash;
        builder.error = error;
        builder.firstSeenAt = firstSeenAt;
        builder.id = id;
        builder.image = image;
        builder.kind = kind;
        builder.lastSeenAt = lastSeenAt;
        builder.previousImage = previousImage;
        builder.revision = revision;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * How many consecutive checks reported this same event.
     *
     * @return the value, never null
     */
    public Integer attempts() {
        return Utils.required(attempts, "attempts");
    }

    /**
     * The {@code commit_author} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> commitAuthor() {
        return commitAuthor.asOptional();
    }

    /**
     * The {@code commit_message} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> commitMessage() {
        return commitMessage.asOptional();
    }

    /**
     * The {@code entry_hash} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> entryHash() {
        return entryHash.asOptional();
    }

    /**
     * Why a <code>failed</code> or <code>warning</code> event was recorded.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> error() {
        return error.asOptional();
    }

    /**
     * The {@code first_seen_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime firstSeenAt() {
        return Utils.required(firstSeenAt, "first_seen_at");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * Image reference an <code>applied</code> event rolled out, or an <code>available</code> one
     * found.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> image() {
        return image.asOptional();
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public SourceSyncKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code last_seen_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime lastSeenAt() {
        return Utils.required(lastSeenAt, "last_seen_at");
    }

    /**
     * Image reference running before an <code>applied</code> event.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> previousImage() {
        return previousImage.asOptional();
    }

    /**
     * Commit the event is about, when there is one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> revision() {
        return revision.asOptional();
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
        SourceSyncEvent that = (SourceSyncEvent) o;
        return Objects.equals(attempts, that.attempts)
                && Objects.equals(commitAuthor, that.commitAuthor)
                && Objects.equals(commitMessage, that.commitMessage)
                && Objects.equals(entryHash, that.entryHash)
                && Objects.equals(error, that.error)
                && Objects.equals(firstSeenAt, that.firstSeenAt)
                && Objects.equals(id, that.id)
                && Objects.equals(image, that.image)
                && Objects.equals(kind, that.kind)
                && Objects.equals(lastSeenAt, that.lastSeenAt)
                && Objects.equals(previousImage, that.previousImage)
                && Objects.equals(revision, that.revision)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                attempts,
                commitAuthor,
                commitMessage,
                entryHash,
                error,
                firstSeenAt,
                id,
                image,
                kind,
                lastSeenAt,
                previousImage,
                revision,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SourceSyncEvent{"
                + "attempts="
                + attempts
                + ", commitAuthor="
                + commitAuthor
                + ", commitMessage="
                + commitMessage
                + ", entryHash="
                + entryHash
                + ", error="
                + error
                + ", firstSeenAt="
                + firstSeenAt
                + ", id="
                + id
                + ", image="
                + image
                + ", kind="
                + kind
                + ", lastSeenAt="
                + lastSeenAt
                + ", previousImage="
                + previousImage
                + ", revision="
                + revision
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SourceSyncEvent}. */
    public static final class Builder {
        private Integer attempts;
        private JsonField<String> commitAuthor = JsonField.missing();
        private JsonField<String> commitMessage = JsonField.missing();
        private JsonField<String> entryHash = JsonField.missing();
        private JsonField<String> error = JsonField.missing();
        private OffsetDateTime firstSeenAt;
        private UUID id;
        private JsonField<String> image = JsonField.missing();
        private SourceSyncKind kind;
        private OffsetDateTime lastSeenAt;
        private JsonField<String> previousImage = JsonField.missing();
        private JsonField<String> revision = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * How many consecutive checks reported this same event.
         *
         * @param attempts the value
         * @return this builder
         */
        public Builder attempts(Integer attempts) {
            this.attempts = attempts;
            return this;
        }

        /**
         * The {@code commit_author} property.
         *
         * @param commitAuthor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder commitAuthor(String commitAuthor) {
            this.commitAuthor = JsonField.ofNullable(commitAuthor);
            return this;
        }

        /**
         * The {@code commit_message} property.
         *
         * @param commitMessage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder commitMessage(String commitMessage) {
            this.commitMessage = JsonField.ofNullable(commitMessage);
            return this;
        }

        /**
         * The {@code entry_hash} property.
         *
         * @param entryHash the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder entryHash(String entryHash) {
            this.entryHash = JsonField.ofNullable(entryHash);
            return this;
        }

        /**
         * Why a <code>failed</code> or <code>warning</code> event was recorded.
         *
         * @param error the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder error(String error) {
            this.error = JsonField.ofNullable(error);
            return this;
        }

        /**
         * The {@code first_seen_at} property.
         *
         * @param firstSeenAt the value
         * @return this builder
         */
        public Builder firstSeenAt(OffsetDateTime firstSeenAt) {
            this.firstSeenAt = firstSeenAt;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * Image reference an <code>applied</code> event rolled out, or an <code>available</code>
         * one found.
         *
         * @param image the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder image(String image) {
            this.image = JsonField.ofNullable(image);
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(SourceSyncKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code last_seen_at} property.
         *
         * @param lastSeenAt the value
         * @return this builder
         */
        public Builder lastSeenAt(OffsetDateTime lastSeenAt) {
            this.lastSeenAt = lastSeenAt;
            return this;
        }

        /**
         * Image reference running before an <code>applied</code> event.
         *
         * @param previousImage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder previousImage(String previousImage) {
            this.previousImage = JsonField.ofNullable(previousImage);
            return this;
        }

        /**
         * Commit the event is about, when there is one.
         *
         * @param revision the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder revision(String revision) {
            this.revision = JsonField.ofNullable(revision);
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
         * The {@code SourceSyncEvent}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SourceSyncEvent build() {
            Utils.checkRequired(attempts, "attempts");
            Utils.checkRequired(firstSeenAt, "first_seen_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(lastSeenAt, "last_seen_at");
            return new SourceSyncEvent(this);
        }
    }

    /**
     * Parse {@code json} as {@code SourceSyncEvent}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SourceSyncEvent fromJson(String json) {
        return Utils.parse(json, SourceSyncEvent.class);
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
