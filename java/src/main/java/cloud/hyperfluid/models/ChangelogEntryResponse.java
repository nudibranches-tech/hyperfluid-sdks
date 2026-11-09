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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * One release note as tenants see it. Deliberately narrower than the stored row: <code>published
 * </code> is always true here, and <code>created_at</code>/<code>updated_at</code> are authoring
 * metadata that would only invite the console to display an edit date instead of the release date.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ChangelogEntryResponse {
    @JsonProperty("acknowledged")
    private Boolean acknowledged;

    @JsonProperty("announce")
    private Boolean announce;

    @JsonProperty("body_markdown")
    private String bodyMarkdown;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("published_at")
    private OffsetDateTime publishedAt;

    @JsonProperty("title")
    private String title;

    @JsonProperty("version")
    private String version;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ChangelogEntryResponse() {}

    private ChangelogEntryResponse(Builder builder) {
        this.acknowledged = builder.acknowledged;
        this.announce = builder.announce;
        this.bodyMarkdown = builder.bodyMarkdown;
        this.id = builder.id;
        this.publishedAt = builder.publishedAt;
        this.title = builder.title;
        this.version = builder.version;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ChangelogEntryResponse}.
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
        builder.acknowledged = acknowledged;
        builder.announce = announce;
        builder.bodyMarkdown = bodyMarkdown;
        builder.id = id;
        builder.publishedAt = publishedAt;
        builder.title = title;
        builder.version = version;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether the calling user has already read this entry, on any browser. Always false for a
     * service account, which has no read state.
     *
     * @return the value, never null
     */
    public Boolean acknowledged() {
        return Utils.required(acknowledged, "acknowledged");
    }

    /**
     * False for entries that belong in the history without popping the what's-new dialog (a small
     * patch note).
     *
     * @return the value, never null
     */
    public Boolean announce() {
        return Utils.required(announce, "announce");
    }

    /**
     * The {@code body_markdown} property.
     *
     * @return the value, never null
     */
    public String bodyMarkdown() {
        return Utils.required(bodyMarkdown, "body_markdown");
    }

    /**
     * Stable identity, and the console's "already seen" key — unchanged by edits to the body, so
     * amending a note does not re-notify every user.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code published_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime publishedAt() {
        return Utils.required(publishedAt, "published_at");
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
     * The {@code version} property.
     *
     * @return the value, never null
     */
    public String version() {
        return Utils.required(version, "version");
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
        ChangelogEntryResponse that = (ChangelogEntryResponse) o;
        return Objects.equals(acknowledged, that.acknowledged)
                && Objects.equals(announce, that.announce)
                && Objects.equals(bodyMarkdown, that.bodyMarkdown)
                && Objects.equals(id, that.id)
                && Objects.equals(publishedAt, that.publishedAt)
                && Objects.equals(title, that.title)
                && Objects.equals(version, that.version)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                acknowledged,
                announce,
                bodyMarkdown,
                id,
                publishedAt,
                title,
                version,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ChangelogEntryResponse{"
                + "acknowledged="
                + acknowledged
                + ", announce="
                + announce
                + ", bodyMarkdown="
                + bodyMarkdown
                + ", id="
                + id
                + ", publishedAt="
                + publishedAt
                + ", title="
                + title
                + ", version="
                + version
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ChangelogEntryResponse}. */
    public static final class Builder {
        private Boolean acknowledged;
        private Boolean announce;
        private String bodyMarkdown;
        private UUID id;
        private OffsetDateTime publishedAt;
        private String title;
        private String version;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether the calling user has already read this entry, on any browser. Always false for a
         * service account, which has no read state.
         *
         * @param acknowledged the value
         * @return this builder
         */
        public Builder acknowledged(Boolean acknowledged) {
            this.acknowledged = acknowledged;
            return this;
        }

        /**
         * False for entries that belong in the history without popping the what's-new dialog (a
         * small patch note).
         *
         * @param announce the value
         * @return this builder
         */
        public Builder announce(Boolean announce) {
            this.announce = announce;
            return this;
        }

        /**
         * The {@code body_markdown} property.
         *
         * @param bodyMarkdown the value
         * @return this builder
         */
        public Builder bodyMarkdown(String bodyMarkdown) {
            this.bodyMarkdown = bodyMarkdown;
            return this;
        }

        /**
         * Stable identity, and the console's "already seen" key — unchanged by edits to the body,
         * so amending a note does not re-notify every user.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code published_at} property.
         *
         * @param publishedAt the value
         * @return this builder
         */
        public Builder publishedAt(OffsetDateTime publishedAt) {
            this.publishedAt = publishedAt;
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
         * The {@code version} property.
         *
         * @param version the value
         * @return this builder
         */
        public Builder version(String version) {
            this.version = version;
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
         * The {@code ChangelogEntryResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ChangelogEntryResponse build() {
            Utils.checkRequired(acknowledged, "acknowledged");
            Utils.checkRequired(announce, "announce");
            Utils.checkRequired(bodyMarkdown, "body_markdown");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(publishedAt, "published_at");
            Utils.checkRequired(title, "title");
            Utils.checkRequired(version, "version");
            return new ChangelogEntryResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ChangelogEntryResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ChangelogEntryResponse fromJson(String json) {
        return Utils.parse(json, ChangelogEntryResponse.class);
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
