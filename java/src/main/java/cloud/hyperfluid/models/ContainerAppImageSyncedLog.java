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
import java.util.UUID;

/**
 * Audit payload for an image a Git source rolled out. Written by the console when it resolves the
 * change, so the actor is the platform (<code>oauth_id</code> nil); the person behind it is the
 * commit author, as the provider reports it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ContainerAppImageSyncedLog {
    @JsonProperty("commit_author")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> commitAuthor = JsonField.missing();

    @JsonProperty("container_app_id")
    private UUID containerAppId;

    @JsonProperty("git_ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> gitRef = JsonField.missing();

    @JsonProperty("image")
    private String image;

    @JsonProperty("previous_image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> previousImage = JsonField.missing();

    @JsonProperty("repository")
    private String repository;

    @JsonProperty("resource_id")
    private String resourceId;

    @JsonProperty("revision")
    private String revision;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ContainerAppImageSyncedLog() {}

    private ContainerAppImageSyncedLog(Builder builder) {
        this.commitAuthor = builder.commitAuthor;
        this.containerAppId = builder.containerAppId;
        this.gitRef = builder.gitRef;
        this.image = builder.image;
        this.previousImage = builder.previousImage;
        this.repository = builder.repository;
        this.resourceId = builder.resourceId;
        this.revision = builder.revision;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ContainerAppImageSyncedLog}.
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
        builder.containerAppId = containerAppId;
        builder.gitRef = gitRef;
        builder.image = image;
        builder.previousImage = previousImage;
        builder.repository = repository;
        builder.resourceId = resourceId;
        builder.revision = revision;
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
     * The {@code container_app_id} property.
     *
     * @return the value, never null
     */
    public UUID containerAppId() {
        return Utils.required(containerAppId, "container_app_id");
    }

    /**
     * Branch, or the tag the pattern selected.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> gitRef() {
        return gitRef.asOptional();
    }

    /**
     * The {@code image} property.
     *
     * @return the value, never null
     */
    public String image() {
        return Utils.required(image, "image");
    }

    /**
     * Image reference that ran before, <code>None</code> for the first sync.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> previousImage() {
        return previousImage.asOptional();
    }

    /**
     * <code>&lt;provider&gt;:&lt;repository&gt;</code>.
     *
     * @return the value, never null
     */
    public String repository() {
        return Utils.required(repository, "repository");
    }

    /**
     * <code>&lt;harbor_slug&gt;/&lt;app_slug&gt;</code>, named <code>resource_id</code> so the
     * audit-log API's <code>event-&gt;'data'-&gt;&gt;'resource_id'</code> filter reaches this
     * event.
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
    }

    /**
     * The {@code revision} property.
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
        ContainerAppImageSyncedLog that = (ContainerAppImageSyncedLog) o;
        return Objects.equals(commitAuthor, that.commitAuthor)
                && Objects.equals(containerAppId, that.containerAppId)
                && Objects.equals(gitRef, that.gitRef)
                && Objects.equals(image, that.image)
                && Objects.equals(previousImage, that.previousImage)
                && Objects.equals(repository, that.repository)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(revision, that.revision)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                commitAuthor,
                containerAppId,
                gitRef,
                image,
                previousImage,
                repository,
                resourceId,
                revision,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ContainerAppImageSyncedLog{"
                + "commitAuthor="
                + commitAuthor
                + ", containerAppId="
                + containerAppId
                + ", gitRef="
                + gitRef
                + ", image="
                + image
                + ", previousImage="
                + previousImage
                + ", repository="
                + repository
                + ", resourceId="
                + resourceId
                + ", revision="
                + revision
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ContainerAppImageSyncedLog}. */
    public static final class Builder {
        private JsonField<String> commitAuthor = JsonField.missing();
        private UUID containerAppId;
        private JsonField<String> gitRef = JsonField.missing();
        private String image;
        private JsonField<String> previousImage = JsonField.missing();
        private String repository;
        private String resourceId;
        private String revision;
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
         * The {@code container_app_id} property.
         *
         * @param containerAppId the value
         * @return this builder
         */
        public Builder containerAppId(UUID containerAppId) {
            this.containerAppId = containerAppId;
            return this;
        }

        /**
         * Branch, or the tag the pattern selected.
         *
         * @param gitRef the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder gitRef(String gitRef) {
            this.gitRef = JsonField.ofNullable(gitRef);
            return this;
        }

        /**
         * The {@code image} property.
         *
         * @param image the value
         * @return this builder
         */
        public Builder image(String image) {
            this.image = image;
            return this;
        }

        /**
         * Image reference that ran before, <code>None</code> for the first sync.
         *
         * @param previousImage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder previousImage(String previousImage) {
            this.previousImage = JsonField.ofNullable(previousImage);
            return this;
        }

        /**
         * <code>&lt;provider&gt;:&lt;repository&gt;</code>.
         *
         * @param repository the value
         * @return this builder
         */
        public Builder repository(String repository) {
            this.repository = repository;
            return this;
        }

        /**
         * <code>&lt;harbor_slug&gt;/&lt;app_slug&gt;</code>, named <code>resource_id</code> so the
         * audit-log API's <code>event-&gt;'data'-&gt;&gt;'resource_id'</code> filter reaches this
         * event.
         *
         * @param resourceId the value
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        /**
         * The {@code revision} property.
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
         * The {@code ContainerAppImageSyncedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ContainerAppImageSyncedLog build() {
            Utils.checkRequired(containerAppId, "container_app_id");
            Utils.checkRequired(image, "image");
            Utils.checkRequired(repository, "repository");
            Utils.checkRequired(resourceId, "resource_id");
            Utils.checkRequired(revision, "revision");
            return new ContainerAppImageSyncedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code ContainerAppImageSyncedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ContainerAppImageSyncedLog fromJson(String json) {
        return Utils.parse(json, ContainerAppImageSyncedLog.class);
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
