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

/**
 * What the source would deploy now, or why it cannot.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PreviewImageSourceResponse {
    @JsonProperty("commit_author")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> commitAuthor = JsonField.missing();

    @JsonProperty("commit_message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> commitMessage = JsonField.missing();

    @JsonProperty("containers")
    private List<String> containers;

    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ImageSourceError> error = JsonField.missing();

    @JsonProperty("image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ResolvedImage> image = JsonField.missing();

    @JsonProperty("ok")
    private Boolean ok;

    @JsonProperty("resolved_ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resolvedRef = JsonField.missing();

    @JsonProperty("revision")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> revision = JsonField.missing();

    @JsonProperty("tags")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<TagReport> tags = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PreviewImageSourceResponse() {}

    private PreviewImageSourceResponse(Builder builder) {
        this.commitAuthor = builder.commitAuthor;
        this.commitMessage = builder.commitMessage;
        this.containers = Utils.copyList(builder.containers);
        this.error = builder.error;
        this.image = builder.image;
        this.ok = builder.ok;
        this.resolvedRef = builder.resolvedRef;
        this.revision = builder.revision;
        this.tags = builder.tags;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PreviewImageSourceResponse}.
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
        builder.containers = Utils.mutableList(containers);
        builder.error = error;
        builder.image = image;
        builder.ok = ok;
        builder.resolvedRef = resolvedRef;
        builder.revision = revision;
        builder.tags = tags;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * Container keys found in the file, for the "Container in file" picker.
     *
     * @return the value, never null
     */
    public List<String> containers() {
        return Utils.required(containers, "containers");
    }

    /**
     * The {@code error} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ImageSourceError> error() {
        return error.asOptional();
    }

    /**
     * The {@code image} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ResolvedImage> image() {
        return image.asOptional();
    }

    /**
     * The {@code ok} property.
     *
     * @return the value, never null
     */
    public Boolean ok() {
        return Utils.required(ok, "ok");
    }

    /**
     * The {@code resolved_ref} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> resolvedRef() {
        return resolvedRef.asOptional();
    }

    /**
     * The {@code revision} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> revision() {
        return revision.asOptional();
    }

    /**
     * The {@code tags} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<TagReport> tags() {
        return tags.asOptional();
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
        PreviewImageSourceResponse that = (PreviewImageSourceResponse) o;
        return Objects.equals(commitAuthor, that.commitAuthor)
                && Objects.equals(commitMessage, that.commitMessage)
                && Objects.equals(containers, that.containers)
                && Objects.equals(error, that.error)
                && Objects.equals(image, that.image)
                && Objects.equals(ok, that.ok)
                && Objects.equals(resolvedRef, that.resolvedRef)
                && Objects.equals(revision, that.revision)
                && Objects.equals(tags, that.tags)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                commitAuthor,
                commitMessage,
                containers,
                error,
                image,
                ok,
                resolvedRef,
                revision,
                tags,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PreviewImageSourceResponse{"
                + "commitAuthor="
                + commitAuthor
                + ", commitMessage="
                + commitMessage
                + ", containers="
                + containers
                + ", error="
                + error
                + ", image="
                + image
                + ", ok="
                + ok
                + ", resolvedRef="
                + resolvedRef
                + ", revision="
                + revision
                + ", tags="
                + tags
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PreviewImageSourceResponse}. */
    public static final class Builder {
        private JsonField<String> commitAuthor = JsonField.missing();
        private JsonField<String> commitMessage = JsonField.missing();
        private List<String> containers;
        private JsonField<ImageSourceError> error = JsonField.missing();
        private JsonField<ResolvedImage> image = JsonField.missing();
        private Boolean ok;
        private JsonField<String> resolvedRef = JsonField.missing();
        private JsonField<String> revision = JsonField.missing();
        private JsonField<TagReport> tags = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * Container keys found in the file, for the "Container in file" picker.
         *
         * @param containers the value
         * @return this builder
         */
        public Builder containers(List<String> containers) {
            this.containers = Utils.mutableList(containers);
            return this;
        }

        /**
         * Adds an item to {@code containers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addContainersItem(String item) {
            if (this.containers == null) {
                this.containers = new ArrayList<>();
            }
            this.containers.add(item);
            return this;
        }

        /**
         * The {@code error} property.
         *
         * @param error the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder error(ImageSourceError error) {
            this.error = JsonField.ofNullable(error);
            return this;
        }

        /**
         * The {@code image} property.
         *
         * @param image the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder image(ResolvedImage image) {
            this.image = JsonField.ofNullable(image);
            return this;
        }

        /**
         * The {@code ok} property.
         *
         * @param ok the value
         * @return this builder
         */
        public Builder ok(Boolean ok) {
            this.ok = ok;
            return this;
        }

        /**
         * The {@code resolved_ref} property.
         *
         * @param resolvedRef the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resolvedRef(String resolvedRef) {
            this.resolvedRef = JsonField.ofNullable(resolvedRef);
            return this;
        }

        /**
         * The {@code revision} property.
         *
         * @param revision the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder revision(String revision) {
            this.revision = JsonField.ofNullable(revision);
            return this;
        }

        /**
         * The {@code tags} property.
         *
         * @param tags the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tags(TagReport tags) {
            this.tags = JsonField.ofNullable(tags);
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
         * The {@code PreviewImageSourceResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PreviewImageSourceResponse build() {
            Utils.checkRequired(containers, "containers");
            Utils.checkRequired(ok, "ok");
            return new PreviewImageSourceResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code PreviewImageSourceResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PreviewImageSourceResponse fromJson(String json) {
        return Utils.parse(json, PreviewImageSourceResponse.class);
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
